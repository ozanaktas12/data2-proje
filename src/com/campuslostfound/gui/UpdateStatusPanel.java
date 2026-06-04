package com.campuslostfound.gui;

import com.campuslostfound.model.Item;
import com.campuslostfound.model.ItemStatus;
import com.campuslostfound.service.ItemManager;

import javax.swing.*;
import java.awt.*;

public class UpdateStatusPanel extends JPanel {

    private final ItemManager manager;
    private final MainFrame   mainFrame;

    private JTextField            idField;
    private JTextArea             infoArea;
    private JComboBox<ItemStatus> statusCombo;
    private JButton               updateBtn;
    private Item                  currentItem;

    public UpdateStatusPanel(ItemManager manager, MainFrame mainFrame) {
        this.manager   = manager;
        this.mainFrame = mainFrame;
        buildUI();
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Title
        JLabel title = new JLabel("Update Item Status  [Admin Only]");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(GUIUtils.PRIMARY);
        add(title, BorderLayout.NORTH);

        // ID input row
        JPanel idPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        idPanel.add(new JLabel("Enter Item ID:"));
        idField = new JTextField(10);
        idPanel.add(idField);
        JButton lookupBtn = GUIUtils.makeButton("Lookup Item", GUIUtils.PRIMARY);
        idPanel.add(lookupBtn);

        // Item details display
        infoArea = new JTextArea(8, 35);
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        infoArea.setBackground(new Color(245, 247, 250));
        infoArea.setText("Enter an Item ID above and click 'Lookup Item'.");

        // Status update row
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        statusPanel.add(new JLabel("New Status:"));
        statusCombo = new JComboBox<>(ItemStatus.values());
        statusCombo.setEnabled(false);
        statusPanel.add(statusCombo);
        updateBtn = GUIUtils.makeButton("Update Status", GUIUtils.SUCCESS);
        updateBtn.setEnabled(false);
        updateBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        updateBtn.setPreferredSize(new Dimension(160, 34));
        statusPanel.add(updateBtn);

        // Center section
        JPanel centerPanel = new JPanel(new BorderLayout(0, 10));
        centerPanel.add(idPanel,                    BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(infoArea),  BorderLayout.CENTER);
        centerPanel.add(statusPanel,                BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);

        // Hint at the bottom
        JLabel hint = new JLabel("Tip: Find Item IDs in the 'All Items' or 'Search' tabs.  |  'Returned to Owner' permanently removes the item.");
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        hint.setForeground(Color.GRAY);
        add(hint, BorderLayout.SOUTH);

        // Button actions
        lookupBtn.addActionListener(e -> lookupItem());
        updateBtn.addActionListener(e -> updateStatus());
        idField.addActionListener(e -> lookupBtn.doClick());
    }

    private void lookupItem() {
        String text = idField.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an Item ID.",
                "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int id = Integer.parseInt(text);
            currentItem = manager.findById(id);

            if (currentItem == null) {
                infoArea.setText("No item found with ID: " + id);
                statusCombo.setEnabled(false);
                updateBtn.setEnabled(false);
            } else {
                infoArea.setText(
                    "ID          : " + currentItem.getId()          + "\n" +
                    "Name        : " + currentItem.getName()        + "\n" +
                    "Category    : " + currentItem.getCategory()    + "\n" +
                    "Type        : " + currentItem.getType()        + "\n" +
                    "Location    : " + currentItem.getLocation()    + "\n" +
                    "Reported By : " + currentItem.getReportedBy()  + "\n" +
                    "Date        : " + currentItem.getReportDate()  + "\n" +
                    "Status      : " + currentItem.getStatus()      + "\n" +
                    "Description : " + currentItem.getDescription()
                );
                statusCombo.setSelectedItem(currentItem.getStatus());
                statusCombo.setEnabled(true);
                updateBtn.setEnabled(true);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for the ID.",
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStatus() {
        if (currentItem == null) return;

        ItemStatus newStatus = (ItemStatus) statusCombo.getSelectedItem();

        if (newStatus == currentItem.getStatus()) {
            JOptionPane.showMessageDialog(this,
                "The item already has the status: " + newStatus,
                "No Change", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // "Returned to Owner" removes the item from the system entirely
        if (newStatus == ItemStatus.RETURNED) {
            int confirm = JOptionPane.showConfirmDialog(this,
                "\"" + currentItem.getName() + "\" will be marked as returned\n" +
                "and permanently removed from the system. Continue?",
                "Confirm Return", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirm != JOptionPane.YES_OPTION) return;

            String itemName = currentItem.getName(); // save name before removal
            boolean removed = manager.removeItem(currentItem.getId());

            if (removed) {
                JOptionPane.showMessageDialog(this,
                    "\"" + itemName + "\" has been returned to its owner\nand removed from the system.",
                    "Item Returned", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Could not remove the item. Please try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } else {
            boolean updated = manager.updateStatus(currentItem.getId(), newStatus);
            if (updated) {
                JOptionPane.showMessageDialog(this,
                    "Status updated!\n" + currentItem.getName() + " -> " + newStatus,
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Could not update the status. Please try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // Reset the panel after any action
        resetPanel();
        mainFrame.afterStatusUpdated();
    }

    private void resetPanel() {
        currentItem = null;
        idField.setText("");
        infoArea.setText("Enter an Item ID above and click 'Lookup Item'.");
        statusCombo.setEnabled(false);
        updateBtn.setEnabled(false);
    }

    public void refresh() {
        if (currentItem != null) {
            currentItem = manager.findById(currentItem.getId());
            if (currentItem == null) resetPanel();
        }
    }
}
