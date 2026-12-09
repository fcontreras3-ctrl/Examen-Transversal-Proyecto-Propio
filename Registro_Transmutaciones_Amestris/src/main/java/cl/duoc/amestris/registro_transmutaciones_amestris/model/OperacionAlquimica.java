package cl.duoc.amestris.registro_transmutaciones_amestris.model;

import cl.duoc.amestris.registro_transmutaciones_amestris.dao.ValidAmestrisException;
import java.util.List;

public abstract class OperacionAlquimica implements Verificable {

    public static final double FACTORESTABILIDAD_MINIMO = 1.0;
    public static final double FACTORESTABILIDAD_MAXIMO = 100.0;
    public static final List<String> UBICACIONES_VALIDAS = List.of("Central", "Resembool", "Liore", "Briggs");
    public static final List<String> PROCESOS_VALIDOS = List.of("Solicitada", "En Proceso", "Completada", "Anulada");

    private String codigoOperacion;
    private int idTipo;
    private Alquimista alquimista;
    private String ubicacion;
    private double factorEstabilidad;
    private String proceso;
    private int valorBase;

    public OperacionAlquimica() {
        this.proceso = "Solicitada";
    }

    public OperacionAlquimica(String codigoOperacion, int idTipo, Alquimista alquimista, String ubicacion, double factorEstabilidad, int valorBase) throws ValidAmestrisException {
        setCodigoOperacion(codigoOperacion);
        setIdTipo(idTipo);
        setAlquimista(alquimista);
        setUbicacion(ubicacion);
        setFactorEstabilidad(factorEstabilidad);
        setValorBase(valorBase);
        this.proceso = "Solicitada";
    }

    public String getCodigoOperacion() {
        return codigoOperacion;
    }

    public void setCodigoOperacion(String codigoOperacion) throws ValidAmestrisException {
        if (codigoOperacion == null || !codigoOperacion.trim().matches("^ALQ-[A-Z]{2}\\d{3}$")) {
            throw new ValidAmestrisException("El código debe tener el formato ALQ-XX999.");
        }
        this.codigoOperacion = codigoOperacion.trim();
    }

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) throws ValidAmestrisException {
        if (idTipo != 1 && idTipo != 2) {
            throw new ValidAmestrisException("El tipo de operación debe ser 1 o 2.");
        }
        this.idTipo = idTipo;
    }

    public Alquimista getAlquimista() {
        return alquimista;
    }

    public void setAlquimista(Alquimista alquimista) throws ValidAmestrisException {
        if (alquimista == null) {
            throw new ValidAmestrisException("El alquimista es obligatorio.");
        }
        this.alquimista = alquimista;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) throws ValidAmestrisException {
        if (ubicacion == null || !UBICACIONES_VALIDAS.contains(ubicacion.trim())) {
            throw new ValidAmestrisException("Ubicación no válida.");
        }
        this.ubicacion = ubicacion.trim();
    }

    public double getFactorEstabilidad() {
        return factorEstabilidad;
    }

    public void setFactorEstabilidad(double factorEstabilidad) throws ValidAmestrisException {
        if (factorEstabilidad < FACTORESTABILIDAD_MINIMO || factorEstabilidad > FACTORESTABILIDAD_MAXIMO) {
            throw new ValidAmestrisException("El factor de estabilidad debe estar entre 1.0 y 100.0.");
        }
        this.factorEstabilidad = factorEstabilidad;
    }

    public String getProceso() {
        return proceso;
    }

    public void setProceso(String proceso) throws ValidAmestrisException {
        if (proceso == null || !PROCESOS_VALIDOS.contains(proceso.trim())) {
            throw new ValidAmestrisException("Estado del proceso no válido.");
        }
        this.proceso = proceso.trim();
    }

    public int getValorBase() {
        return valorBase;
    }

    public void setValorBase(int valorBase) throws ValidAmestrisException {
        if (valorBase < 1000 || valorBase > 500000) {
            throw new ValidAmestrisException("El valor base debe estar entre 1.000 y 500.000.");
        }
        this.valorBase = valorBase;
    }

    public abstract double calcularEquivalenteEstimado();
}