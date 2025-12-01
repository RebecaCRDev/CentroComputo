package com.centrocomputo.gui;

import com.centrocomputo.dao.TicketDAO;

import javax.swing.*;
import java.awt.*;

public class CrearTicketFrame extends JFrame {

    private TicketDAO ticketDAO = new TicketDAO();

    public CrearTicketFrame(String usuario) {
        setTitle("Crear Ticket");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(4, 1));

        JTextField txtTitulo = new JTextField();
        JTextArea txtDescripcion = new JTextArea();
        JButton btnCrear = new JButton("Crear Ticket");

        add(new JLabel("Título:"));
        add(txtTitulo);

        add(new JLabel("Descripción:"));
        add(new JScrollPane(txtDescripcion));

        add(btnCrear);

        btnCrear.addActionListener(e -> {
            String titulo = txtTitulo.getText();
            String desc = txtDescripcion.getText();

            boolean ok = ticketDAO.crearTicket(titulo, desc, usuario);

            if (ok) {
                JOptionPane.showMessageDialog(this, "Ticket creado correctamente");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error creando ticket");
            }
        });

        setVisible(true);
    }
}