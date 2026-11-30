package com.example.aidora.Modelo;

public class PuntoEntrega {
    private int idPunto;
    private String nombrePunto;
    private String direccion;
    private String tipo;

    public PuntoEntrega(int idPunto, String nombrePunto, String direccion, String tipo) {
        this.idPunto = idPunto;
        this.nombrePunto = nombrePunto;
        this.direccion = direccion;
        this.tipo = tipo;
    }

    public int getIdPunto() {
        return idPunto;
    }

    public void setIdPunto(int idPunto) {
        this.idPunto = idPunto;
    }

    public String getNombrePunto() {
        return nombrePunto;
    }

    public void setNombrePunto(String nombrePunto) {
        this.nombrePunto = nombrePunto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}