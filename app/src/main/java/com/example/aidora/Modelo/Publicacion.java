package com.example.aidora.Modelo;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.util.Date;

public class Publicacion implements Parcelable {
    private String rs;
    private String nombre;
    private String lote;
    private String estado;
    private Date caducidad;
    private String puntoEntrega;
    private int idPublicacion;
    private int idUsuario;
    private int idSolicitud;
    private int idPunto;
    private int cantidad;
    private String imagen;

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

    protected Publicacion(Parcel in) {
        rs = in.readString();
        nombre = in.readString();
        lote = in.readString();
        estado = in.readString();
        long fecha = in.readLong();
        caducidad = (fecha == -1) ? null : new Date(fecha);
        puntoEntrega = in.readString();
        idPublicacion = in.readInt();
        idUsuario = in.readInt();
        idSolicitud = in.readInt();
        idPunto = in.readInt();
        cantidad = in.readInt();
        imagen = in.readString();
    }

    public static final Creator<Publicacion> CREATOR = new Creator<Publicacion>() {
        @Override
        public Publicacion createFromParcel(Parcel in) {
            return new Publicacion(in);
        }

        @Override
        public Publicacion[] newArray(int size) {
            return new Publicacion[size];
        }
    };

    public String getRs() {
        return rs;
    }

    public void setRs(String rs) {
        this.rs = rs;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getEstado() {
        return estado;
    }
    public Date getCaducidad(){ return caducidad; }

    public void setCaducidad(Date caducidad) {
        this.caducidad = caducidad;
    }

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

    public int getIdPublicacion() {
        return idPublicacion;
    }

    public void setIdPublicacion(int idPublicacion) {
        this.idPublicacion = idPublicacion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public int getIdPunto() {
        return idPunto;
    }

    public void setIdPunto(int idPunto) {
        this.idPunto = idPunto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(rs);
        dest.writeString(nombre);
        dest.writeString(lote);
        dest.writeString(estado);
        dest.writeLong(caducidad == null ? -1 : caducidad.getTime());
        dest.writeString(puntoEntrega);
        dest.writeInt(idPublicacion);
        dest.writeInt(idUsuario);
        dest.writeInt(idSolicitud);
        dest.writeInt(idPunto);
        dest.writeInt(cantidad);
        dest.writeString(imagen);
    }
}