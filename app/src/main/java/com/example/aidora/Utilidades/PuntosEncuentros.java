package com.example.aidora.Utilidades;
import com.example.aidora.Modelo.PuntoEntrega;
public class PuntosEncuentros {
    private PuntosEncuentros() { }

    public static final PuntoEntrega FARMACIA_DIF  = new PuntoEntrega("Farmacia DIF",  "Farmacia DIF, Calle ..., Colonia ..., Ciudad");
    public static final PuntoEntrega CARDI         = new PuntoEntrega("CARDI",         "CARDI, Calle ..., Colonia ..., Ciudad");
    public static final PuntoEntrega BANCO_TAPITAS = new PuntoEntrega("Banco Tapitas", "Banco Tapitas, Calle ..., Colonia ..., Ciudad");
    public static final PuntoEntrega FARMACIA_YZA  = new PuntoEntrega("Farmacia YZA",  "Farmacia YZA, Calle ..., Colonia ..., Ciudad");

    private static final PuntoEntrega[] TODOS = { FARMACIA_DIF, CARDI, BANCO_TAPITAS, FARMACIA_YZA };

    public static PuntoEntrega buscarPorNombre(String nombre) {
        for (PuntoEntrega p : TODOS) {
            if (p.getNombre().equals(nombre)) {
                return p;
            }
        }
        return null;
    }

}
