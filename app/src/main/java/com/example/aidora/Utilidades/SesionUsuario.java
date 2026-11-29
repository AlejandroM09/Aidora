package com.example.aidora.Utilidades;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import com.example.aidora.MainActivity;

public class SesionUsuario {
    private static final String PREFS = "aidora_sesion";
    private static final String CLAVE_ID = "id_usuario";
    public static final int SIN_SESION = -1;

    private SesionUsuario() { }

    public static void iniciar(Context c, int idUsuario) {
        prefs(c).edit().putInt(CLAVE_ID, idUsuario).apply();
    }

    public static int obtenerId(Context c) {
        return prefs(c).getInt(CLAVE_ID, SIN_SESION);
    }

    public static boolean hayUsuario(Context c) {
        return obtenerId(c) != SIN_SESION;
    }

    public static void cerrar(Context c) {
        prefs(c).edit().remove(CLAVE_ID).apply();
    }
    public static boolean requerir(Activity a) {
        if (hayUsuario(a)) return true;
        Intent i = new Intent(a, MainActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        a.startActivity(i);
        a.finish();
        return false;
    }

    private static SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

}
