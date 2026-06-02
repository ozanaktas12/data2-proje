package com.campuslostfound.gui;

import com.campuslostfound.model.Item;
import com.campuslostfound.service.ItemManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchPanel extends JPanel {

    private final ItemManager    manager;
    private JComboBox<String>    categoryCombo;
    private JTextField           nameField;
    private DefaultTableModel    tableModel;
    private JTable               resultsTable;
    private JLabel               resultLabel;

    private static final int[] COL_WIDTHS = {40, 150, 100, 60, 110, 130, 120, 90};

    public SearchPanel(ItemManager manager) {
        this.manager = manager;
        buildUI();
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        // Title
        JLabel title = new JLabel("Search Items");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(GUIUtils.PRIMARY);

        // Category row
        JPanel catRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        catRow.add(new JLabel("Search by Category:"));
        categoryCombo = new JComboBox<>(buildCategoryOptions());
        catRow.add(categoryCombo);
        JButton catBtn = GUIUtils.makeButton("Search", GUIUtils.PRIMARY);
        catRow.add(catBtn);

        // Keyword row
        JPanel nameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        nameRow.add(new JLabel("Search by Keyword:   "));
        nameField = new JTextField(18);
        nameRow.add(nameField);
        JButton nameBtn = GUIUtils.makeButton("Search", GUIUtils.PRIMARY);
        nameRow.add(nameBtn);

        // Show all row
        JPanel allRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 5));
        JButton showAllBtn = new JButton("Show All Items");
        allRow.add(showAllBtn);

        // Group the rows
        JPanel searchBox = new JPanel();
        searchBox.setLayout(new BoxLayout(searchBox, BoxLayout.Y_AXIS));
        searchBox.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(GUIUtils.PRIMARY), "Search Options"));
        searchBox.add(catRow);
        searchBox.add(nameRow);
        searchBox.add(allRow);

        JPanel topPanel = new JPanel(new BorderLayout(0, 8));
        topPanel.add(title,     BorderLayout.NORTH);
        topPanel.add(searchBox, BorderLayout.CENTER);

        // Results table
        String[] cols = {"ID", "Name", "Category", "Type", "Status", "Location", "Reported By", "Date"};
        tableModel    = new DefaultTableModel(cols, 0);
        resultsTable  = new JTable(tableModel);
        resultsTable.setDefaultEditor(Object.class, null); // make table read-only
        GUIUtils.styleTable(resultsTable, COL_WIDTHS);

        resultLabel = new JLabel("Use the options above to search.");
        resultLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));

        add(topPanel,                       BorderLayout.NORTH);
        add(new JScrollPane(resultsTable),  BorderLayout.CENTER);
        add(resultLabel,                    BorderLayout.SOUTH);

        // Button actions
        catBtn.addActionListener(e -> {
            String cat = (String) categoryCombo.getSelectedItem();
            if (cat == null || cat.equals("All Categories")) {
                showItems(manager.getAllItems());
            } else {
                showItems(manager.searchByCategory(cat));
            }
        });

        nameBtn.addActionListener(e -> {
            String keyword = nameField.getText().trim();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a keyword.",
                    "Input Required", JOptionPane.WARNING_MESSAGE);
                return;
            }
            showItems(manager.searchByName(keyword));
        });

        showAllBtn.addActionListener(e -> showItems(manager.getAllItems()));
        nameField.addActionListener(e -> nameBtn.doClick());
    }

    private String[] buildCategoryOptions() {
        String[] options = new String[ItemManager.CATEGORIES.length + 1];
        options[0] = "All Categories";
        for (int i = 0; i < ItemManager.CATEGORIES.length; i++) {
            options[i + 1] = ItemManager.CATEGORIES[i];
        }
        return options;
    }

    public void showItems(List<Item> items) {
        tableModel.setRowCount(0);
        for (Item item : items) {
            tableModel.addRow(new Object[]{
                item.getId(),         item.getName(),      item.getCategory(),
                item.getType(),       item.getStatus(),    item.getLocation(),
                item.getReportedBy(), item.getReportDate()
            });
        }
        resultLabel.setText("Found: " + items.size() + " item(s)");
    }

    public void refresh() {}
}
