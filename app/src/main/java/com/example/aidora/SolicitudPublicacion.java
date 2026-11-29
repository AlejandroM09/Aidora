package com.example.aidora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.core.content.IntentCompat;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.Modelo.Solicitud;
import com.example.aidora.Modelo.SolicitudDAO;
import com.example.aidora.Modelo.Usuario;
import com.example.aidora.Utilidades.DetalleVista;
import com.example.aidora.Utilidades.Fechas;
import com.example.aidora.Utilidades.SesionUsuario;
import com.example.aidora.Utilidades.Validaciones;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class SolicitudPublicacion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SesionUsuario.requerir(this)) return;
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

        final EditText etFechaEntrega = findViewById(R.id.etFechaEntrega);
        final EditText etHoraEntrega = findViewById(R.id.etHoraEntrega);
        final Button btnAceptar = findViewById(R.id.btnAceptar);


        SelectorFecha.configurar(this, findViewById(R.id.etFechaEntrega), R.string.txt_fecha_entrega);
        SelectorHora.configurar(this, etHoraEntrega);

        final Publicacion pub = IntentCompat.getParcelableExtra(getIntent(), DetallePublicacion.EXTRA_PUBLICACION, Publicacion.class);
        final int idPublicacion = (pub == null) ? -1 : pub.getIdPublicacion();
        final Solicitud solicitud = new SolicitudDAO(this).obtenerPendienteDePublicacion(idPublicacion);

        // Si ya no hay solicitud pendiente (por ejemplo ya se aceptó) no hay nada que mostrar.
        if (pub == null || solicitud == null || solicitud.getSolicitante() == null) {
            Toast.makeText(this, R.string.msg_solicitud_no_encontrada, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Usuario solicitante = solicitud.getSolicitante();
        DetalleVista.poner(this, R.id.txtNombreMedicamento, pub.getNombre());
        DetalleVista.poner(this, R.id.txtRS, "RS: " + pub.getRs());
        DetalleVista.poner(this, R.id.txtEstado, getString(DetalleVista.textoEstado(pub.getEstado())));
        DetalleVista.poner(this, R.id.txtNombreUsuario, getString(R.string.fmt_perfil_usuario, solicitante.getEmail()));
        DetalleVista.poner(this, R.id.txtNombreCompleto,
                getString(R.string.fmt_perfil_nombre, (solicitante.getNombre() + " " + solicitante.getApellido()).trim()));
        DetalleVista.poner(this, R.id.txtEdad, getString(R.string.fmt_perfil_edad, solicitante.getEdad()));

        btnAceptar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean valido = Validaciones.validarObligatorio(SolicitudPublicacion.this, etFechaEntrega);
                valido &= Validaciones.validarObligatorio(SolicitudPublicacion.this, etHoraEntrega);
                if (!valido) return;

                String fechaIso = Fechas.pantallaAIso(etFechaEntrega.getText().toString());
                String hora = etHoraEntrega.getText().toString().trim();
                if (fechaIso == null) {
                    etFechaEntrega.setError(getString(R.string.msg_campo_obligatorio));
                    return;
                }

                // Si la entrega es hoy, la hora no puede haber pasado ya.
                Calendar ahora = Calendar.getInstance();
                String hoyIso = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(ahora.getTime());
                String horaActual = new SimpleDateFormat("HH:mm", Locale.US).format(ahora.getTime());
                if (fechaIso.equals(hoyIso) && hora.compareTo(horaActual) < 0) {
                    etHoraEntrega.setError(getString(R.string.msg_hora_pasada));
                    return;
                }

                boolean ok;
                try {
                    ok = new SolicitudDAO(SolicitudPublicacion.this)
                            .aceptarSolicitud(solicitud.getIdSolicitud(), idPublicacion, fechaIso, hora);
                } catch (Exception e) {
                    ok = false;
                }

                if (ok) {
                    Toast.makeText(SolicitudPublicacion.this, R.string.msg_solicitud_aceptada, Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(SolicitudPublicacion.this, R.string.msg_error_bd, Toast.LENGTH_SHORT).show();
                }
            }
        });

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
                finish();
            }
        });
    }
}
