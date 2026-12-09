package cl.duoc.amestris.registro_transmutaciones_amestris.model;

import cl.duoc.amestris.registro_transmutaciones_amestris.dao.ValidAmestrisException;
import java.util.List;

public class Alquimista {
    public static final List<String> RANGOS_VALIDOS = List.of("Estatal", "Investigador", "Aprendiz");

    private String codigoAlquimista;
    private String nombreCompleto;
    private String rango;

    public Alquimista() {
    }

    public Alquimista(String codigoAlquimista, String nombreCompleto, String rango) {
        setCodigoAlquimista(codigoAlquimista);
        setNombreCompleto(nombreCompleto);
        setRango(rango);
    }

    public String getCodigoAlquimista() {
        return codigoAlquimista;
    }

    public void setCodigoAlquimista(String codigoAlquimista) {
        if (codigoAlquimista == null || codigoAlquimista.isBlank() || codigoAlquimista.trim().length() > 20) {
            throw new IllegalArgumentException("El código de alquimista es obligatorio y debe tener máximo 20 caracteres.");
        }
        this.codigoAlquimista = codigoAlquimista.trim();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank() || nombreCompleto.trim().length() > 100) {
            throw new IllegalArgumentException("El nombre completo es obligatorio y debe tener máximo 100 caracteres.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        if (rango == null || !RANGOS_VALIDOS.contains(rango.trim())) {
            throw new IllegalArgumentException("El rango debe ser 'Estatal', 'Investigador' o 'Aprendiz'.");
        }
        this.rango = rango.trim();
    }
}
