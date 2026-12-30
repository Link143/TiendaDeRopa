/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import garment.dao.EmpleadoDAO;
import garment.dao.PersonaDAO;
import garment.modelo.Empleado;
import garment.modelo.Persona;
import utilerias.RoundedPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class PanelEmpleados extends JPanel {

    private JTextField txtNombres, txtApellidoPaterno, txtApellidoMaterno, txtTelefono, txtCorreo, txtPuesto;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar, btnCargar;
    private JTable tablaEmpleados;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    public PanelEmpleados() {
        initComponentes();
        cargarTabla();
    }

    // Fuente compatible con emojis
    private Font getEmojiFriendlyFont() {
        try {
            return new Font("Segoe UI Symbol", Font.PLAIN, 13);
        } catch (Exception e) {
            return new Font("Segoe UI", Font.PLAIN, 13);
        }
    }

    private void initComponentes() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 248, 250));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Título con emoji
        JLabel lblTitulo = new JLabel("👔 Gestión de Empleados");
        lblTitulo.setFont(getEmojiFriendlyFont());
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 22f));
        lblTitulo.setForeground(new Color(44, 62, 80));
        add(lblTitulo, BorderLayout.NORTH);

        // Panel central con GridBagLayout para formulario + tabla
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 15, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;

        // Tarjeta del formulario
        gbc.gridy = 0;
        gbc.weighty = 0;
        RoundedPanel cardForm = new RoundedPanel(20, 5, Color.WHITE);
        cardForm.setLayout(new GridBagLayout());
        cardForm.setBorder(new EmptyBorder(20, 25, 20, 25));
        GridBagConstraints gbcForm = new GridBagConstraints();
        gbcForm.insets = new Insets(8, 10, 8, 10);
        gbcForm.fill = GridBagConstraints.HORIZONTAL;

        // Fila 0: Nombres y Apellido Paterno
        gbcForm.gridx = 0; gbcForm.gridy = 0;
        JLabel lblNombres = new JLabel("📛 Nombres:");
        lblNombres.setFont(getEmojiFriendlyFont());
        lblNombres.setFont(lblNombres.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblNombres, gbcForm);
        gbcForm.gridx = 1;
        txtNombres = new JTextField(15);
        txtNombres.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNombres.putClientProperty("JTextField.placeholderText", "Nombres completos");
        cardForm.add(txtNombres, gbcForm);

        gbcForm.gridx = 2;
        JLabel lblApPat = new JLabel("📌 Apellido Paterno:");
        lblApPat.setFont(getEmojiFriendlyFont());
        lblApPat.setFont(lblApPat.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblApPat, gbcForm);
        gbcForm.gridx = 3;
        txtApellidoPaterno = new JTextField(15);
        txtApellidoPaterno.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(txtApellidoPaterno, gbcForm);

        // Fila 1: Apellido Materno y Teléfono
        gbcForm.gridx = 0; gbcForm.gridy = 1;
        JLabel lblApMat = new JLabel("📌 Apellido Materno:");
        lblApMat.setFont(getEmojiFriendlyFont());
        lblApMat.setFont(lblApMat.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblApMat, gbcForm);
        gbcForm.gridx = 1;
        txtApellidoMaterno = new JTextField(15);
        txtApellidoMaterno.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(txtApellidoMaterno, gbcForm);

        gbcForm.gridx = 2;
        JLabel lblTelefono = new JLabel("📞 Teléfono:");
        lblTelefono.setFont(getEmojiFriendlyFont());
        lblTelefono.setFont(lblTelefono.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblTelefono, gbcForm);
        gbcForm.gridx = 3;
        txtTelefono = new JTextField(15);
        txtTelefono.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtTelefono.putClientProperty("JTextField.placeholderText", "10 dígitos");
        cardForm.add(txtTelefono, gbcForm);

        // Fila 2: Correo y Puesto
        gbcForm.gridx = 0; gbcForm.gridy = 2;
        JLabel lblCorreo = new JLabel("✉️ Correo:");
        lblCorreo.setFont(getEmojiFriendlyFont());
        lblCorreo.setFont(lblCorreo.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblCorreo, gbcForm);
        gbcForm.gridx = 1;
        txtCorreo = new JTextField(15);
        txtCorreo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCorreo.putClientProperty("JTextField.placeholderText", "empleado@empresa.com");
        cardForm.add(txtCorreo, gbcForm);

        gbcForm.gridx = 2;
        JLabel lblPuesto = new JLabel("💼 Puesto:");
        lblPuesto.setFont(getEmojiFriendlyFont());
        lblPuesto.setFont(lblPuesto.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblPuesto, gbcForm);
        gbcForm.gridx = 3;
        txtPuesto = new JTextField(15);
        txtPuesto.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPuesto.putClientProperty("JTextField.placeholderText", "Ej: Vendedor");
        cardForm.add(txtPuesto, gbcForm);

        // Botones de acción
        gbcForm.gridx = 0; gbcForm.gridy = 3;
        gbcForm.gridwidth = 4;
        gbcForm.anchor = GridBagConstraints.CENTER;
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        panelBotones.setOpaque(false);
        btnAgregar = new ModernButton("➕ Agregar", new Color(46, 204, 113));
        btnActualizar = new ModernButton("✏️ Actualizar", new Color(52, 152, 219));
        btnEliminar = new ModernButton("🗑️ Eliminar", new Color(231, 76, 60));
        btnLimpiar = new ModernButton("🧹 Limpiar", new Color(149, 165, 166));
        btnCargar = new ModernButton("🔄 Cargar Todos", new Color(52, 152, 219));
        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCargar);
        cardForm.add(panelBotones, gbcForm);
        gbcForm.gridwidth = 1;

        panelCentral.add(cardForm, gbc);

        // Tarjeta de la tabla
        gbc.gridy = 1;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        RoundedPanel cardTabla = new RoundedPanel(15, 3, Color.WHITE);
        cardTabla.setLayout(new BorderLayout());
        cardTabla.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Tabla de empleados
        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Nombres", "Apellidos", "Teléfono", "Correo", "Puesto"}) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tablaEmpleados = new JTable(modeloTabla);
        tablaEmpleados.setRowHeight(34);
        tablaEmpleados.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaEmpleados.setForeground(new Color(44, 62, 80));
        tablaEmpleados.setSelectionBackground(new Color(223, 240, 255));
        tablaEmpleados.setSelectionForeground(new Color(41, 128, 185));
        tablaEmpleados.setShowVerticalLines(false);
        tablaEmpleados.setIntercellSpacing(new Dimension(10, 5));
        tablaEmpleados.setGridColor(new Color(240, 242, 245));

        // Encabezado moderno
        JTableHeader header = tablaEmpleados.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setForeground(new Color(52, 73, 94));
        header.setBackground(new Color(245, 248, 250));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        header.setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tablaEmpleados);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setCorner(JScrollPane.UPPER_RIGHT_CORNER, null);

        cardTabla.add(scroll, BorderLayout.CENTER);
        panelCentral.add(cardTabla, gbc);

        add(panelCentral, BorderLayout.CENTER);

        // Eventos de selección en la tabla (sin cambios en lógica)
        tablaEmpleados.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaEmpleados.getSelectedRow() != -1) {
                idSeleccionado = (int) modeloTabla.getValueAt(tablaEmpleados.getSelectedRow(), 0);
                txtNombres.setText((String) modeloTabla.getValueAt(tablaEmpleados.getSelectedRow(), 1));
                String apellidos = (String) modeloTabla.getValueAt(tablaEmpleados.getSelectedRow(), 2);
                if (apellidos != null) {
                    String[] partes = apellidos.split(" ", 2);
                    txtApellidoPaterno.setText(partes[0]);
                    txtApellidoMaterno.setText(partes.length > 1 ? partes[1] : "");
                }
                txtTelefono.setText((String) modeloTabla.getValueAt(tablaEmpleados.getSelectedRow(), 3));
                txtCorreo.setText((String) modeloTabla.getValueAt(tablaEmpleados.getSelectedRow(), 4));
                txtPuesto.setText((String) modeloTabla.getValueAt(tablaEmpleados.getSelectedRow(), 5));
            }
        });

        // Eventos de botones (sin cambios)
        btnAgregar.addActionListener(e -> agregarEmpleado());
        btnActualizar.addActionListener(e -> actualizarEmpleado());
        btnEliminar.addActionListener(e -> eliminarEmpleado());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCargar.addActionListener(e -> cargarTabla());
    }

    // ==================== MÉTODOS DE NEGOCIO (sin cambios) ====================
    private void limpiarCampos() {
        txtNombres.setText("");
        txtApellidoPaterno.setText("");
        txtApellidoMaterno.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtPuesto.setText("");
        idSeleccionado = -1;
        tablaEmpleados.clearSelection();
    }

    private void cargarTabla() {
        try {
            EmpleadoDAO empleadoDAO = new EmpleadoDAO();
            List<Empleado> empleados = empleadoDAO.listar();
            modeloTabla.setRowCount(0);
            for (Empleado e : empleados) {
                Persona p = e.getPersona();
                String apellidos = p.getApellidoPaterno() + (p.getApellidoMaterno() != null ? " " + p.getApellidoMaterno() : "");
                modeloTabla.addRow(new Object[]{
                    e.getIdEmpleado(),
                    p.getNombres(),
                    apellidos,
                    p.getTelefono(),
                    p.getCorreo(),
                    e.getPuesto()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar empleados: " + ex.getMessage());
        }
    }

    private void agregarEmpleado() {
        try {
            String nombres = txtNombres.getText().trim();
            String apellidoPaterno = txtApellidoPaterno.getText().trim();
            String apellidoMaterno = txtApellidoMaterno.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();
            String puesto = txtPuesto.getText().trim();

            if (nombres.isEmpty() || apellidoPaterno.isEmpty() || puesto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombres, Apellido Paterno y Puesto son obligatorios");
                return;
            }

            Persona persona = new Persona();
            persona.setNombres(nombres);
            persona.setApellidoPaterno(apellidoPaterno);
            persona.setApellidoMaterno(apellidoMaterno.isEmpty() ? null : apellidoMaterno);
            persona.setTelefono(telefono);
            persona.setCorreo(correo);

            Empleado empleado = new Empleado();
            empleado.setPuesto(puesto);
            empleado.setPersona(persona);

            new EmpleadoDAO().insertar(empleado);
            JOptionPane.showMessageDialog(this, "Empleado agregado correctamente");
            limpiarCampos();
            cargarTabla();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al insertar: " + e.getMessage());
        }
    }

    private void actualizarEmpleado() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            return;
        }
        try {
            String nombres = txtNombres.getText().trim();
            String apellidoPaterno = txtApellidoPaterno.getText().trim();
            String apellidoMaterno = txtApellidoMaterno.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();
            String puesto = txtPuesto.getText().trim();

            if (nombres.isEmpty() || apellidoPaterno.isEmpty() || puesto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombres, Apellido Paterno y Puesto son obligatorios");
                return;
            }

            PersonaDAO personaDAO = new PersonaDAO();
            Persona persona = personaDAO.obtenerPorIdEmpleado(idSeleccionado);
            if (persona == null) {
                JOptionPane.showMessageDialog(this, "Error: no se encontró la persona asociada");
                return;
            }
            persona.setNombres(nombres);
            persona.setApellidoPaterno(apellidoPaterno);
            persona.setApellidoMaterno(apellidoMaterno.isEmpty() ? null : apellidoMaterno);
            persona.setTelefono(telefono);
            persona.setCorreo(correo);

            Empleado empleado = new Empleado();
            empleado.setIdEmpleado(idSeleccionado);
            empleado.setPuesto(puesto);
            empleado.setPersona(persona);

            new EmpleadoDAO().actualizar(empleado);
            JOptionPane.showMessageDialog(this, "Empleado actualizado");
            limpiarCampos();
            cargarTabla();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }

    private void eliminarEmpleado() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar empleado? Se eliminará también su persona asociada", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                new EmpleadoDAO().eliminar(idSeleccionado);
                JOptionPane.showMessageDialog(this, "Empleado eliminado");
                limpiarCampos();
                cargarTabla();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }
}