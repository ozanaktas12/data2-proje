package com.campuslostfound.gui;

import com.campuslostfound.model.Item;
import com.campuslostfound.service.ItemManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ItemListPanel extends JPanel {

    private final ItemManager manager;
    private DefaultTableModel tableModel;
    private JTable            itemTable;
    private JLabel            countLabel;

    private static final int[] COL_WIDTHS = {40, 150, 100, 60, 110, 130, 120, 90};

    public ItemListPanel(ItemManager manager) {
        this.manager = manager;
        buildUI();
        refresh();
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        // Top bar: title + refresh button
        JLabel title = new JLabel("All Reported Items");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(GUIUtils.PRIMARY);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refresh());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.add(title,      BorderLayout.WEST);
        topBar.add(refreshBtn, BorderLayout.EAST);

        // Table
        String[] columns = {"ID", "Name", "Category", "Type", "Status", "Location", "Reported By", "Date"};
        tableModel = new DefaultTableModel(columns, 0);
        itemTable  = new JTable(tableModel);
        itemTable.setDefaultEditor(Object.class, null); // read-only
        GUIUtils.styleTable(itemTable, COL_WIDTHS);

        // Count label
        countLabel = new JLabel("Total: 0 items");
        countLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));

        add(topBar,                     BorderLayout.NORTH);
        add(new JScrollPane(itemTable), BorderLayout.CENTER);
        add(countLabel,                 BorderLayout.SOUTH);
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
}
