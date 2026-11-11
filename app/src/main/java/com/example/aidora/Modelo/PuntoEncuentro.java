package com.example.aidora.Modelo;

public class PuntoEncuentro {
    private final String nombre;
    private final String direccion;

    public PuntoEncuentro(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
}
