package cl.duoc.amestris.registro_transmutaciones_amestris.model;

import java.util.List;

public abstract class OperacionAlquimica implements Verificable {

    public static final double FACTORESTABILIDAD_MINIMO = 1.0;
    public static final double FACTORESTABILIDAD_MAXIMO = 100.0;
    public static final int VALOR_BASE_MINIMO = 1000;
    public static final int VALOR_BASE_MAXIMO = 500000;

    public static final List<String> UBICACIONES_VALIDAS = List.of("Central", "Resembool", "Liore", "Briggs");
    public static final List<String> PROCESOS_VALIDOS = List.of("Solicitada", "En_Proceso", "Completada", "Anulada");

    private String codigoOperacion;
    private Alquimista alquimista;
    private String ubicacion;
    private double factorEstabilidad;
    private String proceso;
    private int valorBase;

    public OperacionAlquimica() {
        this.proceso = "Solicitada";
    }

    public OperacionAlquimica(String codigoOperacion, Alquimista alquimista, String ubicacion,
                              double factorEstabilidad){
        setCodigoOperacion(codigoOperacion);
        setAlquimista(alquimista);
        setUbicacion(ubicacion);
        setFactorEstabilidad(factorEstabilidad);
        this.proceso = "Solicitada";
    }

    public OperacionAlquimica(String codigoOperacion, Alquimista alquimista, String ubicacion,
                              double factorEstabilidad, String proceso){
        this(codigoOperacion, alquimista, ubicacion, factorEstabilidad);
        setProceso(proceso);
    }

    public String getCodigoOperacion() {
        return codigoOperacion;
    }

    public void setCodigoOperacion(String codigoOperacion) {
        if (codigoOperacion == null) {
            throw new IllegalArgumentException ("El código es obligatorio.");
        }
        String codigoNormalizado = codigoOperacion.trim().toUpperCase();
        if (!codigoNormalizado.matches("^ALQ-[A-Z]{2}\\\\d{3}$")){
            throw new IllegalArgumentException("El codigo debe tener el formato ALQ-XX999");
        }
        this.codigoOperacion = codigoNormalizado;
    }

    public Alquimista getAlquimista() {
        return alquimista;
    }

    public void setAlquimista(Alquimista alquimista) {
        if (alquimista == null) {
            throw new IllegalArgumentException("El alquimista es obligatorio.");
        }
        this.alquimista = alquimista;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        if (ubicacion == null || !UBICACIONES_VALIDAS.contains(ubicacion.trim())) {
            throw new IllegalArgumentException("Ubicación no válida.");
        }
        this.ubicacion = ubicacion.trim();
    }

    public double getFactorEstabilidad() {
        return factorEstabilidad;
    }

    public void setFactorEstabilidad(double factorEstabilidad) {
        if (factorEstabilidad < FACTORESTABILIDAD_MINIMO || factorEstabilidad > FACTORESTABILIDAD_MAXIMO) {
            throw new IllegalArgumentException("El factor de estabilidad debe estar entre 1.0 y 100.0.");
        }
        this.factorEstabilidad = factorEstabilidad;
    }

    public String getProceso() {
        return proceso;
    }

    public void setProceso(String proceso) {
        if (proceso == null || !PROCESOS_VALIDOS.contains(proceso.trim())) {
            throw new IllegalArgumentException("Estado del proceso no válido.");
        }
        this.proceso = proceso.trim();
    }

    public int getValorBase() {
        return valorBase;
    }

    public void setValorBase(int valorBase) {
        if (valorBase < VALOR_BASE_MINIMO || valorBase > VALOR_BASE_MAXIMO) {
            throw new IllegalArgumentException("El valor base debe estar entre 1.000 y 500.000.");
        }
        this.valorBase = valorBase;
    }

    public abstract String getTipo();

    public abstract double calcularEquivalenteEstimado();
}