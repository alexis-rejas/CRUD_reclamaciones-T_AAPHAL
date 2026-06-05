package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.dao.ReclamacionDAO;
import vallegrande.edu.pe.model.Reclamacion;

import java.util.List;
import java.util.regex.Pattern;

/**
 * Controlador para lógica de negocio de Reclamación (Transaccional)
 */
public class ReclamacionController {

    private ReclamacionDAO dao;
    private static final String REGEX_CORREO = "^[A-Za-z0-9+_.-]+@(.+)$";

    public ReclamacionController() {
        this.dao = new ReclamacionDAO();
    }

    // Crear reclamación
    public boolean crear(String nombre, String correo, String telefono, int tipoReclamoId, String descripcion) {
        validarReclamacion(nombre, correo, telefono, descripcion);

        if (tipoReclamoId <= 0) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de reclamo válido");
        }

        Reclamacion reclamacion = new Reclamacion(nombre, correo, telefono, tipoReclamoId, descripcion);
        return dao.crear(reclamacion);
    }

    // Obtener todas
    public List<Reclamacion> obtenerTodas() {
        return dao.obtenerTodas();
    }

    // Obtener por ID
    public Reclamacion obtenerPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return dao.obtenerPorId(id);
    }

    // Actualizar reclamación
    public boolean actualizar(int id, String nombre, String correo, String telefono, 
                             int tipoReclamoId, String descripcion, String estado, String respuesta) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        validarReclamacion(nombre, correo, telefono, descripcion);

        if (tipoReclamoId <= 0) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de reclamo válido");
        }

        if (!estado.matches("pendiente|en_proceso|resuelto")) {
            throw new IllegalArgumentException("Estado no válido");
        }

        Reclamacion reclamacion = new Reclamacion();
        reclamacion.setId(id);
        reclamacion.setNombre(nombre);
        reclamacion.setCorreo(correo);
        reclamacion.setTelefono(telefono);
        reclamacion.setTipoReclamoId(tipoReclamoId);
        reclamacion.setDescripcion(descripcion);
        reclamacion.setEstado(estado);
        reclamacion.setRespuesta(respuesta);

        return dao.actualizar(reclamacion);
    }

    // Eliminar reclamación
    public boolean eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return dao.eliminar(id);
    }

    // Obtener por estado
    public List<Reclamacion> obtenerPorEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("Estado no válido");
        }
        return dao.obtenerPorEstado(estado);
    }

    // Obtener por tipo de reclamo (usando FK)
    public List<Reclamacion> obtenerPorTipo(int tipoReclamoId) {
        if (tipoReclamoId <= 0) {
            throw new IllegalArgumentException("Tipo de reclamo inválido");
        }
        return dao.obtenerPorTipo(tipoReclamoId);
    }

    // Validaciones
    private void validarReclamacion(String nombre, String correo, String telefono, String descripcion) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (nombre.length() > 100) {
            throw new IllegalArgumentException("El nombre no puede exceder 100 caracteres");
        }

        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }
        if (!Pattern.matches(REGEX_CORREO, correo)) {
            throw new IllegalArgumentException("El correo no es válido");
        }

        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }
        if (telefono.length() < 7) {
            throw new IllegalArgumentException("El teléfono debe tener al menos 7 caracteres");
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        }
    }
}
