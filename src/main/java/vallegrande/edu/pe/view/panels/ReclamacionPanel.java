package vallegrande.edu.pe.view.panels;

import vallegrande.edu.pe.controller.ReclamacionController;
import vallegrande.edu.pe.model.Reclamacion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel CRUD para Reclamaciones (Tabla Transaccional)
 * Conecta a BD compartida aaphal_db
 */
public class ReclamacionPanel extends JPanel {

    private ReclamacionController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNombre, txtCorreo, txtTelefono, txtDescripcion;
    private JComboBox<String> cbTipoReclamo, cbEstado;
    private JTextArea txtRespuesta;
    private JButton btnNuevo, btnGuardar, btnEditar, btnEliminar, btnLimpiar;
    private JComboBox<String> cbFiltroEstado;
    private int filaSeleccionada = -1;

    // Tipos de reclamo (vinculados a tabla maestra)
    private static final String[] TIPOS_RECLAMO = {
            "1 - Calidad de producto",
            "2 - Servicio al cliente",
            "3 - Incumplimiento de acuerdos",
            "4 - Facturación",
            "5 - Entrega tardía",
            "6 - Otro"
    };

    public ReclamacionPanel() {
        this.controller = new ReclamacionController();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        // Panel superior (Formulario)
        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Formulario de Reclamación"));

        panelFormulario.add(new JLabel("Nombre *:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Correo *:"));
        txtCorreo = new JTextField();
        panelFormulario.add(txtCorreo);

        panelFormulario.add(new JLabel("Teléfono *:"));
        txtTelefono = new JTextField();
        panelFormulario.add(txtTelefono);

        panelFormulario.add(new JLabel("Tipo de Reclamo *:"));
        cbTipoReclamo = new JComboBox<>(TIPOS_RECLAMO);
        panelFormulario.add(cbTipoReclamo);

        panelFormulario.add(new JLabel("Descripción *:"));
        txtDescripcion = new JTextField();
        panelFormulario.add(txtDescripcion);

        panelFormulario.add(new JLabel("Estado:"));
        cbEstado = new JComboBox<>(new String[]{"pendiente", "en_proceso", "resuelto"});
        panelFormulario.add(cbEstado);

        panelFormulario.add(new JLabel("Respuesta:"));
        txtRespuesta = new JTextArea(3, 20);
        panelFormulario.add(new JScrollPane(txtRespuesta));

        // Panel de botones
        JPanel panelBotonesForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnNuevo = new JButton("Nuevo");
        btnNuevo.addActionListener(e -> nuevo());
        panelBotonesForm.add(btnNuevo);

        btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardar());
        panelBotonesForm.add(btnGuardar);

        btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> editar());
        panelBotonesForm.add(btnEditar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminar());
        panelBotonesForm.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> limpiar());
        panelBotonesForm.add(btnLimpiar);

        panelFormulario.add(panelBotonesForm);

        add(panelFormulario, BorderLayout.NORTH);

        // Panel de filtros
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelFiltros.add(new JLabel("Filtrar por estado:"));
        cbFiltroEstado = new JComboBox<>(new String[]{"Todos", "pendiente", "en_proceso", "resuelto"});
        cbFiltroEstado.addActionListener(e -> aplicarFiltro());
        panelFiltros.add(cbFiltroEstado);

        add(panelFiltros, BorderLayout.WEST);

        // Panel central (Tabla)
        String[] columnas = {"ID", "Nombre", "Correo", "Teléfono", "Tipo", "Estado", "Fecha"};
        tableModel = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                filaSeleccionada = table.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    mostrarEnFormulario(filaSeleccionada);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Reclamaciones"));
        add(scrollPane, BorderLayout.CENTER);
    }

    private void cargarDatos() {
        tableModel.setRowCount(0);
        List<Reclamacion> reclamaciones = controller.obtenerTodas();

        for (Reclamacion rec : reclamaciones) {
            Object[] fila = {
                    rec.getId(),
                    rec.getNombre(),
                    rec.getCorreo(),
                    rec.getTelefono(),
                    rec.getTipoReclamoNombre(),
                    rec.getEstado(),
                    rec.getFechaCreacion()
            };
            tableModel.addRow(fila);
        }
    }

    private void aplicarFiltro() {
        String filtro = (String) cbFiltroEstado.getSelectedItem();
        tableModel.setRowCount(0);

        List<Reclamacion> reclamaciones;
        if ("Todos".equals(filtro)) {
            reclamaciones = controller.obtenerTodas();
        } else {
            reclamaciones = controller.obtenerPorEstado(filtro);
        }

        for (Reclamacion rec : reclamaciones) {
            Object[] fila = {
                    rec.getId(),
                    rec.getNombre(),
                    rec.getCorreo(),
                    rec.getTelefono(),
                    rec.getTipoReclamoNombre(),
                    rec.getEstado(),
                    rec.getFechaCreacion()
            };
            tableModel.addRow(fila);
        }
    }

    private void mostrarEnFormulario(int fila) {
        if (fila >= 0 && fila < tableModel.getRowCount()) {
            txtNombre.setText((String) tableModel.getValueAt(fila, 1));
            txtCorreo.setText((String) tableModel.getValueAt(fila, 2));
            txtTelefono.setText((String) tableModel.getValueAt(fila, 3));
            cbEstado.setSelectedItem((String) tableModel.getValueAt(fila, 5));
        }
    }

    private void nuevo() {
        filaSeleccionada = -1;
        limpiar();
        txtNombre.requestFocus();
    }

    private void guardar() {
        try {
            String nombre = txtNombre.getText().trim();
            String correo = txtCorreo.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String descripcion = txtDescripcion.getText().trim();

            String tipoSeleccionado = (String) cbTipoReclamo.getSelectedItem();
            int tipoReclamoId = Integer.parseInt(tipoSeleccionado.split(" - ")[0]);

            if (filaSeleccionada == -1) {
                // Crear nuevo
                if (controller.crear(nombre, correo, telefono, tipoReclamoId, descripcion)) {
                    JOptionPane.showMessageDialog(this, "Reclamación creada exitosamente", 
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    cargarDatos();
                    limpiar();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al crear reclamación", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editar() {
        try {
            if (filaSeleccionada < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un registro para editar", 
                        "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = (int) tableModel.getValueAt(filaSeleccionada, 0);
            String nombre = txtNombre.getText().trim();
            String correo = txtCorreo.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            String estado = (String) cbEstado.getSelectedItem();
            String respuesta = txtRespuesta.getText().trim();

            String tipoSeleccionado = (String) cbTipoReclamo.getSelectedItem();
            int tipoReclamoId = Integer.parseInt(tipoSeleccionado.split(" - ")[0]);

            if (controller.actualizar(id, nombre, correo, telefono, tipoReclamoId, descripcion, estado, respuesta)) {
                JOptionPane.showMessageDialog(this, "Reclamación actualizada exitosamente", 
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarDatos();
                limpiar();
                filaSeleccionada = -1;
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar reclamación", 
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro para eliminar", 
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro de que desea eliminar esta reclamación?", 
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                int id = (int) tableModel.getValueAt(filaSeleccionada, 0);

                if (controller.eliminar(id)) {
                    JOptionPane.showMessageDialog(this, "Reclamación eliminada exitosamente", 
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    cargarDatos();
                    limpiar();
                    filaSeleccionada = -1;
                } else {
                    JOptionPane.showMessageDialog(this, "Error al eliminar reclamación", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtDescripcion.setText("");
        txtRespuesta.setText("");
        cbEstado.setSelectedIndex(0);
        cbTipoReclamo.setSelectedIndex(0);
        table.clearSelection();
        filaSeleccionada = -1;
    }
}
