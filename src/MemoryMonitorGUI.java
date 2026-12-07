import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.management.*;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.*;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MemoryMonitorGUI implements Runnable {

    private JFrame frame;
    private JFrame profilerFrame;

    private JButton openProfilerButton;
    private JLabel heapLabel, nonHeapLabel, threadLabel;
    private JProgressBar heapBar, nonHeapBar;
    private JTable classTable;
    private DefaultTableModel classTableModel;
    private JTextField filterField;
    private JCheckBox autoRefreshToggle;
    private JButton refreshButton;

    private final MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
    private final ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
    private final ExecutorService executor = Executors.newCachedThreadPool();

    private final List<Long> heapHistory = new ArrayList<>();
    private final List<Long> nonHeapHistory = new ArrayList<>();
    private final Map<String, Long> lastBytesMap = new HashMap<>();
    private final Map<String, Long> growthMap = new HashMap<>();
    private final int historySize = 60;

    private HeapGraphPanel heapGraphPanel;
    private LineGraphPanel lineGraphPanel;
    private final Object histogramLock = new Object();
    private volatile boolean histogramRunning = false;
    private volatile long lastHistogramRun = 0L;

    // 15 seconds is sane for a real profiler
    private static final long HISTOGRAM_INTERVAL_MS = 15_000;

    @Override
    public void run() {
        System.setProperty("java.awt.headless", "false");
        SwingUtilities.invokeLater(() -> {
            initGUI();
            startAutoRefresh();
        });
    }

    private void initGUI() {

        // =========================================
        // MAIN MINI MONITOR WINDOW
        // =========================================

        frame = new JFrame("Server Memory");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(350, 220);
        frame.setLayout(new BorderLayout());

        heapLabel = new JLabel("Heap: ");
        nonHeapLabel = new JLabel("Non-Heap: ");
        threadLabel = new JLabel("Threads: ");

        heapBar = new JProgressBar(0, 100);
        nonHeapBar = new JProgressBar(0, 100);

        JPanel infoPanel = new JPanel(new GridLayout(6, 1, 5, 5));

        infoPanel.add(heapLabel);
        infoPanel.add(heapBar);

        infoPanel.add(nonHeapLabel);
        infoPanel.add(nonHeapBar);

        infoPanel.add(threadLabel);

        openProfilerButton = new JButton("Open Advanced Profiler");

        openProfilerButton.addActionListener(e -> {
            if (profilerFrame == null) {
                initProfilerGUI();
            }
            profilerFrame.setVisible(true);
            profilerFrame.toFront();
        });

        infoPanel.add(openProfilerButton);

        frame.add(infoPanel, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    private void initProfilerGUI() {

        profilerFrame = new JFrame("Advanced Memory Profiler");
        profilerFrame.setSize(1400, 900);
        profilerFrame.setLayout(new BorderLayout());

        // =============================
        // TOP GRAPH PANEL
        // =============================

        heapGraphPanel = new HeapGraphPanel();
        heapGraphPanel.setPreferredSize(new Dimension(400, 250));

        JPanel topLayer = new JPanel(new BorderLayout());
        topLayer.add(heapGraphPanel, BorderLayout.CENTER);

        // =============================
        // CLASS TABLE
        // =============================

        classTableModel = new DefaultTableModel(
                new Object[]{"Class", "Package / Source", "Instances", "Bytes", "Usage"}, 0);

        classTable = new JTable(classTableModel);

        classTable.setFillsViewportHeight(true);
        classTable.setAutoCreateRowSorter(true);

        classTable.getColumn("Usage")
                .setCellRenderer(new UsageBarRenderer());

        addClassTableContextMenu();

        JScrollPane middleScroll = new JScrollPane(classTable);

        // =============================
        // CONTROLS
        // =============================

        JPanel middleControlPanel = new JPanel();

        filterField = new JTextField(20);

        filterField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                executor.submit(MemoryMonitorGUI.this::updateClassHistogramAsync);
            }
        });

        autoRefreshToggle = new JCheckBox("Auto Refresh", true);

        refreshButton = new JButton("Refresh Now");

        refreshButton.addActionListener(e ->
                executor.submit(this::updateStats));

        middleControlPanel.add(new JLabel("Filter: "));
        middleControlPanel.add(filterField);
        middleControlPanel.add(autoRefreshToggle);
        middleControlPanel.add(refreshButton);

        JPanel middleLayer = new JPanel(new BorderLayout());

        middleLayer.add(middleScroll, BorderLayout.CENTER);
        middleLayer.add(middleControlPanel, BorderLayout.SOUTH);

        // =============================
        // LINE GRAPH
        // =============================

        lineGraphPanel = new LineGraphPanel();
        lineGraphPanel.setPreferredSize(new Dimension(1300, 250));

        // =============================
        // SPLIT PANES
        // =============================

        JSplitPane splitTopMiddle =
                new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                        topLayer,
                        middleLayer);

        splitTopMiddle.setResizeWeight(0.3);

        JSplitPane splitAll =
                new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                        splitTopMiddle,
                        lineGraphPanel);

        splitAll.setResizeWeight(0.7);

        profilerFrame.add(splitAll, BorderLayout.CENTER);

        profilerFrame.setLocationRelativeTo(null);
    }
    private void addClassTableContextMenu() {
        JPopupMenu popupMenu = new JPopupMenu();

        JMenuItem openInIDE = new JMenuItem("Open in IDE");
        openInIDE.addActionListener(e -> {
            int row = classTable.getSelectedRow();
            if (row < 0) return;
            String className = (String) classTable.getValueAt(row, 0);
            executor.submit(() -> openClassInIDE(className));
        });

        JMenuItem showProfiler = new JMenuItem("Show Profiler");
        showProfiler.addActionListener(e -> {
            int row = classTable.getSelectedRow();
            if (row < 0) return;
            String className = (String) classTable.getValueAt(row, 0);
            executor.submit(() -> showClassProfilerAsync(className));
        });

        popupMenu.add(openInIDE);
        popupMenu.add(showProfiler);

        classTable.setComponentPopupMenu(popupMenu);
    }

    private void openClassInIDE(String className) {
        executor.submit(() -> {
            try {

                Class<?> cls = Class.forName(className);

                File sourceFile = null;

                // 🔥 SAFE: CodeSource can be null
                ProtectionDomain pd = cls.getProtectionDomain();
                CodeSource cs = (pd != null) ? pd.getCodeSource() : null;

                if (cs != null && cs.getLocation() != null) {

                    File base = new File(cs.getLocation().toURI());

                    // try typical RSPS layouts
                    sourceFile = new File(
                            "src/" + className.replace(".", "/") + ".java"
                    );

                    if (!sourceFile.exists()) {
                        sourceFile = new File(
                                base.getParentFile(),
                                "../src/" + className.replace(".", "/") + ".java"
                        );
                    }
                }

                // fallback search if still null
                if (sourceFile == null || !sourceFile.exists()) {

                    String pathGuess = "src/" + className.replace(".", "/") + ".java";
                    sourceFile = new File(pathGuess);
                }

                if (sourceFile.exists()) {

                    File finalFile = sourceFile.getCanonicalFile();

                    boolean opened = false;

                    // 🔥 Try IntelliJ common install paths
                    String[] ideaPaths = new String[] {
                            "idea",
                            "idea.bat",
                            "C:\\Program Files\\JetBrains\\IntelliJ IDEA Community Edition\\bin\\idea64.exe",
                            "C:\\Program Files\\JetBrains\\IntelliJ IDEA Ultimate\\bin\\idea64.exe"
                    };

                    for (String cmd : ideaPaths) {
                        try {
                            new ProcessBuilder(cmd, finalFile.getAbsolutePath())
                                    .start();
                            opened = true;
                            break;
                        } catch (Exception ignored) {}
                    }

                    if (!opened) {

                        // 🔥 fallback: just open file with system default editor
                        Desktop.getDesktop().open(finalFile);
                    }

                } else {

                    SwingUtilities.invokeLater(() ->
                            JOptionPane.showMessageDialog(
                                    frame,
                                    "Source not found for:\n" + className +
                                            "\n\nTried src/ and runtime paths.",
                                    "Source Missing",
                                    JOptionPane.WARNING_MESSAGE
                            )
                    );

                    showClassProfilerAsync(className);
                }

            } catch (Exception ex) {

                ex.printStackTrace();

                SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(
                                frame,
                                "Failed to open class:\n" + className +
                                        "\nCheck IDE installation or source path.",
                                "IDE Error",
                                JOptionPane.ERROR_MESSAGE
                        )
                );

                showClassProfilerAsync(className);
            }
        });
    }



    private void startAutoRefresh() {

        java.util.Timer timer = new java.util.Timer(true);

        timer.scheduleAtFixedRate(new java.util.TimerTask() {

            @Override
            public void run() {

                // Always update lightweight RAM stats
                executor.submit(() -> {

                    updateStats();

                    // Only update heavy profiler data if profiler exists/open
                    if (profilerFrame != null
                            && profilerFrame.isVisible()
                            && autoRefreshToggle != null
                            && autoRefreshToggle.isSelected()) {

                        updateClassHistogramAsync();
                    }
                });
            }

        }, 0, 3000);
    }
    private void updateStats() {
        try {

            MemoryUsage heap = memoryMXBean.getHeapMemoryUsage();
            MemoryUsage nonHeap = memoryMXBean.getNonHeapMemoryUsage();

            long heapUsedMB = heap.getUsed() / 1024 / 1024;
            long heapMaxMB = Math.max(1, heap.getMax() / 1024 / 1024);
            long nonHeapUsedMB = nonHeap.getUsed() / 1024 / 1024;

            synchronized (heapHistory) {
                heapHistory.add(heapUsedMB);
                if (heapHistory.size() > historySize)
                    heapHistory.remove(0);
            }

            synchronized (nonHeapHistory) {
                nonHeapHistory.add(nonHeapUsedMB);
                if (nonHeapHistory.size() > historySize)
                    nonHeapHistory.remove(0);
            }

            int heapPercent = (int) ((heapUsedMB * 100.0) / heapMaxMB);
            int nonHeapPercent = (int) Math.min(100,
                    (nonHeapUsedMB * 100.0) / (nonHeapUsedMB + 50));

            SwingUtilities.invokeLater(() -> {

                heapLabel.setText("Heap: " + heapUsedMB + " / " + heapMaxMB + " MB");
                nonHeapLabel.setText("Non-Heap: " + nonHeapUsedMB + " MB");

                threadLabel.setText(
                        "Threads: " + threadMXBean.getThreadCount()
                );

                heapBar.setValue(heapPercent);
                nonHeapBar.setValue(nonHeapPercent);

                if (heapGraphPanel != null) {
                    heapGraphPanel.updateValues(
                            heapUsedMB,
                            heapMaxMB,
                            nonHeapUsedMB
                    );
                }

                if (lineGraphPanel != null) {
                    lineGraphPanel.repaint();
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateClassHistogramAsync() {
        executor.submit(() -> {

            long now = System.currentTimeMillis();
            if (now - lastHistogramRun < HISTOGRAM_INTERVAL_MS) return;

            synchronized (histogramLock) {
                if (histogramRunning) return;
                histogramRunning = true;
                lastHistogramRun = now;
            }

            Process proc = null;

            try {
                String pid = ManagementFactory.getRuntimeMXBean()
                        .getName()
                        .split("@")[0];

                proc = new ProcessBuilder("jcmd", pid, "GC.class_histogram")
                        .redirectErrorStream(true)
                        .start();

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(proc.getInputStream())
                );

                String line;
                boolean start = false;

                String filter = "";
                if (filterField != null && filterField.getText() != null) {
                    filter = filterField.getText().trim().toLowerCase();
                }

                List<Object[]> rows = new ArrayList<>();
                long maxBytes = 1;

                while ((line = reader.readLine()) != null) {

                    line = line.trim();

                    if (line.startsWith("num") || line.startsWith("rank")) {
                        start = true;
                        continue;
                    }

                    if (!start || line.isEmpty()) continue;

                    String[] parts = line.split("\\s+");
                    if (parts.length < 4) continue;

                    try {
                        String className = parts[3];

                        if (!filter.isEmpty() &&
                                !className.toLowerCase().contains(filter)) continue;

                        long instances = Long.parseLong(parts[1]);
                        long bytes = Long.parseLong(parts[2]);

                        maxBytes = Math.max(maxBytes, bytes);

                        String pkg = "(unknown)";
                        int dot = className.lastIndexOf('.');
                        if (dot != -1) pkg = className.substring(0, dot);

                        long last = lastBytesMap.getOrDefault(className, bytes);
                        long growth = bytes - last;
                        lastBytesMap.put(className, bytes);
                        growthMap.put(className, growth);

                        rows.add(new Object[]{
                                className,
                                pkg,
                                instances,
                                bytes,
                                growth
                        });

                    } catch (Exception ignored) {
                        // skip bad lines safely
                    }
                }

                final long finalMaxBytes = maxBytes;

                SwingUtilities.invokeLater(() -> {

                    Map<String, Integer> rowIndex = new HashMap<>();

                    for (int i = 0; i < classTableModel.getRowCount(); i++) {
                        rowIndex.put(
                                (String) classTableModel.getValueAt(i, 0),
                                i
                        );
                    }

                    for (Object[] r : rows) {

                        String className = (String) r[0];
                        String pkg = (String) r[1];
                        long instances = (long) r[2];
                        long bytes = (long) r[3];
                        long growth = (long) r[4];

                        int usage = (int) ((bytes * 100.0) / finalMaxBytes);

                        if (rowIndex.containsKey(className)) {

                            int row = rowIndex.get(className);

                            classTableModel.setValueAt(instances, row, 2);
                            classTableModel.setValueAt(bytes, row, 3);
                            classTableModel.setValueAt(usage, row, 4);

                        } else {

                            classTableModel.addRow(new Object[]{
                                    className,
                                    pkg,
                                    instances,
                                    bytes,
                                    usage
                            });
                        }

                        // optional: store growth somewhere if you extend table
                    }

                    classTableModel.fireTableDataChanged();
                });

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                histogramRunning = false;

                if (proc != null) {
                    try {
                        proc.destroy();
                    } catch (Exception ignored) {}
                }
            }
        });
    }
    private void updateThreadBreakdown() {

        executor.submit(() -> {

            try {
                long[] ids = threadMXBean.getAllThreadIds();
                ThreadInfo[] infos = threadMXBean.getThreadInfo(ids);

                Map<Thread.State, Integer> stateCount = new HashMap<>();

                for (ThreadInfo info : infos) {
                    if (info == null) continue;

                    Thread.State state = info.getThreadState();
                    stateCount.put(state,
                            stateCount.getOrDefault(state, 0) + 1);
                }

                SwingUtilities.invokeLater(() -> {

                    StringBuilder sb = new StringBuilder();
                    sb.append("Thread States:\n\n");

                    for (Thread.State state : Thread.State.values()) {
                        int count = stateCount.getOrDefault(state, 0);
                        sb.append(state.name())
                                .append(": ")
                                .append(count)
                                .append("\n");
                    }

                    threadLabel.setText(
                            "Threads: " + threadMXBean.getThreadCount()
                    );

                    // optional: popup debug view
                    // or attach to a label panel if you want UI upgrade

                });

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    private void showClassProfilerAsync(String className) {
        executor.submit(() -> {
            try {

                String target = className.toLowerCase();

                StringBuilder sb = new StringBuilder();
                sb.append("Class Activity Profiler: ").append(className).append("\n\n");

                long[] ids = threadMXBean.getAllThreadIds();

                // 🔥 IMPORTANT FIX: explicitly request stack traces
                ThreadInfo[] infos = threadMXBean.getThreadInfo(ids, 50);

                int totalHits = 0;

                for (ThreadInfo info : infos) {
                    if (info == null) continue;

                    StackTraceElement[] stack = info.getStackTrace();

                    if (stack == null || stack.length == 0) continue; // 🔥 critical fix

                    int hits = 0;

                    for (StackTraceElement ste : stack) {
                        if (ste == null) continue;

                        String frame = ste.getClassName().toLowerCase();
                        if (frame.contains(target)) {
                            hits++;
                        }
                    }

                    if (hits == 0) continue;

                    totalHits++;

                    sb.append("━━━━━━━━━━━━━━━━━━━━━━\n");
                    sb.append("Thread: ")
                            .append(info.getThreadName())
                            .append(" [")
                            .append(info.getThreadState())
                            .append("]\n");

                    for (StackTraceElement ste : stack) {

                        if (ste == null) continue;

                        String frame = ste.getClassName().toLowerCase();
                        boolean match = frame.contains(target);

                        sb.append(match ? "  ➤ " : "    at ")
                                .append(ste)
                                .append("\n");
                    }

                    sb.append("Hits: ").append(hits).append("\n\n");
                }

                if (totalHits == 0) {
                    sb.append("No runtime stack references found for: ")
                            .append(className)
                            .append("\n\n");

                    sb.append("Important notes:\n");
                    sb.append("- Threads may not retain this class in stack\n");
                    sb.append("- Execution may be too fast to capture\n");
                    sb.append("- JVM GC / worker threads are transient\n");
                }

                JTextArea textArea = new JTextArea(sb.toString());
                textArea.setEditable(false);
                textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(1000, 600));

                SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(
                                frame,
                                scrollPane,
                                "Profiler: " + className,
                                JOptionPane.INFORMATION_MESSAGE
                        )
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    static class UsageBarRenderer extends JProgressBar implements javax.swing.table.TableCellRenderer {
        public UsageBarRenderer() { super(0, 100); setStringPainted(true); }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            int val = value instanceof Integer ? (Integer) value : 0;
            setValue(val); setString(val + "%");
            if (isSelected) setBackground(table.getSelectionBackground()); else setBackground(table.getBackground());
            return this;
        }
    }

    static class HeapGraphPanel extends JPanel {
        private long heapUsed=0, heapMax=1, nonHeapUsed=0;
        public void updateValues(long heapUsed, long heapMax, long nonHeapUsed) { this.heapUsed=heapUsed; this.heapMax=heapMax; this.nonHeapUsed=nonHeapUsed; repaint(); }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g); Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w=getWidth(), h=getHeight(), size=Math.min(w,h)-40, x=(w-size)/2, y=(h-size)/2;
            double heapAngle = 360.0*heapUsed/heapMax;
            g2.setColor(new Color(0x66CCFF)); g2.fillArc(x,y,size,size,90,-(int)heapAngle);
            g2.setColor(new Color(0xFF9966)); g2.fillArc(x,y,size,size,90-(int)heapAngle,-(int)(360-heapAngle));
            g2.setColor(Color.BLACK); g2.drawOval(x,y,size,size);
            g2.drawString("Heap: "+heapUsed+" MB",x+10,y+20); g2.drawString("Non-Heap: "+nonHeapUsed+" MB",x+10,y+40);
        }
    }

    class LineGraphPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g); Graphics2D g2=(Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w=getWidth(), h=getHeight();
            g2.setColor(Color.WHITE); g2.fillRect(0,0,w,h); g2.setColor(Color.LIGHT_GRAY); g2.drawRect(0,0,w-1,h-1);
            synchronized(heapHistory){
                if(heapHistory.isEmpty()) return;
                int size=heapHistory.size();
                long maxHeapVal=Collections.max(heapHistory);
                long maxNonHeapVal=Collections.max(nonHeapHistory);
                long maxVal=Math.max(maxHeapVal,maxNonHeapVal);
                int prevX=0, prevYHeap=0, prevYNonHeap=0;
                for(int i=0;i<size;i++){
                    int x=i*w/historySize;
                    int yHeap=h-(int)(heapHistory.get(i)*h/(maxVal+1));
                    int yNonHeap=h-(int)(nonHeapHistory.get(i)*h/(maxVal+1));
                    g2.setColor(Color.BLUE); if(i>0) g2.drawLine(prevX,prevYHeap,x,yHeap);
                    g2.setColor(Color.ORANGE); if(i>0) g2.drawLine(prevX,prevYNonHeap,x,yNonHeap);
                    prevX=x; prevYHeap=yHeap; prevYNonHeap=yNonHeap;
                }
            }
            g2.setColor(Color.BLACK); g2.drawString("Heap (blue), Non-Heap (orange)",10,15);
        }
    }

}
