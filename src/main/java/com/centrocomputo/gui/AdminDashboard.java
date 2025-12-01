package com.centrocomputo.gui;

import com.centrocomputo.service.AuthService;
import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private String usuario;

    public AdminDashboard(String usuario) {
        this.usuario = usuario;

        UIStyle.applyGlobalStyle();

        setTitle("Panel Administrador - " + usuario);
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem cerrarSesion = new JMenuItem("Cerrar Sesión");
        cerrarSesion.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        menuArchivo.add(cerrarSesion);

        JMenu menuHerramientas = new JMenu("Herramientas");
        JMenuItem itemReportes = new JMenuItem("Generar Reportes");
        itemReportes.addActionListener(e -> new ReportFrame().setVisible(true));
        menuHerramientas.add(itemReportes);

        menuBar.add(menuArchivo);
        menuBar.add(menuHerramientas);

        setJMenuBar(menuBar);

        add(new MonitorPanel(), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        // Gestión de procesos
        JButton btnProcesos = UIStyle.createStyledButton("Gestión de Procesos");
        btnProcesos.addActionListener(e -> new ProcessManagerFrame().setVisible(true));
        panelBotones.add(btnProcesos);

        // Backups
        JButton btnBackup = UIStyle.createStyledButton("Backups");
        btnBackup.addActionListener(e -> new BackupFrame().setVisible(true));
        panelBotones.add(btnBackup);

        // Gestión BD
        JButton btnBD = UIStyle.createStyledButton("Gestión BD");
        btnBD.addActionListener(e -> new DatabaseMonitorFrame().setVisible(true));
        panelBotones.add(btnBD);

        // Tickets (Admin)
        JButton btnTickets = UIStyle.createStyledButton("Gestión Tickets");
        btnTickets.addActionListener(e -> new TicketAdminFrame().setVisible(true));
        panelBotones.add(btnTickets);

        // Reportes
        JButton btnReportes = UIStyle.createStyledButton("Reportes");
        btnReportes.addActionListener(e -> new ReportFrame().setVisible(true));
        panelBotones.add(btnReportes);
        
        JButton btnConfig = new JButton("Configuración");
        btnConfig.addActionListener(e -> new ConfigFrame().setVisible(true));
        panelBotones.add(btnConfig);

        add(panelBotones, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        new AdminDashboard("AdminTest").setVisible(true);
    }
}