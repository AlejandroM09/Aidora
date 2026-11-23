package com.example.aidora.Modelo;

public class Solicitud {
    private int idSolicitud;
    private int idUsuario;
    private int idPublicacion;
    private String estado;

    public static final String ESTADO_PENDIENTE = "Pendiente";
    public static final String ESTADO_ACEPTADA = "Aceptada";
    public static final String ESTADO_RECHAZADA = "Rechazada";
    public static final String ESTADO_COMPLETADA = "Completada";

    public Solicitud(int idUsuario, int idPublicacion, String estado) {
        this.idUsuario = idUsuario;
        this.idPublicacion = idPublicacion;
        this.estado = estado;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public int getIdPublicacion() {
        return idPublicacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
