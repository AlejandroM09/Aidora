package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;



import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        setTheme(R.style.SplashTheme);

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio_aidora);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layoutPrincipal), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final Button btnCrearCuenta = findViewById(R.id.btnCrearCuenta);
        final Button btnIniciarCesion = findViewById(R.id.btnIniciarSesion);

        btnCrearCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent irCrearPantall = new Intent(MainActivity.this, CrearCuenta.class);
                startActivity(irCrearPantall);
            }
        });

        btnIniciarCesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent irIniciarSecion = new Intent(MainActivity.this, IniciarSesion.class);
                startActivity(irIniciarSecion);
            }
        });
    }
}