package vallegrande.edu.pe.dao;

import vallegrande.edu.pe.model.Reclamacion;
import vallegrande.edu.pe.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para manejar CRUD de Reclamaciones (Tabla Transaccional)
 * Conecta a la BD compartida aaphal_db
 */
public class ReclamacionDAO {

    // CREATE
    public boolean crear(Reclamacion reclamacion) {
        String sql = "INSERT INTO reclamaciones (nombre, correo, telefono, tipo_reclamo_id, descripcion, estado) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, reclamacion.getNombre());
            stmt.setString(2, reclamacion.getCorreo());
            stmt.setString(3, reclamacion.getTelefono());
            stmt.setInt(4, reclamacion.getTipoReclamoId());
            stmt.setString(5, reclamacion.getDescripcion());
            stmt.setString(6, reclamacion.getEstado());

            int resultado = stmt.executeUpdate();
            return resultado > 0;
        } catch (SQLException e) {
            System.err.println("Error al crear reclamacion: " + e.getMessage());
            return false;
        }
    }

    // READ - Obtener todas con JOIN a tipos_reclamo
    public List<Reclamacion> obtenerTodas() {
        List<Reclamacion> reclamaciones = new ArrayList<>();
        String sql = "SELECT r.*, t.nombre as tipo_nombre FROM reclamaciones r " +
                     "LEFT JOIN tipos_reclamo t ON r.tipo_reclamo_id = t.id " +
                     "ORDER BY r.fecha_creacion DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Reclamacion rec = new Reclamacion(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getInt("tipo_reclamo_id"),
                        rs.getString("tipo_nombre"),
                        rs.getString("descripcion"),
                        rs.getString("estado"),
                        rs.getTimestamp("fecha_creacion") != null ? 
                            rs.getTimestamp("fecha_creacion").toLocalDateTime() : null,
                        rs.getTimestamp("fecha_resolucion") != null ? 
                            rs.getTimestamp("fecha_resolucion").toLocalDateTime() : null,
                        rs.getString("respuesta")
                );
                reclamaciones.add(rec);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener reclamaciones: " + e.getMessage());
        }
        return reclamaciones;
    }

    // READ - Obtener por ID
    public Reclamacion obtenerPorId(int id) {
        String sql = "SELECT r.*, t.nombre as tipo_nombre FROM reclamaciones r " +
                     "LEFT JOIN tipos_reclamo t ON r.tipo_reclamo_id = t.id " +
                     "WHERE r.id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Reclamacion(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getInt("tipo_reclamo_id"),
                        rs.getString("tipo_nombre"),
                        rs.getString("descripcion"),
                        rs.getString("estado"),
                        rs.getTimestamp("fecha_creacion").toLocalDateTime(),
                        rs.getTimestamp("fecha_resolucion") != null ? 
                            rs.getTimestamp("fecha_resolucion").toLocalDateTime() : null,
                        rs.getString("respuesta")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener reclamacion por ID: " + e.getMessage());
        }
        return null;
    }

    // UPDATE - Actualizar reclamación (incluye estado y respuesta)
    public boolean actualizar(Reclamacion reclamacion) {
        String sql = "UPDATE reclamaciones SET nombre = ?, correo = ?, telefono = ?, " +
                     "tipo_reclamo_id = ?, descripcion = ?, estado = ?, respuesta = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, reclamacion.getNombre());
            stmt.setString(2, reclamacion.getCorreo());
            stmt.setString(3, reclamacion.getTelefono());
            stmt.setInt(4, reclamacion.getTipoReclamoId());
            stmt.setString(5, reclamacion.getDescripcion());
            stmt.setString(6, reclamacion.getEstado());
            stmt.setString(7, reclamacion.getRespuesta());
            stmt.setInt(8, reclamacion.getId());

            int resultado = stmt.executeUpdate();
            return resultado > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar reclamacion: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminar(int id) {
        String sql = "DELETE FROM reclamaciones WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int resultado = stmt.executeUpdate();
            return resultado > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar reclamacion: " + e.getMessage());
            return false;
        }
    }

    // Obtener por estado
    public List<Reclamacion> obtenerPorEstado(String estado) {
        List<Reclamacion> reclamaciones = new ArrayList<>();
        String sql = "SELECT r.*, t.nombre as tipo_nombre FROM reclamaciones r " +
                     "LEFT JOIN tipos_reclamo t ON r.tipo_reclamo_id = t.id " +
                     "WHERE r.estado = ? ORDER BY r.fecha_creacion DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Reclamacion rec = new Reclamacion(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getInt("tipo_reclamo_id"),
                        rs.getString("tipo_nombre"),
                        rs.getString("descripcion"),
                        rs.getString("estado"),
                        rs.getTimestamp("fecha_creacion").toLocalDateTime(),
                        rs.getTimestamp("fecha_resolucion") != null ? 
                            rs.getTimestamp("fecha_resolucion").toLocalDateTime() : null,
                        rs.getString("respuesta")
                );
                reclamaciones.add(rec);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener por estado: " + e.getMessage());
        }
        return reclamaciones;
    }

    // Obtener por tipo de reclamo (JOIN con tabla maestra)
    public List<Reclamacion> obtenerPorTipo(int tipoReclamoId) {
        List<Reclamacion> reclamaciones = new ArrayList<>();
        String sql = "SELECT r.*, t.nombre as tipo_nombre FROM reclamaciones r " +
                     "LEFT JOIN tipos_reclamo t ON r.tipo_reclamo_id = t.id " +
                     "WHERE r.tipo_reclamo_id = ? ORDER BY r.fecha_creacion DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, tipoReclamoId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Reclamacion rec = new Reclamacion(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getInt("tipo_reclamo_id"),
                        rs.getString("tipo_nombre"),
                        rs.getString("descripcion"),
                        rs.getString("estado"),
                        rs.getTimestamp("fecha_creacion").toLocalDateTime(),
                        rs.getTimestamp("fecha_resolucion") != null ? 
                            rs.getTimestamp("fecha_resolucion").toLocalDateTime() : null,
                        rs.getString("respuesta")
                );
                reclamaciones.add(rec);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener por tipo: " + e.getMessage());
        }
        return reclamaciones;
    }
}
