package com.centrocomputo.util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UIStyle {

    public static void applyGlobalStyle() {

        // Fuente global
        UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
        UIManager.put("Menu.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("MenuItem.font", new Font("Segoe UI", Font.PLAIN, 13));

        // Colores principales
        Color azul = new Color(32, 112, 224);
        Color azulOscuro = new Color(23, 82, 165);
        Color fondoClaro = new Color(245, 245, 245);

        UIManager.put("Panel.background", fondoClaro);
        UIManager.put("ScrollPane.background", fondoClaro);

        UIManager.put("MenuBar.background", azul);
        UIManager.put("MenuBar.foreground", Color.white);

        UIManager.put("Menu.background", azul);
        UIManager.put("Menu.foreground", Color.white);

        UIManager.put("MenuItem.background", azulOscuro);
        UIManager.put("MenuItem.foreground", Color.white);

        // Botones
        UIManager.put("Button.background", azul);
        UIManager.put("Button.foreground", Color.white);
    }


    // === Botón con estilo redondeado ===
    public static JButton createStyledButton(String text) {

        JButton btn = new JButton(text);
        btn.setBackground(new Color(32, 112, 224));
        btn.setForeground(Color.white);

        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setOpaque(true);

        return btn;
    }
}