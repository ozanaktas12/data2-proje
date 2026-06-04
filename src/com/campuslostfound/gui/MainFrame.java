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

        // Admin button in the top-right corner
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

        // Panels — 'this' is passed so panels can call back
        allItemsPanel     = new ItemListPanel(manager);
        addItemPanel      = new AddItemPanel(manager, this);
        searchPanel       = new SearchPanel(manager);
        updateStatusPanel = new UpdateStatusPanel(manager, this);

        // Tabs
        tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabs.addTab("  All Items  ",     allItemsPanel);
        tabs.addTab("  Report Item  ",   addItemPanel);
        tabs.addTab("  Search  ",        searchPanel);
        tabs.addTab("  Update Status  ", updateStatusPanel);

        // Update Status tab is locked until admin logs in
        tabs.setEnabledAt(3, false);
        tabs.setToolTipTextAt(3, "Admin login required");

        tabs.addChangeListener(e -> {
            int i = tabs.getSelectedIndex();
            if (i == 0) {
                allItemsPanel.refresh();
            } else if (i == 3) {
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
            // Show login dialog
            AdminLoginDialog dialog = new AdminLoginDialog(this);
            dialog.setVisible(true);

            if (dialog.isLoginSuccess()) {
                isAdmin = true;
                tabs.setEnabledAt(3, true);
                tabs.setToolTipTextAt(3, null);
                adminBtn.setText("Logout");
                adminBtn.setBackground(new Color(183, 28, 28)); // red = logged in
                JOptionPane.showMessageDialog(this,
                    "Welcome, Admin! Update Status tab is now unlocked.",
                    "Login Successful", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            // Confirm logout
            int choice = JOptionPane.showConfirmDialog(this,
                "Logout from admin?", "Logout", JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                isAdmin = false;
                tabs.setEnabledAt(3, false);
                tabs.setToolTipTextAt(3, "Admin login required");
                if (tabs.getSelectedIndex() == 3) {
                    tabs.setSelectedIndex(0);
                }
                adminBtn.setText("Admin Login");
                adminBtn.setBackground(new Color(13, 71, 161));
            }
        }
    }

    // Called by AddItemPanel after a new item is submitted
    public void afterItemAdded() {
        allItemsPanel.refresh();
        tabs.setSelectedIndex(0);
    }

    // Called by UpdateStatusPanel after a status change or item removal
    public void afterStatusUpdated() {
        allItemsPanel.refresh();
    }
}
