package com.campuslostfound.gui;

import com.campuslostfound.model.Item;
import com.campuslostfound.service.ItemManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ItemListPanel extends JPanel {

    private final ItemManager    manager;
    private DefaultTableModel    tableModel;
    private JTable               itemTable;
    private JLabel               countLabel;

    private static final int[] COL_WIDTHS = {40, 150, 100, 60, 110, 130, 120, 90};

    public ItemListPanel(ItemManager manager) {
        this.manager = manager;
        buildUI();
        refresh();
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        // Top bar: title + buttons
        JLabel title = new JLabel("All Reported Items");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(GUIUtils.PRIMARY);

        JButton refreshBtn = new JButton("Refresh");
        JButton deleteBtn  = GUIUtils.makeButton("Delete Selected", GUIUtils.DANGER);
        refreshBtn.addActionListener(e -> refresh());
        deleteBtn.addActionListener(e -> deleteSelected());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        btnPanel.add(refreshBtn);
        btnPanel.add(deleteBtn);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.add(title,    BorderLayout.WEST);
        topBar.add(btnPanel, BorderLayout.EAST);

        // Table
        String[] columns = {"ID", "Name", "Category", "Type", "Status", "Location", "Reported By", "Date"};
        tableModel = new DefaultTableModel(columns, 0);
        itemTable  = new JTable(tableModel);
        itemTable.setDefaultEditor(Object.class, null); // make table read-only
        GUIUtils.styleTable(itemTable, COL_WIDTHS);

        // Count label
        countLabel = new JLabel("Total: 0 items");
        countLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));

        add(topBar,                      BorderLayout.NORTH);
        add(new JScrollPane(itemTable),  BorderLayout.CENTER);
        add(countLabel,                  BorderLayout.SOUTH);
    }

    public void refresh() {
        tableModel.setRowCount(0);
        List<Item> items = manager.getAllItems();
        for (Item item : items) {
            tableModel.addRow(new Object[]{
                item.getId(),         item.getName(),      item.getCategory(),
                item.getType(),       item.getStatus(),    item.getLocation(),
                item.getReportedBy(), item.getReportDate()
            });
        }
        countLabel.setText("Total: " + items.size() + " item(s)");
    }

    private void deleteSelected() {
        int row = itemTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an item to delete.",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int    id   = (int)    tableModel.getValueAt(row, 0);
        String name = (String) tableModel.getValueAt(row, 1);

        int choice = JOptionPane.showConfirmDialog(this,
            "Delete \"" + name + "\" (ID: " + id + ")?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            manager.removeItem(id);
            refresh();
        }
    }
}
