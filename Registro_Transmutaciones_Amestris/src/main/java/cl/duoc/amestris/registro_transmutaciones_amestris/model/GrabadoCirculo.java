package cl.duoc.amestris.registro_transmutaciones_amestris.model;


import java.util.List;

public class GrabadoCirculo extends OperacionAlquimica{

    public static final String TIPO = "GrabadoCirculo";
    public static final int VALOR_BASE_GRABADO = 10000;
    public static final int COMPLEJIDAD_MINIMA = 1;
    public static final int COMPLEJIDAD_MAXIMA = 10;
    public static final List<String> MATERIALIDADES_VALIDAS = List.of("Tiza", "Metal", "Tinta");

    private int complejidadCirculo;
    private String materialidadCirculo;

    public GrabadoCirculo() {
        super();
        setValorBase(VALOR_BASE_GRABADO);
    }

    public GrabadoCirculo(String codigoOperacion, Alquimista alquimista, String ubicacion,
                          double factorEstabilidad,
                          int complejidadCirculo, String materialidadCirculo) {
        super(codigoOperacion, alquimista, ubicacion, factorEstabilidad);
        setValorBase(VALOR_BASE_GRABADO);
        setComplejidadCirculo(complejidadCirculo);
        setMaterialidadCirculo(materialidadCirculo);
    }

    public GrabadoCirculo(String codigoOperacion, Alquimista alquimista, String ubicacion,
                          double factorEstabilidad, String proceso,
                          int complejidadCirculo, String materialidadCirculo) {
        this(codigoOperacion, alquimista, ubicacion, factorEstabilidad,
                complejidadCirculo, materialidadCirculo);
        setProceso(proceso);
    }

    public int getComplejidadCirculo() {
        return complejidadCirculo;
    }

    public void setComplejidadCirculo(int complejidadCirculo) {
        if (complejidadCirculo < COMPLEJIDAD_MINIMA || complejidadCirculo > COMPLEJIDAD_MAXIMA){
            throw new IllegalArgumentException("La complejidad del circulo debe estar entre 1 y 10.");
        }
        this.complejidadCirculo = complejidadCirculo;
    }

    public String getMaterialidadCirculo() {
        return materialidadCirculo;
    }

    public void setMaterialidadCirculo(String materialidadCirculo) {
        if (materialidadCirculo == null || !MATERIALIDADES_VALIDAS.contains(materialidadCirculo.trim())){
            throw new IllegalArgumentException("Debe seleccionar una materialidad válida (Tiza, Metal o Tinta)");
        }
        this.materialidadCirculo = materialidadCirculo;
    }

    @Override
    public String getTipo() { return TIPO; }

    @Override
    public double calcularEquivalenteEstimado() {
        double total = getValorBase() + (complejidadCirculo * 2000);
        if ("Metal".equalsIgnoreCase(materialidadCirculo)) {
            total += 6000;
        } else if ("Tinta".equalsIgnoreCase(materialidadCirculo)) {
            total += 2500;
        } else {
            total += 0;
        }
        return total;
    }

    @Override
    public boolean verificarEquivalencia() {
        if (complejidadCirculo > 7 && "Tiza".equalsIgnoreCase(materialidadCirculo)){
        return false;
        }
        return getFactorEstabilidad() >= 50;
    }
}
