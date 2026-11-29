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

        public int getIdAyudante() { return idAyudante; }
        public void setIdAyudante(int idAyudante) { this.idAyudante = idAyudante; }
        public int getIdUsuario() { return idUsuario; }
        public String getNombre() { return nombre; }
        public String getParentesco() { return parentesco; }
}

