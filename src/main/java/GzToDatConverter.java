import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.List;
import java.util.zip.GZIPInputStream;

/**
 * Converts .gz files in a selected folder into .dat files.
 *
 * Examples:
 *   cache.dat.gz -> cache.dat
 *   archive.gz    -> archive.dat
 *
 * Decompressed files are written beside their .gz source files.
 * Existing .dat files are skipped unless overwrite is enabled.
 */
public class GzToDatConverter extends JFrame {
    private final JTextField folderField = new JTextField();
    private final JCheckBox recursiveCheck = new JCheckBox("Include subfolders", true);
    private final JCheckBox overwriteCheck = new JCheckBox("Overwrite existing .dat files", false);
    private final JButton chooseButton = new JButton("Choose Folder...");
    private final JButton convertButton = new JButton("Convert .gz to .dat");
    private final JProgressBar progressBar = new JProgressBar();
    private final JTextArea logArea = new JTextArea();

    private Path selectedFolder;

    public GzToDatConverter() {
        super("GZ to DAT Converter");
        buildUi();
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(680, 460));
        setSize(820, 560);
        setLocationRelativeTo(null);
    }

    private void buildUi() {
        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(root);

        JPanel folderPanel = new JPanel(new BorderLayout(6, 6));
        folderPanel.setBorder(BorderFactory.createTitledBorder("Source folder"));
        folderField.setEditable(false);
        folderField.setText("Choose the folder containing your .gz files");
        folderPanel.add(folderField, BorderLayout.CENTER);
        folderPanel.add(chooseButton, BorderLayout.EAST);

        JPanel options = new JPanel(new FlowLayout(FlowLayout.LEFT));
        options.add(recursiveCheck);
        options.add(overwriteCheck);

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(folderPanel);
        top.add(options);

        logArea.setEditable(false);
        logArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder("Conversion log"));

        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        progressBar.setStringPainted(true);
        progressBar.setString("Ready");
        bottom.add(progressBar, BorderLayout.CENTER);
        bottom.add(convertButton, BorderLayout.EAST);

        root.add(top, BorderLayout.NORTH);
        root.add(logScroll, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);

        chooseButton.addActionListener(e -> chooseFolder());
        convertButton.addActionListener(e -> startConversion());
    }

    private void chooseFolder() {
        JFileChooser chooser = new JFileChooser(
                selectedFolder == null ? null : selectedFolder.toFile());
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("Select folder containing .gz files");
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            selectedFolder = chooser.getSelectedFile().toPath();
            folderField.setText(selectedFolder.toAbsolutePath().toString());
            log("Selected folder: " + selectedFolder.toAbsolutePath());
        }
    }

    private void startConversion() {
        if (selectedFolder == null || !Files.isDirectory(selectedFolder)) {
            JOptionPane.showMessageDialog(this, "Please choose a valid source folder first.",
                    "No folder selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Path> gzFiles = new ArrayList<>();
        try {
            if (recursiveCheck.isSelected()) {
                try (java.util.stream.Stream<Path> stream = Files.walk(selectedFolder)) {
                    stream.filter(Files::isRegularFile)
                            .filter(path -> path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".gz"))
                            .forEach(gzFiles::add);
                }
            } else {
                try (DirectoryStream<Path> stream = Files.newDirectoryStream(selectedFolder)) {
                    for (Path path : stream) {
                        if (Files.isRegularFile(path)
                                && path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".gz")) {
                            gzFiles.add(path);
                        }
                    }
                }
            }
        } catch (IOException ex) {
            showError("Could not read folder: " + ex.getMessage());
            return;
        }

        gzFiles.sort(Comparator.comparing(Path::toString, String.CASE_INSENSITIVE_ORDER));
        if (gzFiles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No .gz files were found in the selected folder.",
                    "Nothing to convert", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        boolean overwrite = overwriteCheck.isSelected();
        if (!overwrite) {
            long existing = gzFiles.stream().filter(path -> Files.exists(outputPathFor(path))).count();
            if (existing > 0) {
                int choice = JOptionPane.showConfirmDialog(this,
                        existing + " output .dat file(s) already exist and will be skipped. Continue?",
                        "Existing files", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                if (choice != JOptionPane.YES_OPTION) return;
            }
        } else {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Overwrite existing .dat files where they already exist?",
                    "Confirm overwrite", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (choice != JOptionPane.YES_OPTION) return;
        }

        setBusy(true);
        logArea.setText("");
        progressBar.setMinimum(0);
        progressBar.setMaximum(gzFiles.size());
        progressBar.setValue(0);
        progressBar.setString("Starting...");

        new SwingWorker<ConversionSummary, String>() {
            @Override
            protected ConversionSummary doInBackground() {
                ConversionSummary summary = new ConversionSummary();
                int completed = 0;

                for (Path gzFile : gzFiles) {
                    Path output = outputPathFor(gzFile);
                    try {
                        if (Files.exists(output) && !overwrite) {
                            summary.skipped++;
                            publish("SKIPPED  " + gzFile + " -> " + output.getFileName()
                                    + " (output already exists)");
                        } else {
                            decompress(gzFile, output);
                            summary.converted++;
                            publish("CREATED  " + output);
                        }
                    } catch (Exception ex) {
                        summary.failed++;
                        publish("FAILED   " + gzFile + " — " + ex.getMessage());
                    }
                    completed++;
                    setProgress(completed * 100 / gzFiles.size());
                }
                return summary;
            }

            @Override
            protected void process(List<String> messages) {
                for (String message : messages) log(message);
                progressBar.setValue((int) Math.round(getProgress() * gzFiles.size() / 100.0));
                progressBar.setString(getProgress() + "%");
            }

            @Override
            protected void done() {
                try {
                    ConversionSummary result = get();
                    progressBar.setValue(gzFiles.size());
                    progressBar.setString("Finished");
                    log("");
                    log("Finished: " + result.converted + " converted, "
                            + result.skipped + " skipped, " + result.failed + " failed.");
                    JOptionPane.showMessageDialog(GzToDatConverter.this,
                            "Conversion finished.\n\nConverted: " + result.converted
                                    + "\nSkipped: " + result.skipped
                                    + "\nFailed: " + result.failed,
                            "Conversion complete", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    showError("Conversion failed: " + ex.getMessage());
                } finally {
                    setBusy(false);
                }
            }
        }.execute();
    }

    private Path outputPathFor(Path gzFile) {
        String fileName = gzFile.getFileName().toString();
        String baseName = fileName.substring(0, fileName.length() - 3);
        if (!baseName.toLowerCase(Locale.ROOT).endsWith(".dat")) {
            baseName += ".dat";
        }
        return gzFile.resolveSibling(baseName);
    }

    private void decompress(Path gzFile, Path output) throws IOException {
        Path temp = Files.createTempFile(output.getParent(), "gz-convert-", ".tmp");
        boolean moved = false;
        try {
            try (InputStream in = new GZIPInputStream(
                    new BufferedInputStream(Files.newInputStream(gzFile)));
                 OutputStream out = new BufferedOutputStream(Files.newOutputStream(temp))) {
                byte[] buffer = new byte[64 * 1024];
                int read;
                while ((read = in.read(buffer)) != -1) {
                    out.write(buffer, 0, read);
                }
            }

            try {
                Files.move(temp, output, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(temp, output, StandardCopyOption.REPLACE_EXISTING);
            }
            moved = true;
        } finally {
            if (!moved) Files.deleteIfExists(temp);
        }
    }

    private void setBusy(boolean busy) {
        chooseButton.setEnabled(!busy);
        convertButton.setEnabled(!busy);
        recursiveCheck.setEnabled(!busy);
        overwriteCheck.setEnabled(!busy);
    }

    private void log(String message) {
        logArea.append(message + System.lineSeparator());
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "GZ to DAT Converter",
                JOptionPane.ERROR_MESSAGE);
    }

    private static final class ConversionSummary {
        int converted;
        int skipped;
        int failed;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GzToDatConverter().setVisible(true));
    }
}
