package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.Modelo.PublicacionDAO;
import com.example.aidora.Modelo.PuntoEntrega;
import com.example.aidora.Modelo.PuntoEntregaDAO;
import com.example.aidora.Modelo.SolicitudDAO;
import com.example.aidora.Utilidades.DetalleVista;
import com.example.aidora.Utilidades.Mapa;
import com.example.aidora.Utilidades.SesionUsuario;


public class DetallePublicacion extends AppCompatActivity {

    public static final String ES_PROPIA="ES_PROPIA";
    public static final String EXTRA_ESTADO="EXTRA_ESTADO";
    public static final String EXTRA_ID_PUBLICACION = "EXTRA_ID_PUBLICACION";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SesionUsuario.requerir(this)) return;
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
        final Button btnVerMapa = findViewById(R.id.btnVerEnMapa);

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        final int idUsuario = SesionUsuario.obtenerId(this);
        final int idPublicacion = getIntent().getIntExtra(EXTRA_ID_PUBLICACION, -1);
        final Publicacion pub = new PublicacionDAO(this).obtenerPorId(idPublicacion);

        if(pub == null){
            Toast.makeText(this, R.string.msg_publicacion_no_encontrada, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        DetalleVista.llenar(this, pub);

        final boolean esPropia=getIntent().getBooleanExtra(ES_PROPIA,false) || pub.getIdUsuario() == idUsuario;
        final String estado=getIntent().getStringExtra(EXTRA_ESTADO);
        final boolean entregada=Publicacion.ESTADO_ENTREGADO.equals(estado);


        txtEstado.setText(DetalleVista.textoEstado(estado));

        final PuntoEntrega punto = new PuntoEntregaDAO(this).obtenerPorId(pub.getIdPunto());
        btnVerMapa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Mapa.abrir(DetallePublicacion.this, punto);
            }
        });
        if(esPropia){
            btnSolicitar.setVisibility(View.GONE);
        } else if(entregada){
            btnSolicitar.setText(R.string.btn_reportar_incidencia);
            btnSolicitar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent irReporte = new Intent(DetallePublicacion.this, ReporteIncidencia.class);
                    irReporte.putExtra(EXTRA_ID_PUBLICACION, idPublicacion);
                    startActivity(irReporte);
                }
            });
        } else{
            btnSolicitar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    long resultado;
                    try{
                        resultado = new SolicitudDAO(DetallePublicacion.this).solicitarPublicacion(idUsuario, idPublicacion);
                    } catch (Exception e){
                        Toast.makeText(DetallePublicacion.this, R.string.msg_error_bd, Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if(resultado > 0){
                        Toast.makeText(DetallePublicacion.this, R.string.msg_solicitud_enviada, Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(DetallePublicacion.this, MisDonaciones.class));
                        finish();
                    }else if (resultado == SolicitudDAO.YA_SOLICITADA) {
                        Toast.makeText(DetallePublicacion.this, R.string.msg_ya_solicitada, Toast.LENGTH_SHORT).show();
                    } else if (resultado == SolicitudDAO.ES_PROPIA) {
                        Toast.makeText(DetallePublicacion.this, R.string.msg_es_propia, Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(DetallePublicacion.this, R.string.msg_no_disponible, Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
    }
}