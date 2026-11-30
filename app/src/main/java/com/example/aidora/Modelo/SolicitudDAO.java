package com.example.aidora.Modelo;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

import java.util.ArrayList;
import java.util.List;
public class SolicitudDAO {

    public static final long YA_SOLICITADA = -1;
    public static final long ES_PROPIA = -2;
    public static final long NO_DISPONIBLE = -3;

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

    private static final String[] COLUMNAS_SOLICITUD = {
            "id_solicitud", "id_usuario", "id_pub", "estado",
            "fecha_entrega", "hora_entrega", "calificacion"};

    private Solicitud leerSolicitud(Cursor cursor) {
        Solicitud solicitud = new Solicitud(
                cursor.getInt(cursor.getColumnIndexOrThrow("id_usuario")),
                cursor.getInt(cursor.getColumnIndexOrThrow("id_pub")),
                cursor.getString(cursor.getColumnIndexOrThrow("estado")));
        solicitud.setIdSolicitud(cursor.getInt(cursor.getColumnIndexOrThrow("id_solicitud")));
        solicitud.setFechaEntrega(cursor.getString(cursor.getColumnIndexOrThrow("fecha_entrega")));
        solicitud.setHoraEntrega(cursor.getString(cursor.getColumnIndexOrThrow("hora_entrega")));
        solicitud.setCalificacion(cursor.getInt(cursor.getColumnIndexOrThrow("calificacion")));
        return solicitud;
    }

    public long solicitarPublicacion(int idUsuario, int idPublicacion){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        int idDueno = -1;
        String estado = null;
        Cursor cursor = db.query("encabezado_pub", new String[]{"id_usuario", "estado"},
                "id_pub = ?", new String[]{String.valueOf(idPublicacion)},
                null, null, null);
        try {
            if (cursor.moveToFirst()) {
                idDueno = cursor.getInt(0);
                estado = cursor.getString(1);
            }
        } finally {
            cursor.close();
        }

        if (estado == null || !"Disponible".equals(estado)) return NO_DISPONIBLE;
        if (idDueno == idUsuario) return ES_PROPIA;

        boolean yaExiste = false;
        Cursor previa = db.query("solicitud", new String[]{"estado"},
                "id_usuario = ? AND id_pub = ?",
                new String[]{String.valueOf(idUsuario), String.valueOf(idPublicacion)},
                null, null, null);
        try {
            while (previa.moveToNext()) {
                if (!Solicitud.ESTADO_RECHAZADA.equals(previa.getString(0))) {
                    yaExiste = true;
                }
            }
        } finally {
            previa.close();
        }

        if (yaExiste) return YA_SOLICITADA;

        return crearSolicitud(idUsuario, idPublicacion);
    }

    public List<Solicitud> obtenerTodas() {
        List<Solicitud> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("solicitud", COLUMNAS_SOLICITUD,
                null, null, null, null, "id_solicitud DESC");
        try {
            while (cursor.moveToNext()) {
                lista.add(leerSolicitud(cursor));
            }
        } finally {
            cursor.close();
        }
        return lista;
    }

    public List<Solicitud> obtenerPorUsuario(int idUsuario) {
        List<Solicitud> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("solicitud", COLUMNAS_SOLICITUD,
                "id_usuario = ?", new String[]{String.valueOf(idUsuario)},
                null, null, "id_solicitud DESC");
        try {
            while (cursor.moveToNext()) {
                lista.add(leerSolicitud(cursor));
            }
        } finally {
            cursor.close();
        }
        return lista;
    }

    public Solicitud obtenerPendienteDePublicacion(int idPublicacion) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                "solicitud s INNER JOIN usuario u ON u.id_usuario = s.id_usuario",
                new String[]{
                        "s.id_solicitud AS id_solicitud", "s.id_usuario AS id_usuario",
                        "s.id_pub AS id_pub", "s.estado AS estado",
                        "s.fecha_entrega AS fecha_entrega", "s.hora_entrega AS hora_entrega",
                        "s.calificacion AS calificacion",
                        "u.nombre AS nombre", "u.apellido AS apellido",
                        "u.email AS email", "u.edad AS edad"},
                "s.id_pub = ? AND s.estado = ?",
                new String[]{String.valueOf(idPublicacion), Solicitud.ESTADO_PENDIENTE},
                null, null, "s.id_solicitud ASC");

        Solicitud solicitud = null;
        try {
            if (cursor.moveToFirst()) {
                solicitud = leerSolicitud(cursor);

                Usuario u = new Usuario(
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                        cursor.getString(cursor.getColumnIndexOrThrow("email")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("edad")),
                        "");
                u.setIdUsuario(solicitud.getIdUsuario());
                solicitud.setSolicitante(u);
            }
        } finally {
            cursor.close();
        }
        return solicitud;
    }

    public Solicitud obtenerPorId(int idSolicitud) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("solicitud", COLUMNAS_SOLICITUD,
                "id_solicitud = ?", new String[]{String.valueOf(idSolicitud)},
                null, null, null);
        try {
            return cursor.moveToFirst() ? leerSolicitud(cursor) : null;
        } finally {
            cursor.close();
        }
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

    public boolean aceptarSolicitud(int idSolicitud, int idPublicacion, String fechaEntrega, String horaEntrega) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        db.beginTransaction();

        try {
            SQLiteStatement stmtSolicitud = db.compileStatement("UPDATE solicitud " +
                    "SET estado = 'Aceptada', fecha_entrega = ?, hora_entrega = ? " +
                    "WHERE id_solicitud = ? AND id_pub = ? AND estado = 'Pendiente'");

            stmtSolicitud.bindString(1, fechaEntrega);
            stmtSolicitud.bindString(2, horaEntrega);
            stmtSolicitud.bindLong(3, idSolicitud);
            stmtSolicitud.bindLong(4, idPublicacion);

            int filasSolicitud = stmtSolicitud.executeUpdateDelete();

            stmtSolicitud.close();

            if (filasSolicitud == 0) {return false;}

            SQLiteStatement stmtPublicacion = db.compileStatement("UPDATE encabezado_pub " + "SET estado = 'Reservado' " + "WHERE id_pub = ? AND estado = 'Disponible'");

            stmtPublicacion.bindLong(1, idPublicacion);

            int filasPublicacion = stmtPublicacion.executeUpdateDelete();

            stmtPublicacion.close();

            if (filasPublicacion == 0) {return false;}

            SQLiteStatement stmtOtras = db.compileStatement("UPDATE solicitud SET estado = 'Rechazada' " +
                    "WHERE id_pub = ? AND id_solicitud <> ? AND estado = 'Pendiente'");

            stmtOtras.bindLong(1, idPublicacion);
            stmtOtras.bindLong(2, idSolicitud);

            stmtOtras.executeUpdateDelete();

            stmtOtras.close();

            db.setTransactionSuccessful();

            return true;
        } finally {
            db.endTransaction();
        }
    }

    public boolean completarEntrega(int idSolicitud, int idPublicacion, int calificacion) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        db.beginTransaction();

        try {
            SQLiteStatement stmtSolicitud = db.compileStatement("UPDATE solicitud " +
                    "SET estado = 'Completada', calificacion = ? " +
                    "WHERE id_solicitud = ? AND id_pub = ? AND estado = 'Aceptada'");

            stmtSolicitud.bindLong(1, calificacion);
            stmtSolicitud.bindLong(2, idSolicitud);
            stmtSolicitud.bindLong(3, idPublicacion);

            int filasSolicitud = stmtSolicitud.executeUpdateDelete();

            stmtSolicitud.close();

            if (filasSolicitud == 0) {return false;}

            SQLiteStatement stmtPublicacion = db.compileStatement("UPDATE encabezado_pub " + "SET estado = 'Entregado' " + "WHERE id_pub = ? AND estado = 'Reservado'");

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
