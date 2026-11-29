package com.example.aidora;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aidora.Modelo.Publicacion;
import android.widget.Button;
import android.widget.Toast;
import com.example.aidora.Modelo.PublicacionDAO;
import com.example.aidora.Modelo.PuntoEntrega;
import com.example.aidora.Modelo.PuntoEntregaDAO;
import com.example.aidora.Modelo.Solicitud;
import com.example.aidora.Modelo.SolicitudDAO;
import com.example.aidora.Utilidades.DetalleVista;
import com.example.aidora.Utilidades.Fechas;
import com.example.aidora.Utilidades.Mapa;
import com.example.aidora.Utilidades.SesionUsuario;



public class DetallePublicacionSolicitada extends AppCompatActivity {
    public static final String EXTRA_ID_SOLICITUD = "EXTRA_ID_SOLICITUD";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle_publicacion_solicitada);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detalleMedicinaSolicitada), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageView btnRegresar = findViewById(R.id.btnBack);

        final TextView txtEstado = findViewById(R.id.txtDisponible);
        final TextView txtPuntoEncuentro = findViewById(R.id.txtPuntoEncuentro);
        final Button btnVerMapa = findViewById(R.id.btnVerEnMapa);
        final Button btnMarcarEntregado = findViewById(R.id.btnMarcarEntregado);




        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        final int idPublicacion = getIntent().getIntExtra(DetallePublicacion.EXTRA_ID_PUBLICACION, -1);
        final int idSolicitud = getIntent().getIntExtra(EXTRA_ID_SOLICITUD, -1);

        final Publicacion pub = new PublicacionDAO(this).obtenerPorId(idPublicacion);
        if (pub == null) {
            Toast.makeText(this, R.string.msg_publicacion_no_encontrada, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        DetalleVista.llenar(this, pub);

        String estado = getIntent().getStringExtra(DetallePublicacion.EXTRA_ESTADO);
        txtEstado.setText(DetalleVista.textoEstado(estado));

        final PuntoEntrega punto = new PuntoEntregaDAO(this).obtenerPorId(pub.getIdPunto());
        if (punto != null) {
            String texto = punto.getNombrePunto();
            Solicitud solicitud = new SolicitudDAO(this).obtenerPorId(idSolicitud);
            if (solicitud != null && solicitud.getFechaEntrega() != null) {
                texto += " · " + Fechas.isoAPantalla(solicitud.getFechaEntrega());
                if (solicitud.getHoraEntrega() != null) texto += " " + solicitud.getHoraEntrega();
            }
            txtPuntoEncuentro.setText(texto);
        }

        btnVerMapa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Mapa.abrir(DetallePublicacionSolicitada.this, punto);
            }
        });

        if (Publicacion.ESTADO_PROCESO.equals(estado)) {
            btnMarcarEntregado.setVisibility(View.VISIBLE);
            btnMarcarEntregado.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent irMarcar = new Intent(DetallePublicacionSolicitada.this, MarcarEntregado.class);
                    irMarcar.putExtra(DetallePublicacion.EXTRA_ID_PUBLICACION, idPublicacion);
                    irMarcar.putExtra(EXTRA_ID_SOLICITUD, idSolicitud);
                    startActivity(irMarcar);
                    finish();
                }
            });
        }
    }

}
