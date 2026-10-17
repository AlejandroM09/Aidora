package com.example.aidora;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.ImageButton;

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

public class MisPublicaciones extends AppCompatActivity {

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
        final ImageButton btnMisPublicaciones = findViewById(R.id.nav_requests);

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

        btnMisPublicaciones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMisPublicaciones = new Intent(MisPublicaciones.this, MisPublicaciones.class);
                startActivity(irMisPublicaciones);
            }
        });

        RecyclerView recyclerView;
        recyclerView =findViewById(R.id.rvPublicaciones);
        List<Publicacion> publicaciones = new ArrayList<>();
        publicaciones.add(new Publicacion("201M2004 SSA VI", "Parecetamol", "IJS3H00", "Disponible"));
        Adaptador adapter = new Adaptador(publicaciones);

        adapter.setOnItemClickListener(new Adaptador.OnItemClickListener() {
            @Override
            public void onItemClick(Publicacion p) {
                Intent irSolicitud = new Intent(MisPublicaciones.this, SolicitudPublicacion.class);
                startActivity(irSolicitud);
            }
        });

        recyclerView.setAdapter(adapter);
    }
}