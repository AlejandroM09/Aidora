package com.example.aidora.Modelo;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AidoraDbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "aidora.db";
    public static final int DATABASE_VERSION = 2;

    public static final String TABLA_USUARIO = "usuario";
    public static final String TABLA_AYUDANTE = "ayudante";
    public static final String TABLA_ADMINISTRADOR = "administrador";
    public static final String TABLA_ONG_HOSPITAL = "ONG_hospital";
    public static final String TABLA_PUNTO_ENTREGA = "punto_entrega";
    public static final String TABLA_MEDICAMENTO = "medicamento";
    public static final String TABLA_ENCABEZADO_PUB = "encabezado_pub";
    public static final String TABLA_DETALLE_PUB = "detalle_pub";
    public static final String TABLA_SOLICITUD = "solicitud";
    public static final String TABLA_REPORTE = "reporte";
    public static final String TABLA_DETALLE_REPORTE = "detalle_reporte";

    public static final String COL_ID_USUARIO = "id_usuario";
    public static final String COL_ID_AYUDANTE = "id_ayudante";
    public static final String COL_ID_ADMIN = "id_admin";
    public static final String COL_ID_ONG = "id_ong";
    public static final String COL_ID_PUNTO = "id_punto";
    public static final String COL_ID_MEDICAMENTO = "id_medicamento";
    public static final String COL_ID_PUB = "id_pub";
    public static final String COL_ID_DETALLE_PUB = "id_detalle";
    public static final String COL_ID_SOLICITUD = "id_solicitud";
    public static final String COL_ID_REPORTE = "id_reporte";
    public static final String COL_ID_DETALLE_REPORTE = "id_detalle_rep";

    public static final String COL_NOMBRE = "nombre";
    public static final String COL_EMAIL = "email";
    public static final String COL_CONTRASENA = "contrasena";
    public static final String COL_ACTIVO = "activo";
    public static final String COL_TIPO = "tipo";
    public static final String COL_ESTADO = "estado";
    public static final String COL_FECHA_ENTREGA = "fecha_entrega";


    public static final String COL_APELLIDO = "apellido";
    public static final String COL_EDAD = "edad";
    public static final String COL_PARENTESCO = "parentesco";
    public static final String COL_RFC = "rfc_clave";
    public static final String COL_CLAVE_ADMIN = "clave_admin";
    public static final String COL_VERIFICA_ENTREGA = "verifica_entrega";
    public static final String COL_NOMBRE_PUNTO = "nombre_punto";
    public static final String COL_DIRECCION = "direccion";
    public static final String COL_NOMBRE_GENERICO = "nombre_generico";
    public static final String COL_CODIGO_RS = "codigo_rs";
    public static final String COL_LOTE = "lote";
    public static final String COL_FECHA_CADUCIDAD = "fecha_caducidad";
    public static final String COL_IMAGEN_PAQUETE = "imagen_paquete";
    public static final String COL_FECHA_CREACION = "fecha_creacion";
    public static final String COL_CANTIDAD = "cantidad";
    public static final String COL_FECHA_SOLICITUD = "fecha_solicitud";
    public static final String COL_HORA_ENTREGA = "hora_entrega";
    public static final String COL_CALIFICACION = "calificacion";
    public static final String COL_FECHA_REPORTE = "fecha_reporte";
    public static final String COL_ESTATUS = "estatus";
    public static final String COL_MOTIVO = "motivo";
    public static final String COL_EVIDENCIA = "evidencia";

    private static final String SQL_CREAR_USUARIO = "CREATE TABLE " + TABLA_USUARIO + " (" +
            COL_ID_USUARIO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_NOMBRE + " TEXT NOT NULL, " +
            COL_APELLIDO + " TEXT NOT NULL, " +
            COL_EMAIL + " TEXT NOT NULL UNIQUE, " +
            COL_EDAD + " INTEGER NOT NULL, " +
            COL_CONTRASENA + " TEXT NOT NULL, " +
            COL_ACTIVO + " INTEGER NOT NULL DEFAULT 1);";

    private static final String SQL_CREAR_ADMINISTRADOR = "CREATE TABLE " + TABLA_ADMINISTRADOR + " (" +
            COL_ID_ADMIN + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_NOMBRE + " TEXT NOT NULL, " +
            COL_EMAIL + " TEXT NOT NULL UNIQUE, " +
            COL_CONTRASENA + " TEXT NOT NULL);";

    private static final String SQL_CREAR_MEDICAMENTO = "CREATE TABLE " + TABLA_MEDICAMENTO + " (" +
            COL_ID_MEDICAMENTO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_NOMBRE_GENERICO + " TEXT NOT NULL, " +
            COL_CODIGO_RS + " TEXT NOT NULL, " +
            COL_LOTE + " TEXT NOT NULL, " +
            COL_FECHA_CADUCIDAD + " TEXT NOT NULL, " +
            COL_IMAGEN_PAQUETE + " TEXT NOT NULL);";

    private static final String SQL_CREAR_ONG_HOSPITAL = "CREATE TABLE " + TABLA_ONG_HOSPITAL + " (" +
            COL_ID_ONG + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_NOMBRE + " TEXT NOT NULL, " +
            COL_TIPO + " TEXT NOT NULL CHECK (" + COL_TIPO + " IN ('ONG', 'Hospital')), " +
            COL_RFC + " TEXT NOT NULL, " +
            COL_CLAVE_ADMIN + " TEXT NOT NULL UNIQUE, " +
            COL_CONTRASENA + " TEXT NOT NULL, " +
            COL_VERIFICA_ENTREGA + " INTEGER NOT NULL DEFAULT 0);";

    private static final String SQL_CREAR_PUNTO_ENTREGA = "CREATE TABLE " + TABLA_PUNTO_ENTREGA + " (" +
            COL_ID_PUNTO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_ID_ADMIN + " INTEGER, " +
            COL_NOMBRE_PUNTO + " TEXT NOT NULL, " +
            COL_DIRECCION + " TEXT NOT NULL, " +
            COL_TIPO + " TEXT NOT NULL CHECK (" + COL_TIPO + " IN ('Hospital', 'ONG', 'Centro Comunitario')), " +
            COL_ACTIVO + " INTEGER NOT NULL DEFAULT 1, " +
            COL_FECHA_ENTREGA + " TEXT, " +
            "FOREIGN KEY (" + COL_ID_ADMIN + ") REFERENCES " + TABLA_ADMINISTRADOR + " (" + COL_ID_ADMIN + "));";

    private static final String SQL_CREAR_ENCABEZADO_PUB = "CREATE TABLE " + TABLA_ENCABEZADO_PUB + " (" +
            COL_ID_PUB + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_ID_USUARIO + " INTEGER NOT NULL, " +
            COL_FECHA_CREACION + " TEXT DEFAULT CURRENT_DATE, " +
            COL_ESTADO + " TEXT NOT NULL DEFAULT 'Disponible' CHECK (" + COL_ESTADO +
            " IN ('Disponible', 'Reservado', 'Entregado', 'Cancelado')), " +
            "FOREIGN KEY (" + COL_ID_USUARIO + ") REFERENCES " + TABLA_USUARIO + " (" + COL_ID_USUARIO + "));";

    private static final String SQL_CREAR_DETALLE_PUB = "CREATE TABLE " + TABLA_DETALLE_PUB + " (" +
            COL_ID_DETALLE_PUB + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_ID_PUB + " INTEGER NOT NULL, " +
            COL_ID_MEDICAMENTO + " INTEGER NOT NULL, " +
            COL_ID_PUNTO + " INTEGER NOT NULL, " +
            COL_CANTIDAD + " INTEGER NOT NULL, " +
            "FOREIGN KEY (" + COL_ID_PUB + ") REFERENCES " + TABLA_ENCABEZADO_PUB + " (" + COL_ID_PUB + "), " +
            "FOREIGN KEY (" + COL_ID_MEDICAMENTO + ") REFERENCES " + TABLA_MEDICAMENTO + " (" + COL_ID_MEDICAMENTO + "), " +
            "FOREIGN KEY (" + COL_ID_PUNTO + ") REFERENCES " + TABLA_PUNTO_ENTREGA + " (" + COL_ID_PUNTO + "));";

    private static final String SQL_CREAR_SOLICITUD = "CREATE TABLE " + TABLA_SOLICITUD + " (" +
            COL_ID_SOLICITUD + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_ID_USUARIO + " INTEGER NOT NULL, " +
            COL_ID_PUB + " INTEGER NOT NULL, " +
            COL_ESTADO + " TEXT NOT NULL DEFAULT 'Pendiente' CHECK (" + COL_ESTADO +
            " IN ('Pendiente', 'Aceptada', 'Rechazada', 'Completada')), " +
            COL_FECHA_SOLICITUD + " TEXT DEFAULT CURRENT_DATE, " +
            COL_FECHA_ENTREGA + " TEXT, " +
            COL_HORA_ENTREGA + " TEXT, " +
            COL_CALIFICACION + " INTEGER CHECK (" + COL_CALIFICACION + " >= 1 AND " + COL_CALIFICACION + " <= 5), " +
            "FOREIGN KEY (" + COL_ID_USUARIO + ") REFERENCES " + TABLA_USUARIO + " (" + COL_ID_USUARIO + "), " +
            "FOREIGN KEY (" + COL_ID_PUB + ") REFERENCES " + TABLA_ENCABEZADO_PUB + " (" + COL_ID_PUB + "));";

    private static final String SQL_CREAR_REPORTE = "CREATE TABLE " + TABLA_REPORTE + " (" +
            COL_ID_REPORTE + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_ID_PUB + " INTEGER NOT NULL, " +
            COL_ID_USUARIO + " INTEGER NOT NULL, " +
            COL_ID_ADMIN + " INTEGER, " +
            COL_FECHA_REPORTE + " TEXT DEFAULT CURRENT_DATE, " +
            COL_ESTATUS + " TEXT NOT NULL DEFAULT 'Pendiente' CHECK (" + COL_ESTATUS +
            " IN ('Pendiente', 'Confirmado', 'Rechazado')), " +
            "FOREIGN KEY (" + COL_ID_PUB + ") REFERENCES " + TABLA_ENCABEZADO_PUB + " (" + COL_ID_PUB + "), " +
            "FOREIGN KEY (" + COL_ID_USUARIO + ") REFERENCES " + TABLA_USUARIO + " (" + COL_ID_USUARIO + "), " +
            "FOREIGN KEY (" + COL_ID_ADMIN + ") REFERENCES " + TABLA_ADMINISTRADOR + " (" + COL_ID_ADMIN + "));";

    private static final String SQL_CREAR_DETALLE_REPORTE = "CREATE TABLE " + TABLA_DETALLE_REPORTE + " (" +
            COL_ID_DETALLE_REPORTE + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_ID_REPORTE + " INTEGER NOT NULL, " +
            COL_MOTIVO + " TEXT NOT NULL, " +
            COL_EVIDENCIA + " TEXT NOT NULL, " +
            "FOREIGN KEY (" + COL_ID_REPORTE + ") REFERENCES " + TABLA_REPORTE + " (" + COL_ID_REPORTE + "));";

    private static final String SQL_CREAR_AYUDANTE = "CREATE TABLE " + TABLA_AYUDANTE + " (" +
            COL_ID_AYUDANTE + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_ID_USUARIO + " INTEGER NOT NULL UNIQUE, " +
            COL_NOMBRE + " TEXT NOT NULL, " +
            COL_PARENTESCO + " TEXT NOT NULL, " +
            "FOREIGN KEY (" + COL_ID_USUARIO + ") REFERENCES " + TABLA_USUARIO + " (" + COL_ID_USUARIO + "));";

    private static final String[] TABLAS_EN_ORDEN_DE_BORRADO = {
            TABLA_AYUDANTE, TABLA_DETALLE_REPORTE, TABLA_REPORTE, TABLA_SOLICITUD,
            TABLA_DETALLE_PUB, TABLA_ENCABEZADO_PUB, TABLA_PUNTO_ENTREGA,
            TABLA_ONG_HOSPITAL, TABLA_MEDICAMENTO, TABLA_ADMINISTRADOR, TABLA_USUARIO
    };

    public AidoraDbHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL(SQL_CREAR_USUARIO);
        db.execSQL(SQL_CREAR_ADMINISTRADOR);
        db.execSQL(SQL_CREAR_MEDICAMENTO);
        db.execSQL(SQL_CREAR_ONG_HOSPITAL);
        db.execSQL(SQL_CREAR_PUNTO_ENTREGA);
        db.execSQL(SQL_CREAR_ENCABEZADO_PUB);
        db.execSQL(SQL_CREAR_DETALLE_PUB);
        db.execSQL(SQL_CREAR_SOLICITUD);
        db.execSQL(SQL_CREAR_REPORTE);
        db.execSQL(SQL_CREAR_DETALLE_REPORTE);
        db.execSQL(SQL_CREAR_AYUDANTE);
        sembrarPuntosEntrega(db);
    }

    private void sembrarPuntosEntrega(SQLiteDatabase db){
        String[][] puntos = {
                {"Farmacia DIF", "Farmacia DIF, Xochicalco 1000, Sta Cruz Atoyac, Benito Juárez, 03310 Ciudad de México, CDMX", "Centro Comunitario"},
                {"CARDI", "CARDI, C. Dr. Lucio 244, Doctores, Cuauhtémoc, 06720 Ciudad de México, CDMX", "Centro Comunitario"},
                {"Banco Tapitas", "Banco de Tapitas A.C., Playa Pichilingue 31, Militar Marte, Iztacalco, 08830 Ciudad de México, CDMX", "ONG"},
        };
        for (String[] p : puntos) {
            db.execSQL("INSERT INTO " + TABLA_PUNTO_ENTREGA + " (" + COL_NOMBRE_PUNTO + ", " + COL_DIRECCION + ", " + COL_TIPO +
                    ") VALUES (?, ?, ?)", p);
        }
    }
    /**
     * Pruebas: se borran todas las tablas y se crean de nuevo (se pierden los datos de prueba).
     * Pruduccion: no se borra nada; se migra por versión conservando los datos, por ejemplo: if (versionAnterior < 3) db.execSQL("ALTER TABLE usuario ADD COLUMN telefono TEXT");
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int nuevaVersion){
        reiniciarEsquema(db);
    }
    @Override
    public void onDowngrade(SQLiteDatabase db, int versionAnterior, int nuevaVersion){
        reiniciarEsquema(db);
    }

    private void reiniciarEsquema(SQLiteDatabase db){
        for (String tabla : TABLAS_EN_ORDEN_DE_BORRADO) {
            db.execSQL("DROP TABLE IF EXISTS " + tabla);
        }
        onCreate(db);
    }
}