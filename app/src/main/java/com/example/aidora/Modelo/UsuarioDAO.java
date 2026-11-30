package com.example.aidora.Modelo;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private final AidoraDbHelper dbHelper;

    public UsuarioDAO(Context context){
        this.dbHelper = new AidoraDbHelper(context);
    }

    public long registrarUsuario(Usuario usuario){

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        String sql = "INSERT INTO usuario " + "(nombre, apellido, email, edad, contrasena, activo) " + "VALUES (?,?,?,?,?,?)";

        SQLiteStatement stmtregistrar = db.compileStatement(sql);

        stmtregistrar.bindString(1, usuario.getNombre());
        stmtregistrar.bindString(2, usuario.getApellido());
        stmtregistrar.bindString(3, usuario.getEmail());
        stmtregistrar.bindLong(4,usuario.getEdad());
        stmtregistrar.bindString(5, usuario.getContrasena());

        stmtregistrar.bindLong(6, usuario.isActivo() ? 1 : 0);

        long idUsuario = stmtregistrar.executeInsert();

        stmtregistrar.close();

        return idUsuario;
    }

    private static final String[] COLUMNAS_USUARIO = {
            "id_usuario", "nombre", "apellido", "email", "edad", "contrasena", "activo"};

    private Usuario leerUsuario(Cursor cursor) {
        Usuario usuario = new Usuario(
                cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                cursor.getString(cursor.getColumnIndexOrThrow("email")),
                cursor.getInt(cursor.getColumnIndexOrThrow("edad")),
                cursor.getString(cursor.getColumnIndexOrThrow("contrasena")));
        usuario.setActivo(cursor.getInt(cursor.getColumnIndexOrThrow("activo")) == 1);
        usuario.setIdUsuario(cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")));
        return usuario;
    }

    public Usuario iniciarSesion(String email, String contrasena){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("usuario", COLUMNAS_USUARIO,
                "LOWER(email) = LOWER(?) AND contrasena = ? AND activo = ?",
                new String[]{email, contrasena, "1"},
                null, null, null);
        try {
            return cursor.moveToFirst() ? leerUsuario(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public Usuario obtenerUsuarioPorId(int idUsuario){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("usuario", COLUMNAS_USUARIO,
                "id_usuario = ?", new String[]{String.valueOf(idUsuario)},
                null, null, null);
        try {
            return cursor.moveToFirst() ? leerUsuario(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public List<Usuario> obtenerTodos() {
        List<Usuario> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("usuario", COLUMNAS_USUARIO,
                null, null, null, null, "apellido ASC, nombre ASC");
        try {
            while (cursor.moveToNext()) {
                lista.add(leerUsuario(cursor));
            }
        } finally {
            cursor.close();
        }
        return lista;
    }

    public boolean desactivarUsuario(int idUsuario){

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        SQLiteStatement stmtDesactivar = db.compileStatement("UPDATE usuario " + "SET activo = 0 " + "WHERE id_usuario = ?");

        stmtDesactivar.bindLong(1, idUsuario);

        int filas = stmtDesactivar.executeUpdateDelete();

        stmtDesactivar.close();

        return filas > 0;
    }

    public boolean activar(int idUsuario) {

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        SQLiteStatement stmtActivar = db.compileStatement("UPDATE usuario " + "SET activo = 1 " + "WHERE id_usuario = ?");

        stmtActivar.bindLong(1, idUsuario);

        int filas = stmtActivar.executeUpdateDelete();

        stmtActivar.close();

        return filas > 0;
    }

    public boolean eliminar(int idUsuario) {

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        int filas = db.delete("usuario", "id_usuario=?", new String[]{String.valueOf(idUsuario)});

        return filas > 0;
    }

    public void cerrar() {
        dbHelper.close();
    }

    public boolean existeUsuario(String email){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("usuario", new String[]{"id_usuario"},
                "LOWER(email) = LOWER(?)", new String[]{email},
                null, null, null);
        try {
            return cursor.moveToFirst();
        } finally {
            cursor.close();
        }
    }

    public boolean actualizarCredenciales(int idUsuario, String nuevoEmail, String nuevaContrasena){

        if (nuevoEmail == null && nuevaContrasena == null) {return true;}

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        db.beginTransaction();

        try {
            if (nuevoEmail != null) {
                SQLiteStatement stmtEmail = db.compileStatement("UPDATE usuario " + "SET email = ? " + "WHERE id_usuario = ?");

                stmtEmail.bindString(1, nuevoEmail);
                stmtEmail.bindLong(2, idUsuario);

                int filas = stmtEmail.executeUpdateDelete();

                stmtEmail.close();

                if (filas == 0) {return false;}
            }

            if (nuevaContrasena != null) {
                SQLiteStatement stmtContrasena = db.compileStatement("UPDATE usuario " + "SET contrasena = ? " + "WHERE id_usuario = ?");

                stmtContrasena.bindString(1, nuevaContrasena);
                stmtContrasena.bindLong(2, idUsuario);

                int filas = stmtContrasena.executeUpdateDelete();

                stmtContrasena.close();

                if (filas == 0) {return false;}
            }

            db.setTransactionSuccessful();

            return true;
        } finally {
            db.endTransaction();
        }
    }

    public int contarEntregadas(int idUsuario){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("encabezado_pub", new String[]{"id_pub"},
                "id_usuario = ? AND estado = ?",
                new String[]{String.valueOf(idUsuario), "Entregado"},
                null, null, null);
        try {
            return cursor.getCount();
        } finally {
            cursor.close();
        }
    }

    public boolean existeUsuarioExcepto(String email, int idUsuario){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("usuario", new String[]{"id_usuario"},
                "LOWER(email) = LOWER(?) AND id_usuario <> ?",
                new String[]{email, String.valueOf(idUsuario)},
                null, null, null);
        try {
            return cursor.moveToFirst();
        } finally {
            cursor.close();
        }
    }

    public int contarRecibidas(int idUsuario){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("solicitud", new String[]{"id_solicitud"},
                "id_usuario = ? AND estado = ?",
                new String[]{String.valueOf(idUsuario), Solicitud.ESTADO_COMPLETADA},
                null, null, null);
        try {
            return cursor.getCount();
        } finally {
            cursor.close();
        }
    }

}
