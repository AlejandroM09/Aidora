package com.example.aidora;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;

import com.example.aidora.Modelo.Publicacion;
import com.example.aidora.Modelo.ReporteDAO;
import com.example.aidora.Utilidades.Imagenes;
import com.example.aidora.Utilidades.SesionUsuario;

import java.io.File;
import java.io.IOException;

public class ReporteIncidencia extends AppCompatActivity {

    private static final String ESTADO_URI_EVIDENCIA = "uri_evidencia";
    private static final String ESTADO_URI_PENDIENTE = "uri_pendiente";

    private Uri uriEvidencia;
    private Uri uriPendiente;
    private boolean evidenciaLista = false;
    private Button btnAgregarFoto;
    private ImageView imgEvidencia;

    private final ActivityResultLauncher<Uri> lanzadorCamara =
            registerForActivityResult(new ActivityResultContracts.TakePicture(), exito -> {
                if (exito && uriPendiente != null) {
                    uriEvidencia = uriPendiente;
                    marcarEvidenciaLista();
                }
                uriPendiente = null;
            });




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SesionUsuario.requerir(this)) return;
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reporte_incidencia);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.reporteIncidencia), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageView btnBack=findViewById(R.id.btnBack);
        final Button btnReportar = findViewById(R.id.btnReportar);
        final RadioGroup rgMotivo = findViewById(R.id.rgMotivo);
        final EditText etOtroMotivo = findViewById(R.id.etOtroMotivo);
        btnAgregarFoto = findViewById(R.id.btnAgregarFoto);
        imgEvidencia = findViewById(R.id.imgFotoMedicamento);

        final Publicacion pub = IntentCompat.getParcelableExtra(getIntent(), DetallePublicacion.EXTRA_PUBLICACION, Publicacion.class);
        if (pub == null) {
            Toast.makeText(this, R.string.msg_publicacion_no_encontrada, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        final int idPublicacion = pub.getIdPublicacion();

        if (savedInstanceState != null) {
            uriEvidencia = savedInstanceState.getParcelable(ESTADO_URI_EVIDENCIA);
            uriPendiente = savedInstanceState.getParcelable(ESTADO_URI_PENDIENTE);
            if (uriEvidencia != null) marcarEvidenciaLista();
        }

        btnBack.setOnClickListener( new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnAgregarFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tomarFoto();
            }
        });

        btnReportar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int seleccionado = rgMotivo.getCheckedRadioButtonId();
                if (seleccionado == -1) {
                    Toast.makeText(ReporteIncidencia.this, R.string.msg_motivo_obligatorio, Toast.LENGTH_SHORT).show();
                    return;
                }

                String motivo;
                if (seleccionado == R.id.rbOtro) {
                    motivo = etOtroMotivo.getText().toString().trim();
                    if (motivo.isEmpty()) {
                        etOtroMotivo.setError(getString(R.string.msg_campo_obligatorio));
                        etOtroMotivo.requestFocus();
                        return;
                    }
                } else {
                    RadioButton rb = findViewById(seleccionado);
                    motivo = rb.getText().toString();
                }

                if (!evidenciaLista || uriEvidencia == null) {
                    Toast.makeText(ReporteIncidencia.this, R.string.msg_evidencia_obligatoria, Toast.LENGTH_SHORT).show();
                    return;
                }

                int idUsuario = SesionUsuario.obtenerId(ReporteIncidencia.this);
                ReporteDAO reporteDAO = new ReporteDAO(ReporteIncidencia.this);

                if (reporteDAO.existeReporte(idPublicacion, idUsuario)) {
                    Toast.makeText(ReporteIncidencia.this, R.string.msg_ya_reportado, Toast.LENGTH_SHORT).show();
                    return;
                }

                long idReporte;
                try {
                    String rutaEvidencia = Imagenes.guardarCopia(ReporteIncidencia.this, uriEvidencia);
                    idReporte = reporteDAO.crearReporte(idPublicacion, idUsuario, motivo, rutaEvidencia);
                } catch (IOException | RuntimeException e) {
                    Toast.makeText(ReporteIncidencia.this, R.string.msg_error_bd, Toast.LENGTH_SHORT).show();
                    return;
                }

                if (idReporte > 0) {
                    Toast.makeText(ReporteIncidencia.this, R.string.msg_reporte_enviado, Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(ReporteIncidencia.this, R.string.msg_error_bd, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putParcelable(ESTADO_URI_EVIDENCIA, uriEvidencia);
        outState.putParcelable(ESTADO_URI_PENDIENTE, uriPendiente);
    }

    private void marcarEvidenciaLista() {
        evidenciaLista = true;
        imgEvidencia.setImageURI(null);
        imgEvidencia.setImageURI(uriEvidencia);
    }

    private void tomarFoto() {
        try {
            File carpeta = new File(getCacheDir(), "imagenes");
            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }
            File archivo = File.createTempFile("evidencia_", ".jpg", carpeta);

            uriPendiente = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", archivo);

            lanzadorCamara.launch(uriPendiente);
        } catch (IOException e) {
            Toast.makeText(this, "Error al crear el archivo de imagen", Toast.LENGTH_SHORT).show();
        } catch (ActivityNotFoundException e) {
            uriPendiente = null;
            Toast.makeText(this, "No se encontró una aplicación de cámara", Toast.LENGTH_SHORT).show();
        }
    }
}
