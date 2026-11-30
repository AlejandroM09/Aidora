package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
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
import com.example.aidora.Modelo.PublicacionDAO;
import com.example.aidora.Utilidades.SesionUsuario;

import java.util.ArrayList;
import java.util.List;

public class MenuPrincipal extends AppCompatActivity {

    private Adaptador adapter;
    private EditText etBuscar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.menuPrincipal), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final TextView txtMisDonaciones = findViewById(R.id.txtDonaciones);
        final TextView txtBuscar = findViewById(R.id.txtBuscar);

        final ImageButton btnNavegadorPersonita = findViewById(R.id.nav_profile);
        final ImageButton btnAgregarDonacion = findViewById(R.id.nav_add);
        final ImageButton btnMisPublicaciones = findViewById(R.id.nav_requests);

        btnNavegadorPersonita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irSesion = new Intent(MenuPrincipal.this, Sesion.class);
                startActivity(irSesion);
            }
        });

        btnAgregarDonacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irAgregar = new Intent(MenuPrincipal.this, PublicarMedicamento.class);
                startActivity(irAgregar);
            }
        });

        btnMisPublicaciones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMisPublicaciones = new Intent(MenuPrincipal.this, MisPublicaciones.class);
                startActivity(irMisPublicaciones);
            }
        });

        txtMisDonaciones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irMisDonaciones = new Intent(MenuPrincipal.this, MisDonaciones.class);
                startActivity(irMisDonaciones);
                finish();
                overridePendingTransition(0, 0);

            }
        });

        RecyclerView recyclerView = findViewById(R.id.rvMedicamentos);

        adapter = new Adaptador(new ArrayList<>());

        adapter.setOnItemClickListener(new Adaptador.OnItemClickListener() {
            @Override
            public void onItemClick(Publicacion p) {
                Intent irDetalle = new Intent(MenuPrincipal.this, DetallePublicacion.class);
                irDetalle.putExtra(DetallePublicacion.EXTRA_PUBLICACION, p);
                startActivity(irDetalle);
            }
        });

        recyclerView.setAdapter(adapter);
        etBuscar = findViewById(R.id.etBuscar);
        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                cargarMedicamentos();
            }
        });

    }
    private void cargarMedicamentos() {
        int idUsuario = SesionUsuario.obtenerId(this);
        String texto = etBuscar.getText().toString().trim();
        PublicacionDAO dao = new PublicacionDAO(this);

        if (texto.isEmpty()) {
            adapter.actualizar(dao.obtenerDisponibles(idUsuario));
        } else {
            adapter.actualizar(dao.buscarDisponibles(texto, idUsuario));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter == null || etBuscar == null) return;
        cargarMedicamentos();
    }
}

