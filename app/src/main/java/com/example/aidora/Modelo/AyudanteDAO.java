package com.example.aidora.Modelo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

public class AyudanteDAO {

    private final AidoraDbHelper dbHelper;

    public AyudanteDAO(Context context) {
        this.dbHelper = new AidoraDbHelper(context);
    }

    public boolean guardar(Ayudante ayudante) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        db.beginTransaction();

        try {
            SQLiteStatement actualizar = db.compileStatement("UPDATE ayudante SET nombre = ?, parentesco = ? WHERE id_usuario = ?");
            actualizar.bindString(1, ayudante.getNombre());
            actualizar.bindString(2, ayudante.getParentesco());
            actualizar.bindLong(3, ayudante.getIdUsuario());
            int filas = actualizar.executeUpdateDelete();
            actualizar.close();

            if (filas == 0) {
                SQLiteStatement insertar = db.compileStatement("INSERT INTO ayudante (id_usuario, nombre, parentesco) VALUES (?, ?, ?)");
                insertar.bindLong(1, ayudante.getIdUsuario());
                insertar.bindString(2, ayudante.getNombre());
                insertar.bindString(3, ayudante.getParentesco());
                long id = insertar.executeInsert();
                insertar.close();
                if (id <= 0) return false;
            }

            db.setTransactionSuccessful();

            return true;
        } finally {
            db.endTransaction();
        }
    }

    public Ayudante obtenerPorUsuario(int idUsuario) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("ayudante",
                new String[]{"id_ayudante", "id_usuario", "nombre", "parentesco"},
                "id_usuario = ?", new String[]{String.valueOf(idUsuario)},
                null, null, null);

        Ayudante ayudante = null;
        try {
            if (cursor.moveToFirst()) {
                ayudante = new Ayudante(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("parentesco")));
                ayudante.setIdAyudante(cursor.getInt(cursor.getColumnIndexOrThrow("id_ayudante")));
            }
        } finally {
            cursor.close();
        }
        return ayudante;
    }

    public boolean eliminarPorUsuario(int idUsuario) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        return db.delete("ayudante", "id_usuario = ?", new String[]{String.valueOf(idUsuario)}) > 0;
    }

    public void cerrar() {
        dbHelper.close();
    }
}

