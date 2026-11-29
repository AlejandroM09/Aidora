package com.example.aidora.Utilidades;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class Fechas {
    public static String pantallaAIso(String texto) {
        SimpleDateFormat pantalla = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        pantalla.setLenient(false);
        SimpleDateFormat iso = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        try {
            Date d = pantalla.parse(texto.trim());
            return d == null ? null : iso.format(d);
        } catch (ParseException e) {
            return null;
        }
    }

    public static String isoAPantalla(String iso) {
        if (iso == null) return "";
        SimpleDateFormat entrada = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        entrada.setLenient(false);
        SimpleDateFormat salida = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        try {
            Date d = entrada.parse(iso);
            return d == null ? iso : salida.format(d);
        } catch (ParseException e) {
            return iso;
        }
    }

    public static String formatear(Date fecha) {
        if (fecha == null) return "";
        SimpleDateFormat salida = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        salida.setTimeZone(TimeZone.getDefault());
        return salida.format(fecha);
    }

}
