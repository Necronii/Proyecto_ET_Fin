package cl.duoc.playstation.dao;

import cl.duoc.playstation.conexion.ConexionBD;
import cl.duoc.playstation.model.ConsolaPlayStation;
import cl.duoc.playstation.model.ControlPlayStation;
import cl.duoc.playstation.model.DispositivoPlayStation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ArtefactoPlayDAOImpl implements ArtefactoPlay {

    private static final int TIPO_CONSOLA = 1;
    private static final int TIPO_CONTROL = 2;

    @Override
    public List<DispositivoPlayStation> obtenerTodos() throws PersistenciaException {
        String sql = """
            SELECT id, id_tipo, nombre_modelo, cliente,
                   anio_fabricacion, edicion, capacidad_tb,
                   lector_disco, garantia_activa,
                   tipo_conexion, edicion_pro
            FROM dispositivo_playstation
            ORDER BY id
            """;
        List<DispositivoPlayStation> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                int idTipo = rs.getInt("id_tipo");
                String nombreModelo = rs.getString("nombre_modelo");
                String cliente = rs.getString("cliente");
                int anioFabricacion = rs.getInt("anio_fabricacion");

                DispositivoPlayStation dispositivo;
                if (idTipo == TIPO_CONSOLA) {
                    dispositivo = new ConsolaPlayStation(
                            nombreModelo,
                            cliente,
                            anioFabricacion,
                            rs.getString("edicion"),
                            rs.getInt("capacidad_tb"),
                            rs.getBoolean("lector_disco"),
                            rs.getBoolean("garantia_activa")
                    );
                } else {
                    dispositivo = new ControlPlayStation(
                            nombreModelo,
                            cliente,
                            anioFabricacion,
                            rs.getString("tipo_conexion"),
                            rs.getBoolean("edicion_pro")
                    );
                }
                dispositivo.setId(id);
                lista.add(dispositivo);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible obtener la lista de dispositivos desde la base de datos.", e);
        }
    }

    @Override
    public void insertar(DispositivoPlayStation dispositivo) throws PersistenciaException {
        String sql = """
                INSERT INTO dispositivo_playstation (id_tipo, nombre_modelo, cliente, anio_fabricacion,
                                                     edicion, capacidad_tb, lector_disco,
                                                     garantia_activa, tipo_conexion, edicion_pro)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            if (dispositivo instanceof ConsolaPlayStation consola) {
                ps.setInt(1, TIPO_CONSOLA);
                ps.setString(2, consola.getNombreModelo());
                ps.setString(3, consola.getCliente());
                ps.setInt(4, consola.getAnioFabricacion());
                ps.setString(5, consola.getEdicion());
                ps.setInt(6, consola.getCapacidadTb());
                ps.setBoolean(7, consola.isLectorDisco());
                ps.setBoolean(8, consola.isGarantiaActiva());
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
            } else if (dispositivo instanceof ControlPlayStation control) {
                ps.setInt(1, TIPO_CONTROL);
                ps.setString(2, control.getNombreModelo());
                ps.setString(3, control.getCliente());
                ps.setInt(4, control.getAnioFabricacion());
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.BOOLEAN);
                ps.setString(9, control.getTipoConexion());
                ps.setBoolean(10, control.isEdicionPro());
            }
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    dispositivo.setId(keys.getInt(1));
                } else {
                    throw new SQLException("No se obtuvo el identificador generado.");
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar el dispositivo en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(DispositivoPlayStation dispositivo) throws PersistenciaException {
        String sql = """
                UPDATE dispositivo_playstation
                SET id_tipo = ?, nombre_modelo = ?, cliente = ?, anio_fabricacion = ?,
                    edicion = ?, capacidad_tb = ?, lector_disco = ?,
                    garantia_activa = ?, tipo_conexion = ?, edicion_pro = ?
                WHERE id = ?
                """;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (dispositivo instanceof ConsolaPlayStation consola) {
                ps.setInt(1, TIPO_CONSOLA);
                ps.setString(2, consola.getNombreModelo());
                ps.setString(3, consola.getCliente());
                ps.setInt(4, consola.getAnioFabricacion());
                ps.setString(5, consola.getEdicion());
                ps.setInt(6, consola.getCapacidadTb());
                ps.setBoolean(7, consola.isLectorDisco());
                ps.setBoolean(8, consola.isGarantiaActiva());
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
            } else if (dispositivo instanceof ControlPlayStation control) {
                ps.setInt(1, TIPO_CONTROL);
                ps.setString(2, control.getNombreModelo());
                ps.setString(3, control.getCliente());
                ps.setInt(4, control.getAnioFabricacion());
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.BOOLEAN);
                ps.setString(9, control.getTipoConexion());
                ps.setBoolean(10, control.isEdicionPro());
            }
            ps.setInt(11, dispositivo.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible actualizar los datos del dispositivo.", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM dispositivo_playstation WHERE id = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el dispositivo.", e);
        }
    }
}