package cl.duoc.amestris.registro_transmutaciones_amestris.dao;

import cl.duoc.amestris.registro_transmutaciones_amestris.conexion.ConexionBD;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.GrabadoCirculo;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.OperacionAlquimica;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.TransmutacionMaterial;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OperacionAlquimicaDAOImpl implements OperacionAlquimicaDAO
{
    private static final int TIPO_TRANSMUTACION = 1;
    private static final int TIPO_GRABADO = 2;

    @Override
    public List<OperacionAlquimica> obtenerTodos() throws ValidAmestrisException
    {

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
