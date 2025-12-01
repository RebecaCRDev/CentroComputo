package com.centrocomputo.gui;

import com.centrocomputo.util.UIStyle;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.*;
import javax.swing.SwingConstants;
import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.util.Date;
import java.text.SimpleDateFormat;

public class ReportFrame extends JFrame {

    private JFreeChart chartCPU;
    private JFreeChart chartRAM;
    private JFreeChart chartDISK;

    public ReportFrame() {

        UIStyle.applyGlobalStyle();

        setTitle("Generación de Reportes del Sistema");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Reportes de Rendimiento del Sistema", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelGraficos = new JPanel(new GridLayout(1, 3));

        chartCPU = crearGraficoCPU();
        chartRAM = crearGraficoRAM();
        chartDISK = crearGraficoDisco();

        panelGraficos.add(new ChartPanel(chartCPU));
        panelGraficos.add(new ChartPanel(chartRAM));
        panelGraficos.add(new ChartPanel(chartDISK));

        add(panelGraficos, BorderLayout.CENTER);

        JButton btnPDF = UIStyle.createStyledButton("Exportar Reporte PDF");
        btnPDF.addActionListener(e -> generarPDF());

        JPanel panelBoton = new JPanel();
        panelBoton.add(btnPDF);
        add(panelBoton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JFreeChart crearGraficoCPU() {

        OperatingSystemMXBean os =
                (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

        double cpu = os.getCpuLoad() * 100;

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(cpu, "CPU", "Uso Actual");

        return ChartFactory.createBarChart(
                "Uso de CPU",
                "Recurso",
                "Porcentaje",
                dataset
        );
    }

    private JFreeChart crearGraficoRAM() {

        OperatingSystemMXBean os =
                (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

        long total = os.getTotalMemorySize();
        long libre = os.getFreeMemorySize();
        double usado = ((double)(total - libre) / total) * 100;

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(usado, "RAM", "Uso Actual");

        return ChartFactory.createBarChart(
                "Uso de RAM",
                "Recurso",
                "Porcentaje",
                dataset
        );
    }

    private JFreeChart crearGraficoDisco() {

        File disco = new File("C:");
        long total = disco.getTotalSpace();
        long libre = disco.getFreeSpace();
        double usado = ((double)(total - libre) / total) * 100;

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(usado, "Disco", "Uso Actual");

        return ChartFactory.createBarChart(
                "Uso de Disco",
                "Recurso",
                "Porcentaje",
                dataset
        );
    }

    private void generarPDF() {

        try {
            String fecha = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String nombre = "C:\\centrocomputo_backups\\reporte_" + fecha + ".pdf";

            Document doc = new Document();
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(nombre));
            doc.open();

            com.itextpdf.text.Font fontTitulo =
                    new com.itextpdf.text.Font(
                            com.itextpdf.text.Font.FontFamily.HELVETICA,
                            20,
                            com.itextpdf.text.Font.BOLD
                    );

            Paragraph p = new Paragraph("Reporte de Rendimiento del Sistema\n\n", fontTitulo);
            p.setAlignment(Element.ALIGN_CENTER);
            doc.add(p);

            // FECHA
            doc.add(new Paragraph("Generado: " + new Date() + "\n\n"));

            // GRÁFICOS COMO IMÁGENES
            insertarGraficoEnPDF(writer, doc, chartCPU);
            insertarGraficoEnPDF(writer, doc, chartRAM);
            insertarGraficoEnPDF(writer, doc, chartDISK);

            doc.close();

            JOptionPane.showMessageDialog(this, "PDF generado:\n" + nombre);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error generando PDF");
            e.printStackTrace();
        }
    }

    private void insertarGraficoEnPDF(PdfWriter writer, Document doc, JFreeChart chart) {
        try {
            com.itextpdf.text.Image img =
                    com.itextpdf.text.Image.getInstance(
                            chart.createBufferedImage(500, 300),
                            null
                    );

            img.scalePercent(70);
            doc.add(img);
            doc.add(new Paragraph("\n"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}