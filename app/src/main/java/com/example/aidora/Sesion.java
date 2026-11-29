package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aidora.Modelo.Ayudante;
import com.example.aidora.Modelo.AyudanteDAO;
import com.example.aidora.Modelo.Usuario;
import com.example.aidora.Modelo.UsuarioDAO;
import com.example.aidora.Utilidades.DetalleVista;
import com.example.aidora.Utilidades.SesionUsuario;


public class Sesion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SesionUsuario.requerir(this)) return;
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
        final Button btnCerrarSesion = findViewById(R.id.btnCerrarSesion);


        btnCerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SesionUsuario.cerrar(Sesion.this);

                Intent irInicio = new Intent(Sesion.this, MainActivity.class);
                irInicio.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(irInicio);
            }
        });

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

    @Override
    protected void onResume() {
        super.onResume();
        if (!SesionUsuario.hayUsuario(this)) return;
        cargarPerfil();
    }
    private void cargarPerfil() {
        int idUsuario = SesionUsuario.obtenerId(this);
        UsuarioDAO usuarioDAO = new UsuarioDAO(this);
        Usuario usuario = usuarioDAO.obtenerUsuarioPorId(idUsuario);

        if (usuario == null) {
            SesionUsuario.cerrar(this);
            SesionUsuario.requerir(this);
            return;
        }

        DetalleVista.poner(this, R.id.txtNombreUsuario, usuario.getEmail());
        DetalleVista.poner(this, R.id.txtNombreCompleto,
                getString(R.string.fmt_perfil_nombre, (usuario.getNombre() + " " + usuario.getApellido()).trim()));
        DetalleVista.poner(this, R.id.txtContraseña, getString(R.string.fmt_perfil_password, "••••••••"));
        DetalleVista.poner(this, R.id.txtEntregadas,
                getString(R.string.fmt_perfil_entregadas, usuarioDAO.contarEntregadas(idUsuario)));
        DetalleVista.poner(this, R.id.txtRecibidas,
                getString(R.string.fmt_perfil_recibidas, usuarioDAO.contarRecibidas(idUsuario)));

        Ayudante ayudante = new AyudanteDAO(this).obtenerPorUsuario(idUsuario);
        TextView txtApoyo = findViewById(R.id.txtApoyo);
        if (ayudante == null) {
            txtApoyo.setText(R.string.txt_ayudante_ninguno);
        } else {
            txtApoyo.setText(ayudante.getNombre() + " (" + ayudante.getParentesco() + ")");
        }
    }
}
