package com.example.aidora.Modelo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PublicacionDAO {

    private final AidoraDbHelper dbHelper;

    private static final String TABLAS_PUBLICACION =
            "encabezado_pub ep " +
                    "INNER JOIN detalle_pub dp ON ep.id_pub = dp.id_pub " +
                    "INNER JOIN medicamento m ON dp.id_medicamento = m.id_medicamento " +
                    "INNER JOIN punto_entrega pe ON dp.id_punto = pe.id_punto";

    private static final String JOIN_SOLICITUD_PENDIENTE =
            " LEFT JOIN solicitud s ON s.id_pub = ep.id_pub AND s.estado = 'Pendiente'";

    private static final String JOIN_SOLICITUD =
            " INNER JOIN solicitud s ON s.id_pub = ep.id_pub";

    private static final String[] COLUMNAS = {"m.codigo_rs", "m.nombre_generico", "m.lote",
            "m.fecha_caducidad", "ep.estado", "pe.nombre_punto", "ep.id_pub", "ep.id_usuario", "m.imagen_paquete", "dp.cantidad",
            "pe.id_punto"
    };

    private static final String[] COLUMNAS_CON_SOLICITUD = {
            "m.codigo_rs", "m.nombre_generico", "m.lote", "m.fecha_caducidad",
            "ep.estado", "pe.nombre_punto", "ep.id_pub", "ep.id_usuario",
            "m.imagen_paquete", "dp.cantidad", "pe.id_punto",
            "s.id_solicitud",
            "s.estado"
    };

    public PublicacionDAO(Context context){
        this.dbHelper = new AidoraDbHelper(context);
    }

    private Date leerFecha(String texto) {
        if (texto == null) return null;
        try {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(texto);
        } catch (ParseException e) {
            return null;
        }
    }

    private Publicacion leerPublicacion(Cursor cursor, String estado) {
        Publicacion pub = new Publicacion(
                cursor.getString(0),
                cursor.getString(1),
                cursor.getString(2),
                estado,
                leerFecha(cursor.getString(3)));
        pub.setPuntoEntrega(cursor.getString(5));
        pub.setIdPublicacion(cursor.getInt(6));
        pub.setIdUsuario(cursor.getInt(7));
        pub.setImagen(cursor.getString(8));
        pub.setCantidad(cursor.getInt(9));
        pub.setIdPunto(cursor.getInt(10));
        return pub;
    }

    public List<Publicacion> obtenerPublicaciones() {
        List<Publicacion> publicaciones = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(TABLAS_PUBLICACION, COLUMNAS,
                null, null, null, null, "ep.id_pub DESC");
        try {
            while (cursor.moveToNext()) {
                publicaciones.add(leerPublicacion(cursor, cursor.getString(4)));
            }
        } finally {
            cursor.close();
        }
        return publicaciones;
    }

    public List<Publicacion> obtenerPublicacionesDisponibles(){
        List<Publicacion> publicaciones = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(TABLAS_PUBLICACION, COLUMNAS,
                "ep.estado = ?", new String[]{"Disponible"},
                null, null, "LOWER(m.nombre_generico) ASC");
        try {
            while (cursor.moveToNext()) {
                publicaciones.add(leerPublicacion(cursor, cursor.getString(4)));
            }
        } finally {
            cursor.close();
        }
        return publicaciones;
    }

    public List<Publicacion> obtenerPorUsuario(int idUsuario){
        List<Publicacion> publicaciones = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(TABLAS_PUBLICACION + JOIN_SOLICITUD_PENDIENTE, COLUMNAS_CON_SOLICITUD,
                "ep.id_usuario = ?", new String[]{String.valueOf(idUsuario)},
                null, null, "ep.id_pub DESC");
        try {
            int ultimoIdPub = -1;
            while (cursor.moveToNext()) {
                int idPub = cursor.getInt(6);
                if (idPub == ultimoIdPub) continue;
                ultimoIdPub = idPub;

                String estado = cursor.getString(4);
                if (estado.equals("Cancelado")) continue;

                if (estado.equals("Reservado")) {
                    estado = Publicacion.ESTADO_PROCESO;
                } else if (estado.equals("Disponible") && cursor.getInt(11) > 0) {
                    estado = Publicacion.ESTADO_SOLICITADO;
                }
                publicaciones.add(leerPublicacion(cursor, estado));
            }
        } finally {
            cursor.close();
        }
        return publicaciones;
    }

    public List<Publicacion> obtenerSolicitadasPor(int idUsuario){
        List<Publicacion> publicaciones = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(TABLAS_PUBLICACION + JOIN_SOLICITUD, COLUMNAS_CON_SOLICITUD,
                "s.id_usuario = ?", new String[]{String.valueOf(idUsuario)},
                null, null, "s.id_solicitud DESC");
        try {
            while (cursor.moveToNext()) {
                String estado = cursor.getString(4);
                String estadoSolicitud = cursor.getString(12);

                if (estado.equals("Cancelado") || estadoSolicitud.equals("Rechazada")) continue;

                if (estadoSolicitud.equals("Pendiente")) {
                    estado = Publicacion.ESTADO_SOLICITADO;
                } else if (estadoSolicitud.equals("Aceptada")) {
                    estado = Publicacion.ESTADO_PROCESO;
                } else {
                    estado = Publicacion.ESTADO_ENTREGADO;
                }

                Publicacion pub = leerPublicacion(cursor, estado);
                pub.setIdSolicitud(cursor.getInt(11));
                publicaciones.add(pub);
            }
        } finally {
            cursor.close();
        }
        return publicaciones;
    }

    public Publicacion obtenerPorId(int idPublicacion){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(TABLAS_PUBLICACION + JOIN_SOLICITUD_PENDIENTE, COLUMNAS_CON_SOLICITUD,
                "ep.id_pub = ?", new String[]{String.valueOf(idPublicacion)},
                null, null, null);
        try {
            if (!cursor.moveToFirst()) return null;

            String estado = cursor.getString(4);
            if (estado.equals("Reservado")) {
                estado = Publicacion.ESTADO_PROCESO;
            } else if (estado.equals("Disponible") && cursor.getInt(11) > 0) {
                estado = Publicacion.ESTADO_SOLICITADO;
            }
            return leerPublicacion(cursor, estado);
        } finally {
            cursor.close();
        }
    }

    public List<Publicacion> obtenerDisponibles(int idUsuarioExcluir){
        return leerDisponibles(
                "ep.estado = ? AND ep.id_usuario <> ?",
                new String[]{"Disponible", String.valueOf(idUsuarioExcluir)},
                "ep.id_pub DESC");
    }
    public List<Publicacion> buscarDisponibles(String texto, int idUsuarioExcluir){
        String patron = "%" + texto.trim() + "%";
        return leerDisponibles(
                "ep.estado = ? AND ep.id_usuario <> ? " +
                        "AND (LOWER(m.nombre_generico) LIKE LOWER(?) OR LOWER(m.codigo_rs) LIKE LOWER(?))",
                new String[]{"Disponible", String.valueOf(idUsuarioExcluir), patron, patron},
                "LOWER(m.nombre_generico) ASC");
    }

    private List<Publicacion> leerDisponibles(String seleccion, String[] argumentos, String orden){
        List<Publicacion> publicaciones = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(TABLAS_PUBLICACION, COLUMNAS,
                seleccion, argumentos, null, null, orden);
        try {
            long ahora = new Date().getTime();
            while (cursor.moveToNext()) {
                Publicacion pub = leerPublicacion(cursor, cursor.getString(4));
                if (pub.getCaducidad() != null && pub.getCaducidad().getTime() + 24 * 60 * 60 * 1000 <= ahora) {
                    continue;
                }
                publicaciones.add(pub);
            }
        } finally {
            cursor.close();
        }
        return publicaciones;
    }
    public long crearPublicacion(int idUsuario, int idPunto, String nombreGenerico, String codigoRs, String lote, String fechaCaducidad, int cantidad, String imagenPaquete){

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        long idMedicamento;
        long idPublicacion;

        db.beginTransaction();

        try{
            String sqlMedicamento = "INSERT INTO medicamento " + "(nombre_generico, codigo_rs, lote, fecha_caducidad, imagen_paquete) " + "VALUES (?, ?, ?, ?, ?)";

            SQLiteStatement stmtMedicamento = db.compileStatement(sqlMedicamento);

            stmtMedicamento.bindString(1, nombreGenerico);
            stmtMedicamento.bindString(2, codigoRs);
            stmtMedicamento.bindString(3, lote);
            stmtMedicamento.bindString(4, fechaCaducidad);
            stmtMedicamento.bindString(5, imagenPaquete);

            idMedicamento = stmtMedicamento.executeInsert();

            stmtMedicamento.close();

            String sqlEncabezado = "INSERT INTO encabezado_pub " + "(id_usuario, estado) " + "VALUES (?, ?)";

            SQLiteStatement stmtEncabezado = db.compileStatement(sqlEncabezado);

            stmtEncabezado.bindLong(1, idUsuario);
            stmtEncabezado.bindString(2, "Disponible");

            idPublicacion = stmtEncabezado.executeInsert();

            stmtEncabezado.close();

            String sqlDetalle = "INSERT INTO detalle_pub " + "(id_pub, id_medicamento, id_punto, cantidad) " + "VALUES (?, ?, ?, ?)";

            SQLiteStatement stmtDetalle = db.compileStatement(sqlDetalle);

            stmtDetalle.bindLong(1, idPublicacion);
            stmtDetalle.bindLong(2, idMedicamento);
            stmtDetalle.bindLong(3, idPunto);
            stmtDetalle.bindLong(4, cantidad);

            stmtDetalle.executeInsert();

            stmtDetalle.close();

            db.setTransactionSuccessful();

            return idPublicacion;

        } finally {
            db.endTransaction();
        }
    }

    public boolean actualizarEstado(long idPub, String nuevoEstado){

         SQLiteDatabase db = dbHelper.getWritableDatabase();

         SQLiteStatement stmtActualizar = db.compileStatement("UPDATE encabezado_pub " + "SET estado = ? " + "WHERE id_pub = ?");

         stmtActualizar.bindString(1, nuevoEstado);
         stmtActualizar.bindLong(2, idPub);

         int filas = stmtActualizar.executeUpdateDelete();

         stmtActualizar.close();

         return filas > 0;
    }

    public boolean eliminarPublicacion(long idPub){

        SQLiteDatabase db = dbHelper.getWritableDatabase();

       db.beginTransaction();

       try {

           db.delete("detalle_pub", "id_pub = ?", new String[]{String.valueOf(idPub)});

           int filas = db.delete("encabezado_pub", "id_pub = ?", new String[]{String.valueOf(idPub)});

           db.setTransactionSuccessful();

           return filas > 0;
       } finally {
           db.endTransaction();
       }
    }

    public void cerrar(){
        dbHelper.close();
    }
}
