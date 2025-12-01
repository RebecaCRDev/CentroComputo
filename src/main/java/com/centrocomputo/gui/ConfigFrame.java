package com.centrocomputo.gui;

import com.centrocomputo.util.ConfigManager;

import javax.swing.*;
import java.awt.*;

public class ConfigFrame extends JFrame {

    public ConfigFrame() {

        ConfigManager.cargar();  // cargar config

        setTitle("Configuración del Sistema");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // CAMPOS
        JTextField tfTema = new JTextField(ConfigManager.get("tema"));
        JTextField tfSonido = new JTextField(ConfigManager.get("sonido_alertas"));
        JTextField tfBackups = new JTextField(ConfigManager.get("ruta_backups"));
        JTextField tfRefresco = new JTextField(ConfigManager.get("refresco_monitor"));
        JTextField tfSeguro = new JTextField(ConfigManager.get("modo_seguro"));

        add(new JLabel("Tema (claro/oscuro):"));
        add(tfTema);

        add(new JLabel("Sonido alertas (true/false):"));
        add(tfSonido);

        add(new JLabel("Ruta de backups:"));
        add(tfBackups);

        add(new JLabel("Refresco monitor (ms):"));
        add(tfRefresco);

        add(new JLabel("Modo seguro:"));
        add(tfSeguro);

        JButton btnGuardar = new JButton("Guardar");
        add(new JLabel(""));
        add(btnGuardar);

        btnGuardar.addActionListener(e -> {

            ConfigManager.set("tema", tfTema.getText());
            ConfigManager.set("sonido_alertas", tfSonido.getText());
            ConfigManager.set("ruta_backups", tfBackups.getText());
            ConfigManager.set("refresco_monitor", tfRefresco.getText());
            ConfigManager.set("modo_seguro", tfSeguro.getText());

            JOptionPane.showMessageDialog(this, "Configuración guardada correctamente.");
        });

        setVisible(true);
    }
}