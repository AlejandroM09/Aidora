package com.example.aidora;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.core.content.ContextCompat;

import com.example.aidora.Adaptador.Adaptador;
import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.Modelo.PublicacionDAO;
import com.example.aidora.Utilidades.SesionUsuario;
import com.example.aidora.R;

import java.util.ArrayList;
import java.util.List;

public class MisPublicaciones extends AppCompatActivity {

    private static final int TODAS=0;
    private static final int ACTIVAS=1;
    private static final int ENTREGADAS=2;

    private final List<Publicacion> todas=new ArrayList<>();
    private Adaptador adapter;
    private int filtroActual = TODAS;
    private Button btnTodas, btnActivas, btnEntregadas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mis_publicaciones);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.misPublicaciones), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageButton btnNavegadorPersonita = findViewById(R.id.nav_profile);
        final ImageButton btnIrMenu = findViewById(R.id.nav_home);
        btnNavegadorPersonita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irSesion = new Intent(MisPublicaciones.this, Sesion.class);
                startActivity(irSesion);
            }
        });

        btnIrMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irMenu = new Intent(MisPublicaciones.this, MenuPrincipal.class);
                startActivity(irMenu);
            }
        });

        btnTodas = findViewById(R.id.btnTodas);
        btnActivas = findViewById(R.id.btnActivas);
        btnEntregadas = findViewById(R.id.btnEntregadas);

        RecyclerView recyclerView =findViewById(R.id.rvPublicaciones);

        adapter=new Adaptador(new ArrayList<>());

        adapter.setOnItemClickListener(new Adaptador.OnItemClickListener() {
            @Override
            public void onItemClick(Publicacion p) {
                Intent intent;
                if (p.estaSolicitada()){
                    intent=new Intent(MisPublicaciones.this, SolicitudPublicacion.class);
                }else {
                    intent=new Intent(MisPublicaciones.this,DetallePublicacion.class);
                    intent.putExtra(DetallePublicacion.ES_PROPIA,true);
                    intent.putExtra(DetallePublicacion.EXTRA_ESTADO,p.getEstado());
                }
                intent.putExtra(DetallePublicacion.EXTRA_ID_PUBLICACION, p.getIdPublicacion());
                startActivity(intent);

            }
        });

        recyclerView.setAdapter(adapter);

        btnTodas.setOnClickListener(v -> filtrar(TODAS));
        btnActivas.setOnClickListener(v -> filtrar(ACTIVAS));
        btnEntregadas.setOnClickListener(v -> filtrar(ENTREGADAS));

        filtrar(TODAS);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter == null) return;
        todas.clear();
        todas.addAll(new PublicacionDAO(this).obtenerPorUsuario(SesionUsuario.obtenerId(this)));
        filtrar(filtroActual);
    }


    private void filtrar(int filtro) {
        filtroActual= filtro;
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
                default:
                    mostrar = p.estaPendiente();
                    break;
            }
            if (mostrar) resultado.add(p);
        }
        adapter.actualizar(resultado);

        pintarBoton(btnTodas, filtro == TODAS);
        pintarBoton(btnActivas, filtro == ACTIVAS);
        pintarBoton(btnEntregadas, filtro == ENTREGADAS);
    }

    private void pintarBoton(Button boton, boolean seleccionado) {
        boton.setBackgroundResource(seleccionado ? R.drawable.caja_solicitar : R.drawable.selector_fondo);
        boton.setTextColor(ContextCompat.getColor(this,
                seleccionado ? R.color.color_text_on_dark : R.color.color_text_primary));
    }
}