package com.example.aidora;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.Toast;
import android.content.Intent;

import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.Modelo.PublicacionDAO;
import com.example.aidora.Modelo.SolicitudDAO;
import com.example.aidora.Utilidades.DetalleVista;
import com.example.aidora.Utilidades.SesionUsuario;

public class MarcarEntregado extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_marcar_entregado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.marcarEntregado), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageView btnRegresar = findViewById(R.id.btnBack);
        final Button btnMarcar = findViewById(R.id.btnSolicitar);
        final RatingBar ratingEntrega = findViewById(R.id.ratingEntrega);

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        final int idPublicacion = getIntent().getIntExtra(DetallePublicacion.EXTRA_ID_PUBLICACION, -1);
        final int idSolicitud = getIntent().getIntExtra(DetallePublicacionSolicitada.EXTRA_ID_SOLICITUD, -1);

        final Publicacion pub = new PublicacionDAO(this).obtenerPorId(idPublicacion);
        if (pub == null) {
            Toast.makeText(this, R.string.msg_publicacion_no_encontrada, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        DetalleVista.llenar(this, pub);

        btnMarcar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int calificacion = Math.round(ratingEntrega.getRating());
                if (calificacion < 1) {
                    Toast.makeText(MarcarEntregado.this, R.string.msg_calificacion_obligatoria, Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean ok;
                try {
                    ok = new SolicitudDAO(MarcarEntregado.this).completarEntrega(idSolicitud, idPublicacion, calificacion);
                } catch (Exception e) {
                    ok = false;
                }

                if (ok) {
                    Toast.makeText(MarcarEntregado.this, R.string.msg_entrega_confirmada, Toast.LENGTH_SHORT).show();
                    Intent irDonaciones = new Intent(MarcarEntregado.this, MisDonaciones.class);
                    irDonaciones.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(irDonaciones);
                    finish();
                } else {
                    Toast.makeText(MarcarEntregado.this, R.string.msg_error_bd, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}