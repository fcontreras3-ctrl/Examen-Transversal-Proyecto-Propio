package cl.duoc.amestris.registro_transmutaciones_amestris.dao;

import cl.duoc.amestris.registro_transmutaciones_amestris.conexion.ConexionBD;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.Alquimista;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.GrabadoCirculo;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.OperacionAlquimica;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.TransmutacionMaterial;

import java.sql.*;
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
        int idTipo = (operacionAlquimica instanceof TransmutacionMaterial) ? TIPO_TRANSMUTACION : TIPO_GRABADO;

        if (existeOperacion(operacionAlquimica.getCodigoOperacion())){
            throw new ValidAmestrisException("Ya existe una operacion registrada con el codigo "+ operacionAlquimica.getCodigoOperacion() +".");
        }

        if (contarOperacionesActivasAlquimicas(operacionAlquimica.getAlquimista().getCodigoAlquimista(), null)>= 3){
            throw new ValidAmestrisException("El alquimista "+ operacionAlquimica.getAlquimista().getCodigoAlquimista() +" ya alcanzo el limite de 33 operaciones activas.");
        }

        if (contarOperacionesNoAnuladasPorTipo(idTipo, null) >= 8){
            throw new ValidAmestrisException("Se alcanzo la capacidad maxima de 8 operaciones activas/completadas para el tipo "+ operacionAlquimica.getTipo() +".");
        }

        String sql = """
                INSERT INTO transmutacion (
                    codigo_operacion, id_tipo, codigo_alquimista,
                    ubicacion, factor_estabilidad, valor_base, proceso,
                    nombre_transmutacion, masa_materia_prima, estado_fisico, cambia_estado,
                    complejidad_circulo, materialidad_circulo
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            if (operacionAlquimica instanceof TransmutacionMaterial tm){
                ps.setString(1, tm.getCodigoOperacion());
                ps.setInt(2, TIPO_TRANSMUTACION);
                ps.setString(3, tm.getAlquimista().getCodigoAlquimista());
                ps.setString(4, tm.getUbicacion());
                ps.setDouble(5, tm.getFactorEstabilidad());
                ps.setInt(6, tm.getValorBase());
                ps.setString(7, tm.getProceso());
                ps.setString(8, tm.getNombreTransmutacion());
                ps.setDouble(9, tm.getMasaMateriaPrima());
                ps.setString(10, tm.getEstadoFisico());
                ps.setBoolean(11, tm.isCambiaEstado());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.VARCHAR);
            } else if (operacionAlquimica instanceof GrabadoCirculo gc) {
                ps.setString(1, gc.getCodigoOperacion());
                ps.setInt(2, TIPO_GRABADO);
                ps.setString(3, gc.getAlquimista().getCodigoAlquimista());
                ps.setString(4, gc.getUbicacion());
                ps.setDouble(5, gc.getFactorEstabilidad());
                ps.setInt(6, gc.getValorBase());
                ps.setString(7, gc.getProceso());
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.DECIMAL);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.BOOLEAN);
                ps.setInt(12, gc.getComplejidadCirculo());
                ps.setString(13, gc.getMaterialidadCirculo());
            }
            ps.executeUpdate();
        } catch (SQLException e){
            throw new ValidAmestrisException("No fue posible registrar la operacion alquimica en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(OperacionAlquimica operacionAlquimica) throws ValidAmestrisException {
        int idTipo = (operacionAlquimica instanceof TransmutacionMaterial) ? TIPO_TRANSMUTACION : TIPO_GRABADO;
        String codigoOp = operacionAlquimica.getCodigoOperacion();
        String proceso = operacionAlquimica.getProceso();

        if ("Solicitada".equalsIgnoreCase(proceso) || "En_Proceso".equalsIgnoreCase(proceso)){
            if (contarOperacionesActivasAlquimicas(operacionAlquimica.getAlquimista().getCodigoAlquimista(), codigoOp) >= 3){
                throw new ValidAmestrisException("El alquimista "+ operacionAlquimica.getAlquimista().getCodigoAlquimista() + " ya alcanzo el limite de 3 operaciones activas.");
            }
        }
        if (!"Anulada".equalsIgnoreCase(proceso)){
            if (contarOperacionesNoAnuladasPorTipo(idTipo, codigoOp) >= 8) {
                throw new ValidAmestrisException("Se alcanzo la capacidad maxima de 8 operaciones activas/completadas para el tipo "+ operacionAlquimica.getTipo() + ".");
            }
        }
        String sql = """
                UPDATE transmutacion
                SET id_tipo = ?, codigo_alquimista = ?,
                    ubicacion = ?, factor_estabilidad = ?, valor_base = ?, proceso = ?,
                    nombre_transmutacion = ?, masa_materia_prima = ?, estado_fisico = ?, cambia_estado = ?,
                    complejidad_circulo = ?, materialidad_circulo = ?
                WHERE codigo_operacion = ?
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            if (operacionAlquimica instanceof TransmutacionMaterial tm) {
                ps.setInt(1, TIPO_TRANSMUTACION);
                ps.setString(2, tm.getAlquimista().getCodigoAlquimista());
                ps.setString(3, tm.getUbicacion());
                ps.setDouble(4, tm.getFactorEstabilidad());
                ps.setInt(5, tm.getValorBase());
                ps.setString(6, tm.getProceso());
                ps.setString(7, tm.getNombreTransmutacion());
                ps.setDouble(8, tm.getMasaMateriaPrima());
                ps.setString(9, tm.getEstadoFisico());
                ps.setBoolean(10, tm.isCambiaEstado());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
            } else if (operacionAlquimica instanceof GrabadoCirculo gc) {
                ps.setInt(1, TIPO_GRABADO);
                ps.setString(2, gc.getAlquimista().getCodigoAlquimista());
                ps.setString(3, gc.getUbicacion());
                ps.setDouble(4, gc.getFactorEstabilidad());
                ps.setInt(5, gc.getValorBase());
                ps.setString(6, gc.getProceso());
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.DECIMAL);
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
                ps.setInt(11, gc.getComplejidadCirculo());
                ps.setString(12, gc.getMaterialidadCirculo());
            }
            ps.setString(13, codigoOp);
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new ValidAmestrisException("No se encontro la operacion con codigo "+ codigoOp + " para actualizar.");
            }
        } catch (SQLException e){
            throw new ValidAmestrisException("No fue posible actualizar la operacion alquimica en la base de datos.", e);
        }
    }

    @Override
    public void eliminar(String codigoOperacion) throws ValidAmestrisException {
        String sql = "DELETE FROM transmutacion WHERE codigo_operacion = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, codigoOperacion);

            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new ValidAmestrisException("No se encontro la operacion con codigo "+ codigoOperacion +" para eliminar.");
            }
        } catch (SQLException e){
            throw new ValidAmestrisException("No fue posible eliminar la operacion alquimica de la base de datos.", e);
        }
    }

    private boolean existeOperacion(String codigoOperacion) throws ValidAmestrisException {
        String sql = "SELECT COUNT(*) FROM transmutacion WHERE codigo_operacion = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, codigoOperacion);
            try (ResultSet rs = ps.executeQuery()){
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e){
            throw new ValidAmestrisException("No fue posible verificar el codigo de la operacion.", e);
        }
    }

    private int contarOperacionesActivasAlquimicas(String codigoAlquimista, String codigoExcluir) throws ValidAmestrisException {
        String sql = """
                SELECT COUNT(*) FROM transmutacion
                WHERE codigo_alquimista = ?
                AND proceso IN ('Solicitada', 'En_Proceso')
                AND (? IS NULL OR codigo_operacion <> ?)
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, codigoAlquimista);
            ps.setString(2, codigoExcluir);
            ps.setString(3, codigoExcluir);
            try (ResultSet rs = ps.executeQuery()){
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e){
            throw new ValidAmestrisException("No fue posible verificar las operaciones activas del alquimista.", e);
        }
    }

    private int contarOperacionesNoAnuladasPorTipo(int idTipo, String codigoExcluir) throws ValidAmestrisException{
        String sql = """
                SELECT COUNT(*) FROM transmutacion
                WHERE id_tipo = ?
                AND proceso <> 'Anulada'
                AND (? IS NULL OR codigo_operacion <> ?)
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, idTipo);
            ps.setString(2, codigoExcluir);
            ps.setString(3, codigoExcluir);
            try (ResultSet rs = ps.executeQuery()){
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e){
            throw new ValidAmestrisException("No fue posible verificar la capacidad maxima del tipo de operacion.", e);
        }
    }
}