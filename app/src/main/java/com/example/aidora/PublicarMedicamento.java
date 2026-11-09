package com.example.aidora;

import android.content.Intent;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.provider.MediaStore;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aidora.Utilidades.Validaciones;

import java.io.File;
import java.io.IOException;

public class PublicarMedicamento extends AppCompatActivity {

    private static final int CODIGO_CAMARA=101;
    private static final int CODIGO_GALERIA=102;
    private ImageView imgFotoMedicamento;
    private Uri uriFoto;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_publicar_medicamento);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.publicarMedicamento), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        final ImageView btnRegresar = findViewById(R.id.btnBack);
        final Button btnPublicar = findViewById(R.id.btnPublicar);
        final Button btnTomarFoto=findViewById(R.id.btnTomarFoto);
        final Button btnElegirGleria=findViewById(R.id.btnElegirGaleria);
        final EditText etNombre = findViewById(R.id.etNombre);
        final EditText etLote=findViewById(R.id.etLote);
        final EditText etRS=findViewById(R.id.etRS);

        imgFotoMedicamento=findViewById(R.id.imgFotoMedicamento);

        SelectorFecha.configurar(this, findViewById(R.id.etCaducidad), R.string.txt_caducidad);

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent irRegresar = new Intent(PublicarMedicamento.this, MenuPrincipal.class);
                startActivity(irRegresar);
            }
        });

        btnPublicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean formularioValido=true;
                formularioValido&= Validaciones.validarNombreMedicamento(PublicarMedicamento.this,etNombre);
                formularioValido&=Validaciones.validarLote(PublicarMedicamento.this,etLote);
                formularioValido&=Validaciones.validarRS(PublicarMedicamento.this,etRS);
                if (!formularioValido)return;

                Intent irMisPublicaciones = new Intent(PublicarMedicamento.this, MisPublicaciones.class);
                startActivity(irMisPublicaciones);
            }
        });

        btnTomarFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tomarFoto();
            }
        });
        btnElegirGleria.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                elegirDeGaleria();
            }
        });
    }

    private void tomarFoto(){
        try {
            File carpeta=new File(getCacheDir(),"imagenes");
            if (!carpeta.exists()){
                carpeta.mkdir();
            }
            File archivoFoto = File.createTempFile("medicamento_", ".jpg", carpeta);

            uriFoto = FileProvider.getUriForFile(
                    this,
                    getPackageName() + ".fileprovider",
                    archivoFoto);

            Intent intentCamara = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            intentCamara.putExtra(MediaStore.EXTRA_OUTPUT, uriFoto);
            intentCamara.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                    | Intent.FLAG_GRANT_READ_URI_PERMISSION);

            startActivityForResult(intentCamara, CODIGO_CAMARA);
        }catch (IOException e){
            Toast.makeText(PublicarMedicamento.this,"Error al crear el archivo de imagen",Toast.LENGTH_SHORT).show();
        }
        catch (ActivityNotFoundException e) {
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

        if (resultCode == RESULT_OK) {
            if (requestCode == CODIGO_CAMARA) {
                imgFotoMedicamento.setImageURI(uriFoto);

            } else if (requestCode == CODIGO_GALERIA && data != null) {
                uriFoto = data.getData();
                imgFotoMedicamento.setImageURI(uriFoto);
            }
        }
    }
}