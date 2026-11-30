package com.example.aidora.Modelo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PuntoEntregaDAO {
    private final AidoraDbHelper dbHelper;

    private static final String[] COLUMNAS = {"id_punto", "nombre_punto", "direccion", "tipo"};

    public PuntoEntregaDAO(Context context) {
        this.dbHelper = new AidoraDbHelper(context);
    }

    private PuntoEntrega leerPunto(Cursor cursor) {
        return new PuntoEntrega(
                cursor.getInt(cursor.getColumnIndexOrThrow("id_punto")),
                cursor.getString(cursor.getColumnIndexOrThrow("nombre_punto")),
                cursor.getString(cursor.getColumnIndexOrThrow("direccion")),
                cursor.getString(cursor.getColumnIndexOrThrow("tipo")));
    }

    public List<PuntoEntrega> obtenerTodoLosPuntosActivos() {
        List<PuntoEntrega> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("punto_entrega", COLUMNAS,
                "activo = ?", new String[]{"1"},
                null, null, "nombre_punto ASC");
        try {
            while (cursor.moveToNext()) {
                lista.add(leerPunto(cursor));
            }
        } finally {
            cursor.close();
        }
        return lista;
    }

    public PuntoEntrega obtenerPorId(int idPunto) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("punto_entrega", COLUMNAS,
                "id_punto = ?", new String[]{String.valueOf(idPunto)},
                null, null, null);
        try {
            return cursor.moveToFirst() ? leerPunto(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public PuntoEntrega obtenerPorNombre(String nombre) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("punto_entrega", COLUMNAS,
                "LOWER(nombre_punto) = LOWER(?) AND activo = ?", new String[]{nombre, "1"},
                null, null, null);
        try {
            return cursor.moveToFirst() ? leerPunto(cursor) : null;
        } finally {
            cursor.close();
        }
    }

    public List<PuntoEntrega> obtenerPorTipo(String tipo) {
        List<PuntoEntrega> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("punto_entrega", COLUMNAS,
                "tipo = ? AND activo = ?", new String[]{tipo, "1"},
                null, null, "nombre_punto ASC");
        try {
            while (cursor.moveToNext()) {
                lista.add(leerPunto(cursor));
            }
        } finally {
            cursor.close();
        }
        return lista;
    }

    public void cerrar() {
        dbHelper.close();
    }
}