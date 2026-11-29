package com.example.aidora.Modelo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class PublicacionDAO {

    private final AidoraDbHelper dbHelper;

    public PublicacionDAO(Context context){
        this.dbHelper = new AidoraDbHelper(context);
    }

    public List<Publicacion> obtenerPublicaciones() {
        List<Publicacion> publicaciones = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String sql = "SELECT " + "m.codigo_rs, " + "m.nombre_generico, " + "m.lote, " + "m.fecha_caducidad, " + "ep.estado, " + "pe.nombre_punto " + "FROM encabezado_pub ep " + "INNER JOIN detalle_pub dp " + "ON ep.id_pub = dp.id_pub " + "INNER JOIN medicamento m " + " ON dp.id_medicamento = m.id_medicamento " + "INNER JOIN punto_entrega pe " + "ON dp.id_punto = pe.id_punto " + "ORDER BY ep.id_pub DESC";

        Cursor cursor = db.rawQuery(sql, null);

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        while(cursor.moveToNext()){
            String rs = cursor.getString(0);
            String nombre = cursor.getString(1);
            String lote = cursor.getString(2);
            String fechaString = cursor.getString(3);
            String estado = cursor.getString(4);
            String puntoEntrega = cursor.getString(5);
            Date fecha = null;

            try{
                fecha = formato.parse(fechaString);
            }catch (ParseException e){
                e.printStackTrace();
            }

            Publicacion pub = new Publicacion(rs, nombre, lote, estado, fecha);

            publicaciones.add(pub);
        }
        cursor.close();
        return publicaciones;
    }

    public List<Publicacion> obtenerPublicacionesDisponibles(){
        List<Publicacion> publicaciones = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String sql = "SELECT " + "m.codigo_rs, " + "m.nombre_generico, " + "m.lote, " + "m.fecha_caducidad, " + "ep.estado, " + "pe.nombre_punto " + "FROM encabezado_pub ep " + "INNER JOIN detalle_pub dp " + "ON ep.id_pub = dp.id_pub " + "INNER JOIN medicamento m " + " ON dp.id_medicamento = m.id_medicamento " + "INNER JOIN punto_entrega pe " + "ON dp.id_punto = pe.id_punto " + "WHERE ep.estado = 'Disponible' " ;

        Cursor cursor = db.rawQuery(sql, null);

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        while (cursor.moveToNext()){
            Date fecha = null;

            try {
                fecha = formato.parse(cursor.getString(3));
            }catch (ParseException e){
                e.printStackTrace();
            }
            publicaciones.add(new Publicacion(
                    cursor.getString(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(4),
                    fecha
                    ));
        }
        cursor.close();

        return publicaciones;
    }


    public List<Publicacion> obtenerPorUsuario(int idUsuario){
        List<Publicacion> publicaciones = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String sql = "SELECT " + "m.codigo_rs, " + "m.nombre_generico, " + "m.lote, " + "m.fecha_caducidad, " + "ep.estado, " + "pe.nombre_punto, " + "ep.id_pub, " + "ep.id_usuario, " + "m.imagen_paquete, " + "dp.cantidad, " + "pe.id_punto, " + "s.id_solicitud " + "FROM encabezado_pub ep " + "INNER JOIN detalle_pub dp " + "ON ep.id_pub = dp.id_pub " + "INNER JOIN medicamento m " + "ON dp.id_medicamento = m.id_medicamento " + "INNER JOIN punto_entrega pe " + "ON dp.id_punto = pe.id_punto " + "LEFT JOIN solicitud s " + "ON s.id_pub = ep.id_pub " + "AND s.estado = 'Pendiente' " + "WHERE ep.id_usuario = ? " + "ORDER BY ep.id_pub DESC";

        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idUsuario)});

        SimpleDateFormat formato  = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        int ultimoIdPub = -1;

        while (cursor.moveToNext()){
            int idPub = cursor.getInt(6);
            if(idPub == ultimoIdPub){
                continue;
            }
            ultimoIdPub = idPub;

            String rs = cursor.getString(0);
            String nombre = cursor.getString(1);
            String lote = cursor.getString(2);
            String fechaString = cursor.getString(3);
            String estado = cursor.getString(4);
            String puntoEntrega = cursor.getString(5);
            Date fecha = null;

            try{
                fecha = formato.parse(fechaString);
            }catch (ParseException e){
                e.printStackTrace();
            }

            if(estado.equals("Cancelado")){
                continue;
            }

            if(estado.equals("Reservado")){
                estado = Publicacion.ESTADO_PROCESO;
            } else if(estado.equals("Disponible") && cursor.getInt(11) > 0){
                estado = Publicacion.ESTADO_SOLICITADO;
            }

            Publicacion pub = new Publicacion(rs, nombre, lote, estado, fecha);

            pub.setPuntoEntrega(puntoEntrega);
            pub.setIdPublicacion(cursor.getInt(6));
            pub.setIdUsuario(cursor.getInt(7));
            pub.setImagen(cursor.getString(8));
            pub.setCantidad(cursor.getInt(9));
            pub.setIdPunto(cursor.getInt(10));

            publicaciones.add(pub);
        }

        cursor.close();

        return publicaciones;
    }

    public List<Publicacion> obtenerSolicitadasPor(int idUsuario){
        List<Publicacion> publicaciones = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String sql = "SELECT " + "m.codigo_rs, " + "m.nombre_generico, " + "m.lote, " + "m.fecha_caducidad, " + "ep.estado, " + "pe.nombre_punto, " + "ep.id_pub, " + "ep.id_usuario, " + "m.imagen_paquete, " + "dp.cantidad, " + "pe.id_punto, " + "s.id_solicitud, " + "s.estado " + "FROM encabezado_pub ep " + "INNER JOIN detalle_pub dp " + "ON ep.id_pub = dp.id_pub " + "INNER JOIN medicamento m " + "ON dp.id_medicamento = m.id_medicamento " + "INNER JOIN punto_entrega pe " + "ON dp.id_punto = pe.id_punto " + "INNER JOIN solicitud s " + "ON s.id_pub = ep.id_pub " + "WHERE s.id_usuario = ? " + "ORDER BY s.id_solicitud DESC";

        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idUsuario)});

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        while(cursor.moveToNext()){
            String rs = cursor.getString(0);
            String nombre = cursor.getString(1);
            String lote = cursor.getString(2);
            String fechaString = cursor.getString(3);
            String estado = cursor.getString(4);
            String puntoEntrega = cursor.getString(5);
            Date fecha = null;

            try{
                fecha = formato.parse(fechaString);
            } catch (ParseException e){
                e.printStackTrace();
            }

            String estadoSolicitud = cursor.getString(12);

            if(estado.equals("Cancelado") || estadoSolicitud.equals("Rechazada")){ continue; }

            if(estadoSolicitud.equals("Pendiente")){
                estado = Publicacion.ESTADO_SOLICITADO;
            } else if(estadoSolicitud.equals("Aceptada")){
                estado = Publicacion.ESTADO_PROCESO;
            } else{
                estado = Publicacion.ESTADO_ENTREGADO;
            }

            Publicacion pub = new Publicacion(rs, nombre, lote, estado, fecha);

            pub.setPuntoEntrega(puntoEntrega);
            pub.setIdPublicacion(cursor.getInt(6));
            pub.setIdUsuario(cursor.getInt(7));
            pub.setImagen(cursor.getString(8));
            pub.setCantidad(cursor.getInt(9));
            pub.setIdPunto(cursor.getInt(10));
            pub.setIdSolicitud(cursor.getInt(11));

            publicaciones.add(pub);
        }
        cursor.close();

        return publicaciones;
    }

    public Publicacion obtenerPorId(int idPublicacion){
        Publicacion pub = null;

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String sql = "SELECT " + "m.codigo_rs, " + "m.nombre_generico, " + "m.lote, " + "m.fecha_caducidad, " + "ep.estado, " + "pe.nombre_punto, " + "ep.id_pub, " + "ep.id_usuario, " + "m.imagen_paquete, " + "dp.cantidad, " + "pe.id_punto, " + "s.id_solicitud " + "FROM encabezado_pub ep " + "INNER JOIN detalle_pub dp " + "ON ep.id_pub = dp.id_pub " + "INNER JOIN medicamento m " + "ON dp.id_medicamento = m.id_medicamento " + "INNER JOIN punto_entrega pe " + "ON dp.id_punto = pe.id_punto " + "LEFT JOIN solicitud s " + "ON s.id_pub = ep.id_pub " + "AND s.estado = 'Pendiente' " + "WHERE ep.id_pub = ?";

        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idPublicacion)});

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        if(cursor.moveToFirst()){
            String rs = cursor.getString(0);
            String nombre = cursor.getString(1);
            String lote = cursor.getString(2);
            String fechaString = cursor.getString(3);
            String estado = cursor.getString(4);
            String puntoEntrega = cursor.getString(5);
            Date fecha = null;

            try{
                fecha = formato.parse(fechaString);
            }catch (ParseException e){
                e.printStackTrace();
            }

            if(estado.equals("Reservado")){
                estado = Publicacion.ESTADO_PROCESO;
            }else if(estado.equals("Disponible") && cursor.getInt(11) > 0){
                estado = Publicacion.ESTADO_SOLICITADO;
            }

            pub = new Publicacion(rs, nombre, lote, estado, fecha);

            pub.setPuntoEntrega(puntoEntrega);
            pub.setIdPublicacion(cursor.getInt(6));
            pub.setIdUsuario(cursor.getInt(7));
            pub.setImagen(cursor.getString(8));
            pub.setCantidad(cursor.getInt(9));
            pub.setIdPunto(cursor.getInt(10));
        }
        cursor.close();

        return pub;
    }
    public List<Publicacion> obtenerDisponibles(int idUsuarioExcluir){
        List<Publicacion> publicaciones = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String sql = "SELECT " + "m.codigo_rs, " + "m.nombre_generico, " + "m.lote, " + "m.fecha_caducidad, " + "ep.estado, " + "pe.nombre_punto, " + "ep.id_pub, " + "ep.id_usuario, " + "m.imagen_paquete, " + "dp.cantidad, " + "pe.id_punto " + "FROM encabezado_pub ep " + "INNER JOIN detalle_pub dp " + "ON ep.id_pub = dp.id_pub " + "INNER JOIN medicamento m " + "ON dp.id_medicamento = m.id_medicamento " + "INNER JOIN punto_entrega pe " + "ON dp.id_punto = pe.id_punto " + "WHERE ep.estado = 'Disponible' " + "AND ep.id_usuario <> ? " + "ORDER BY ep.id_pub DESC";

        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(idUsuarioExcluir)});

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        long ahora = new Date().getTime();

        while(cursor.moveToNext()){
            String rs = cursor.getString(0);
            String nombre = cursor.getString(1);
            String lote = cursor.getString(2);
            String fechaString = cursor.getString(3);
            String estado = cursor.getString(4);
            String puntoEntrega = cursor.getString(5);
            Date fecha = null;

            try{
                fecha = formato.parse(fechaString);
            }catch (ParseException e){
                e.printStackTrace();
            }

            if(fecha != null && fecha.getTime() + 24 * 60 * 60 * 1000 <= ahora){
                continue;
            }

            Publicacion pub = new Publicacion(rs, nombre, lote, estado, fecha);

            pub.setPuntoEntrega(puntoEntrega);
            pub.setIdPublicacion(cursor.getInt(6));
            pub.setIdUsuario(cursor.getInt(7));
            pub.setImagen(cursor.getString(8));
            pub.setCantidad(cursor.getInt(9));
            pub.setIdPunto(cursor.getInt(10));

            publicaciones.add(pub);
        }
        cursor.close();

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
