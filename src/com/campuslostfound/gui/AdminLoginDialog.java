package com.campuslostfound.gui;

import javax.swing.*;
import java.awt.*;

public class AdminLoginDialog extends JDialog {

    private JTextField     usernameField;
    private JPasswordField passwordField;
    private boolean        loginSuccess = false;

    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";

    public AdminLoginDialog(JFrame parent) {
        super(parent, "Admin Login", true); // modal — blocks background
        buildUI();
    }

    private void buildUI() {
        setSize(300, 200);
        setLocationRelativeTo(getOwner());
        setResizable(false);

        // Title label inside dialog
        JLabel title = new JLabel("Admin Access Required", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(GUIUtils.PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));

        // Form
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(12, 25, 5, 25));

        form.add(new JLabel("Username:"));
        usernameField = new JTextField();
        form.add(usernameField);

        form.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        form.add(passwordField);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        JButton cancelBtn = new JButton("Cancel");
        JButton loginBtn  = GUIUtils.makeButton("Login", GUIUtils.PRIMARY);
        cancelBtn.addActionListener(e -> dispose());
        loginBtn.addActionListener(e -> attemptLogin());
        passwordField.addActionListener(e -> attemptLogin()); // Enter key triggers login
        btnPanel.add(cancelBtn);
        btnPanel.add(loginBtn);

        add(title,    BorderLayout.NORTH);
        add(form,     BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void attemptLogin() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());

        if (ADMIN_USER.equals(user) && ADMIN_PASS.equals(pass)) {
            loginSuccess = true;
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                "Incorrect username or password.",
                "Login Failed", JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            passwordField.requestFocus();
        }
    }

    public boolean isLoginSuccess() {
        return loginSuccess;
    }
}
