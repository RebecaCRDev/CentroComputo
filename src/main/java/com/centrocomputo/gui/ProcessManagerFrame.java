package com.centrocomputo.gui;

import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProcessManagerFrame extends JFrame {

    private JTable tablaProcesos;
    private DefaultTableModel modelo;

    public ProcessManagerFrame() {

        UIStyle.applyGlobalStyle();

        setTitle("Gestión de Procesos del Sistema");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Monitor de Procesos del Sistema", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setBorder(new EmptyBorder(10, 0, 10, 0));
        add(titulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel();
        modelo.addColumn("PID");
        modelo.addColumn("Proceso");
        modelo.addColumn("CPU (%)");
        modelo.addColumn("RAM (%)");

        tablaProcesos = new JTable(modelo);
        tablaProcesos.setRowHeight(25);

        add(new JScrollPane(tablaProcesos), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnActualizar = UIStyle.createStyledButton("Actualizar");
        JButton btnTerminar = UIStyle.createStyledButton("Terminar Proceso");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnTerminar);

        add(panelBotones, BorderLayout.SOUTH);

        btnActualizar.addActionListener(e -> cargarProcesos());

        btnTerminar.addActionListener(e -> terminarProcesoSeleccionado());

        // Cargar al abrir
        cargarProcesos();

        setVisible(true);
    }

    private void cargarProcesos() {
        try {
            modelo.setRowCount(0);

            Process proceso = Runtime.getRuntime().exec("tasklist");
            java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(proceso.getInputStream()));

            String linea;
            boolean inicioListado = false;

            while ((linea = reader.readLine()) != null) {

                if (!inicioListado) {
                    if (linea.startsWith("=")) inicioListado = true;
                    continue;
                }

                if (linea.trim().isEmpty()) continue;

                // Separar columnas del tasklist
                String[] partes = linea.trim().split("\\s+");

                if (partes.length < 2) continue;

                String nombre = partes[0];
                String pid = partes[1];

                // Sin datos reales CPU/RAM (se mostrarán con "--")
                modelo.addRow(new Object[]{pid, nombre, "--", "--"});
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error leyendo procesos");
        }
    }

    private void terminarProcesoSeleccionado() {

        int fila = tablaProcesos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un proceso");
            return;
        }

        String pid = tablaProcesos.getValueAt(fila, 0).toString();

        try {
            Runtime.getRuntime().exec("taskkill /PID " + pid + " /F");

            JOptionPane.showMessageDialog(this,
                    "Proceso " + pid + " terminado correctamente");

            cargarProcesos();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No se pudo finalizar el proceso");
        }
    }
}