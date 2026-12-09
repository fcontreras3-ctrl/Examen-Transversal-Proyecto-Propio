package cl.duoc.amestris.registro_transmutaciones_amestris.dao;

import cl.duoc.amestris.registro_transmutaciones_amestris.model.OperacionAlquimica;

import java.util.List;

public interface OperacionAlquimicaDAO {

    List<OperacionAlquimica> obtenerTodos() throws ValidAmestrisException;

    void insertar(OperacionAlquimica operacionAlquimica) throws ValidAmestrisException;

    void actualizar(OperacionAlquimica operacionAlquimica) throws ValidAmestrisException;

    void eliminar(String codigoOperacion) throws ValidAmestrisException;
}
