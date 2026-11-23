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

        String sql = "INSERT INTO usuario " + "(nombre, apellido, email, contrasena, activo) " + "VALUES (?,?,?,?,?)";

        SQLiteStatement stmtregistrar = db.compileStatement(sql);

        stmtregistrar.bindString(1, usuario.getNombre());
        stmtregistrar.bindString(2, usuario.getApellido());
        stmtregistrar.bindString(3, usuario.getEmail());
        stmtregistrar.bindString(4, usuario.getContrasena());

        stmtregistrar.bindLong(5, usuario.isActivo() ? 1 : 0);

        long idUsuario = stmtregistrar.executeInsert();

        stmtregistrar.close();

        return idUsuario;
    }

    public Usuario iniciarSesion(String email, String contrasena){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String sql = "SELECT * " + "FROM usuario " + "WHERE email = ? " + "AND contrasena = ? " + "AND activo = 1";

        Cursor cursor = db.rawQuery(sql, new String[]{email, contrasena});

        Usuario usuario = null;

        if(cursor.moveToFirst()){
            usuario = new Usuario(
                    cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                    cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                    cursor.getString(cursor.getColumnIndexOrThrow("email")),
                    cursor.getString(cursor.getColumnIndexOrThrow("constrasena")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("activo")) == 1
            );

            usuario.setIdUsuario(cursor.getInt((cursor.getColumnIndexOrThrow("id_usuario"))));
        }

        cursor.close();

        return usuario;
    }

    public Usuario obtenerUsuarioPorId(int idUsuario){

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor= db.rawQuery("SELECT * FROM usuario WHERE id_usuario = ?", new String[]{String.valueOf(idUsuario)});

        Usuario usuario = null;

        if(cursor.moveToFirst()){
             usuario = new Usuario(
                     cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                     cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                     cursor.getString(cursor.getColumnIndexOrThrow("email")),
                     cursor.getString(cursor.getColumnIndexOrThrow("contrasena")),
                     cursor.getInt(cursor.getColumnIndexOrThrow("acitvo")) == 1
             );

             usuario.setIdUsuario(cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")));
        }

        cursor.close();

        return usuario;
    }

    public List<Usuario> obtenerTodos() {

        List<Usuario> lista = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM usuario", null);

        while(cursor.moveToNext()) {
            Usuario usuario = new Usuario(
                    cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                    cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                    cursor.getString(cursor.getColumnIndexOrThrow("email")),
                    cursor.getString(cursor.getColumnIndexOrThrow("contrasena")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("activo")) == 1
                    );

            usuario.setIdUsuario(cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")));
            lista.add(usuario);
        }

        cursor.close();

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
}
