package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aidora.Adaptador.Adaptador;
import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.Modelo.PublicacionDAO;
import com.example.aidora.Utilidades.SesionUsuario;

import java.util.ArrayList;
import java.util.List;

public class MisDonaciones extends AppCompatActivity {

    private static final int SOLICITADAS=0;
    private static final int ACTIVAS=1;
    private static final int ENTREGADAS=2;

    private final List<Publicacion> todas=new ArrayList<>();
    private Adaptador adapter;
    private int filtroActual = SOLICITADAS;
    private Button btnSolicitadas,btnActivas,btnEntregadas;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mis_donaciones);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.misDonaciones), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final TextView txtBuscarMedicamentos = findViewById(R.id.txtBuscar);
        final TextView txtDonaciones = findViewById(R.id.txtDonaciones);
        int desde = SelectorAnimado.SIN_ANIMACION;
        if (savedInstanceState == null) {
            desde = getIntent().getIntExtra(SelectorAnimado.EXTRA_DESDE, SelectorAnimado.SIN_ANIMACION);
        }
        SelectorAnimado.configurar(findViewById(R.id.selector), findViewById(R.id.indicador),
                txtBuscarMedicamentos, txtDonaciones, SelectorAnimado.PESTANA_DONACIONES, desde);

        final ImageButton btnNavegadorPersonita = findViewById(R.id.nav_profile);
        final ImageButton btnAgregarDonacion = findViewById(R.id.nav_add);
        final ImageButton btnMisPublicaciones = findViewById(R.id.nav_requests);

        btnNavegadorPersonita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irSesion = new Intent(MisDonaciones.this, Sesion.class);
                startActivity(irSesion);
            }
        });

        btnAgregarDonacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irAgregar = new Intent(MisDonaciones.this, PublicarMedicamento.class);
                startActivity(irAgregar);
            }
        });

        btnMisPublicaciones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMisPublicaciones = new Intent(MisDonaciones.this, MisPublicaciones.class);
                startActivity(irMisPublicaciones);
            }
        });

        txtBuscarMedicamentos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMenu = new Intent(MisDonaciones.this, MenuPrincipal.class);
                irMenu.putExtra(SelectorAnimado.EXTRA_DESDE, SelectorAnimado.PESTANA_DONACIONES);
                startActivity(irMenu);
                finish();
                overridePendingTransition(0, 0);

            }
        });

        btnSolicitadas=findViewById(R.id.btnSolicitadas);
        btnActivas=findViewById(R.id.btnActivas);
        btnEntregadas=findViewById(R.id.btnEntregadas);

        RecyclerView recyclerView=findViewById(R.id.rvDonaciones);

        adapter = new Adaptador(new ArrayList<>());

        adapter.setOnItemClickListener(new Adaptador.OnItemClickListener() {
            @Override
            public void onItemClick(Publicacion p) {
                Intent intent;
                if (p.estaEntregada()){
                    intent=new Intent(MisDonaciones.this,DetallePublicacion.class);
                }else {
                    intent=new Intent(MisDonaciones.this,DetallePublicacionSolicitada.class);
                }
                intent.putExtra(DetallePublicacion.EXTRA_ESTADO,p.getEstado());
                intent.putExtra(DetallePublicacion.EXTRA_ID_PUBLICACION, p.getIdPublicacion());
                intent.putExtra(DetallePublicacionSolicitada.EXTRA_ID_SOLICITUD, p.getIdSolicitud());
                startActivity(intent);
            }
        });
        recyclerView.setAdapter(adapter);

        btnSolicitadas.setOnClickListener(v -> filtrar(SOLICITADAS));
        btnActivas.setOnClickListener(v -> filtrar(ACTIVAS));
        btnEntregadas.setOnClickListener(v -> filtrar(ENTREGADAS));

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter == null) return;
        todas.clear();
        todas.addAll(new PublicacionDAO(this).obtenerSolicitadasPor(SesionUsuario.obtenerId(this)));
        filtrar(filtroActual);
    }


    private void filtrar(int filtro) {
        filtroActual = filtro;
        List<Publicacion> resultado = new ArrayList<>();
        for (Publicacion p : todas) {
            boolean mostrar;
            switch (filtro) {
                case ACTIVAS:
                    mostrar = p.estaEnProceso();
                    break;
                case ENTREGADAS:
                    mostrar = p.estaEntregada();
                    break;
                default:                       // SOLICITADAS
                    mostrar = p.estaSolicitada();
                    break;
            }
            if (mostrar) resultado.add(p);
        }
        adapter.actualizar(resultado);

        pintarBoton(btnSolicitadas, filtro == SOLICITADAS);
        pintarBoton(btnActivas, filtro == ACTIVAS);
        pintarBoton(btnEntregadas, filtro == ENTREGADAS);
    }

    private void pintarBoton(Button boton, boolean seleccionado) {
        boton.setBackgroundResource(seleccionado ? R.drawable.caja_solicitar : R.drawable.selector_fondo);
        boton.setTextColor(ContextCompat.getColor(this,
                seleccionado ? R.color.color_text_on_dark : R.color.color_text_primary));
    }
}