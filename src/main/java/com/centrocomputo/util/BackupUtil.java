package com.centrocomputo.util;

import java.io.*;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BackupUtil {

    public static boolean realizarBackup(String rutaOrigen, String rutaDestino) {
        try {
            File origen = new File(rutaOrigen);
            if (!origen.exists()) {
                System.out.println("No existe el archivo o directorio origen.");
                return false;
            }

            String fecha = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File destino = new File(rutaDestino + "/backup_" + fecha);

            if (origen.isDirectory()) {
                copiarDirectorio(origen.toPath(), destino.toPath());
            } else {
                copiarArchivo(origen.toPath(), destino.toPath());
            }

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void copiarArchivo(Path origen, Path destino) throws IOException {
        Files.createDirectories(destino.getParent());
        Files.copy(origen, destino, StandardCopyOption.REPLACE_EXISTING);
    }

    private static void copiarDirectorio(Path origen, Path destino) throws IOException {
        Files.walk(origen).forEach(ruta -> {
            try {
                Path destinoFinal = destino.resolve(origen.relativize(ruta));
                if (Files.isDirectory(ruta)) {
                    Files.createDirectories(destinoFinal);
                } else {
                    Files.copy(ruta, destinoFinal, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (Exception e) {
                System.out.println("Error copiando archivo: " + ruta);
            }
        });
    }
}