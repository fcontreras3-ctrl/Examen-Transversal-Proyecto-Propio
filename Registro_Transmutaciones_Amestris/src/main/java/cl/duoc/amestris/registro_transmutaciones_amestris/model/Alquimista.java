package cl.duoc.amestris.registro_transmutaciones_amestris.model;

public class Alquimista {

    private String codigo;
    private String nombre;
    private String rango;
    private boolean activo;

    public Alquimista() {
    }

    public Alquimista(String codigo, String nombre, String rango, boolean activo) throws ValidacionAmestrisException {
        setCodigo(codigo);
        setNombre(nombre);
        setRango(rango);
        this.activo = activo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) throws ValidacionAmestrisException {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new ValidacionAmestrisException("El código del alquimista es obligatorio.");
        }
        this.codigo = codigo.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws ValidacionAmestrisException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ValidacionAmestrisException("El nombre del alquimista es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) throws ValidacionAmestrisException {
        if (rango == null || rango.trim().isEmpty()) {
            throw new ValidacionAmestrisException("El rango del alquimista es obligatorio.");
        }
        this.rango = rango.trim();
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}