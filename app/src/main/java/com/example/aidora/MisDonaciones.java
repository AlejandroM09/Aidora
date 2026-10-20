package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aidora.Adaptador.Adaptador;
import com.example.aidora.Modelo.Publicacion;

import java.util.ArrayList;
import java.util.List;

public class MisDonaciones extends AppCompatActivity {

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
        RecyclerView recyclerView;
        recyclerView =findViewById(R.id.rvDonaciones);
        List<Publicacion> publicaciones = new ArrayList<>();
        publicaciones.add(new Publicacion("201M2004 SSA VI", "Parecetamol", "IJS3H00", "Solicitado"));
        Adaptador adapter = new Adaptador(publicaciones);

        adapter.setOnItemClickListener(new Adaptador.OnItemClickListener() {
            @Override
            public void onItemClick(Publicacion p) {
                Intent irDetalleSolicitada = new Intent(MisDonaciones.this, DetallePublicacionSolicitada.class);
                startActivity(irDetalleSolicitada);
            }
        });
        recyclerView.setAdapter(adapter);
    }
}