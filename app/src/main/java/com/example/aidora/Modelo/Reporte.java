package com.example.aidora.Modelo;

public class Reporte {
    private int idReporte;
    private int idPublicacion;
    private int idUsuario;
    private String motivo;
    private String evidencia;

    public Reporte(int idPublicacion, int idUsuario, String motivo, String evidencia) {
        this.idPublicacion = idPublicacion;
        this.idUsuario = idUsuario;
        this.motivo = motivo;
        this.evidencia = evidencia;
    }

    public int getIdPublicacion() {
        return idPublicacion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getEvidencia() {
        return evidencia;
    }

    public int getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(int idReporte) {
        this.idReporte = idReporte;
    }
}
