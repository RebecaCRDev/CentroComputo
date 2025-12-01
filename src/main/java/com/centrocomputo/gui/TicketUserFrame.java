package com.centrocomputo.gui;

import com.centrocomputo.dao.TicketDAO;
import com.centrocomputo.model.Ticket;
import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TicketUserFrame extends JFrame {

    private String usuario;
    private TicketDAO dao = new TicketDAO();
    private JTable tabla;

    public TicketUserFrame(String usuario) {

        this.usuario = usuario;

        UIStyle.applyGlobalStyle();

        setTitle("Mis Tickets - Usuario: " + usuario);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelCrear = new JPanel(new GridBagLayout());
        panelCrear.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblTitulo = new JLabel("Título:");
        JTextField tfTitulo = new JTextField(20);

        JLabel lblDesc = new JLabel("Descripción:");
        JTextArea tfDescripcion = new JTextArea(3, 20);
        tfDescripcion.setLineWrap(true);
        tfDescripcion.setWrapStyleWord(true);
        JScrollPane scrollDesc = new JScrollPane(tfDescripcion);

        JButton btnCrear = UIStyle.createStyledButton("Crear Ticket");

        gbc.gridx = 0; gbc.gridy = 0;
        panelCrear.add(lblTitulo, gbc);

        gbc.gridx = 1;
        panelCrear.add(tfTitulo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelCrear.add(lblDesc, gbc);

        gbc.gridx = 1;
        panelCrear.add(scrollDesc, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        panelCrear.add(btnCrear, gbc);

        add(panelCrear, BorderLayout.NORTH);

        tabla = new JTable();
        cargarTickets();

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnCrear.addActionListener(e -> {

            String titulo = tfTitulo.getText().trim();
            String descripcion = tfDescripcion.getText().trim();

            if (titulo.isEmpty() || descripcion.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe completar todos los campos");
                return;
            }

            boolean ok = dao.crearTicket(titulo, descripcion, usuario);

            if (ok) {
                JOptionPane.showMessageDialog(this, "Ticket creado");
                tfTitulo.setText("");
                tfDescripcion.setText("");
                cargarTickets();
            } else {
                JOptionPane.showMessageDialog(this, "Error al crear ticket");
            }
        });

        setVisible(true);
    }

    private void cargarTickets() {

        List<Ticket> lista = dao.listarTicketsUsuario(usuario);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Título");
        model.addColumn("Estado");
        model.addColumn("Técnico");
        model.addColumn("Fecha");

        for (Ticket t : lista) {
            model.addRow(new Object[]{
                    t.getId(),
                    t.getTitulo(),
                    t.getEstado(),
                    t.getTecnicoAsignado(),
                    t.getFecha()
            });
        }

        tabla.setModel(model);
    }
}
