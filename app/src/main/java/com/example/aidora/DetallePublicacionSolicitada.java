package com.example.aidora;

import android.os.Bundle;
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
import com.example.aidora.Modelo.PuntoEntrega;
import com.example.aidora.Utilidades.Mapa;
import com.example.aidora.Utilidades.PuntosEncuentros;

public class DetallePublicacionSolicitada extends AppCompatActivity {
    public static final String EXTRA_UBICACION = "EXTRA_UBICACION";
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

        String nombreUbicacion = getIntent().getStringExtra(EXTRA_UBICACION);
        final PuntoEntrega punto = PuntosEncuentros.buscarPorNombre(nombreUbicacion);

        if (punto != null) {
            txtPuntoEncuentro.setText(punto.getNombrePunto());
        }

        btnVerMapa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Mapa.abrir(DetallePublicacionSolicitada.this, punto);
            }
        });

        String estado = getIntent().getStringExtra(DetallePublicacion.EXTRA_ESTADO);
        if (Publicacion.ESTADO_PROCESO.equals(estado)) {
            txtEstado.setText(R.string.txt_en_proceso);
        }
        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}