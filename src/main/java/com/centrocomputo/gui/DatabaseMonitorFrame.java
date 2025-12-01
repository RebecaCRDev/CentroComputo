package com.centrocomputo.gui;

import com.centrocomputo.util.DBConnection;
import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DatabaseMonitorFrame extends JFrame {

    private JLabel lblEstado;
    private JLabel lblTiempo;
    private JLabel lblConexiones;

    private JTextArea txtConsulta;
    private JTable tablaResultados;

    public DatabaseMonitorFrame() {

        UIStyle.applyGlobalStyle();

        setTitle("Monitorización Base de Datos");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelTop = new JPanel(new GridLayout(1, 3, 10, 10));
        panelTop.setBorder(new EmptyBorder(10, 10, 10, 10));

        lblEstado = crearTarjeta("Estado BD", "Desconocido", Color.GRAY);
        lblTiempo = crearTarjeta("Tiempo Respuesta", "-- ms", Color.GRAY);
        lblConexiones = crearTarjeta("Conexiones Activas", "--", Color.GRAY);

        panelTop.add(lblEstado);
        panelTop.add(lblTiempo);
        panelTop.add(lblConexiones);

        add(panelTop, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new BorderLayout(5, 5));
        panelCentro.setBorder(new EmptyBorder(10, 10, 10, 10));

        txtConsulta = new JTextArea("SELECT * FROM usuarios;");
        txtConsulta.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtConsulta.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));

        panelCentro.add(new JScrollPane(txtConsulta), BorderLayout.NORTH);

        tablaResultados = new JTable();
        panelCentro.add(new JScrollPane(tablaResultados), BorderLayout.CENTER);

        add(panelCentro, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnProbar = UIStyle.createStyledButton("Probar Conexión");
        JButton btnEjecutar = UIStyle.createStyledButton("Ejecutar Consulta");
        JButton btnBackupEstructura = UIStyle.createStyledButton("Backup Estructura");

        panelBotones.add(btnProbar);
        panelBotones.add(btnEjecutar);
        panelBotones.add(btnBackupEstructura);

        add(panelBotones, BorderLayout.SOUTH);

        btnProbar.addActionListener(e -> probarBD());
        btnEjecutar.addActionListener(e -> ejecutarConsulta());
        btnBackupEstructura.addActionListener(e -> backupEstructura());

        setVisible(true);
    }

    private JLabel crearTarjeta(String titulo, String valor, Color colorValor) {

        JLabel lbl = new JLabel("<html><center>" +
                "<b>" + titulo + "</b><br>" +
                "<span style='font-size:16px;color:" + toHex(colorValor) + "'>" +
                valor + "</span>" +
                "</center></html>");

        lbl.setOpaque(true);
        lbl.setBackground(Color.WHITE);
        lbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                new EmptyBorder(10, 10, 10, 10)
        ));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        return lbl;
    }

    private String toHex(Color c) {
        return "#" + Integer.toHexString(c.getRGB()).substring(2);
    }

    private void probarBD() {
        try {
            long inicio = System.currentTimeMillis();

            Connection conn = DBConnection.getConnection();
            if (conn == null) {
                lblEstado.setText("Estado BD: ERROR");
                lblEstado.setForeground(Color.RED);
                return;
            }

            long fin = System.currentTimeMillis();
            long tiempo = fin - inicio;

            lblEstado.setText("Estado BD: OK");
            lblEstado.setForeground(new Color(0, 150, 0));

            lblTiempo.setText("Tiempo: " + tiempo + " ms");

            // Conexiones activas
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SHOW STATUS LIKE 'Threads_connected'");
            if (rs.next()) {
                lblConexiones.setText("Conexiones: " + rs.getString("Value"));
            }

            conn.close();

        } catch (Exception e) {
            lblEstado.setText("Estado BD: ERROR");
            lblEstado.setForeground(Color.RED);
        }
    }

    private void ejecutarConsulta() {
        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            st.setQueryTimeout(2); // 2 segundos máximo

            ResultSet rs = st.executeQuery(txtConsulta.getText().trim());

            DefaultTableModel model = new DefaultTableModel();
            int cols = rs.getMetaData().getColumnCount();

            for (int i = 1; i <= cols; i++) {
                model.addColumn(rs.getMetaData().getColumnName(i));
            }

            while (rs.next()) {
                Object[] fila = new Object[cols];
                for (int i = 1; i <= cols; i++) {
                    fila[i - 1] = rs.getObject(i);
                }
                model.addRow(fila);
            }

            tablaResultados.setModel(model);
            conn.close();

        } catch (SQLTimeoutException e) {
            JOptionPane.showMessageDialog(this, "Tiempo excedido (2 segundos)");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en consulta SQL");
        }
    }

    private void backupEstructura() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String archivo = "C:\\centrocomputo_backups\\estructura_" + sdf.format(new Date()) + ".sql";

            String comando = "mysqldump -u root -p123456 --no-data centrocomputo -r \"" + archivo + "\"";

            Process proc = Runtime.getRuntime().exec(comando);
            int resultado = proc.waitFor();

            if (resultado == 0) {
                JOptionPane.showMessageDialog(this, "Estructura guardada en:\n" + archivo);
            } else {
                JOptionPane.showMessageDialog(this, "Error creando estructura.\nRevisa mysqldump.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en backup");
        }
    }
}