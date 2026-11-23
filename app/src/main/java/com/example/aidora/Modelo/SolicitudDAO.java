package com.example.aidora.Modelo;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

import java.util.ArrayList;
import java.util.List;
public class SolicitudDAO {

    private final AidoraDbHelper dbHelper;

    public SolicitudDAO(Context context) {
        this.dbHelper = new AidoraDbHelper(context);
    }

    public long crearSolicitud(int idUsuario, int idPublicacion) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        String sql = "INSERT INTO solicitud " + "(id_usuario,id_pub,estado) " + "VALUES (?,?,?)";

        SQLiteStatement stmtCrear = db.compileStatement(sql);

        stmtCrear.bindLong(1,idUsuario);
        stmtCrear.bindLong(2,idPublicacion);
        stmtCrear.bindString(3, Solicitud.ESTADO_PENDIENTE);

        long idSolicitud = stmtCrear.executeInsert();

        stmtCrear.close();

        return idSolicitud;
    }

    public List<Solicitud> obtenerTodas() {

        List<Solicitud> lista = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM solicitud", null);

        while(cursor.moveToNext()) {

            Solicitud solicitud = new Solicitud(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("id_pub")),
                    cursor.getString(cursor.getColumnIndexOrThrow("estado"))
            );

            solicitud.setIdSolicitud(cursor.getInt(cursor.getColumnIndexOrThrow("id_solicitud")));

            lista.add(solicitud);
        }

        cursor.close();

        return lista;
    }

    public List<Solicitud> obtenerPorUsuario(int idUsuario) {

        List<Solicitud> lista = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM solicitud " + "WHERE id_usuario = ?", new String[]{String.valueOf(idUsuario)});

        while(cursor.moveToNext()) {

            Solicitud solicitud = new Solicitud(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("id_pub")),
                    cursor.getString(cursor.getColumnIndexOrThrow("estado"))
            );

            solicitud.setIdSolicitud(cursor.getInt(cursor.getColumnIndexOrThrow("id_solicitud")));

            lista.add(solicitud);
        }

        cursor.close();

        return lista;
    }

    public boolean aceptar(int idSolicitud) {
        return actualizarEstado(idSolicitud, Solicitud.ESTADO_ACEPTADA);
    }

    public boolean rechazar(int idSolicitud) {
        return actualizarEstado(idSolicitud, Solicitud.ESTADO_RECHAZADA);
    }

    public boolean completar(int idSolicitud) {
        return actualizarEstado(idSolicitud, Solicitud.ESTADO_COMPLETADA);
    }

    public boolean actualizarEstado(int idSolicitud, String estado) {

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        SQLiteStatement stmtActualizar = db.compileStatement("UPDATE solicitud " + "SET estado = ? " + "WHERE id_solicitud = ?");

        stmtActualizar.bindString(1, estado);
        stmtActualizar.bindLong(2, idSolicitud);

        int filas = stmtActualizar.executeUpdateDelete();

        stmtActualizar.close();

        return filas > 0;
    }

    public boolean eliminar(int idSolicitud) {

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        int filas = db.delete("solicitud", "id_solicitud = ?", new String[]{String.valueOf(idSolicitud)});

        return filas > 0;
    }

    public boolean aceptarSolicitud(int idSolicitud, int idPublicacion) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        db.beginTransaction();

        try {
            SQLiteStatement stmtSolicitud = db.compileStatement("UPDATE solicitud " + "SET estado = 'Aceptada' " + "WHERE id_solicitud = ?");

            stmtSolicitud.bindLong(1, idSolicitud);

            int filasSolicitud = stmtSolicitud.executeUpdateDelete();

            stmtSolicitud.close();

            if (filasSolicitud == 0) {return false;}

            SQLiteStatement stmtPublicacion = db.compileStatement("UPDATE encabezado_pub " + "SET estado = 'Reservado' " + "WHERE id_pub = ?");

            stmtPublicacion.bindLong(1, idPublicacion);

            int filasPublicacion = stmtPublicacion.executeUpdateDelete();

            stmtPublicacion.close();

            if (filasPublicacion == 0) {return false;}

            db.setTransactionSuccessful();

            return true;
        } finally {
            db.endTransaction();
        }
    }
    public void cerrar(){
        dbHelper.close();
    }
}
