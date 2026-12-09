package cl.duoc.amestris.registro_transmutaciones_amestris.model;

import cl.duoc.amestris.registro_transmutaciones_amestris.dao.ValidAmestrisException;
import java.util.List;

public class TransmutacionMaterial extends OperacionAlquimica {


    public static final String TIPO = "TransmutacionMaterial";
    public static final List<String> ESTADOS_FISICOS = List.of("Solido", "Liquido", "Gaseoso");

    private String nombreTransmutacion;
    private double masaMateriaPrima;
    private String estadoFisico;
    private boolean cambiaEstado;

    public TransmutacionMaterial() {
        super();
    }

    public TransmutacionMaterial(String codigoOperacion, Alquimista alquimista, String ubicacion,
                                 double factorEstabilidad, int valorBase, String nombreTransmutacion,
                                 double masaMateriaPrima, String estadoFisico, boolean cambiaEstado)
            throws ValidAmestrisException {
        super(codigoOperacion, alquimista, ubicacion, factorEstabilidad, valorBase);
        setNombreTransmutacion(nombreTransmutacion);
        setMasaMateriaPrima(masaMateriaPrima);
        setEstadoFisico(estadoFisico);
        this.cambiaEstado = cambiaEstado;
    }

    public String getNombreTransmutacion() {
        return nombreTransmutacion;
    }

    public void setNombreTransmutacion(String nombreTransmutacion) throws ValidAmestrisException {
        if (nombreTransmutacion == null || nombreTransmutacion.trim().isEmpty()) {
            throw new ValidAmestrisException("El nombre de la transmutación es obligatorio.");
        }
        this.nombreTransmutacion = nombreTransmutacion.trim();
    }

    public double getMasaMateriaPrima() {
        return masaMateriaPrima;
    }

    public void setMasaMateriaPrima(double masaMateriaPrima) throws ValidAmestrisException {
        if (masaMateriaPrima < 1.0 || masaMateriaPrima > 500.0) {
            throw new ValidAmestrisException("La masa debe estar entre 1 y 500 kg.");
        }
        this.masaMateriaPrima = masaMateriaPrima;
    }

    public String getEstadoFisico() {
        return estadoFisico;
    }

    public void setEstadoFisico(String estadoFisico) throws ValidAmestrisException {
        if (estadoFisico == null || !ESTADOS_FISICOS.contains(estadoFisico.trim())) {
            throw new ValidAmestrisException("Estado físico no válido.");
        }
        this.estadoFisico = estadoFisico.trim();
    }

    public boolean isCambiaEstado() {
        return cambiaEstado;
    }

    public void setCambiaEstado(boolean cambiaEstado) {
        this.cambiaEstado = cambiaEstado;
    }

    @Override
    public String getTipo() { return TIPO; }

    @Override
    public double calcularEquivalenteEstimado() {
        double total = getValorBase() + (masaMateriaPrima * 400);
        if (cambiaEstado) {
            total += 5000;
        }
        return total;
    }

    @Override
    public boolean verificarEquivalencia() {
        return getFactorEstabilidad() >= 50.0 && masaMateriaPrima <= 500.0;
    }
}