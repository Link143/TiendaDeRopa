/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import garment.dao.ClienteDAO;
import garment.dao.PersonaDAO;
import garment.modelo.Cliente;
import garment.modelo.Persona;
import utilerias.RoundedPanel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class PanelClientes extends JPanel {

    private JTextField txtCuenta, txtNombres, txtApellidoPaterno, txtApellidoMaterno, txtTelefono, txtCorreo;
    private JTextField txtBuscar;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar, btnCargar, btnBuscar;
    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;
    private List<Cliente> clientesOriginales = new ArrayList<>(); // Para filtrado

    public PanelClientes() {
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

        // ========== SECCIÓN SUPERIOR: TÍTULO ==========
        JLabel lblTitulo = new JLabel("👥 Gestión de Clientes");
        lblTitulo.setFont(getEmojiFriendlyFont());
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 22f));
        lblTitulo.setForeground(new Color(44, 62, 80));
        add(lblTitulo, BorderLayout.NORTH);

        // ========== PANEL CENTRAL (con GridBagLayout mejorado) ==========
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 15, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;

        // 1. Tarjeta del formulario
        gbc.gridy = 0;
        gbc.weighty = 0; // No ocupa espacio extra
        RoundedPanel cardForm = new RoundedPanel(20, 5, Color.WHITE);
        cardForm.setLayout(new GridBagLayout());
        cardForm.setBorder(new EmptyBorder(20, 25, 20, 25));
        GridBagConstraints gbcForm = new GridBagConstraints();
        gbcForm.insets = new Insets(8, 10, 8, 10);
        gbcForm.fill = GridBagConstraints.HORIZONTAL;

        // Campos del formulario (igual que antes)
        // Fila 0: Cuenta
        gbcForm.gridx = 0; gbcForm.gridy = 0;
        JLabel lblCuenta = new JLabel("🔖 Cuenta:");
        lblCuenta.setFont(getEmojiFriendlyFont());
        lblCuenta.setFont(lblCuenta.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblCuenta, gbcForm);
        gbcForm.gridx = 1;
        txtCuenta = new JTextField(15);
        txtCuenta.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCuenta.putClientProperty("JTextField.placeholderText", "Ej: juan123");
        cardForm.add(txtCuenta, gbcForm);

        gbcForm.gridx = 2;
        JLabel lblNombres = new JLabel("📛 Nombres:");
        lblNombres.setFont(getEmojiFriendlyFont());
        lblNombres.setFont(lblNombres.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblNombres, gbcForm);
        gbcForm.gridx = 3;
        txtNombres = new JTextField(15);
        txtNombres.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNombres.putClientProperty("JTextField.placeholderText", "Nombres completos");
        cardForm.add(txtNombres, gbcForm);

        // Fila 1: Apellido Paterno, Apellido Materno
        gbcForm.gridx = 0; gbcForm.gridy = 1;
        JLabel lblApPat = new JLabel("📌 Apellido Paterno:");
        lblApPat.setFont(getEmojiFriendlyFont());
        lblApPat.setFont(lblApPat.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblApPat, gbcForm);
        gbcForm.gridx = 1;
        txtApellidoPaterno = new JTextField(15);
        txtApellidoPaterno.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(txtApellidoPaterno, gbcForm);

        gbcForm.gridx = 2;
        JLabel lblApMat = new JLabel("📌 Apellido Materno:");
        lblApMat.setFont(getEmojiFriendlyFont());
        lblApMat.setFont(lblApMat.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblApMat, gbcForm);
        gbcForm.gridx = 3;
        txtApellidoMaterno = new JTextField(15);
        txtApellidoMaterno.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(txtApellidoMaterno, gbcForm);

        // Fila 2: Teléfono, Correo
        gbcForm.gridx = 0; gbcForm.gridy = 2;
        JLabel lblTel = new JLabel("📞 Teléfono:");
        lblTel.setFont(getEmojiFriendlyFont());
        lblTel.setFont(lblTel.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblTel, gbcForm);
        gbcForm.gridx = 1;
        txtTelefono = new JTextField(15);
        txtTelefono.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtTelefono.putClientProperty("JTextField.placeholderText", "10 dígitos");
        cardForm.add(txtTelefono, gbcForm);

        gbcForm.gridx = 2;
        JLabel lblCorreo = new JLabel("✉️ Correo:");
        lblCorreo.setFont(getEmojiFriendlyFont());
        lblCorreo.setFont(lblCorreo.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblCorreo, gbcForm);
        gbcForm.gridx = 3;
        txtCorreo = new JTextField(15);
        txtCorreo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCorreo.putClientProperty("JTextField.placeholderText", "cliente@ejemplo.com");
        cardForm.add(txtCorreo, gbcForm);

        // Fila 3: Botones de acción del formulario
        gbcForm.gridx = 0; gbcForm.gridy = 3;
        gbcForm.gridwidth = 4;
        gbcForm.anchor = GridBagConstraints.CENTER;
        JPanel panelBotonesForm = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        panelBotonesForm.setOpaque(false);
        btnAgregar = new ModernButton("➕ Agregar", new Color(52, 152, 219));
        btnActualizar = new ModernButton("✏️ Actualizar", new Color(46, 204, 113));
        btnEliminar = new ModernButton("🗑️ Eliminar", new Color(231, 76, 60));
        btnLimpiar = new ModernButton("🧹 Limpiar", new Color(149, 165, 166));
        btnCargar = new ModernButton("🔄 Cargar Todos", new Color(52, 152, 219));
        panelBotonesForm.add(btnAgregar);
        panelBotonesForm.add(btnActualizar);
        panelBotonesForm.add(btnEliminar);
        panelBotonesForm.add(btnLimpiar);
        panelBotonesForm.add(btnCargar);
        cardForm.add(panelBotonesForm, gbcForm);
        gbcForm.gridwidth = 1;

        panelCentral.add(cardForm, gbc);

        // 2. Tarjeta de la tabla (con buscador incluido)
        gbc.gridy = 1;
        gbc.weighty = 1.0; // CLAVE: la tabla ocupará el espacio vertical restante
        gbc.fill = GridBagConstraints.BOTH; // Ocupa todo el espacio disponible

        RoundedPanel cardTable = new RoundedPanel(15, 3, Color.WHITE);
        cardTable.setLayout(new BorderLayout(10, 10));
        cardTable.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Panel de búsqueda (dentro de la tarjeta)
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelBusqueda.setOpaque(false);
        JLabel lblBuscar = new JLabel("🔍 Buscar cliente:");
        lblBuscar.setFont(getEmojiFriendlyFont());
        lblBuscar.setFont(lblBuscar.getFont().deriveFont(Font.BOLD, 13));
        txtBuscar = new JTextField(20);
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBuscar.putClientProperty("JTextField.placeholderText", "Nombre, cuenta o teléfono...");
        btnBuscar = new ModernButton("Buscar", new Color(52, 152, 219));
        
        panelBusqueda.add(lblBuscar);
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);
        
        cardTable.add(panelBusqueda, BorderLayout.NORTH);

        // Tabla
        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Cuenta", "Nombres", "Apellidos", "Teléfono", "Correo"}) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tablaClientes = new JTable(modeloTabla);
        tablaClientes.setRowHeight(34);
        tablaClientes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaClientes.setForeground(new Color(44, 62, 80));
        tablaClientes.setSelectionBackground(new Color(223, 240, 255));
        tablaClientes.setSelectionForeground(new Color(41, 128, 185));
        tablaClientes.setShowVerticalLines(false);
        tablaClientes.setIntercellSpacing(new Dimension(10, 5));
        tablaClientes.setGridColor(new Color(240, 242, 245));

        JTableHeader header = tablaClientes.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setForeground(new Color(52, 73, 94));
        header.setBackground(new Color(245, 248, 250));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        header.setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tablaClientes);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setCorner(JScrollPane.UPPER_RIGHT_CORNER, null);

        cardTable.add(scroll, BorderLayout.CENTER);
        panelCentral.add(cardTable, gbc);

        add(panelCentral, BorderLayout.CENTER);

        // ========== EVENTOS ==========
        // Selección de fila en la tabla
        tablaClientes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaClientes.getSelectedRow() != -1) {
                int fila = tablaClientes.getSelectedRow();
                idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
                txtCuenta.setText((String) modeloTabla.getValueAt(fila, 1));
                txtNombres.setText((String) modeloTabla.getValueAt(fila, 2));
                String apellidos = (String) modeloTabla.getValueAt(fila, 3);
                if (apellidos != null) {
                    String[] partes = apellidos.split(" ", 2);
                    txtApellidoPaterno.setText(partes[0]);
                    txtApellidoMaterno.setText(partes.length > 1 ? partes[1] : "");
                }
                txtTelefono.setText((String) modeloTabla.getValueAt(fila, 4));
                txtCorreo.setText((String) modeloTabla.getValueAt(fila, 5));
            }
        });

        // Botones del formulario
        btnAgregar.addActionListener(e -> agregarCliente());
        btnActualizar.addActionListener(e -> actualizarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCargar.addActionListener(e -> cargarTabla());
        
        // Buscador: al hacer clic o al presionar Enter en el campo de texto
        btnBuscar.addActionListener(e -> buscarClientes());
        txtBuscar.addActionListener(e -> buscarClientes()); // Enter
    }

    // ==================== MÉTODOS DE NEGOCIO ====================
    
    // Cargar TODOS los clientes desde la BD
    private void cargarTabla() {
        try {
            ClienteDAO clienteDAO = new ClienteDAO();
            clientesOriginales = clienteDAO.listar(); // Guardamos la lista completa
            actualizarModeloTabla(clientesOriginales);
            txtBuscar.setText(""); // Limpiar buscador
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar clientes: " + e.getMessage());
        }
    }
    
    // Actualizar la tabla con una lista de clientes
    private void actualizarModeloTabla(List<Cliente> clientes) {
        modeloTabla.setRowCount(0);
        for (Cliente c : clientes) {
            Persona p = c.getPersona();
            String apellidos = p.getApellidoPaterno() + (p.getApellidoMaterno() != null ? " " + p.getApellidoMaterno() : "");
            modeloTabla.addRow(new Object[]{
                c.getIdCliente(),
                c.getCuenta(),
                p.getNombres(),
                apellidos,
                p.getTelefono(),
                p.getCorreo()
            });
        }
        // Refrescar visualmente
        tablaClientes.revalidate();
        tablaClientes.repaint();
    }
    
    // Búsqueda de clientes (filtra por nombre, cuenta o teléfono)
    private void buscarClientes() {
        String textoBusqueda = txtBuscar.getText().trim().toLowerCase();
        if (textoBusqueda.isEmpty()) {
            // Si el buscador está vacío, mostrar todos los clientes
            actualizarModeloTabla(clientesOriginales);
            return;
        }
        
        List<Cliente> filtrados = new ArrayList<>();
        for (Cliente c : clientesOriginales) {
            Persona p = c.getPersona();
            String nombreCompleto = p.getNombres() + " " + p.getApellidoPaterno() + 
                                    (p.getApellidoMaterno() != null ? " " + p.getApellidoMaterno() : "");
            if (c.getCuenta().toLowerCase().contains(textoBusqueda) ||
                nombreCompleto.toLowerCase().contains(textoBusqueda) ||
                p.getTelefono().contains(textoBusqueda)) {
                filtrados.add(c);
            }
        }
        
        if (filtrados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontraron clientes con: " + textoBusqueda);
            actualizarModeloTabla(clientesOriginales); // Opcional: mostrar todos o dejar tabla vacía
        } else {
            actualizarModeloTabla(filtrados);
        }
    }

    private void limpiarCampos() {
        txtCuenta.setText("");
        txtNombres.setText("");
        txtApellidoPaterno.setText("");
        txtApellidoMaterno.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        idSeleccionado = -1;
        tablaClientes.clearSelection();
    }

    private void agregarCliente() {
        try {
            String cuenta = txtCuenta.getText().trim();
            String nombres = txtNombres.getText().trim();
            String apellidoPaterno = txtApellidoPaterno.getText().trim();
            String apellidoMaterno = txtApellidoMaterno.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();

            if (cuenta.isEmpty() || nombres.isEmpty() || apellidoPaterno.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Cuenta, Nombres y Apellido Paterno son obligatorios");
                return;
            }

            Persona persona = new Persona();
            persona.setNombres(nombres);
            persona.setApellidoPaterno(apellidoPaterno);
            persona.setApellidoMaterno(apellidoMaterno.isEmpty() ? null : apellidoMaterno);
            persona.setTelefono(telefono);
            persona.setCorreo(correo);

            Cliente cliente = new Cliente();
            cliente.setCuenta(cuenta);
            cliente.setPersona(persona);

            new ClienteDAO().insertar(cliente);
            JOptionPane.showMessageDialog(this, "Cliente agregado correctamente");
            limpiarCampos();
            cargarTabla(); // Recargar la tabla completa y reiniciar buscador
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al insertar: " + e.getMessage());
        }
    }

    private void actualizarCliente() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente");
            return;
        }
        try {
            String cuenta = txtCuenta.getText().trim();
            String nombres = txtNombres.getText().trim();
            String apellidoPaterno = txtApellidoPaterno.getText().trim();
            String apellidoMaterno = txtApellidoMaterno.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();

            if (cuenta.isEmpty() || nombres.isEmpty() || apellidoPaterno.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Cuenta, Nombres y Apellido Paterno son obligatorios");
                return;
            }

            PersonaDAO personaDAO = new PersonaDAO();
            Persona persona = personaDAO.obtenerPorIdCliente(idSeleccionado);
            if (persona == null) {
                JOptionPane.showMessageDialog(this, "Error: no se encontró la persona asociada");
                return;
            }
            persona.setNombres(nombres);
            persona.setApellidoPaterno(apellidoPaterno);
            persona.setApellidoMaterno(apellidoMaterno.isEmpty() ? null : apellidoMaterno);
            persona.setTelefono(telefono);
            persona.setCorreo(correo);

            Cliente cliente = new Cliente();
            cliente.setIdCliente(idSeleccionado);
            cliente.setCuenta(cuenta);
            cliente.setPersona(persona);

            new ClienteDAO().actualizar(cliente);
            JOptionPane.showMessageDialog(this, "Cliente actualizado");
            limpiarCampos();
            cargarTabla(); // Recargar todos
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }

    private void eliminarCliente() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar cliente? Se eliminará también su persona asociada", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                new ClienteDAO().eliminar(idSeleccionado);
                JOptionPane.showMessageDialog(this, "Cliente eliminado");
                limpiarCampos();
                cargarTabla(); // Recargar todos
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }
}