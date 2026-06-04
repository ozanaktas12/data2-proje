package com.campuslostfound.gui;

import com.campuslostfound.service.ItemManager;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private ItemListPanel     allItemsPanel;
    private AddItemPanel      addItemPanel;
    private SearchPanel       searchPanel;
    private UpdateStatusPanel updateStatusPanel;
    private JTabbedPane       tabs;
    private JButton           adminBtn;
    private boolean           isAdmin = false;

    public MainFrame(ItemManager manager) {
        buildWindow(manager);
    }

    private void buildWindow(ItemManager manager) {
        setTitle("Campus Lost & Found Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 660);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(820, 560));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(GUIUtils.PRIMARY);
        header.setPreferredSize(new Dimension(0, 56));

        JLabel headerTitle = new JLabel("   Campus Lost & Found Item Tracker");
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerTitle.setForeground(Color.WHITE);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 13));
        rightPanel.setBackground(GUIUtils.PRIMARY);
        adminBtn = new JButton("Admin Login");
        adminBtn.setBackground(new Color(13, 71, 161));
        adminBtn.setForeground(Color.WHITE);
        adminBtn.setOpaque(true);
        adminBtn.setBorderPainted(false);
        adminBtn.setFocusPainted(false);
        adminBtn.addActionListener(e -> handleAdminButton());
        rightPanel.add(adminBtn);

        header.add(headerTitle, BorderLayout.WEST);
        header.add(rightPanel,  BorderLayout.EAST);

        // Create all panels
        allItemsPanel     = new ItemListPanel(manager);
        addItemPanel      = new AddItemPanel(manager, this);
        searchPanel       = new SearchPanel(manager);
        updateStatusPanel = new UpdateStatusPanel(manager, this);

        // Only 3 tabs for regular users — Update Status is completely hidden
        tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabs.addTab("  All Items  ",   allItemsPanel);
        tabs.addTab("  Report Item  ", addItemPanel);
        tabs.addTab("  Search  ",      searchPanel);

        // Refresh the correct panel when switching tabs.
        // Use indexOfComponent() instead of magic numbers so it still works
        // when the Update Status tab is added/removed dynamically.
        tabs.addChangeListener(e -> {
            int i = tabs.getSelectedIndex();
            if (i == tabs.indexOfComponent(allItemsPanel)) {
                allItemsPanel.refresh();
            } else if (i == tabs.indexOfComponent(updateStatusPanel)) {
                updateStatusPanel.refresh();
            }
        });

        // Status bar
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBackground(new Color(236, 239, 241));
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
        statusBar.add(new JLabel("  Data Structures: LinkedList + Binary Search Tree"));

        add(header,    BorderLayout.NORTH);
        add(tabs,      BorderLayout.CENTER);
        add(statusBar, BorderLayout.SOUTH);
    }

    private void handleAdminButton() {
        if (!isAdmin) {
            AdminLoginDialog dialog = new AdminLoginDialog(this);
            dialog.setVisible(true);

            if (dialog.isLoginSuccess()) {
                isAdmin = true;
                // Add the Update Status tab — now visible for the first time
                tabs.insertTab("  Update Status  ", null, updateStatusPanel, null, 3);
                adminBtn.setText("Logout");
                adminBtn.setBackground(new Color(183, 28, 28));
                JOptionPane.showMessageDialog(this,
                    "Welcome, Admin! Update Status tab is now available.",
                    "Login Successful", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            int choice = JOptionPane.showConfirmDialog(this,
                "Logout from admin?", "Logout", JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                isAdmin = false;
                // Switch away before removing the tab
                if (tabs.getSelectedIndex() == tabs.indexOfComponent(updateStatusPanel)) {
                    tabs.setSelectedIndex(0);
                }
                tabs.remove(updateStatusPanel); // completely remove the tab
                adminBtn.setText("Admin Login");
                adminBtn.setBackground(new Color(13, 71, 161));
            }
        }
    }

    public void afterItemAdded() {
        allItemsPanel.refresh();
        tabs.setSelectedIndex(0);
    }

    public void afterStatusUpdated() {
        allItemsPanel.refresh();
    }
}
