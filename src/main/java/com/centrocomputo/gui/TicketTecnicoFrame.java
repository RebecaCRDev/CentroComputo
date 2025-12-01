package com.centrocomputo.gui;

import com.centrocomputo.dao.TicketDAO;
import com.centrocomputo.model.Ticket;
import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TicketTecnicoFrame extends JFrame {

    private String tecnico;
    private JTable tabla;
    private TicketDAO dao = new TicketDAO();

    public TicketTecnicoFrame(String tecnico) {

        this.tecnico = tecnico;

        UIStyle.applyGlobalStyle();

        setTitle("Tickets del Técnico: " + tecnico);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        tabla = new JTable();
        cargarTickets();
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnAsignar = UIStyle.createStyledButton("Asignar a mí");   // NUEVO BOTÓN
        JButton btnEnProgreso = UIStyle.createStyledButton("Marcar En Progreso");
        JButton btnResuelto = UIStyle.createStyledButton("Marcar Resuelto");
        JButton btnRefrescar = UIStyle.createStyledButton("Actualizar");

        panelBotones.add(btnAsignar);      // ← Lo añadimos al panel
        panelBotones.add(btnEnProgreso);
        panelBotones.add(btnResuelto);
        panelBotones.add(btnRefrescar);

        add(panelBotones, BorderLayout.SOUTH);


        // 1️⃣ ASIGNAR A MÍ
        btnAsignar.addActionListener(e -> asignarTicketATecnico());

        // 2️⃣ CAMBIAR ESTADO
        btnEnProgreso.addActionListener(e -> cambiarEstado("En progreso"));
        btnResuelto.addActionListener(e -> cambiarEstado("Resuelto"));
        btnRefrescar.addActionListener(e -> cargarTickets());

        setVisible(true);
    }

    private void asignarTicketATecnico() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un ticket");
            return;
        }

        int idTicket = (int) tabla.getValueAt(fila, 0);

        boolean ok = dao.asignarTicket(idTicket, tecnico);

        if (ok) {
            JOptionPane.showMessageDialog(this, "Ticket asignado correctamente");
            cargarTickets();
        } else {
            JOptionPane.showMessageDialog(this, "Error al asignar ticket");
        }
    }

    private void cargarTickets() {

        List<Ticket> lista = dao.listarTicketsTecnico(tecnico);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Título");
        model.addColumn("Descripción");
        model.addColumn("Estado");
        model.addColumn("Creado por");
        model.addColumn("Asignado a");
        model.addColumn("Fecha");

        for (Ticket t : lista) {
            model.addRow(new Object[]{
                    t.getId(),
                    t.getTitulo(),
                    t.getDescripcion(),
                    t.getEstado(),
                    t.getCreadoPor(),
                    t.getTecnicoAsignado(),
                    t.getFecha()
            });
        }

        tabla.setModel(model);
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
                    "Ticket actualizado a: " + nuevoEstado);
            cargarTickets();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar el ticket");
        }
    }

}