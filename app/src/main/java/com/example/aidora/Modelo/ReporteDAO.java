package com.example.aidora.Modelo;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
public class ReporteDAO {

    private final AidoraDbHelper dbHelper;

    public ReporteDAO(Context context) {
        this.dbHelper = new AidoraDbHelper(context);
    }

    public boolean existeReporte(int idPublicacion, int idUsuario){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query("reporte", new String[]{"id_reporte"},
                "id_pub = ? AND id_usuario = ?",
                new String[]{String.valueOf(idPublicacion), String.valueOf(idUsuario)},
                null, null, null);
        try {
            return cursor.moveToFirst();
        } finally {
            cursor.close();
        }
    }

    public long crearReporte( int idPublicacion, int idUsuario, String motivo, String evidencia){

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        long idReporte;

        db.beginTransaction();

        try{
            String sqlReporte = "INSERT INTO reporte " + "(id_pub, id_usuario) " + "VALUES (?, ?)";

            SQLiteStatement stmtReporte = db.compileStatement(sqlReporte);

            stmtReporte.bindLong(1, idPublicacion);
            stmtReporte.bindLong(2, idUsuario);

            idReporte = stmtReporte.executeInsert();

            stmtReporte.close();

            String sqlDetalle = "INSERT INTO  detalle_reporte" + "(id_reporte, motivo, evidencia) " + "VALUES(?, ?, ?)";

            SQLiteStatement stmtDetalle = db.compileStatement(sqlDetalle);

            stmtDetalle.bindLong(1, idReporte);
            stmtDetalle.bindString(2, motivo);
            stmtDetalle.bindString(3, evidencia);

            stmtDetalle.executeInsert();

            stmtDetalle.close();

            db.setTransactionSuccessful();

            return idReporte;
        } finally {
            db.endTransaction();
        }
    }

    public void cerrar(){
        dbHelper.close();
    }
}
