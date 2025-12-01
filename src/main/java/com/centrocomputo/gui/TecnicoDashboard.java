package com.centrocomputo.gui;

import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import java.awt.*;

public class TecnicoDashboard extends JFrame {

    private String usuario;

    public TecnicoDashboard(String usuario) {

        this.usuario = usuario;

        // Aplicar estilo global
        UIStyle.applyGlobalStyle();

        setTitle("Panel Técnico - " + usuario);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemCerrar = new JMenuItem("Cerrar sesión");
        itemCerrar.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        menuArchivo.add(itemCerrar);

        JMenu menuTickets = new JMenu("Tickets");
        JMenuItem itemMisTickets = new JMenuItem("Tickets asignados");
        itemMisTickets.addActionListener(e -> new TicketTecnicoFrame(usuario).setVisible(true));
        menuTickets.add(itemMisTickets);

        JMenu menuHerramientas = new JMenu("Herramientas");

        JMenuItem itemProcesos = new JMenuItem("Gestión de Procesos");
        itemProcesos.addActionListener(e -> new ProcessManagerFrame().setVisible(true));

        JMenuItem itemBD = new JMenuItem("Monitorización BD");
        itemBD.addActionListener(e -> new DatabaseMonitorFrame().setVisible(true));

        menuHerramientas.add(itemProcesos);
        menuHerramientas.add(itemBD);

        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcerca = new JMenuItem("Acerca de…");
        itemAcerca.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Panel Técnico - Centro de Cómputo\nDesarrollado por Rebeca"));
        menuAyuda.add(itemAcerca);

        menuBar.add(menuArchivo);
        menuBar.add(menuTickets);
        menuBar.add(menuHerramientas);
        menuBar.add(menuAyuda);

        setJMenuBar(menuBar);

        add(new MonitorPanel(), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnTickets = UIStyle.createStyledButton("Mis Tickets");
        btnTickets.addActionListener(e -> new TicketTecnicoFrame(usuario).setVisible(true));
        panelBotones.add(btnTickets);

        JButton btnProcesos = UIStyle.createStyledButton("Procesos");
        btnProcesos.addActionListener(e -> new ProcessManagerFrame().setVisible(true));
        panelBotones.add(btnProcesos);

        JButton btnBD = UIStyle.createStyledButton("Gestión BD");
        btnBD.addActionListener(e -> new DatabaseMonitorFrame().setVisible(true));
        panelBotones.add(btnBD);

        add(panelBotones, BorderLayout.SOUTH);

        setVisible(true); 


        add(panelBotones, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        UIStyle.applyGlobalStyle();
        new TecnicoDashboard("TecnicoTest").setVisible(true);
    }
}