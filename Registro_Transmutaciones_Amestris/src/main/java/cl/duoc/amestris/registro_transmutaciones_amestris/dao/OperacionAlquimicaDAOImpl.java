package cl.duoc.amestris.registro_transmutaciones_amestris.dao;

import cl.duoc.amestris.registro_transmutaciones_amestris.conexion.ConexionBD;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.Alquimista;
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
        String sql = """
                SELECT t.codigo_operacion, t.id_tipo, t.ubicacion, t.factor_estabilidad,
                       t.valor_base, t.proceso, t.nombre_transmutacion, t.masa_materia_prima,
                       t.estado_fisico, t.cambia_estado, t.complejidad_circulo, t.materialidad_circulo,
                       a.codigo_alquimista, a.nombre_completo, a.rango
                FROM transmutacion t
                INNER JOIN alquimista a ON t.codigo_alquimista = a.codigo_alquimista
                ORDER BY t.codigo_operacion
                """;
        List<OperacionAlquimica> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){

            while (rs.next()){
                Alquimista alquimista = new Alquimista(
                        rs.getString("codigo_alquimista"),
                        rs.getString("nombre_completo"),
                        rs.getString("rango")
                );

                String codigoOperacion = rs.getString("codigo_operacion");
                int idTipo = rs.getInt("id_tipo");
                String ubicacion = rs.getString("ubicacion");
                double factorEstabilidad = rs.getDouble("factor_estabilidad");
                int valorBase = rs.getInt("valor_base");
                String proceso = rs.getString("proceso");

                OperacionAlquimica operacion;
                if (idTipo == TIPO_TRANSMUTACION){
                    operacion = new TransmutacionMaterial(
                            codigoOperacion,
                            alquimista,
                            ubicacion,
                            factorEstabilidad,
                            valorBase,
                            proceso,
                            rs.getString("nombre_transmutacion"),
                            rs.getDouble("masa_materia_prima"),
                            rs.getString("estado_fisico"),
                            rs.getBoolean("cambia_estado")
                    );
                } else {
                    operacion = new GrabadoCirculo(
                            codigoOperacion,
                            alquimista,
                            ubicacion,
                            factorEstabilidad,
                            valorBase,
                            proceso,
                            rs.getInt("complejidad_circulo"),
                            rs.getString("materialidad_circulo")
                    );
                }
                lista.add(operacion);
            }
            return lista;
        } catch (SQLException e){
            throw new ValidAmestrisException("No fue posible obtener la lista de operaciones alquimicas desde la base de datos.", e);
        }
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