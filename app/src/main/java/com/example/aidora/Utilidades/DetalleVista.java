package com.example.aidora.Utilidades;

import android.app.Activity;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.IdRes;
import androidx.annotation.StringRes;

import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.R;
public class DetalleVista {
    private DetalleVista() { }

    public static void llenar(Activity a, Publicacion p) {
        poner(a, R.id.txtNombreDetalle, p.getNombre());
        poner(a, R.id.txtRegistroSanitario, p.getRs());
        poner(a, R.id.txtLote, p.getLote());
        poner(a, R.id.txtFechaCaducidad, Fechas.formatear(p.getCaducidad()));
        poner(a, R.id.txtPuntoEncuentro, p.getPuntoEntrega());

        ImageView img = a.findViewById(R.id.imgMedicamento);
        if (img != null) Imagenes.mostrar(img, p.getImagen());
    }

    public static void poner(Activity a, @IdRes int id, String texto) {
        TextView tv = a.findViewById(id);
        if (tv != null) tv.setText(texto == null ? "" : texto);
    }

    @StringRes
    public static int textoEstado(String estado) {
        if (Publicacion.ESTADO_PROCESO.equals(estado)) return R.string.txt_en_proceso;
        if (Publicacion.ESTADO_ENTREGADO.equals(estado)) return R.string.txt_entregado;
        if (Publicacion.ESTADO_SOLICITADO.equals(estado)) return R.string.txt_solicitada;
        return R.string.txt_disponible;
    }

}
