package com.example.aidora.Utilidades;
import com.example.aidora.Modelo.PuntoEncuentro;
public class PuntosEncuentros {
    private PuntosEncuentros() { }

    public static final PuntoEncuentro FARMACIA_DIF  = new PuntoEncuentro("Farmacia DIF",  "Farmacia DIF, Calle ..., Colonia ..., Ciudad");
    public static final PuntoEncuentro CARDI         = new PuntoEncuentro("CARDI",         "CARDI, Calle ..., Colonia ..., Ciudad");
    public static final PuntoEncuentro BANCO_TAPITAS = new PuntoEncuentro("Banco Tapitas", "Banco Tapitas, Calle ..., Colonia ..., Ciudad");
    public static final PuntoEncuentro FARMACIA_YZA  = new PuntoEncuentro("Farmacia YZA",  "Farmacia YZA, Calle ..., Colonia ..., Ciudad");

    private static final PuntoEncuentro[] TODOS = { FARMACIA_DIF, CARDI, BANCO_TAPITAS, FARMACIA_YZA };

    public static PuntoEncuentro buscarPorNombre(String nombre) {
        for (PuntoEncuentro p : TODOS) {
            if (p.getNombre().equals(nombre)) {
                return p;
            }
        }
        return null;
    }

}
