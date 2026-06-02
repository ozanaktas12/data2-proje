package com.campuslostfound;

import com.campuslostfound.gui.MainFrame;
import com.campuslostfound.service.ItemManager;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new MainFrame(new ItemManager()).setVisible(true));
    }
}
