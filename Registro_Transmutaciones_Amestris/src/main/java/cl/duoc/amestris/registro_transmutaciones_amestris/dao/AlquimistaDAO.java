package cl.duoc.amestris.registro_transmutaciones_amestris.dao;

import cl.duoc.amestris.registro_transmutaciones_amestris.model.Alquimista;

import java.util.List;

public interface AlquimistaDAO {
    List<Alquimista> obtenerTodos() throws ValidAmestrisException;

    void insertar(Alquimista alquimista) throws ValidAmestrisException;

    void actualizar(Alquimista alquimista) throws ValidAmestrisException;

    void eliminar(String codigoAlquimista) throws ValidAmestrisException;
}
