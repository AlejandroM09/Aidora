package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SolicitudPublicacion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_solicitud_publicacion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detalleMiPublicacion), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageButton btnNavegadorPersonita = findViewById(R.id.nav_profile);
        final ImageButton btnIrMenu = findViewById(R.id.nav_home);
        final ImageButton btnMisPublicaciones = findViewById(R.id.nav_requests);
        final ImageView btnRegresar = findViewById(R.id.btnBack);

        SelectorFecha.configurar(this, findViewById(R.id.etFechaEntrega), R.string.txt_fecha_entrega);

        btnNavegadorPersonita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irSesion = new Intent(SolicitudPublicacion.this, Sesion.class);
                startActivity(irSesion);
            }
        });

        btnIrMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMenu = new Intent(SolicitudPublicacion.this, MenuPrincipal.class);
                startActivity(irMenu);
            }
        });

        btnMisPublicaciones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMisPublicaciones = new Intent(SolicitudPublicacion.this, MisPublicaciones.class);
                startActivity(irMisPublicaciones);
            }
        });

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMisPublicaciones = new Intent(SolicitudPublicacion.this, MisPublicaciones.class);
                startActivity(irMisPublicaciones);
            }
        });
    }
}