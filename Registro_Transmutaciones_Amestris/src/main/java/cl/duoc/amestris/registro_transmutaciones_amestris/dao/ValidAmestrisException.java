package cl.duoc.amestris.registro_transmutaciones_amestris.dao;

public class ValidAmestrisException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ValidAmestrisException(String message) {
        super(message);
    }

    public ValidAmestrisException(String mensaje, Throwable causa){ super(mensaje, causa);}
}
