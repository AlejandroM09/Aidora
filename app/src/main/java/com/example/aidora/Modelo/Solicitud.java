package com.example.aidora.Modelo;

public class Solicitud {
    private int idSolicitud;
    private int idUsuario;
    private int idPublicacion;
    private String estado;
    private String fechaEntrega;
    private String horaEntrega;
    private int calificacion;
    private Usuario solicitante;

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


    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setIdPublicacion(int idPublicacion) {
        this.idPublicacion = idPublicacion;
    }
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }
    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getHoraEntrega() {
        return horaEntrega;
    }
    public void setHoraEntrega(String horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    public int getCalificacion() {
        return calificacion;
    }
    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }
    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }

}
