package com.example.aidora.Modelo;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AidoraDbHelper extends SQLiteOpenHelper {

    public  static final String DATABASE_NAME = "aidora.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLA_NAME3 = "administrador";
    public static final String COLUMN_ID3 = "id_admin";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_CORREO = "email";
    public static final String COLUMN_CONTRASENA = "contrasena";
    public static final String TABLA_NAME2 = "detalle_pub";
    public static final String COLUMN_ID2 = "id_detalle";
    public static final String COLUMN_CANTIDAD = "cantidad";
    public static final String TABLE_NAME4 = "detalle_reporte";
    public static final String COLUMN_ID4 = "id_detalle_rep";
    public static final String COLUMN_MOTIVO = "motivo";
    public static final String COLUMN_EVIDENCIA = "evidencia";
    public static final String TABLA_NAME1 = "encabezado_pub";
    public static final String COLUMN_ID1 = "id_pub";
    public static final String COLUMN_FECHA_CREACION = "fecha_creacion";
    public static final String COLUMN_ESTADO = "estado";
    public static final String TABLE_NAME5 = "medicamento";
    public static final String COLUMN_ID5 = "id_medicamento";
    public static final String COLUMN_NOMBRE_MEDI = "nombre_generico";
    public static final String COLUMN_CODIGO_RS = "codigo_rs";
    public static final String COLUMN_LOTE = "lote";
    public static final String COLUMN_FECHA_CADUCIDAD = "fecha_caducidad";
    public static final String COLUMN_IMG_PAQUETE = "imagen_paquete";
    public static final String TABLE_NAME6 = "ONG_hospital";
    public static final String COLUMN_ID6 = "id_ong";
    public static final String COLUMN_TIPO = "tipo";
    public static final String COLUMN_RFC = "rfc_clave";
    public static final String COLUMN_CLAVE_ADMIN = "clave_admin";
    public static final String COLUMN_VERIFICAR_ENTREGA = "verifica_entrega";
    public static final String TABLA_NAME7 = "punto_entrega";
    public static final String COLUMN_ID7 = "id_punto";
    public static final String COLUMN_NOMBRE_PUNTO = "nombre_punto";
    public static final String COLUMN_DIRECCION = "direccion";
    public static final String COLUMN_ACTIVO = "activo";
    public static final String COLUMN_FECHA_ENTREGA = "fecha_entrega";
    public static final String TABLE_NAME8 = "reporte";
    public static final String COLUMN_ID8 = "id_reporte";
    public static final String COLUMN_FECHA_REPORTE = "fecha_reporte";
    public static final String COLUMN_ESTATUS = "estatus";
    public static final String TABLE_NAME9 = "solicitud";
    public static final String COLUMN_ID9 = "id_solicitud";
    public static final String TABLE_NAME10 = "usuario";
    public static final String COLUMN_ID10 = "id_usuario";
    public static final String COLUMN_APELIDO = "apellido";
    public static final String COLUMN_EDAD = "edad";

    public static final String SQL_CREATE_TABLE3 = "CREATE TABLE " + TABLA_NAME3 + " (" +
            COLUMN_ID3 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NOMBRE + " TEXT NOT NULL, " +
            COLUMN_CORREO + " TEXT NOT NULL UNIQUE, " +
            COLUMN_CONTRASENA + " TEXT NOT NULL);";
    private static final String SQL_CREATE_TABLE1 = "CREATE TABLE " + TABLA_NAME1 + " (" +
            COLUMN_ID1 + " INTEGER PRIMARY KEY AUTOINCREMENT, "+
            COLUMN_ID10 + " INTEGER NOT NULL, " +
            COLUMN_FECHA_CREACION + " DATE DEFAULT CURRENT_DATE, " +
            COLUMN_ESTADO + " TEXT DEFAULT 'Disponible' CHECK( " + COLUMN_ESTADO + " IN ('Disponible', 'Reservado', 'Entregado', 'Cancelado')), " +
            "FOREIGN KEY (" + COLUMN_ID10 + ") REFERENCES usuario(" + COLUMN_ID10 + ") );";

    private static final String SQL_CREATE_TABLE2 = "CREATE TABLE " + TABLA_NAME2 + " (" +
            COLUMN_ID2 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ID1 + " INTEGER NOT NULL, " +
            COLUMN_ID5 + " INTEGER NOT NULL, " +
            COLUMN_ID7+ " INTEGER NOT NULL, " +
            COLUMN_CANTIDAD + " INTEGER NOT NULL, " +
            " FOREIGN KEY (" + COLUMN_ID1 + ") REFERENCES encabezado_pub(" + COLUMN_ID1 + "), FOREIGN KEY (" +
            COLUMN_ID5 + ") REFERENCES medicamento(" + COLUMN_ID5 + "), FOREIGN KEY(" +
            COLUMN_ID7 + ") REFERENCES punto_entrega (" + COLUMN_ID7 + "));";

    public static final String SQL_CREATE_TABLE4 = "CREATE TABLE " + TABLE_NAME4 + " (" +
            COLUMN_ID4 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ID8 + " INTEGER NOT NULL, " +
            COLUMN_MOTIVO + " TEXT NOT NULL, " +
            COLUMN_EVIDENCIA + " TEXT NOT NULL, " +
            "FOREIGN KEY (" + COLUMN_ID8 + ") REFERENCES reporte (" + COLUMN_ID8 + "));";

    public static final String SQL_CREATE_TABLE5 = "CREATE TABLE " + TABLE_NAME5 + " (" +
            COLUMN_ID5 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NOMBRE_MEDI + " TEXT NOT NULL, " +
            COLUMN_CODIGO_RS + " TEXT NOT NULL, " +
            COLUMN_LOTE + " TEXT NOT NULL, " +
            COLUMN_FECHA_CADUCIDAD + " DATE NOT NULL, " +
            COLUMN_IMG_PAQUETE + " TEXT NOT NULL);";

    public static final String SQL_CREATE_TABLE6 = "CREATE TABLE " + TABLE_NAME6 + " (" +
            COLUMN_ID6 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NOMBRE + " TEXT NOT NULL, " +
            COLUMN_TIPO + " TEXT NOT NULL CHECK(" + COLUMN_TIPO + " IN ('ONG', 'Hospital')), " +
            COLUMN_RFC + " TEXT NOT NULL, " +
            COLUMN_CLAVE_ADMIN + " TEXT NOT NULL UNIQUE, " +
            COLUMN_CONTRASENA + " TEXT NOT NULL, " +
            COLUMN_VERIFICAR_ENTREGA + " BOOLEAN DEFAULT false);";

    public static final String SQL_CREATE_TABLE7 = "CREATE TABLE " + TABLA_NAME7 + " (" +
            COLUMN_ID7 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ID3 + " INTEGER NOT NULL, " +
            COLUMN_NOMBRE_PUNTO + " TEXT NOT NULL, " +
            COLUMN_DIRECCION + " TEXT NOT NULL, " +
            COLUMN_TIPO + " TEXT NOT NULL CHECK(" + COLUMN_TIPO + " IN ('Hospital', 'ONG', 'Centro Comunitario')), " +
            COLUMN_ACTIVO + " BOOLEAN NOT NULL DEFAULT true, " +
            COLUMN_FECHA_ENTREGA + " DATE, " +
            "FOREIGN KEY (" + COLUMN_ID6 + ") REFERENCES ONG_hospital(" + COLUMN_ID6 + "));";

    public static final String SQL_CREATE_TABLE8 = "CREATE TABLE " + TABLE_NAME8 + " (" +
            COLUMN_ID8 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ID1 + " INTEGER NOT NULL, " +
            COLUMN_ID10 + " INTEGER NOT NULL, " +
            COLUMN_ID3 + " INTEGER NOT NULL, " +
            COLUMN_FECHA_REPORTE + " DATE DEFAULT CURRENT_DATE, " +
            COLUMN_ESTATUS + " TEXT DEFAULT 'Pendiente' CHECK (" + COLUMN_ESTATUS + " IN ( 'Pendiente', 'Confirmado', 'Rechazado')), " +
            "FOREIGN KEY (" + COLUMN_ID1 + ") REFERENCES encabezado_pub (" + COLUMN_ID1 +
            "), FOREIGN KEY (" + COLUMN_ID10 + ") REFERENCES usuario (" + COLUMN_ID10 +
            "), FOREIGN KEY(" + COLUMN_ID3 + ") REFERENCES administrador (" + COLUMN_ID3 + "));";

    public static final String SQL_CREATE_TABLE9 = "CREATE TABLE " + TABLE_NAME9 + " (" +
            COLUMN_ID9 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ID10 + " INTEGER NOT NULL, " +
            COLUMN_ID1 + " INTEGER NOT NULL, " +
            COLUMN_ESTADO + " TEXT DEFAULT 'Pendiente' CHECK (" + COLUMN_ESTADO + " IN ( 'Pendiente', 'Aceptada', 'Rechazada', 'Completada')), " +
            "FOREIGN KEY (" + COLUMN_ID10 + ") REFERENCES usuario(" + COLUMN_ID10 +
            "), FOREIGN KEY(" + COLUMN_ID1 + ") REFERENCES encabezado_pub(" + COLUMN_ID1 + "));";

    public static final String SQL_CREATE_TABLE10 = "CREATE TABLE " + TABLE_NAME10 + " (" +
            COLUMN_ID10 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NOMBRE + " TEXT NOT NULL, " +
            COLUMN_APELIDO + " TEXT NOT NULL, " +
            COLUMN_CORREO + " TEXT NOT NULL UNIQUE, " +
            COLUMN_EDAD + " INTEGER NOT NULL, " +
            COLUMN_CONTRASENA + " TEXT NOT NULL, " +
            COLUMN_ACTIVO + " BOOLEAN NOT NULL DEFAULT true); ";

    public AidoraDbHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL(SQL_CREATE_TABLE10);
        db.execSQL(SQL_CREATE_TABLE3);
        db.execSQL(SQL_CREATE_TABLE5);
        db.execSQL(SQL_CREATE_TABLE6);
        db.execSQL(SQL_CREATE_TABLE7);
        db.execSQL(SQL_CREATE_TABLE1);
        db.execSQL(SQL_CREATE_TABLE2);
        db.execSQL(SQL_CREATE_TABLE9);
        db.execSQL(SQL_CREATE_TABLE8);
        db.execSQL(SQL_CREATE_TABLE4);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int nuevaVersion){

    }
}
