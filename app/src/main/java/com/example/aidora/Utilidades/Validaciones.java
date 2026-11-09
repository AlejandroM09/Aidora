package com.example.aidora.Utilidades;

import android.content.Context;
import android.widget.EditText;

import com.example.aidora.R;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validaciones {

    private static final Pattern PATRON_NOMBRE  = Pattern.compile("^[\\p{L} ]{3,60}$");
    private static final Pattern PATRON_USUARIO = Pattern.compile("^[A-Za-z0-9_]{4,20}$");
    private static final Pattern PATRON_NOMBRE_MEDICAMENTO = Pattern.compile("^[\\p{L}0-9 .\\-/%]{2,60}$");
    private static final Pattern PATRON_LOTE=Pattern.compile("^[A-Za-z0-9\\-]{3,20}$");

    private static final String RS_SUFIJO = "[ ,]*SSA(?: ?(?:VI|IV|V))?";
    private static final Pattern PATRON_RS = Pattern.compile(
            "^(?:\\d{1,6}[A-Z]\\d{2}(?:\\d{2})?(?:" + RS_SUFIJO + ")?"
                    + "|\\d{4,6}" + RS_SUFIJO + ")$",
            Pattern.CASE_INSENSITIVE);
    private static final Pattern PATRON_FRACCION = Pattern.compile("SSA ?(VI|IV|V|III|II|I)$", Pattern.CASE_INSENSITIVE);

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
    public static boolean validarNombreMedicamento(Context c,EditText et){
        if (!validarObligatorio(c,et))return false;
        if (!PATRON_NOMBRE_MEDICAMENTO.matcher(texto(et)).matches()){
            return error(c,et,R.string.msg_nombre_medicamento_invalido);
        }
        return true;
    }

    public static boolean validarLote(Context c,EditText et){
        if (!validarObligatorio(c,et))return false;
        if (!PATRON_LOTE.matcher(texto(et)).matches()){
            return error(c,et,R.string.msg_lote_invalido);
        }
        return true;
    }

    public static boolean validarRS(Context c,EditText et){
        if (!validarObligatorio(c,et))return false;
        String rs =texto(et);
        if (!PATRON_RS.matcher(rs).matches()){
            return error(c,et,R.string.msg_rs_invalido);
        }
        Matcher m=PATRON_FRACCION.matcher(rs);
        if (m.find()){
            String fraccion=m.group(1).toUpperCase(Locale.ROOT);
            if (fraccion.equals("I")||fraccion.equals("II")||fraccion.equals("III")){
                return error(c,et,R.string.msg_rs_no_publicable);
            }
        }
        return true;
    }
}

