package com.example.aidora.Modelo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PuntoEntregaDAO {
    private final AidoraDbHelper dbHelper;

    public PuntoEntregaDAO(Context context) {
        this.dbHelper = new AidoraDbHelper(context);
    }

    public List<PuntoEntrega> obtenerTodoLosPuntosActivos() {

        List<PuntoEntrega> lista = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * " + "FROM punto_entrega " + "WHERE activo = 1", null);

        while (cursor.moveToNext()) {

            PuntoEntrega punto = new PuntoEntrega(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id_punto")),
                    cursor.getString(cursor.getColumnIndexOrThrow("nombre_punto")),
                    cursor.getString(cursor.getColumnIndexOrThrow("direccion")),
                    cursor.getString(cursor.getColumnIndexOrThrow("tipo"))
                    );

            lista.add(punto);
        }

        cursor.close();

        return lista;
    }

    public PuntoEntrega obtenerPorId(
            int idPunto
    ) {

        SQLiteDatabase db =
                dbHelper.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * " +
                                "FROM punto_entrega " +
                                "WHERE id_punto = ?",
                        new String[]{
                                String.valueOf(idPunto)
                        }
                );

        PuntoEntrega punto = null;

        if (cursor.moveToFirst()) {

            punto = new PuntoEntrega(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id_punto")),
                    cursor.getString(cursor.getColumnIndexOrThrow("nombre_punto")),
                    cursor.getString(cursor.getColumnIndexOrThrow("direccion")),
                    cursor.getString(cursor.getColumnIndexOrThrow("tipo"))
                    );
        }

        cursor.close();

        return punto;
    }

    public PuntoEntrega obtenerPorNombre(String nombre){

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM punto_entrega WHERE nombre_punto = ? AND  activo = 1", new String[]{nombre});

        PuntoEntrega punto = null;

        if(cursor.moveToFirst()){
            punto = new PuntoEntrega(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id_punto")),
                    cursor.getString(cursor.getColumnIndexOrThrow("nombre_punto")),
                    cursor.getString(cursor.getColumnIndexOrThrow("direccion")),
                    cursor.getString(cursor.getColumnIndexOrThrow("tipo"))
            );
        }
        cursor.close();

        return punto;
    }

    public List<PuntoEntrega> obtenerPorTipo(String tipo) {

        List<PuntoEntrega> lista = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * " + "FROM punto_entrega " + "WHERE tipo = ? " + "AND activo = 1", new String[]{tipo});

        while(cursor.moveToNext()) {

            lista.add(new PuntoEntrega(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id_punto")),
                    cursor.getString(cursor.getColumnIndexOrThrow("nombre_punto")),
                    cursor.getString(cursor.getColumnIndexOrThrow("direccion")),
                    cursor.getString(cursor.getColumnIndexOrThrow("tipo")))
            );
        }

        cursor.close();

        return lista;
    }

    public void cerrar() {
        dbHelper.close();
    }
}
