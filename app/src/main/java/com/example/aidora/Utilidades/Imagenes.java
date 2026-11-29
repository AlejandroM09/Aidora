package com.example.aidora.Utilidades;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.widget.ImageView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;
public class Imagenes {
    private Imagenes() { }

    public static String guardarCopia(Context c, Uri origen) throws IOException {
        File carpeta = new File(c.getFilesDir(), "imagenes");
        if (!carpeta.exists() && !carpeta.mkdirs()) {
            throw new IOException("No se pudo crear la carpeta de imagenes");
        }
        File destino = new File(carpeta, UUID.randomUUID().toString() + ".jpg");

        try (InputStream in = c.getContentResolver().openInputStream(origen);
             OutputStream out = new FileOutputStream(destino)) {
            if (in == null) throw new IOException("No se pudo leer la imagen");
            byte[] buffer = new byte[8192];
            int leidos;
            while ((leidos = in.read(buffer)) != -1) {
                out.write(buffer, 0, leidos);
            }
        }
        return destino.getAbsolutePath();
    }

    public static void mostrar(ImageView vista, String ruta) {
        if (ruta == null || !new File(ruta).exists()) return;

        BitmapFactory.Options limites = new BitmapFactory.Options();
        limites.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(ruta, limites);

        int lado = Math.max(limites.outWidth, limites.outHeight);
        int muestra = 1;
        while (lado / muestra > 1280) muestra *= 2;

        BitmapFactory.Options opciones = new BitmapFactory.Options();
        opciones.inSampleSize = muestra;
        Bitmap bmp = BitmapFactory.decodeFile(ruta, opciones);
        if (bmp != null) vista.setImageBitmap(bmp);
    }

}
