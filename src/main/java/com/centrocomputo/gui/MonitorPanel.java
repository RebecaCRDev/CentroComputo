package com.centrocomputo.gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.util.Timer;
import java.util.TimerTask;

public class MonitorPanel extends JPanel {

    private JLabel cpuLabel;
    private JLabel ramLabel;
    private JLabel diskLabel;

    private OperatingSystemMXBean osBean;

    private boolean cpuAlertShown = false;
    private boolean ramAlertShown = false;
    private boolean diskAlertShown = false;

    public MonitorPanel() {
        setLayout(new GridLayout(3, 1, 10, 10));

        cpuLabel = new JLabel("CPU: Cargando...");
        ramLabel = new JLabel("RAM: Cargando...");
        diskLabel = new JLabel("DISCO: Cargando...");

        cpuLabel.setFont(new Font("Arial", Font.BOLD, 18));
        ramLabel.setFont(new Font("Arial", Font.BOLD, 18));
        diskLabel.setFont(new Font("Arial", Font.BOLD, 18));

        add(cpuLabel);
        add(ramLabel);
        add(diskLabel);

        osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

        iniciarMonitor();
    }

    private void iniciarMonitor() {
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                actualizarLecturas();
            }
        }, 0, 1000); // Actualiza cada 1 segundo
    }

    private void actualizarLecturas() {

        // CPU
        double cpu = osBean.getSystemCpuLoad() * 100;

        // RAM
        long totalRam = osBean.getTotalMemorySize();
        long freeRam = osBean.getFreeMemorySize();
        long usedRam = totalRam - freeRam;
        double ramPercent = (100.0 * usedRam) / totalRam;

        // DISCO
        File disk = new File("C:");
        long totalDisk = disk.getTotalSpace();
        long freeDisk = disk.getFreeSpace();
        double diskPercent = (100.0 * (totalDisk - freeDisk)) / totalDisk;

        // ALERTAS
        if (cpu > 90 && !cpuAlertShown) {
            cpuAlertShown = true;
            JOptionPane.showMessageDialog(this, "ALERTA: CPU supera el 90%");
        }

        if (ramPercent > 90 && !ramAlertShown) {
            ramAlertShown = true;
            JOptionPane.showMessageDialog(this, "ALERTA: RAM supera el 90%");
        }

        if (diskPercent > 90 && !diskAlertShown) {
            diskAlertShown = true;
            JOptionPane.showMessageDialog(this, "ALERTA: DISCO supera el 90%");
        }

        // ACTUALIZAR TEXTO Y COLORES
        SwingUtilities.invokeLater(() -> {
            cpuLabel.setText(String.format("CPU: %.2f%%", cpu));
            cpuLabel.setForeground(cpu > 90 ? Color.RED : Color.BLACK);

            ramLabel.setText(String.format("RAM: %.2f%%", ramPercent));
            ramLabel.setForeground(ramPercent > 90 ? Color.RED : Color.BLACK);

            diskLabel.setText(String.format("DISCO: %.2f%%", diskPercent));
            diskLabel.setForeground(diskPercent > 90 ? Color.RED : Color.BLACK);
        });
    }
}