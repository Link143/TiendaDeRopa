/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import garment.dao.*;
import garment.modelo.*;
import utilerias.RoundedPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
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
import javax.swing.SwingUtilities;

public class PanelVentas extends JPanel {

    private JComboBox<Cliente> cbClientes;
    private JComboBox<Empleado> cbEmpleados;
    private JTextField txtBuscarProducto;
    private javax.swing.JButton btnBuscar;
    private JLabel lblProductoInfo, lblStockInfo;
    private JTextField txtCantidad;
    private javax.swing.JButton btnAgregar, btnEliminarProducto, btnLimpiar, btnRegistrarVenta;
    private JTable tablaDetalle;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;

    private List<DetalleVenta> detalles = new ArrayList<>();
    private Producto productoActual;
    private BigDecimal total = BigDecimal.ZERO;
    private FormaCasa home;
    private PanelReporteVentas panelReportes;  // <-- NUEVO: referencia al reporte

    // CONSTRUCTOR MODIFICADO (recibe también el reporte)
    public PanelVentas(FormaCasa home, PanelReporteVentas panelReportes) {
        this.home = home;
        this.panelReportes = panelReportes;
        initComponentes();
        cargarClientes();
        cargarEmpleados();
    }

    // Método para obtener una fuente compatible con emojis (Windows)
    private Font getEmojiFriendlyFont() {
        try {
            return new Font("Segoe UI Symbol", Font.PLAIN, 13);
        } catch (Exception e) {
            return new Font("Segoe UI", Font.PLAIN, 13);
        }
    }

    private void initComponentes() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new java.awt.Color(245, 248, 250));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel panelSuperior = new JPanel(new GridLayout(2, 1, 0, 15));
        panelSuperior.setOpaque(false);

        // Tarjeta 1: Datos venta
        RoundedPanel cardDatosVenta = new RoundedPanel(20, 5, java.awt.Color.WHITE);
        cardDatosVenta.setLayout(new GridBagLayout());
        cardDatosVenta.setBorder(new EmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblCliente = new JLabel("👤 Cliente:");
        lblCliente.setFont(getEmojiFriendlyFont());
        lblCliente.setFont(lblCliente.getFont().deriveFont(Font.BOLD, 13));
        cardDatosVenta.add(lblCliente, gbc);
        gbc.gridx = 1;
        cbClientes = new JComboBox<>();
        cbClientes.setPreferredSize(new Dimension(220, 32));
        cbClientes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardDatosVenta.add(cbClientes, gbc);

        gbc.gridx = 2;
        JLabel lblEmpleado = new JLabel("👔 Empleado:");
        lblEmpleado.setFont(getEmojiFriendlyFont());
        lblEmpleado.setFont(lblEmpleado.getFont().deriveFont(Font.BOLD, 13));
        cardDatosVenta.add(lblEmpleado, gbc);
        gbc.gridx = 3;
        cbEmpleados = new JComboBox<>();
        cbEmpleados.setPreferredSize(new Dimension(220, 32));
        cbEmpleados.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardDatosVenta.add(cbEmpleados, gbc);

        // Tarjeta 2: Producto
        RoundedPanel cardProducto = new RoundedPanel(20, 5, java.awt.Color.WHITE);
        cardProducto.setLayout(new GridBagLayout());
        cardProducto.setBorder(new EmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbcProd = new GridBagConstraints();
        gbcProd.insets = new Insets(6, 8, 6, 8);
        gbcProd.fill = GridBagConstraints.HORIZONTAL;

        gbcProd.gridx = 0; gbcProd.gridy = 0;
        JLabel lblBuscar = new JLabel("🔎 Producto (ID o nombre):");
        lblBuscar.setFont(getEmojiFriendlyFont());
        lblBuscar.setFont(lblBuscar.getFont().deriveFont(Font.BOLD, 13));
        cardProducto.add(lblBuscar, gbcProd);
        gbcProd.gridx = 1;
        txtBuscarProducto = new JTextField(16);
        txtBuscarProducto.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBuscarProducto.putClientProperty("JTextField.placeholderText", "Ej: 101 o Camisa");
        cardProducto.add(txtBuscarProducto, gbcProd);
        gbcProd.gridx = 2;
        btnBuscar = new ModernButton("🔍 Buscar", new java.awt.Color(52, 152, 219));
        cardProducto.add(btnBuscar, gbcProd);

        gbcProd.gridx = 0; gbcProd.gridy = 1;
        JLabel lblProd = new JLabel("📦 Producto:");
        lblProd.setFont(getEmojiFriendlyFont());
        lblProd.setFont(lblProd.getFont().deriveFont(Font.BOLD, 13));
        cardProducto.add(lblProd, gbcProd);
        gbcProd.gridx = 1; gbcProd.gridwidth = 2;
        lblProductoInfo = new JLabel("Ninguno");
        lblProductoInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblProductoInfo.setForeground(new java.awt.Color(44, 62, 80));
        cardProducto.add(lblProductoInfo, gbcProd);
        gbcProd.gridwidth = 1;

        gbcProd.gridx = 0; gbcProd.gridy = 2;
        JLabel lblStock = new JLabel("📊 Stock disponible:");
        lblStock.setFont(getEmojiFriendlyFont());
        lblStock.setFont(lblStock.getFont().deriveFont(Font.BOLD, 13));
        cardProducto.add(lblStock, gbcProd);
        gbcProd.gridx = 1;
        lblStockInfo = new JLabel("0");
        lblStockInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblStockInfo.setForeground(new java.awt.Color(46, 204, 113));
        cardProducto.add(lblStockInfo, gbcProd);

        gbcProd.gridx = 2;
        JLabel lblCant = new JLabel("🔢 Cantidad:");
        lblCant.setFont(getEmojiFriendlyFont());
        lblCant.setFont(lblCant.getFont().deriveFont(Font.BOLD, 13));
        cardProducto.add(lblCant, gbcProd);
        gbcProd.gridx = 3;
        txtCantidad = new JTextField(6);
        txtCantidad.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCantidad.putClientProperty("JTextField.placeholderText", "Cant.");
        cardProducto.add(txtCantidad, gbcProd);
        gbcProd.gridx = 4;
        btnAgregar = new ModernButton("➕ Agregar", new java.awt.Color(46, 204, 113));
        cardProducto.add(btnAgregar, gbcProd);

        panelSuperior.add(cardDatosVenta);
        panelSuperior.add(cardProducto);

        // Tabla
        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Producto", "Cant.", "Precio Unit.", "Subtotal"}) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tablaDetalle = new JTable(modeloTabla);
        tablaDetalle.setRowHeight(38);
        tablaDetalle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaDetalle.setForeground(new java.awt.Color(44, 62, 80));
        tablaDetalle.setSelectionBackground(new java.awt.Color(223, 240, 255));
        tablaDetalle.setSelectionForeground(new java.awt.Color(41, 128, 185));
        tablaDetalle.setShowVerticalLines(false);
        tablaDetalle.setIntercellSpacing(new Dimension(10, 5));
        tablaDetalle.setGridColor(new java.awt.Color(240, 242, 245));

        JTableHeader header = tablaDetalle.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setForeground(new java.awt.Color(52, 73, 94));
        header.setBackground(new java.awt.Color(245, 248, 250));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        header.setReorderingAllowed(false);

        JScrollPane scrollDetalle = new JScrollPane(tablaDetalle);
        scrollDetalle.setBorder(BorderFactory.createEmptyBorder());
        scrollDetalle.getViewport().setBackground(java.awt.Color.WHITE);
        scrollDetalle.setCorner(JScrollPane.UPPER_RIGHT_CORNER, null);

        RoundedPanel tableWrapper = new RoundedPanel(15, 3, java.awt.Color.WHITE);
        tableWrapper.setLayout(new BorderLayout());
        tableWrapper.setBorder(new EmptyBorder(10, 10, 10, 10));
        tableWrapper.add(scrollDetalle, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = new JPanel(new BorderLayout(15, 10));
        panelInferior.setOpaque(false);
        panelInferior.setBorder(new EmptyBorder(10, 0, 0, 0));

        RoundedPanel totalPanel = new RoundedPanel(30, 3, new java.awt.Color(52, 152, 219));
        totalPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 12));
        lblTotal = new JLabel("💲 Total: $0.00");
        lblTotal.setFont(getEmojiFriendlyFont());
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 24));
        lblTotal.setForeground(java.awt.Color.WHITE);
        totalPanel.add(lblTotal);
        panelInferior.add(totalPanel, BorderLayout.WEST);

        JPanel buttonsPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 12, 0));
        buttonsPanel.setOpaque(false);
        btnEliminarProducto = new ModernButton("🗑️ Eliminar", new java.awt.Color(231, 76, 60));
        btnLimpiar = new ModernButton("🧹 Limpiar", new java.awt.Color(149, 165, 166));
        btnRegistrarVenta = new ModernButton("💾 Registrar Venta", new java.awt.Color(52, 152, 219));
        buttonsPanel.add(btnEliminarProducto);
        buttonsPanel.add(btnLimpiar);
        buttonsPanel.add(btnRegistrarVenta);
        panelInferior.add(buttonsPanel, BorderLayout.EAST);

        add(panelSuperior, BorderLayout.NORTH);
        add(tableWrapper, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        // Eventos
        btnBuscar.addActionListener(e -> buscarProducto());
        btnAgregar.addActionListener(e -> agregarProducto());
        btnEliminarProducto.addActionListener(e -> eliminarProductoDetalle());
        btnRegistrarVenta.addActionListener(e -> registrarVenta());
        btnLimpiar.addActionListener(e -> limpiarTodo());
    }

    // ==================== MÉTODOS DE NEGOCIO ====================
    private void cargarClientes() {
        try {
            ClienteDAO dao = new ClienteDAO();
            List<Cliente> clientes = dao.listar();
            cbClientes.removeAllItems();
            for (Cliente c : clientes) cbClientes.addItem(c);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando clientes: " + e.getMessage());
        }
    }

    private void cargarEmpleados() {
        try {
            EmpleadoDAO dao = new EmpleadoDAO();
            List<Empleado> empleados = dao.listar();
            cbEmpleados.removeAllItems();
            for (Empleado e : empleados) cbEmpleados.addItem(e);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando empleados: " + e.getMessage());
        }
    }

    private void buscarProducto() {
        String texto = txtBuscarProducto.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese ID o nombre del producto");
            return;
        }
        try {
            ProductoDAO dao = new ProductoDAO();
            Producto p = null;
            try {
                int id = Integer.parseInt(texto);
                p = dao.obtenerPorId(id);
            } catch (NumberFormatException e) {
                List<Producto> productos = dao.listar();
                for (Producto prod : productos) {
                    if (prod.getNombre().equalsIgnoreCase(texto)) {
                        p = prod;
                        break;
                    }
                }
            }
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado");
                return;
            }
            productoActual = p;
            lblProductoInfo.setText(p.getNombre() + " - $" + p.getPrecio());
            lblStockInfo.setText(String.valueOf(p.getStock()));
            txtCantidad.requestFocus();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage());
        }
    }

    private void agregarProducto() {
        if (productoActual == null) {
            JOptionPane.showMessageDialog(this, "Primero busque un producto");
            return;
        }
        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad válida requerida");
            return;
        }
        if (cantidad > productoActual.getStock()) {
            JOptionPane.showMessageDialog(this, "Stock insuficiente. Disponible: " + productoActual.getStock());
            return;
        }
        BigDecimal subtotal = productoActual.getPrecio().multiply(BigDecimal.valueOf(cantidad));
        DetalleVenta detalle = new DetalleVenta();
        detalle.setIdProducto(productoActual.getIdProducto());
        detalle.setCantidad(cantidad);
        detalle.setMonto(subtotal);
        detalles.add(detalle);

        modeloTabla.addRow(new Object[]{
            productoActual.getIdProducto(),
            productoActual.getNombre(),
            cantidad,
            productoActual.getPrecio(),
            subtotal
        });

        total = total.add(subtotal);
        lblTotal.setText("💲 Total: $" + total.toString());

        productoActual = null;
        lblProductoInfo.setText("Ninguno");
        lblStockInfo.setText("0");
        txtBuscarProducto.setText("");
        txtCantidad.setText("");
    }

    private void eliminarProductoDetalle() {
        int filaSeleccionada = tablaDetalle.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla");
            return;
        }
        BigDecimal subtotal = (BigDecimal) modeloTabla.getValueAt(filaSeleccionada, 4);
        detalles.remove(filaSeleccionada);
        modeloTabla.removeRow(filaSeleccionada);
        total = total.subtract(subtotal);
        lblTotal.setText("💲 Total: $" + total.toString());
    }

    private void registrarVenta() {
        if (detalles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agregue al menos un producto");
            return;
        }
        Cliente cliente = (Cliente) cbClientes.getSelectedItem();
        Empleado empleado = (Empleado) cbEmpleados.getSelectedItem();
        if (cliente == null || empleado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione cliente y empleado");
            return;
        }
        try {
            Venta venta = new Venta();
            venta.setTotal(total);
            venta.setFecha(Date.valueOf(LocalDate.now()));
            venta.setIdCliente(cliente.getIdCliente());
            venta.setIdEmpleado(empleado.getIdEmpleado());

            VentaDAO ventaDAO = new VentaDAO();
            ventaDAO.registrarVenta(venta, detalles);

            JOptionPane.showMessageDialog(this, "Venta registrada exitosamente");
            if (home != null) {
                home.actualizarUltimasVentas();
                home.actualizarEstadisticas();
            }
            // ACTUALIZAR EL REPORTE AUTOMÁTICAMENTE
            if (panelReportes != null) {
                System.out.println("Actualizando reporte...");
                SwingUtilities.invokeLater(() -> panelReportes.actualizarReporte());
            }
            limpiarTodo();
            cargarClientes();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al registrar venta: " + e.getMessage());
        }
    }

    private void limpiarTodo() {
        detalles.clear();
        modeloTabla.setRowCount(0);
        total = BigDecimal.ZERO;
        lblTotal.setText("💲 Total: $0.00");
        productoActual = null;
        lblProductoInfo.setText("Ninguno");
        lblStockInfo.setText("0");
        txtBuscarProducto.setText("");
        txtCantidad.setText("");
    }

    public void actualizarClientes() {
        cargarClientes();
    }

    public void actualizarEmpleados() {
        cargarEmpleados();
    }
}