package com.example.aidora.Modelo;

import java.util.Date;

public class Publicacion {
    private String rs;
    private String nombre;
    private String lote;
    private String estado;
    private Date caduacidad;

    public Publicacion(String rs, String nombre, String lote, String estado) {
        this.rs = rs;
        this.nombre = nombre;
        this.lote = lote;
        this.estado = estado;
    }
    public String getRs() {
        return rs;
    }
    public String getNombre() {
        return nombre;
    }
    public String getLote() {
        return lote;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}