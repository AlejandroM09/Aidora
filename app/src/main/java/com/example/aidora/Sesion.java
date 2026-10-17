package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Sesion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sesion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.sesion), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageButton btnIrMenu = findViewById(R.id.nav_home);
        final ImageButton btnMisPublicaciones = findViewById(R.id.nav_requests);
        final Button btnRegistrar = findViewById(R.id.btnRegistrar);
        final Button btnEditarPerfil = findViewById(R.id.btnEditarPerfil);

        btnIrMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMenu = new Intent(Sesion.this, MenuPrincipal.class);
                startActivity(irMenu);
            }
        });

        btnMisPublicaciones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMisPublicaciones = new Intent(Sesion.this, MisPublicaciones.class);
                startActivity(irMisPublicaciones);
            }
        });

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irRegistrarAyudante = new Intent(Sesion.this, RegistrarAyudante.class);
                startActivity(irRegistrarAyudante);
            }
        });

        btnEditarPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irEditarPerfil = new Intent(Sesion.this, EditarPerfil.class);
                startActivity(irEditarPerfil);
            }
        });
    }
}