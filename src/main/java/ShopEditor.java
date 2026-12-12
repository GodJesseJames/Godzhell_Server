import org.json.JSONArray;
import org.json.JSONObject;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.List;

/**
 * Standalone Swing editor for the JSON shop format used by ShopHandler.
 *
 * Expected JSON:
 * {
 *   "id": 1,
 *   "name": "General Store",
 *   "sellModifier": 100,
 *   "buyModifier": 100,
 *   "items": [
 *     { "id": 4151, "amount": 10 }
 *   ]
 * }
 *
 * By default, shops are loaded from ./Data/json/shops/.
 * Item names are discovered from static final int fields in ItemIDs.
 * If ItemIDs is in a package, set -Dshop.itemIdsClass=your.package.ItemIDs.
 */
public class ShopEditor extends JFrame {
    private static final String DEFAULT_SHOP_DIR = "./Data/json/shops/";

    private final DefaultListModel<ShopFile> shopListModel = new DefaultListModel<>();
    private final List<ShopFile> allShops = new ArrayList<>();
    private final JList<ShopFile> shopList = new JList<>(shopListModel);
    private final JTextField shopSearchField = new JTextField();
    private final JTextField shopIdField = new JTextField(14);
    private final JTextField shopNameField = new JTextField(38);
    private final JSpinner sellModifier = new JSpinner(new SpinnerNumberModel(100, 0, 100000, 1));
    private final JSpinner buyModifier = new JSpinner(new SpinnerNumberModel(100, 0, 100000, 1));

    private final DefaultTableModel itemTableModel = new DefaultTableModel(
            new Object[]{"Item ID", "Item Name", "Amount"}, 0) {
        @Override public boolean isCellEditable(int row, int column) {
            return column == 0 || column == 2;
        }
        @Override public Class<?> getColumnClass(int column) {
            return column == 2 ? Integer.class : String.class;
        }
    };
    private final JTable itemTable = new JTable(itemTableModel);
    // Item search is deliberately separate from the shop's current item table.
    private final JTextField itemSearchField = new JTextField();
    private final DefaultListModel<ItemEntry> itemSearchModel = new DefaultListModel<>();
    private final JList<ItemEntry> itemSearchList = new JList<>(itemSearchModel);
    private final JSpinner addItemAmount = new JSpinner(new SpinnerNumberModel(1, 1, 2_000_000, 1));
    private final JLabel itemSearchCount = new JLabel("Type a name or item ID to search.");
    private final JLabel status = new JLabel("Ready");

    private final Map<Integer, String> itemNames = new HashMap<>();
    private final List<ItemEntry> allItemEntries = new ArrayList<>();
    private Path shopDirectory = Paths.get(DEFAULT_SHOP_DIR);
    private ShopFile selectedShop;
    private boolean loading;

    private static final class ItemEntry {
        final int id;
        final String name;

        ItemEntry(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override public String toString() {
            return name + "  (ID: " + id + ")";
        }
    }

    private static final class ShopFile {
        final Path path;
        final int id;
        final String name;
        ShopFile(Path path, int id, String name) {
            this.path = path;
            this.id = id;
            this.name = name;
        }
        @Override public String toString() {
            return id + " - " + name;
        }
    }

    public ShopEditor() {
        super("Shop JSON Editor");
        loadItemDefinitions();
        buildUi();
        reloadShops();
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
    }

    private void buildUi() {
        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setContentPane(root);

        JPanel left = new JPanel(new BorderLayout(5, 5));
        left.setPreferredSize(new Dimension(260, 500));
        shopList.setVisibleRowCount(24);
        JPanel leftContent = new JPanel(new BorderLayout(5, 5));
        JPanel shopSearchPanel = new JPanel(new BorderLayout(4, 4));
        shopSearchPanel.add(new JLabel("Search shops by name or ID:"), BorderLayout.NORTH);
        shopSearchPanel.add(shopSearchField, BorderLayout.CENTER);
        leftContent.add(shopSearchPanel, BorderLayout.NORTH);
        leftContent.add(new JScrollPane(shopList), BorderLayout.CENTER);
        left.add(leftContent, BorderLayout.CENTER);

        JPanel editor = new JPanel(new BorderLayout(8, 8));
        JPanel details = new JPanel(new GridBagLayout());
        details.setBorder(BorderFactory.createTitledBorder("Shop details"));
        shopIdField.setPreferredSize(new Dimension(150, 30));
        shopNameField.setPreferredSize(new Dimension(380, 30));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 5, 4, 5);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0;
        details.add(new JLabel("Shop ID:"), c);
        c.gridx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 0.15;
        details.add(shopIdField, c);
        c.gridx = 2; c.fill = GridBagConstraints.NONE; c.weightx = 0;
        details.add(new JLabel("Shop name:"), c);
        c.gridx = 3; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 0.85;
        details.add(shopNameField, c);
        c.fill = GridBagConstraints.NONE; c.weightx = 0;
        c.gridx = 0; c.gridy = 1;
        details.add(new JLabel("Sell modifier:"), c);
        c.gridx = 1; details.add(sellModifier, c);
        c.gridx = 2; details.add(new JLabel("Buy modifier:"), c);
        c.gridx = 3; details.add(buyModifier, c);
        c.gridx = 4; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        details.add(new JLabel("Modifiers use the same values as your server JSON."), c);

        // Left side of the work area: items currently inside the selected shop.
        JPanel itemPanel = new JPanel(new BorderLayout(5, 5));
        itemPanel.setBorder(BorderFactory.createTitledBorder("Items in this shop"));
        itemPanel.add(new JScrollPane(itemTable), BorderLayout.CENTER);
        itemTable.setFillsViewportHeight(true);
        itemTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JButton removeItemButton = new JButton("Remove selected item");
        JButton moveItemUpButton = new JButton("Move up");
        JButton moveItemDownButton = new JButton("Move down");
        JPanel itemTableButtons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        itemTableButtons.add(removeItemButton);
        itemTableButtons.add(moveItemUpButton);
        itemTableButtons.add(moveItemDownButton);
        itemPanel.add(itemTableButtons, BorderLayout.SOUTH);

        // Right side: searchable catalog of all constants discovered in ItemIDs.
        JPanel itemSearchPanel = new JPanel(new BorderLayout(6, 6));
        itemSearchPanel.setBorder(BorderFactory.createTitledBorder("Find items to add"));
        JPanel searchHeader = new JPanel(new BorderLayout(4, 4));
        searchHeader.add(new JLabel("Search by item name or ID:"), BorderLayout.NORTH);
        searchHeader.add(itemSearchField, BorderLayout.CENTER);
        itemSearchPanel.add(searchHeader, BorderLayout.NORTH);
        itemSearchList.setVisibleRowCount(20);
        itemSearchList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        itemSearchPanel.add(new JScrollPane(itemSearchList), BorderLayout.CENTER);

        JPanel searchFooter = new JPanel(new GridLayout(0, 1, 3, 3));
        JPanel amountPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        amountPanel.add(new JLabel("Amount to add:"));
        amountPanel.add(addItemAmount);
        searchFooter.add(amountPanel);
        searchFooter.add(itemSearchCount);
        searchFooter.add(new JLabel("Right-click an item name to add it to this shop."));
        itemSearchPanel.add(searchFooter, BorderLayout.SOUTH);

        JSplitPane itemWorkspace = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, itemPanel, itemSearchPanel);
        itemWorkspace.setResizeWeight(0.62);
        itemWorkspace.setContinuousLayout(true);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton newShopButton = new JButton("New shop");
        JButton saveButton = new JButton("Save shop");
        JButton deleteButton = new JButton("Delete shop");
        JButton folderButton = new JButton("Choose folder");
        JButton refreshButton = new JButton("Reload");
        JButton replaceAllIdsButton = new JButton("Replace all shop item IDs");
        actions.add(newShopButton);
        actions.add(saveButton);
        actions.add(deleteButton);
        actions.add(folderButton);
        actions.add(refreshButton);

        JPanel replaceActions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        replaceAllIdsButton.setText("Replace All Shop Item IDs");
        replaceAllIdsButton.setToolTipText("Replace old item IDs in every shop using matching constants from newItemIDs");
        replaceActions.add(replaceAllIdsButton);

        JPanel bottomActions = new JPanel();
        bottomActions.setLayout(new BoxLayout(bottomActions, BoxLayout.Y_AXIS));
        bottomActions.add(actions);
        bottomActions.add(replaceActions);

        editor.add(details, BorderLayout.NORTH);
        editor.add(itemWorkspace, BorderLayout.CENTER);
        editor.add(bottomActions, BorderLayout.SOUTH);

        root.add(left, BorderLayout.WEST);
        root.add(editor, BorderLayout.CENTER);
        root.add(status, BorderLayout.SOUTH);

        shopSearchField.getDocument().addDocumentListener((SimpleDocumentListener) this::filterShops);
        itemSearchField.getDocument().addDocumentListener((SimpleDocumentListener) this::filterItems);
        shopList.addListSelectionListener(this::shopSelected);
        removeItemButton.addActionListener(e -> removeSelectedItem());
        moveItemUpButton.addActionListener(e -> moveSelectedItem(-1));
        moveItemDownButton.addActionListener(e -> moveSelectedItem(1));
        itemSearchList.addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) {
                addFromSearchOnRightClick(e);
            }
            @Override public void mouseReleased(MouseEvent e) {
                // Some desktop platforms report popup-trigger events on release.
                if (e.isPopupTrigger() && !SwingUtilities.isRightMouseButton(e)) {
                    addFromSearchOnRightClick(e);
                }
            }
        });
        newShopButton.addActionListener(e -> newShop());
        saveButton.addActionListener(e -> saveShop());
        deleteButton.addActionListener(e -> deleteShop());
        folderButton.addActionListener(e -> chooseFolder());
        refreshButton.addActionListener(e -> reloadShops());
        replaceAllIdsButton.addActionListener(e -> replaceAllShopItemIds());
    }

    private void loadItemDefinitions() {
        String className = System.getProperty("shop.itemIdsClass", "ItemIDs");
        try {
            Class<?> idsClass = Class.forName(className);
            for (Field field : idsClass.getDeclaredFields()) {
                int modifiers = field.getModifiers();
                if (!Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) continue;
                if (field.getType() != int.class) continue;
                try {
                    field.setAccessible(true);
                    int id = field.getInt(null);
                    String name = field.getName();
                    // Keep every constant in the searchable list, even if several names share an ID.
                    allItemEntries.add(new ItemEntry(id, name));
                    itemNames.putIfAbsent(id, name);
                } catch (ReflectiveOperationException | RuntimeException ignored) { }
            }
            allItemEntries.sort(Comparator.comparing(entry -> entry.name.toLowerCase(Locale.ROOT)));
            status.setText("Loaded " + allItemEntries.size() + " item definitions from " + className);
        } catch (ClassNotFoundException ex) {
            status.setText("ItemIDs class not found. Add your ItemIDs class to the classpath or use the numeric item ID.");
            itemSearchCount.setText("ItemIDs was not found, so the item catalog is empty.");
        }
    }


    /**
     * Builds an old-ID -> new-ID map by matching constant names in ItemIDs
     * and newItemIDs. Both classes should expose static int constants with
     * matching field names.
     */
    private Map<Integer, Integer> loadNewItemIdMap() throws Exception {
        String oldClassName = System.getProperty("shop.itemIdsClass", "ItemIDs");
        String newClassName = System.getProperty("shop.newItemIdsClass", "newItemIDs");

        Class<?> oldClass = Class.forName(oldClassName);
        Class<?> newClass = Class.forName(newClassName);

        Map<String, Integer> newIdsByName = new HashMap<>();
        for (Field field : newClass.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) || field.getType() != int.class) continue;
            try {
                field.setAccessible(true);
                newIdsByName.put(field.getName(), field.getInt(null));
            } catch (ReflectiveOperationException | RuntimeException ignored) { }
        }

        Map<Integer, Integer> replacements = new LinkedHashMap<>();
        for (Field oldField : oldClass.getDeclaredFields()) {
            if (!Modifier.isStatic(oldField.getModifiers()) || oldField.getType() != int.class) continue;
            Integer newId = newIdsByName.get(oldField.getName());
            if (newId == null) continue;
            try {
                oldField.setAccessible(true);
                int oldId = oldField.getInt(null);
                if (oldId != newId) replacements.put(oldId, newId);
            } catch (ReflectiveOperationException | RuntimeException ignored) { }
        }
        return replacements;
    }

    /**
     * Replaces item IDs in every shop JSON file. Original files are copied
     * into a timestamped backup folder before any changes are written.
     */
    private void replaceAllShopItemIds() {
        Map<Integer, Integer> replacements;
        try {
            replacements = loadNewItemIdMap();
        } catch (Exception ex) {
            showError("Could not load the ID classes. Expected ItemIDs and newItemIDs "
                    + "on the classpath. You can set -Dshop.itemIdsClass and "
                    + "-Dshop.newItemIdsClass. Details: " + ex.getMessage());
            return;
        }

        if (replacements.isEmpty()) {
            showError("No matching ID constants were found. ItemIDs and newItemIDs "
                    + "must contain matching field names, such as BRONZE_SWORD.");
            return;
        }

        List<Path> shopFiles = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(shopDirectory, "*.json")) {
            for (Path file : stream) shopFiles.add(file);
        } catch (IOException ex) {
            showError("Could not list shop files: " + ex.getMessage());
            return;
        }

        if (shopFiles.isEmpty()) {
            status.setText("No shop JSON files found in " + shopDirectory.toAbsolutePath());
            return;
        }

        String message = "This will scan " + shopFiles.size() + " shop file(s) and replace "
                + replacements.size() + " old item ID mapping(s) using matching constant names.\n\n"
                + "Amounts and shop settings will be preserved. Original JSON files will be "
                + "copied to a backup folder first. Entries without a usable 'id' field will "
                + "be skipped rather than stopping the replacement.\n\nContinue?";
        int choice = JOptionPane.showConfirmDialog(this, message,
                "Replace all shop item IDs", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice != JOptionPane.YES_OPTION) return;

        String timestamp = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        Path backupDirectory = shopDirectory.resolve("_backup_before_id_replacement_" + timestamp);

        // Prepare all updated JSON in memory first. This prevents a malformed item
        // in a later file from leaving a partially updated set of shops.
        Map<Path, String> updatedFiles = new LinkedHashMap<>();
        int changedItems = 0;
        int skippedItems = 0;

        try {
            for (Path file : shopFiles) {
                JSONObject json = new JSONObject(new String(
                        Files.readAllBytes(file), StandardCharsets.UTF_8));
                JSONArray items = json.optJSONArray("items");
                if (items == null) continue;

                int changesInFile = 0;
                for (int i = 0; i < items.length(); i++) {
                    Object value = items.opt(i);
                    if (!(value instanceof JSONObject)) {
                        skippedItems++;
                        continue;
                    }

                    JSONObject item = (JSONObject) value;
                    // Some shop files may contain non-standard entries. Do not let
                    // one missing/null ID stop the entire bulk operation.
                    if (!item.has("id") || item.isNull("id")) {
                        skippedItems++;
                        continue;
                    }

                    int oldId;
                    try {
                        oldId = item.getInt("id");
                    } catch (Exception invalidId) {
                        skippedItems++;
                        continue;
                    }

                    Integer newId = replacements.get(oldId);
                    if (newId != null) {
                        item.put("id", newId);
                        changesInFile++;
                    }
                }

                if (changesInFile > 0) {
                    updatedFiles.put(file, json.toString(4) + System.lineSeparator());
                    changedItems += changesInFile;
                }
            }

            if (updatedFiles.isEmpty()) {
                String result = "No matching item IDs were found. Skipped " + skippedItems
                        + " item entr(y/ies) without a valid 'id'. No shop files were changed.";
                status.setText(result);
                JOptionPane.showMessageDialog(this, result, "No replacements made",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            Files.createDirectories(backupDirectory);

            // Back up every file that will be changed before writing any of them.
            for (Path file : updatedFiles.keySet()) {
                Files.copy(file, backupDirectory.resolve(file.getFileName()),
                        StandardCopyOption.REPLACE_EXISTING);
            }

            List<Path> writtenFiles = new ArrayList<>();
            try {
                for (Map.Entry<Path, String> entry : updatedFiles.entrySet()) {
                    Path file = entry.getKey();
                    Path temp = Files.createTempFile(shopDirectory, "shop-id-update-", ".tmp");
                    try {
                        Files.write(temp, entry.getValue().getBytes(StandardCharsets.UTF_8));
                        try {
                            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING,
                                    StandardCopyOption.ATOMIC_MOVE);
                        } catch (AtomicMoveNotSupportedException ex) {
                            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
                        }
                        writtenFiles.add(file);
                    } finally {
                        Files.deleteIfExists(temp);
                    }
                }
            } catch (Exception writeFailure) {
                // Restore files already written if a later write fails.
                for (Path file : writtenFiles) {
                    Path backup = backupDirectory.resolve(file.getFileName());
                    if (Files.exists(backup)) {
                        Files.copy(backup, file, StandardCopyOption.REPLACE_EXISTING);
                    }
                }
                throw writeFailure;
            }

            reloadShops();
            String result = "Replaced " + changedItems + " item ID(s) across "
                    + updatedFiles.size() + " shop file(s). Skipped " + skippedItems
                    + " invalid item entr(y/ies). Backup: " + backupDirectory.toAbsolutePath();
            status.setText(result);
            JOptionPane.showMessageDialog(this, result, "ID replacement complete",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            showError("Replacement stopped: " + ex.getMessage()
                    + "\nOriginal copies of files prepared for replacement are in: "
                    + backupDirectory.toAbsolutePath());
        }
    }

    private void reloadShops() {
        shopListModel.clear();
        allShops.clear();
        try {
            Files.createDirectories(shopDirectory);
            List<ShopFile> shops = new ArrayList<>();
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(shopDirectory, "*.json")) {
                for (Path file : stream) {
                    try {
                        JSONObject json = new JSONObject(new String(Files.readAllBytes(file), StandardCharsets.UTF_8));
                        shops.add(new ShopFile(file, json.getInt("id"), json.optString("name", file.getFileName().toString())));
                    } catch (Exception ex) {
                        System.err.println("Skipping invalid shop file " + file + ": " + ex.getMessage());
                    }
                }
            }
            shops.sort(Comparator.comparingInt(s -> s.id));
            allShops.addAll(shops);
            status.setText("Loaded " + shops.size() + " shops from " + shopDirectory.toAbsolutePath());
            filterShops();
        } catch (IOException ex) {
            showError("Could not read shop folder: " + ex.getMessage());
        }
    }

    private void filterShops() {
        String query = shopSearchField.getText().trim().toLowerCase(Locale.ROOT);
        Path selectedPath = selectedShop == null ? null : selectedShop.path;
        loading = true;
        shopListModel.clear();
        int selectedIndex = -1;
        for (ShopFile shop : allShops) {
            boolean matches = query.isEmpty()
                    || String.valueOf(shop.id).contains(query)
                    || shop.name.toLowerCase(Locale.ROOT).contains(query);
            if (matches) {
                if (selectedPath != null && shop.path.equals(selectedPath)) {
                    selectedIndex = shopListModel.size();
                }
                shopListModel.addElement(shop);
            }
        }
        if (selectedIndex >= 0) {
            shopList.setSelectedIndex(selectedIndex);
            shopList.ensureIndexIsVisible(selectedIndex);
        } else {
            shopList.clearSelection();
        }
        loading = false;
    }

    private void shopSelected(ListSelectionEvent event) {
        if (event.getValueIsAdjusting() || loading) return;
        ShopFile shop = shopList.getSelectedValue();
        if (shop == null) return;
        selectedShop = shop;
        loadShop(shop.path);
    }

    private void loadShop(Path path) {
        try {
            JSONObject json = new JSONObject(new String(Files.readAllBytes(path), StandardCharsets.UTF_8));
            loading = true;
            shopIdField.setText(String.valueOf(json.getInt("id")));
            shopNameField.setText(json.optString("name", ""));
            sellModifier.setValue(json.optInt("sellModifier", 100));
            buyModifier.setValue(json.optInt("buyModifier", 100));
            itemTableModel.setRowCount(0);
            JSONArray items = json.optJSONArray("items");
            if (items != null) {
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.getJSONObject(i);
                    int id = item.getInt("id");
                    itemTableModel.addRow(new Object[]{String.valueOf(id), itemName(id), item.optInt("amount", 1)});
                }
            }
            loading = false;
            status.setText("Editing " + path.getFileName());
        } catch (Exception ex) {
            loading = false;
            showError("Could not load shop: " + ex.getMessage());
        }
    }

    private void newShop() {
        selectedShop = null;
        shopList.clearSelection();
        loading = true;
        shopIdField.setText(nextShopId());
        shopNameField.setText("New Shop");
        sellModifier.setValue(100);
        buyModifier.setValue(100);
        itemTableModel.setRowCount(0);
        loading = false;
        status.setText("New shop — choose an unused ID, add items, then Save shop.");
    }

    private String nextShopId() {
        Set<Integer> used = new HashSet<>();
        for (ShopFile shop : allShops) used.add(shop.id);
        int id = 1;
        while (used.contains(id)) id++;
        return String.valueOf(id);
    }

    private void filterItems() {
        String query = normalizeSearch(itemSearchField.getText());
        itemSearchModel.clear();

        if (query.isEmpty()) {
            itemSearchCount.setText("Type a name or item ID to search.");
            return;
        }

        int matches = 0;
        for (ItemEntry item : allItemEntries) {
            String normalizedName = normalizeSearch(item.name);
            String idText = String.valueOf(item.id);
            if (normalizedName.contains(query) || idText.contains(query)) {
                itemSearchModel.addElement(item);
                matches++;
            }
        }

        itemSearchCount.setText(matches == 0
                ? "No matching items found in ItemIDs."
                : matches + " matching item(s). Right-click one to add it.");
        if (matches > 0) itemSearchList.setSelectedIndex(0);
    }

    private String normalizeSearch(String value) {
        if (value == null) return "";
        return value.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
    }

    private void addFromSearchOnRightClick(MouseEvent event) {
        if (!SwingUtilities.isRightMouseButton(event) && !event.isPopupTrigger()) return;
        int index = itemSearchList.locationToIndex(event.getPoint());
        if (index < 0) return;
        Rectangle cellBounds = itemSearchList.getCellBounds(index, index);
        if (cellBounds == null || !cellBounds.contains(event.getPoint())) return;

        itemSearchList.setSelectedIndex(index);
        ItemEntry selected = itemSearchList.getModel().getElementAt(index);
        int amount = ((Number) addItemAmount.getValue()).intValue();
        addItemToShop(selected.id, selected.name, amount);
    }

    private void addItemToShop(int id, String name, int amount) {
        if (shopIdField.getText().trim().isEmpty() || shopNameField.getText().trim().isEmpty()) {
            status.setText("Select a shop or click New shop before adding items.");
            return;
        }

        // Avoid duplicate rows for the same item; right-clicking it again adds to its amount.
        for (int row = 0; row < itemTableModel.getRowCount(); row++) {
            int existingId = Integer.parseInt(String.valueOf(itemTableModel.getValueAt(row, 0)));
            if (existingId == id) {
                int currentAmount = Integer.parseInt(String.valueOf(itemTableModel.getValueAt(row, 2)));
                itemTableModel.setValueAt(currentAmount + amount, row, 2);
                itemTable.setRowSelectionInterval(row, row);
                status.setText("Added " + amount + " to " + name + " (ID " + id + "); new amount: " + (currentAmount + amount));
                return;
            }
        }

        int row = itemTableModel.getRowCount();
        itemTableModel.addRow(new Object[]{String.valueOf(id), name, amount});
        itemTable.setRowSelectionInterval(row, row);
        status.setText("Added " + name + " (ID " + id + ") x" + amount + " to the shop.");
    }

    private void removeSelectedItem() {
        int row = itemTable.getSelectedRow();
        if (row >= 0) itemTableModel.removeRow(itemTable.convertRowIndexToModel(row));
    }

    private void moveSelectedItem(int direction) {
        int selectedRow = itemTable.getSelectedRow();
        if (selectedRow < 0) return;

        int row = itemTable.convertRowIndexToModel(selectedRow);
        int targetRow = row + direction;
        if (targetRow < 0 || targetRow >= itemTableModel.getRowCount()) return;

        Object[] selectedValues = new Object[itemTableModel.getColumnCount()];
        Object[] targetValues = new Object[itemTableModel.getColumnCount()];
        for (int column = 0; column < itemTableModel.getColumnCount(); column++) {
            selectedValues[column] = itemTableModel.getValueAt(row, column);
            targetValues[column] = itemTableModel.getValueAt(targetRow, column);
        }
        for (int column = 0; column < itemTableModel.getColumnCount(); column++) {
            itemTableModel.setValueAt(targetValues[column], row, column);
            itemTableModel.setValueAt(selectedValues[column], targetRow, column);
        }

        int movedRow = itemTable.convertRowIndexToView(targetRow);
        itemTable.setRowSelectionInterval(movedRow, movedRow);
        status.setText("Moved item to position " + (targetRow + 1) + ". Save shop to keep the new order.");
    }

    private void saveShop() {
        try {
            int id = Integer.parseInt(shopIdField.getText().trim());
            String name = shopNameField.getText().trim();
            if (id <= 0) throw new IllegalArgumentException("Shop ID must be greater than zero.");
            if (name.isEmpty()) throw new IllegalArgumentException("Shop name cannot be empty.");

            JSONArray items = new JSONArray();
            for (int row = 0; row < itemTableModel.getRowCount(); row++) {
                int itemId = Integer.parseInt(String.valueOf(itemTableModel.getValueAt(row, 0)).trim());
                int amount = Integer.parseInt(String.valueOf(itemTableModel.getValueAt(row, 2)).trim());
                if (amount < 0) throw new IllegalArgumentException("Item amounts cannot be negative.");
                JSONObject item = new JSONObject();
                item.put("id", itemId);
                item.put("amount", amount);
                items.put(item);
            }

            JSONObject json = new JSONObject();
            json.put("id", id);
            json.put("name", name);
            json.put("sellModifier", ((Number) sellModifier.getValue()).intValue());
            json.put("buyModifier", ((Number) buyModifier.getValue()).intValue());
            json.put("items", items);

            // Keep the numeric shop ID inside the JSON, but use the shop name for its filename.
            String fileName = toSafeShopFileName(name);
            Path target = shopDirectory.resolve(fileName);

            for (ShopFile other : allShops) {
                boolean isCurrentShop = selectedShop != null && other.path.equals(selectedShop.path);
                if (!isCurrentShop && other.id == id) {
                    throw new IllegalArgumentException("A shop with ID " + id + " already exists.");
                }
                if (!isCurrentShop && other.name.equalsIgnoreCase(name)) {
                    throw new IllegalArgumentException("A shop named '" + name + "' already exists.");
                }
            }
            if (Files.exists(target) && (selectedShop == null || !target.equals(selectedShop.path))) {
                throw new IllegalArgumentException("A file named '" + fileName + "' already exists. Choose a different shop name.");
            }

            Path temp = Files.createTempFile(shopDirectory, "shop-", ".tmp");
            try {
                Files.write(temp, (json.toString(4) + System.lineSeparator()).getBytes(StandardCharsets.UTF_8));
                try {
                    Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException ex) {
                    Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(temp);
            }
            if (selectedShop != null && !selectedShop.path.equals(target)) Files.deleteIfExists(selectedShop.path);
            status.setText("Saved shop as " + target.getFileName() + " (shop ID " + id + ")");
            reloadShops();
            selectShopInList(target);
        } catch (Exception ex) {
            showError("Could not save shop: " + ex.getMessage());
        }
    }

    /** Converts a shop name into a safe JSON filename, retaining spaces in the name. */
    private String toSafeShopFileName(String shopName) {
        String safe = shopName.trim()
                .replaceAll("[\\\\/:*?\"<>|]", "_")
                .replaceAll("[. ]+$", "");
        if (safe.isEmpty()) {
            throw new IllegalArgumentException("Shop name does not contain any valid filename characters.");
        }
        if (safe.matches("(?i)^(CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])$")) {
            safe = "_" + safe;
        }
        return safe + ".json";
    }

    private void deleteShop() {
        if (selectedShop == null) {
            showError("Select an existing shop first.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Delete shop " + selectedShop.id + " - " + selectedShop.name + "?",
                "Confirm delete", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) return;
        try {
            Files.deleteIfExists(selectedShop.path);
            selectedShop = null;
            itemTableModel.setRowCount(0);
            shopIdField.setText("");
            shopNameField.setText("");
            reloadShops();
            status.setText("Shop deleted.");
        } catch (IOException ex) {
            showError("Could not delete shop: " + ex.getMessage());
        }
    }

    private void chooseFolder() {
        JFileChooser chooser = new JFileChooser(shopDirectory.toFile());
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            shopDirectory = chooser.getSelectedFile().toPath();
            selectedShop = null;
            reloadShops();
        }
    }

    private void selectShopInList(Path path) {
        for (int i = 0; i < shopListModel.size(); i++) {
            if (shopListModel.get(i).path.equals(path)) {
                shopList.setSelectedIndex(i);
                shopList.ensureIndexIsVisible(i);
                return;
            }
        }
    }

    private String itemName(int id) {
        return itemNames.getOrDefault(id, "Item #" + id);
    }

    private void showError(String message) {
        status.setText(message);
        JOptionPane.showMessageDialog(this, message, "Shop Editor", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ShopEditor().setVisible(true));
    }

    /** Tiny adapter so the source remains a single .java file. */
    private interface SimpleDocumentListener extends javax.swing.event.DocumentListener {
        void update();
        @Override default void insertUpdate(javax.swing.event.DocumentEvent e) { update(); }
        @Override default void removeUpdate(javax.swing.event.DocumentEvent e) { update(); }
        @Override default void changedUpdate(javax.swing.event.DocumentEvent e) { update(); }
    }
}