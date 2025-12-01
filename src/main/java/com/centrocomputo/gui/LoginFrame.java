package com.centrocomputo.gui;

import com.centrocomputo.model.Usuario;
import com.centrocomputo.service.AuthService;
import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        // Aplicar estilo global
        UIStyle.applyGlobalStyle();

        setTitle("Inicio de Sesión - Centro de Cómputo");
        setSize(380, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // PANEL CENTRAL
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel lblUser = new JLabel("Usuario:");
        JTextField tfUser = new JTextField();

        JLabel lblPass = new JLabel("Contraseña:");
        JPasswordField tfPass = new JPasswordField();

        panel.add(lblUser);
        panel.add(tfUser);
        panel.add(lblPass);
        panel.add(tfPass);

        // PANEL INFERIOR → BOTÓN
        JPanel panelBoton = new JPanel();
        JButton btnLogin = UIStyle.createStyledButton("Iniciar Sesión");
        panelBoton.add(btnLogin);

        add(panel, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);

        // ACCIÓN LOGIN
        btnLogin.addActionListener(e -> {

            String username = tfUser.getText();
            String password = new String(tfPass.getPassword());

            AuthService auth = new AuthService();
            Usuario u = auth.autenticar(username, password);

            if (u == null) {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
                return;
            }

            // LOGIN EXITOSO → ABRIR DASHBOARD SEGÚN ROL
            switch (u.getRol()) {

                case "Administrador":
                    new AdminDashboard(u.getUsername()).setVisible(true);
                    break;

                case "Tecnico":
                    new TecnicoDashboard(u.getUsername()).setVisible(true);
                    break;

                default: // Usuario normal
                    new UsuarioDashboard(u.getUsername()).setVisible(true);
                    break;
            }

            dispose();
        });

        setVisible(true);
    }
}