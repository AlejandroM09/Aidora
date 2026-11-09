package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aidora.Modelo.Publicacion;

public class DetallePublicacion extends AppCompatActivity {

    public static final String ES_PROPIA="ES_PROPIA";
    public static final String EXTRA_ESTADO="EXTRA_ESTADO";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle_publicacion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detalleMedicina), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageView btnRegresar = findViewById(R.id.btnBack);
        final Button btnSolicitar = findViewById(R.id.btnSolicitar);
        final TextView txtEstado=findViewById(R.id.txtDisponible);

        final boolean esPropia=getIntent().getBooleanExtra(ES_PROPIA,false);
        final String estado=getIntent().getStringExtra(EXTRA_ESTADO);
        final boolean entregada=Publicacion.ESTADO_ENTREGADO.equals(estado);

        if (Publicacion.ESTADO_PROCESO.equals(estado)){
            txtEstado.setText(R.string.txt_en_proceso);
        }else if (entregada){
            txtEstado.setText(R.string.txt_entregado);
        }

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        if(esPropia){
            btnSolicitar.setVisibility(View.GONE);
        }else if (entregada){
            btnSolicitar.setText(R.string.btn_reportar_incidencia);
            btnSolicitar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(DetallePublicacion.this,ReporteIncidencia.class));
                }
            });
        }else {
            btnSolicitar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(DetallePublicacion.this,MisDonaciones.class));
                }
            });
        }

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Class<?> destino=esPropia?MisPublicaciones.class:MenuPrincipal.class;
                Intent irRegresar = new Intent(DetallePublicacion.this, MenuPrincipal.class);
                startActivity(irRegresar);
            }
        });
    }
}