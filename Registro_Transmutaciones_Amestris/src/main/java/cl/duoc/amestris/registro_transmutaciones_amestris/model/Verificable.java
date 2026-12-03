package cl.duoc.amestris.registro_transmutaciones_amestris.model;

public interface Verificable {

    boolean verificarEquivalencia() throws ValidacionAmestrisException;
}