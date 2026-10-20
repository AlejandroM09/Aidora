package com.example.aidora;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

public class SelectorAnimado {

    public static final String EXTRA_DESDE = "selector_desde";
    public static final int PESTANA_BUSCAR = 0;
    public static final int PESTANA_DONACIONES = 1;
    public static final int SIN_ANIMACION = -1;

    public static void configurar(final View selector, final View indicador,
                                  final TextView txtIzq, final TextView txtDer,
                                  final int actual, final int desde) {
        selector.post(() -> {
            final int ancho = (selector.getWidth()
                    - selector.getPaddingLeft() - selector.getPaddingRight()) / 2;

            indicador.getLayoutParams().width = ancho;
            indicador.requestLayout();

            final int colorSel = ContextCompat.getColor(selector.getContext(), R.color.color_text_on_dark);
            final int colorNoSel = ContextCompat.getColor(selector.getContext(), R.color.color_text_primary);

            final float destinoX = actual == PESTANA_BUSCAR ? 0f : ancho;
            final float origenX = desde == SIN_ANIMACION ? destinoX
                    : (desde == PESTANA_BUSCAR ? 0f : ancho);

            final int izqIni = (desde == SIN_ANIMACION ? actual : desde) == PESTANA_BUSCAR ? colorSel : colorNoSel;
            final int izqFin = actual == PESTANA_BUSCAR ? colorSel : colorNoSel;
            final int derIni = (desde == SIN_ANIMACION ? actual : desde) == PESTANA_DONACIONES ? colorSel : colorNoSel;
            final int derFin = actual == PESTANA_DONACIONES ? colorSel : colorNoSel;

            indicador.setTranslationX(origenX);
            txtIzq.setTextColor(izqIni);
            txtDer.setTextColor(derIni);

            if (desde == SIN_ANIMACION || desde == actual) {
                indicador.setTranslationX(destinoX);
                txtIzq.setTextColor(izqFin);
                txtDer.setTextColor(derFin);
                return;
            }

            final ArgbEvaluator evaluador = new ArgbEvaluator();
            ValueAnimator animador = ValueAnimator.ofFloat(0f, 1f);
            animador.setDuration(300);
            animador.setInterpolator(new DecelerateInterpolator());
            animador.addUpdateListener(a -> {
                float p = (float) a.getAnimatedValue();
                indicador.setTranslationX(origenX + (destinoX - origenX) * p);
                txtIzq.setTextColor((int) evaluador.evaluate(p, izqIni, izqFin));
                txtDer.setTextColor((int) evaluador.evaluate(p, derIni, derFin));
            });
            animador.start();
        });
    }
}