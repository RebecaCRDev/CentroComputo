package com.centrocomputo.gui;

import com.centrocomputo.util.UIStyle;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BackupFrame extends JFrame {

    private static final String BACKUP_DIR = "C:\\centrocomputo_backups";

    public BackupFrame() {

        UIStyle.applyGlobalStyle();

        setTitle("Sistema de Backups");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        JButton btnSeleccionar = UIStyle.createStyledButton("Seleccionar carpeta manual");
        JButton btnBackupProyecto = UIStyle.createStyledButton("Backup carpeta del proyecto");
        JButton btnBackupBD = UIStyle.createStyledButton("Backup Base de Datos");
        JButton btnAbrirCarpeta = UIStyle.createStyledButton("Abrir carpeta de backups");

        add(btnSeleccionar);
        add(btnBackupProyecto);
        add(btnBackupBD);
        add(btnAbrirCarpeta);

        btnSeleccionar.addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File carpeta = chooser.getSelectedFile();
                copiarCarpeta(carpeta.getAbsolutePath());
            }
        });

        btnBackupProyecto.addActionListener(e -> {

            String rutaProyecto = System.getProperty("user.dir");
            copiarCarpeta(rutaProyecto);
        });

        btnBackupBD.addActionListener(e -> backupBaseDeDatos());

        btnAbrirCarpeta.addActionListener(e -> {
            try {
                Desktop.getDesktop().open(new File(BACKUP_DIR));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "No se pudo abrir la carpeta de backups.");
            }
        });

        setVisible(true);
    }

    private void copiarCarpeta(String origen) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");

            String destino = BACKUP_DIR + "\\backup_" + sdf.format(new Date());

            Files.walkFileTree(Paths.get(origen), new SimpleFileVisitor<Path>() {

                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs)
                        throws IOException {

                    Path target = Paths.get(destino, dir.toString()
                            .substring(origen.length()));

                    if (!Files.exists(target)) {
                        Files.createDirectories(target);
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs)
                        throws IOException {

                    Path target = Paths.get(destino, file.toString()
                            .substring(origen.length()));

                    Files.copy(file, target, StandardCopyOption.REPLACE_EXISTING);
                    return FileVisitResult.CONTINUE;
                }
            });

            JOptionPane.showMessageDialog(this,
                    "Backup realizado correctamente:\n" + destino);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error durante el backup:\n" + e.getMessage());
        }
    }

    private void backupBaseDeDatos() {

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String archivo = BACKUP_DIR + "\\bd_centrocomputo_" + sdf.format(new Date()) + ".sql";

            String comando = "mysqldump -u root -p123456 centrocomputo -r \"" + archivo + "\"";

            Process proc = Runtime.getRuntime().exec(comando);
            int resultado = proc.waitFor();

            if (resultado == 0) {
                JOptionPane.showMessageDialog(this,
                        "Backup de base de datos generado con éxito:\n" + archivo);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al generar backup.\nAsegúrate de tener mysqldump en el PATH.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error ejecutando backup:\n" + e.getMessage());
        }
    }
}