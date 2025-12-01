package com.centrocomputo.gui;

import com.centrocomputo.dao.TicketDAO;
import com.centrocomputo.model.Ticket;
import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TicketAdminFrame extends JFrame {

    private JTable tabla;
    private TicketDAO dao = new TicketDAO();

    public TicketAdminFrame() {

        UIStyle.applyGlobalStyle();

        setTitle("Gestión de Tickets (Administrador)");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        tabla = new JTable();
        cargarTickets();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnAsignar = UIStyle.createStyledButton("Asignar Técnico");
        JButton btnResolver = UIStyle.createStyledButton("Marcar Resuelto");
        JButton btnPendiente = UIStyle.createStyledButton("Marcar Pendiente");

        panelBotones.add(btnAsignar);
        panelBotones.add(btnResolver);
        panelBotones.add(btnPendiente);

        add(panelBotones, BorderLayout.SOUTH);

        // ASIGNAR TÉCNICO
        btnAsignar.addActionListener(e -> asignarTecnico());

        // MARCAR COMO RESUELTO
        btnResolver.addActionListener(e -> cambiarEstado("Resuelto"));

        // MARCAR COMO PENDIENTE
        btnPendiente.addActionListener(e -> cambiarEstado("Pendiente"));

        setVisible(true);
    }

    private void cargarTickets() {

        List<Ticket> lista = dao.listarTickets();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Título");
        model.addColumn("Descripción");
        model.addColumn("Estado");
        model.addColumn("Usuario");
        model.addColumn("Asignado a");
        model.addColumn("Fecha");

        for (Ticket t : lista) {
            model.addRow(new Object[]{
                    t.getId(),
                    t.getTitulo(),
                    t.getDescripcion(),
                    t.getEstado(),
                    t.getCreadoPor(),        // usuario_creador
                    t.getTecnicoAsignado(),  // tecnico_asignado
                    t.getFecha()             // fecha_creacion
            });
        }

        tabla.setModel(model);
    }

    private void asignarTecnico() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un ticket");
            return;
        }

        int idTicket = (int) tabla.getValueAt(fila, 0);

        String tecnico = JOptionPane.showInputDialog(this,
                "Nombre del técnico a asignar:");

        if (tecnico == null || tecnico.trim().isEmpty()) {
            return;
        }

        boolean ok = dao.asignarTicket(idTicket, tecnico);

        if (ok) {
            JOptionPane.showMessageDialog(this, "Técnico asignado correctamente");
            cargarTickets();
        } else {
            JOptionPane.showMessageDialog(this, "Error al asignar técnico");
        }
    }

    private void cambiarEstado(String nuevoEstado) {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un ticket");
            return;
        }

        int idTicket = (int) tabla.getValueAt(fila, 0);

        boolean ok = dao.actualizarEstado(idTicket, nuevoEstado);

        if (ok) {
            JOptionPane.showMessageDialog(this,
                    "Estado cambiado a: " + nuevoEstado);
            cargarTickets();
        } else {
            JOptionPane.showMessageDialog(this, "Error al cambiar estado");
        }
    }
}