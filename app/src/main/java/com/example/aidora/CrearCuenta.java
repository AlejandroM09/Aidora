package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CrearCuenta extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crear_cuenta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.crearCuenta), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final Button btnEnviar = findViewById(R.id.btnEnviar);
        final TextView txtCambiar = findViewById(R.id.txtIniciarSesion);

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMenu = new Intent(CrearCuenta.this, MenuPrincipal.class);
                startActivity(irMenu);
            }
        });
        txtCambiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irInicio = new Intent(CrearCuenta.this, IniciarSesion.class);
                startActivity(irInicio);
            }
        });
    }
}