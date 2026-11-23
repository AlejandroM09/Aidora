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

        public String getNombrePunto() {
            return nombrePunto;
        }

        public String getDireccion() {
            return direccion;
        }

        public String getTipo() {
            return tipo;
        }
}
