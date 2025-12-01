package com.centrocomputo.model;

import java.sql.Timestamp;

public class Ticket {

    private int id;
    private String titulo;
    private String descripcion;
    private String estado;
    private String creadoPor;
    private String asignadoA;
    private Timestamp fecha;

    public Ticket(int id, String titulo, String descripcion, String estado,
                  String creadoPor, String asignadoA, Timestamp fecha) {

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.creadoPor = creadoPor;
        this.asignadoA = asignadoA;
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getEstado() { return estado; }
    public String getCreadoPor() { return creadoPor; }
    public String getTecnicoAsignado() { return asignadoA; }
    public Timestamp getFecha() { return fecha; }
}