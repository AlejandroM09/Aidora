package com.example.aidora;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aidora.Modelo.Usuario;
import com.example.aidora.Modelo.UsuarioDAO;
import com.example.aidora.Utilidades.SesionUsuario;
import com.example.aidora.Utilidades.Validaciones;

public class EditarPerfil extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_perfil);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.editarPerfil), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageView btnRegresar = findViewById(R.id.btnBack);
        final Button btnGuardar = findViewById(R.id.btnGuardar);
        final EditText etUsuario = findViewById(R.id.etUsuario);
        final EditText etPassword = findViewById(R.id.etPassword);
        final EditText etConfirmarPassword = findViewById(R.id.etConfirmarPassword);



        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irRegresar = new Intent(EditarPerfil.this, Sesion.class);
                startActivity(irRegresar);
            }
        });

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int idUsuario = SesionUsuario.obtenerId(EditarPerfil.this);
                UsuarioDAO usuarioDAO = new UsuarioDAO(EditarPerfil.this);
                Usuario actual = usuarioDAO.obtenerUsuarioPorId(idUsuario);
                if (actual == null) return;

                String nuevoUsuario = etUsuario.getText().toString().trim();
                String nuevaPassword = etPassword.getText().toString();

                String usuarioACambiar = null;
                String passwordACambiar = null;

                if (!nuevoUsuario.isEmpty() && !nuevoUsuario.equals(actual.getEmail())) {
                    if (!Validaciones.validarUsuario(EditarPerfil.this, etUsuario)) return;

                    if (usuarioDAO.existeUsuarioExcepto(nuevoUsuario, idUsuario)) {
                        etUsuario.setError(getString(R.string.msg_usuario_existente));
                        etUsuario.requestFocus();
                        return;
                    }
                    usuarioACambiar = nuevoUsuario;
                }

                if (!nuevaPassword.isEmpty()) {
                    if (!Validaciones.validarContraseña(EditarPerfil.this, etPassword)) return;

                    if (!nuevaPassword.equals(etConfirmarPassword.getText().toString())) {
                        etConfirmarPassword.setError(getString(R.string.msg_password_no_coincide));
                        etConfirmarPassword.requestFocus();
                        return;
                    }
                    passwordACambiar = nuevaPassword;
                }

                if (usuarioACambiar == null && passwordACambiar == null) {
                    Toast.makeText(EditarPerfil.this, R.string.msg_sin_cambios, Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean ok;
                try {
                    ok = usuarioDAO.actualizarCredenciales(idUsuario, usuarioACambiar, passwordACambiar);
                } catch (Exception e) {
                    ok = false;
                }

                if (ok) {
                    Toast.makeText(EditarPerfil.this, R.string.msg_perfil_actualizado, Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(EditarPerfil.this, R.string.msg_error_bd, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

}
