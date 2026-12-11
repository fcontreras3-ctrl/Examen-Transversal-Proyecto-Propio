package cl.duoc.amestris.registro_transmutaciones_amestris.model;

import java.util.List;

public class TransmutacionMaterial extends OperacionAlquimica {


    public static final String TIPO = "TransmutacionMaterial";
    public static final int VALOR_BASE_TRANSMUTACION = 15000;
    public static final List<String> ESTADOS_FISICOS = List.of("Solido", "Liquido", "Gaseoso");

    private String nombreTransmutacion;
    private double masaMateriaPrima;
    private String estadoFisico;
    private boolean cambiaEstado;

    public TransmutacionMaterial() {
        super();
        setValorBase(VALOR_BASE_TRANSMUTACION);
    }

    public TransmutacionMaterial(String codigoOperacion, Alquimista alquimista, String ubicacion,
                                 double factorEstabilidad, String nombreTransmutacion,
                                 double masaMateriaPrima, String estadoFisico, boolean cambiaEstado)
            {
        super(codigoOperacion, alquimista, ubicacion, factorEstabilidad);
        setValorBase(VALOR_BASE_TRANSMUTACION);
        setNombreTransmutacion(nombreTransmutacion);
        setMasaMateriaPrima(masaMateriaPrima);
        setEstadoFisico(estadoFisico);
        this.cambiaEstado = cambiaEstado;
    }

    public TransmutacionMaterial(String codigoOperacion, Alquimista alquimista, String ubicacion,
                                 double factorEstabilidad, String proceso,
                                 String nombreTransmutacion, double masaMateriaPrima,
                                 String estadoFisico, boolean cambiaEstado){
        this(codigoOperacion, alquimista, ubicacion, factorEstabilidad,
                nombreTransmutacion, masaMateriaPrima, estadoFisico, cambiaEstado);
        setProceso(proceso);
    }

    public String getNombreTransmutacion() {
        return nombreTransmutacion;
    }

    public void setNombreTransmutacion(String nombreTransmutacion) {
        if (nombreTransmutacion == null || nombreTransmutacion.trim().isEmpty() || nombreTransmutacion.trim().length() > 50) {
            throw new IllegalArgumentException("El nombre de la transmutación es obligatorio (máx. 50 caracteres).");
        }
        this.nombreTransmutacion = nombreTransmutacion.trim();
    }

    public double getMasaMateriaPrima() {
        return masaMateriaPrima;
    }

    public void setMasaMateriaPrima(double masaMateriaPrima) {
        if (masaMateriaPrima < 1.0 || masaMateriaPrima > 500.0) {
            throw new IllegalArgumentException("La masa debe estar entre 1 y 500 kg.");
        }
        this.masaMateriaPrima = masaMateriaPrima;
    }

    public String getEstadoFisico() {
        return estadoFisico;
    }

    public void setEstadoFisico(String estadoFisico) {
        if (estadoFisico == null || !ESTADOS_FISICOS.contains(estadoFisico.trim())) {
            throw new IllegalArgumentException("Debe seleccionar un estado fisico valido.");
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