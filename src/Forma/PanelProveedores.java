/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import garment.dao.ProveedorDAO;
import garment.modelo.Proveedor;
import utilerias.RoundedPanel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class PanelProveedores extends JPanel {

    private JTextField txtEmpresa, txtCorreo, txtTelefono;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar, btnCargar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    public PanelProveedores() {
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

        // Título
        JLabel lblTitulo = new JLabel("🏢 Gestión de Proveedores");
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

        // Fila 0: Empresa
        gbcForm.gridx = 0; gbcForm.gridy = 0;
        JLabel lblEmpresa = new JLabel("🏷️ Empresa:");
        lblEmpresa.setFont(getEmojiFriendlyFont());
        lblEmpresa.setFont(lblEmpresa.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblEmpresa, gbcForm);
        gbcForm.gridx = 1; gbcForm.gridwidth = 3;
        txtEmpresa = new JTextField(25);
        txtEmpresa.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtEmpresa.putClientProperty("JTextField.placeholderText", "Nombre de la empresa");
        cardForm.add(txtEmpresa, gbcForm);
        gbcForm.gridwidth = 1;

        // Fila 1: Correo
        gbcForm.gridx = 0; gbcForm.gridy = 1;
        JLabel lblCorreo = new JLabel("✉️ Correo:");
        lblCorreo.setFont(getEmojiFriendlyFont());
        lblCorreo.setFont(lblCorreo.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblCorreo, gbcForm);
        gbcForm.gridx = 1; gbcForm.gridwidth = 3;
        txtCorreo = new JTextField(25);
        txtCorreo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCorreo.putClientProperty("JTextField.placeholderText", "proveedor@empresa.com");
        cardForm.add(txtCorreo, gbcForm);
        gbcForm.gridwidth = 1;

        // Fila 2: Teléfono
        gbcForm.gridx = 0; gbcForm.gridy = 2;
        JLabel lblTelefono = new JLabel("📞 Teléfono:");
        lblTelefono.setFont(getEmojiFriendlyFont());
        lblTelefono.setFont(lblTelefono.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblTelefono, gbcForm);
        gbcForm.gridx = 1;
        txtTelefono = new JTextField(15);
        txtTelefono.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtTelefono.putClientProperty("JTextField.placeholderText", "10 dígitos");
        cardForm.add(txtTelefono, gbcForm);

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

        // Tabla de proveedores
        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Empresa", "Correo", "Teléfono"}) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(34);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setForeground(new Color(44, 62, 80));
        tabla.setSelectionBackground(new Color(223, 240, 255));
        tabla.setSelectionForeground(new Color(41, 128, 185));
        tabla.setShowVerticalLines(false);
        tabla.setIntercellSpacing(new Dimension(10, 5));
        tabla.setGridColor(new Color(240, 242, 245));

        // Encabezado moderno
        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setForeground(new Color(52, 73, 94));
        header.setBackground(new Color(245, 248, 250));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        header.setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setCorner(JScrollPane.UPPER_RIGHT_CORNER, null);

        cardTabla.add(scroll, BorderLayout.CENTER);
        panelCentral.add(cardTabla, gbc);

        add(panelCentral, BorderLayout.CENTER);

        // Eventos de selección en la tabla
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                idSeleccionado = (int) modeloTabla.getValueAt(tabla.getSelectedRow(), 0);
                txtEmpresa.setText((String) modeloTabla.getValueAt(tabla.getSelectedRow(), 1));
                txtCorreo.setText((String) modeloTabla.getValueAt(tabla.getSelectedRow(), 2));
                txtTelefono.setText((String) modeloTabla.getValueAt(tabla.getSelectedRow(), 3));
            }
        });

        // Eventos de botones
        btnAgregar.addActionListener(e -> agregar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        btnCargar.addActionListener(e -> cargarTabla());
    }

    // ==================== MÉTODOS DE NEGOCIO (sin cambios) ====================
    private void limpiar() {
        txtEmpresa.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        idSeleccionado = -1;
        tabla.clearSelection();
    }

    private void cargarTabla() {
        try {
            ProveedorDAO dao = new ProveedorDAO();
            List<Proveedor> lista = dao.listar();
            modeloTabla.setRowCount(0);
            for (Proveedor p : lista) {
                modeloTabla.addRow(new Object[]{p.getIdProveedor(), p.getNombreEmpresa(), p.getCorreo(), p.getTelefono()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar: " + e.getMessage());
        }
    }

    private void agregar() {
        String empresa = txtEmpresa.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();
        if (empresa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre de la empresa");
            return;
        }
        try {
            Proveedor p = new Proveedor();
            p.setNombreEmpresa(empresa);
            p.setCorreo(correo);
            p.setTelefono(telefono);
            new ProveedorDAO().insertar(p);
            JOptionPane.showMessageDialog(this, "Proveedor agregado");
            limpiar();
            cargarTabla();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al insertar: " + e.getMessage());
        }
    }

    private void actualizar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un proveedor");
            return;
        }
        String empresa = txtEmpresa.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();
        if (empresa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre de la empresa");
            return;
        }
        try {
            Proveedor p = new Proveedor();
            p.setIdProveedor(idSeleccionado);
            p.setNombreEmpresa(empresa);
            p.setCorreo(correo);
            p.setTelefono(telefono);
            new ProveedorDAO().actualizar(p);
            JOptionPane.showMessageDialog(this, "Proveedor actualizado");
            limpiar();
            cargarTabla();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }

    private void eliminar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un proveedor");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar proveedor?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                new ProveedorDAO().eliminar(idSeleccionado);
                JOptionPane.showMessageDialog(this, "Proveedor eliminado");
                limpiar();
                cargarTabla();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }
}
