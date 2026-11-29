package com.example.aidora;

import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

import java.util.Locale;

public class SelectorHora {
    private static final String TAG = "SelectorHora";

    private SelectorHora() {
    }

    public static void configurar(AppCompatActivity actividad, EditText campo) {
        campo.setFocusable(false);
        campo.setClickable(true);
        campo.setCursorVisible(false);
        campo.setKeyListener(null);

        campo.setOnClickListener(v -> mostrar(actividad, campo));
    }

    private static void mostrar(AppCompatActivity actividad, EditText campo) {
        if (actividad.getSupportFragmentManager().findFragmentByTag(TAG) != null) {
            return;
        }

        int hora = 12;
        int minuto = 0;
        String actual = campo.getText().toString().trim();
        if (actual.matches("\\d{2}:\\d{2}")) {
            hora = Integer.parseInt(actual.substring(0, 2));
            minuto = Integer.parseInt(actual.substring(3, 5));
        }

        MaterialTimePicker selector = new MaterialTimePicker.Builder()
                .setTimeFormat(TimeFormat.CLOCK_24H)
                .setHour(hora)
                .setMinute(minuto)
                .setTitleText(R.string.edt_hora_entrega)
                .build();

        selector.addOnPositiveButtonClickListener(v -> {
            campo.setText(String.format(Locale.US, "%02d:%02d", selector.getHour(), selector.getMinute()));
            campo.setError(null);
        });

        selector.show(actividad.getSupportFragmentManager(), TAG);
    }

}
