package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aidora.Modelo.Ayudante;
import com.example.aidora.Modelo.AyudanteDAO;
import com.example.aidora.Utilidades.SesionUsuario;
import com.example.aidora.Utilidades.Validaciones;

public class RegistrarAyudante extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registrar_ayudante);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.registrarAyudante), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        final ImageView btnRegresar = findViewById(R.id.btnBack);
        final Button btnRegistrar = findViewById(R.id.btnRegistrarAyudante);
        final EditText etNombreAyudante = findViewById(R.id.etNombreAyudante);
        final Spinner spParentesco = findViewById(R.id.spParentesco);

        final int idUsuario = SesionUsuario.obtenerId(this);
        final AyudanteDAO ayudanteDAO = new AyudanteDAO(this);

        Ayudante existente = ayudanteDAO.obtenerPorUsuario(idUsuario);
        if (existente != null) {
            etNombreAyudante.setText(existente.getNombre());
            Adapter opciones = spParentesco.getAdapter();
            for (int i = 0; i < opciones.getCount(); i++) {
                if (existente.getParentesco().equals(String.valueOf(opciones.getItem(i)))) {
                    spParentesco.setSelection(i);
                    break;
                }
            }
        }

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irRegresar = new Intent(RegistrarAyudante.this, Sesion.class);
                startActivity(irRegresar);
            }
        });

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!Validaciones.validarNombreCompleto(RegistrarAyudante.this, etNombreAyudante)) return;

                Object seleccion = spParentesco.getSelectedItem();
                if (seleccion == null) return;

                boolean ok;
                try {
                    ok = ayudanteDAO.guardar(new Ayudante(idUsuario,
                            etNombreAyudante.getText().toString().trim(),
                            seleccion.toString()));
                } catch (Exception e) {
                    ok = false;
                }

                if (ok) {
                    Toast.makeText(RegistrarAyudante.this, R.string.msg_ayudante_guardado, Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(RegistrarAyudante.this, R.string.msg_error_bd, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}