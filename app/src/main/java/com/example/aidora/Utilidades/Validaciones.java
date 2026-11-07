package com.example.aidora.Utilidades;

import android.content.Context;
import android.widget.EditText;

import com.example.aidora.R;

import java.util.regex.Pattern;

public class Validaciones {

    private static final Pattern PATRON_NOMBRE  = Pattern.compile("^[\\p{L} ]{3,60}$");
    private static final Pattern PATRON_USUARIO = Pattern.compile("^[A-Za-z0-9_]{4,20}$");

    private static String texto(EditText et) {
        return et.getText().toString().trim();
    }
    private static boolean error(Context c, EditText et, int idMensaje, Object... args) {
        et.setError(c.getString(idMensaje, args));
        return false;
    }

    public static boolean validarObligatorio(Context c, EditText et) {
        if (texto(et).isEmpty()) {
            return error(c, et, R.string.msg_campo_obligatorio);
        }
        return true;
    }

    public static boolean validarNombreCompleto(Context c, EditText et) {
        if (!validarObligatorio(c, et)) return false;
        if (!PATRON_NOMBRE.matcher(texto(et)).matches()) {
            return error(c, et, R.string.msg_nombre_invalido);
        }
        return true;
    }
    public static boolean validarEdad(Context c, EditText et, int min, int max) {
        if (!validarObligatorio(c, et)) return false;
        try {
            int edad = Integer.parseInt(texto(et));
            if (edad < min || edad > max) {
                return error(c, et, R.string.msg_edad_invalida, min, max);
            }
        } catch (NumberFormatException e) {
            return error(c, et, R.string.msg_edad_invalida, min, max);
        }
        return true;
    }

    public static boolean validarUsuario(Context c, EditText et) {
        if (!validarObligatorio(c, et)) return false;
        if (!PATRON_USUARIO.matcher(texto(et)).matches()) {
            return error(c, et, R.string.msg_usuario_invalido);
        }
        return true;
    }

    public static boolean validarContraseña(Context c, EditText et) {
        String p = et.getText().toString();
        if (p.isEmpty()) {
            return error(c, et, R.string.msg_campo_obligatorio);
        }

        boolean tieneLetra = false;
        boolean tieneNumero = false;
        for (char ch : p.toCharArray()) {
            if (Character.isLetter(ch)) tieneLetra = true;
            else if (Character.isDigit(ch)) tieneNumero = true;
        }

        if (p.length() < 8 || !tieneLetra || !tieneNumero) {
            return error(c, et, R.string.msg_password_invalida);
        }
        return true;
    }
}

