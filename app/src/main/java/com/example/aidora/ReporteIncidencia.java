package com.example.aidora;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;


import com.example.aidora.Modelo.ReporteDAO;
import com.example.aidora.Utilidades.Imagenes;
import com.example.aidora.Utilidades.SesionUsuario;

import java.io.File;
import java.io.IOException;

public class ReporteIncidencia extends AppCompatActivity {

    private static final int CODIGO_CAMARA = 201;
    private static final int CODIGO_GALERIA = 202;

    private Uri uriEvidencia;
    private boolean evidenciaLista = false;
    private Button btnAgregarFoto;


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

        final int idPublicacion = getIntent().getIntExtra(DetallePublicacion.EXTRA_ID_PUBLICACION, -1);

        btnBack.setOnClickListener( new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnAgregarFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(ReporteIncidencia.this)
                        .setItems(new CharSequence[]{
                                getString(R.string.btn_tomar_foto),
                                getString(R.string.btn_elegir_galeria)
                        }, (dialogo, opcion) -> {
                            if (opcion == 0) tomarFoto(); else elegirDeGaleria();
                        })
                        .show();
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

    private void tomarFoto() {
        try {
            File carpeta = new File(getCacheDir(), "imagenes");
            if (!carpeta.exists()) {
                carpeta.mkdir();
            }
            File archivo = File.createTempFile("evidencia_", ".jpg", carpeta);

            uriEvidencia = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", archivo);

            Intent intentCamara = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            intentCamara.putExtra(MediaStore.EXTRA_OUTPUT, uriEvidencia);
            intentCamara.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                    | Intent.FLAG_GRANT_READ_URI_PERMISSION);

            startActivityForResult(intentCamara, CODIGO_CAMARA);
        } catch (IOException e) {
            Toast.makeText(this, "Error al crear el archivo de imagen", Toast.LENGTH_SHORT).show();
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No se encontró una aplicación de cámara", Toast.LENGTH_SHORT).show();
        }
    }

    private void elegirDeGaleria() {
        try {
            Intent intentGaleria = new Intent(Intent.ACTION_GET_CONTENT);
            intentGaleria.setType("image/*");
            intentGaleria.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intentGaleria, CODIGO_GALERIA);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No se encontró una aplicación de galería", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode != RESULT_OK) return;

        if (requestCode == CODIGO_CAMARA) {
            evidenciaLista = true;
        } else if (requestCode == CODIGO_GALERIA && data != null && data.getData() != null) {
            uriEvidencia = data.getData();
            evidenciaLista = true;
        }

        if (evidenciaLista) btnAgregarFoto.setText(R.string.txt_foto_agregada);
    }
}
