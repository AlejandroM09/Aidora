package com.example.aidora;

import android.widget.EditText;

import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
public final class SelectorFecha {

    private static final String FORMATO = "dd/MM/yyyy";
    private static final String TAG = "SelectorFecha";

    private SelectorFecha() {
    }

    public static void configurar(AppCompatActivity actividad, EditText campo, @StringRes int titulo) {
        campo.setFocusable(false);
        campo.setClickable(true);
        campo.setCursorVisible(false);
        campo.setKeyListener(null);

        campo.setOnClickListener(v -> mostrar(actividad, campo, titulo));
    }

    private static void mostrar(AppCompatActivity actividad, EditText campo, @StringRes int titulo) {
        if (actividad.getSupportFragmentManager().findFragmentByTag(TAG) != null) {
            return;
        }

        SimpleDateFormat formato = crearFormato();

        CalendarConstraints restricciones = new CalendarConstraints.Builder()
                .setValidator(DateValidatorPointForward.now())
                .build();

        long seleccion = MaterialDatePicker.todayInUtcMilliseconds();
        String textoActual = campo.getText().toString().trim();
        if (!textoActual.isEmpty()) {
            try {
                Date fecha = formato.parse(textoActual);
                if (fecha != null) {
                    seleccion = fecha.getTime();
                }
            } catch (ParseException ignored) {
            }
        }

        MaterialDatePicker<Long> selector = MaterialDatePicker.Builder.datePicker()
                .setTitleText(titulo)
                .setSelection(seleccion)
                .setCalendarConstraints(restricciones)
                .setInputMode(MaterialDatePicker.INPUT_MODE_CALENDAR)
                .build();

        selector.addOnPositiveButtonClickListener(milis -> {
            campo.setText(formato.format(new Date(milis)));
            campo.setError(null);
        });

        selector.show(actividad.getSupportFragmentManager(), TAG);
    }

    private static SimpleDateFormat crearFormato() {
        SimpleDateFormat formato = new SimpleDateFormat(FORMATO, Locale.getDefault());
        formato.setTimeZone(TimeZone.getTimeZone("UTC"));
        formato.setLenient(false);
        return formato;
    }
}
