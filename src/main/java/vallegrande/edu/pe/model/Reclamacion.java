package vallegrande.edu.pe.model;

import java.time.LocalDateTime;

/**
 * Modelo para Reclamación (Tabla Transaccional)
 * Vinculada a la tabla maestra tipos_reclamo mediante FK
 */
public class Reclamacion {

    private int id;
    private String nombre;
    private String correo;
    private String telefono;
    private int tipoReclamoId;
    private String tipoReclamoNombre;  // Para mostrar en tablas
    private String descripcion;
    private String estado;  // pendiente, en_proceso, resuelto
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaResolucion;
    private String respuesta;

    // Constructor vacío
    public Reclamacion() {
    }

    // Constructor básico
    public Reclamacion(String nombre, String correo, String telefono, int tipoReclamoId, String descripcion) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.tipoReclamoId = tipoReclamoId;
        this.descripcion = descripcion;
        this.estado = "pendiente";
    }

    // Constructor completo
    public Reclamacion(int id, String nombre, String correo, String telefono, int tipoReclamoId,
                       String tipoReclamoNombre, String descripcion, String estado,
                       LocalDateTime fechaCreacion, LocalDateTime fechaResolucion, String respuesta) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.tipoReclamoId = tipoReclamoId;
        this.tipoReclamoNombre = tipoReclamoNombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.fechaResolucion = fechaResolucion;
        this.respuesta = respuesta;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getTipoReclamoId() {
        return tipoReclamoId;
    }

    public void setTipoReclamoId(int tipoReclamoId) {
        this.tipoReclamoId = tipoReclamoId;
    }

    public String getTipoReclamoNombre() {
        return tipoReclamoNombre;
    }

    public void setTipoReclamoNombre(String tipoReclamoNombre) {
        this.tipoReclamoNombre = tipoReclamoNombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(LocalDateTime fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    @Override
    public String toString() {
        return "Reclamacion{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", tipoReclamoId=" + tipoReclamoId +
                ", estado='" + estado + '\'' +
                '}';
    }
}
