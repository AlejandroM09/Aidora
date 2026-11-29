package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.EditText;

import com.example.aidora.Modelo.Usuario;
import com.example.aidora.Modelo.UsuarioDAO;
import com.example.aidora.Utilidades.SesionUsuario;
import com.example.aidora.Utilidades.Validaciones;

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
        final EditText etNombreCompleto=findViewById(R.id.etNombreCompleto);
        final EditText etEdad=findViewById(R.id.etEdad);
        final EditText etUsuario=findViewById(R.id.etUsuario);
        final EditText etPassword=findViewById(R.id.etPassword);


        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                boolean esValido = true;
                esValido &= Validaciones.validarNombreCompleto(CrearCuenta.this, etNombreCompleto);
                esValido &= Validaciones.validarEdad(CrearCuenta.this, etEdad, 18, 120);
                esValido &= Validaciones.validarUsuario(CrearCuenta.this, etUsuario);
                esValido &= Validaciones.validarContraseña(CrearCuenta.this, etPassword);

                if (!esValido) return;

                try{

                    String nombreCompleto = etNombreCompleto.getText().toString().trim();

                    String[] partes = nombreCompleto.split(" ", 2);

                    String nombre = partes[0];

                    String apellido = "";

                    if(partes.length > 1){
                        apellido = partes[1];
                    }

                    String correo = etUsuario.getText().toString().trim();

                    int edad = Integer.parseInt(etEdad.getText().toString());

                    String contrasena = etPassword.getText().toString().trim();

                    Usuario usuario = new Usuario(nombre, apellido, correo, edad, contrasena);

                    UsuarioDAO usuarioDAO = new UsuarioDAO(CrearCuenta.this);

                    if(usuarioDAO.existeUsuario(correo)){
                        etUsuario.setError("Este usuario ya existe");

                        etUsuario.requestFocus();

                        return;
                    }

                    long resultado = usuarioDAO.registrarUsuario(usuario);

                    if(resultado> 0){
                        SesionUsuario.iniciar(CrearCuenta.this, (int) resultado);

                        Toast.makeText(CrearCuenta.this, "Cuenta creada correctamente", Toast.LENGTH_SHORT).show();

                        Intent irMenu = new Intent(CrearCuenta.this, MenuPrincipal.class);

                        startActivity(irMenu);
                        finish();
                    } else {
                        Toast.makeText(CrearCuenta.this, "No se pudo crear la cuenta", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e){
                    Toast.makeText(CrearCuenta.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }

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