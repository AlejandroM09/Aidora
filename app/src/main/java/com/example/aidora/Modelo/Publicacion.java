package com.example.aidora.Modelo;

import java.util.Date;

public class Publicacion {
    private String rs;
    private String nombre;
    private String lote;
    private String estado;
    private Date caducidad;
    private String puntoEntrega;

    public static final String ESTADO_DISPONIBLE="Disponible";
    public static final String ESTADO_SOLICITADO="Solicitado";
    public static final String ESTADO_PROCESO="En proceso";
    public static final String ESTADO_ENTREGADO="Entregado";


    public Publicacion(String rs, String nombre, String lote, String estado, Date caducidad) {
        this.rs = rs;
        this.nombre = nombre;
        this.lote = lote;
        this.estado = estado;
        this.caducidad = caducidad;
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
    public Date getCaducidad(){ return caducidad; }
    public String getPuntoEntrega(){ return puntoEntrega; }

    public void setPuntoEntrega(String puntoEntrega) {
        this.puntoEntrega = puntoEntrega;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean estaPendiente(){
        return ESTADO_DISPONIBLE.equals(estado)||ESTADO_SOLICITADO.equals(estado);
    }

    public boolean estaEnProceso(){
        return ESTADO_PROCESO.equals(estado);
    }

    public boolean estaEntregada(){
        return ESTADO_ENTREGADO.equals(estado);
    }

    public boolean estaSolicitada() {
        return ESTADO_SOLICITADO.equals(estado);
    }
}