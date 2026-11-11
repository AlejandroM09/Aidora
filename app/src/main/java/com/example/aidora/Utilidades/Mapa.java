package com.example.aidora.Utilidades;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import com.example.aidora.Modelo.PuntoEncuentro;
import com.example.aidora.R;
public class Mapa {
    private Mapa() { }

    public static void abrir(Context c, PuntoEncuentro punto) {
        if (punto == null) {
            Toast.makeText(c, c.getString(R.string.msg_sin_ubicacion), Toast.LENGTH_SHORT).show();
            return;
        }

        Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(punto.getDireccion()));

        try {
            c.startActivity(new Intent(Intent.ACTION_VIEW, uri));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(c, c.getString(R.string.msg_sin_mapa), Toast.LENGTH_SHORT).show();
        }
    }
}
