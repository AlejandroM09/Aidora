package com.example.aidora.Modelo;

public class Ayudante {
    private int idAyudante;
    private int idUsuario;
    private String nombre;
    private String parentesco;

    public Ayudante(int idUsuario, String nombre, String parentesco) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.parentesco = parentesco;
    }

    public int getIdAyudante() {
        return idAyudante;
    }

    public void setIdAyudante(int idAyudante) {
        this.idAyudante = idAyudante;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }
}