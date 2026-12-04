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

import com.example.aidora.Modelo.Usuario;
import com.example.aidora.Modelo.UsuarioDAO;
import com.example.aidora.Utilidades.SesionUsuario;
import android.widget.EditText;
import android.widget.Toast;

public class IniciarSesion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_iniciar_sesion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.iniciarSesion), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final EditText etUsuario = findViewById(R.id.etUsuario);
        final EditText etPassword = findViewById(R.id.etPassword);
        final Button btnLogin = findViewById(R.id.btnLogin);
        final TextView txtCambiar = findViewById(R.id.txtRegistrarse);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                try{
                    String correo = etUsuario.getText().toString().trim();

                    String contrasena = etPassword.getText().toString().trim();

                    UsuarioDAO usuarioDAO = new UsuarioDAO(IniciarSesion.this);

                    Usuario usuario = usuarioDAO.iniciarSesion(correo, contrasena);

                    if(usuario != null){

                        SesionUsuario.iniciar(IniciarSesion.this, usuario.getIdUsuario());

                        Toast.makeText(IniciarSesion.this, "Bienvenido " + usuario.getNombre(), Toast.LENGTH_SHORT).show();

                        Intent irMenu = new Intent(IniciarSesion.this, MenuPrincipal.class);

                        startActivity(irMenu);

                        finish();
                    } else {
                        Toast.makeText(IniciarSesion.this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e){
                    Toast.makeText(IniciarSesion.this, e.toString(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        txtCambiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irCrear = new Intent(IniciarSesion.this, CrearCuenta.class);
                startActivity(irCrear);
            }
        });
    }
}
