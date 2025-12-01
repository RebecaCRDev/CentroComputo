package com.centrocomputo.util;

import java.io.*;
import java.util.Properties;

public class ConfigManager {

    private static final String CONFIG_FILE = "config.properties";
    private static Properties props = new Properties();

    // CARGAR CONFIGURACIÓN
    public static void cargar() {
        try (InputStream is = ConfigManager.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (is != null) {
                props.load(is);
            } else {
                System.out.println("No se encontró config.properties");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // OBTENER VALOR
    public static String get(String clave) {
        return props.getProperty(clave);
    }

    // CAMBIAR VALOR Y GUARDARLO EN DISCO
    public static void set(String clave, String valor) {
        props.setProperty(clave, valor);
        guardar();
    }

    // GUARDAR CONFIGURACIÓN ACTUALIZADA
    private static void guardar() {
        try {
            FileOutputStream fos = new FileOutputStream(
                    new File("src/main/resources/config.properties")
            );
            props.store(fos, "Configuración del sistema");
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}