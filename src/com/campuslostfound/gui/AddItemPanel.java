package com.campuslostfound.gui;

import com.campuslostfound.model.ItemType;
import com.campuslostfound.service.ItemManager;

import javax.swing.*;
import java.awt.*;

public class AddItemPanel extends JPanel {

    private final ItemManager manager;
    private final MainFrame   mainFrame;

    private JTextField        nameField;
    private JTextArea         descArea;
    private JComboBox<String> categoryCombo;
    private JTextField        locationField;
    private JTextField        reporterField;
    private JRadioButton      lostRadio;
    private JRadioButton      foundRadio;

    public AddItemPanel(ItemManager manager, MainFrame mainFrame) {
        this.manager   = manager;
        this.mainFrame = mainFrame;
        buildUI();
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 15, 30));

        // Title
        JLabel title = new JLabel("Report a Lost or Found Item");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(GUIUtils.PRIMARY);
        add(title, BorderLayout.NORTH);

        // Form: 2-column grid (label | input)
        JPanel formGrid = new JPanel(new GridLayout(0, 2, 10, 10));

        lostRadio  = new JRadioButton("I Lost an Item",  true);
        foundRadio = new JRadioButton("I Found an Item");
        ButtonGroup group = new ButtonGroup();
        group.add(lostRadio);
        group.add(foundRadio);
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        typePanel.add(lostRadio);
        typePanel.add(foundRadio);
        formGrid.add(new JLabel("Item Type:"));
        formGrid.add(typePanel);

        nameField = new JTextField();
        formGrid.add(new JLabel("Item Name: *"));
        formGrid.add(nameField);

        categoryCombo = new JComboBox<>(ItemManager.CATEGORIES);
        formGrid.add(new JLabel("Category: *"));
        formGrid.add(categoryCombo);

        locationField = new JTextField();
        formGrid.add(new JLabel("Location: *"));
        formGrid.add(locationField);

        reporterField = new JTextField();
        formGrid.add(new JLabel("Your Name: *"));
        formGrid.add(reporterField);

        // Description area below the grid
        descArea = new JTextArea(4, 30);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);

        JPanel descPanel = new JPanel(new BorderLayout(0, 5));
        descPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        descPanel.add(new JLabel("Description (optional):"), BorderLayout.NORTH);
        descPanel.add(new JScrollPane(descArea), BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 5));
        centerPanel.add(formGrid,  BorderLayout.NORTH);
        centerPanel.add(descPanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 5));
        JButton clearBtn  = new JButton("Clear Form");
        JButton submitBtn = GUIUtils.makeButton("Submit Report", GUIUtils.PRIMARY);
        clearBtn.addActionListener(e -> clearForm());
        submitBtn.addActionListener(e -> submitForm());
        btnPanel.add(clearBtn);
        btnPanel.add(submitBtn);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void clearForm() {
        nameField.setText("");
        descArea.setText("");
        locationField.setText("");
        reporterField.setText("");
        categoryCombo.setSelectedIndex(0);
        lostRadio.setSelected(true);
        nameField.requestFocus();
    }

    private void submitForm() {
        String name     = nameField.getText().trim();
        String location = locationField.getText().trim();
        String reporter = reporterField.getText().trim();
        String category = (String) categoryCombo.getSelectedItem();
        String desc     = descArea.getText().trim();
        ItemType type   = lostRadio.isSelected() ? ItemType.LOST : ItemType.FOUND;

        if (name.isEmpty() || location.isEmpty() || reporter.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill in all fields marked with *",
                "Missing Fields", JOptionPane.WARNING_MESSAGE);
            return;
        }

        manager.addItem(name, desc, category, location, reporter, type);

        JOptionPane.showMessageDialog(this,
            "Item reported successfully!\n\nName: " + name +
            "\nCategory: " + category + "\nType: " + type,
            "Success", JOptionPane.INFORMATION_MESSAGE);

        clearForm();
        mainFrame.afterItemAdded();
    }
}
