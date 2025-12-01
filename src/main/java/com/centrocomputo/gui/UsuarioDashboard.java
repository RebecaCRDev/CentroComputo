package com.centrocomputo.gui;

import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import java.awt.*;

public class UsuarioDashboard extends JFrame {

    private String usuario;

    public UsuarioDashboard(String usuario) {

        this.usuario = usuario;

        // Aplicar estilo global
        UIStyle.applyGlobalStyle();

        setTitle("Panel Usuario - " + usuario);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();

        // Menú Archivo
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemCerrar = new JMenuItem("Cerrar sesión");
        itemCerrar.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        menuArchivo.add(itemCerrar);

        // Menú Tickets
        JMenu menuTickets = new JMenu("Tickets");
        JMenuItem itemMisTickets = new JMenuItem("Mis Tickets");
        itemMisTickets.addActionListener(e -> new TicketUserFrame(usuario).setVisible(true));
        menuTickets.add(itemMisTickets);

        // Menú Ayuda
        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcerca = new JMenuItem("Acerca de…");
        itemAcerca.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Panel Usuario - Centro de Cómputo\nDesarrollado por Rebeca"));
        menuAyuda.add(itemAcerca);

        menuBar.add(menuArchivo);
        menuBar.add(menuTickets);
        menuBar.add(menuAyuda);

        setJMenuBar(menuBar);

        add(new MonitorPanel(), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnMisTickets = UIStyle.createStyledButton("Mis Tickets");
        btnMisTickets.addActionListener(e -> new TicketUserFrame(usuario).setVisible(true));
        panelBotones.add(btnMisTickets);

        add(panelBotones, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        UIStyle.applyGlobalStyle();
        new UsuarioDashboard("UsuarioEjemplo").setVisible(true);
    }
}