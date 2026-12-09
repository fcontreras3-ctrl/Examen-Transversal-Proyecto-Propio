package cl.duoc.amestris.registro_transmutaciones_amestris.dao;

import cl.duoc.amestris.registro_transmutaciones_amestris.model.OperacionAlquimica;

import java.util.List;

public class OperacionAlquimicaDAOImpl implements OperacionAlquimicaDAO{
    @Override
    public List<OperacionAlquimica> obtenerTodos() throws ValidAmestrisException {
        return List.of();
    }

    @Override
    public void insertar(OperacionAlquimica operacionAlquimica) throws ValidAmestrisException {

    }

    @Override
    public void actualizar(OperacionAlquimica operacionAlquimica) throws ValidAmestrisException {

    }

    @Override
    public void eliminar(String codigoOperacion) throws ValidAmestrisException {

    }
}
