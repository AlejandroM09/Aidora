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

public class DetallePublicacionSolicitada extends AppCompatActivity {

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