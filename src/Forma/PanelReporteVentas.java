/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import garment.db.ConexionBD;
import utilerias.RoundedPanel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.math.BigDecimal;
import java.sql.Date;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import java.awt.Frame;

public class PanelReporteVentas extends JPanel {

    private JComboBox<String> cbFiltro;
    private JTextField txtFechaInicio, txtFechaFin, txtCliente;
    private JButton btnFiltrar, btnLimpiar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private int ventaSeleccionadaId = -1;

    public PanelReporteVentas() {
        initComponentes();
        cargarReporte();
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
        setBackground(new java.awt.Color(245, 248, 250));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Título
        JLabel lblTitulo = new JLabel("📊 Reporte de Ventas");
        lblTitulo.setFont(getEmojiFriendlyFont());
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 22f));
        lblTitulo.setForeground(new java.awt.Color(44, 62, 80));
        add(lblTitulo, BorderLayout.NORTH);

        // Panel central con tarjeta de filtros y tabla
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 15, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;

        // Tarjeta de filtros
        gbc.gridy = 0;
        gbc.weighty = 0;
        RoundedPanel cardFiltros = new RoundedPanel(20, 5, java.awt.Color.WHITE);
        cardFiltros.setLayout(new GridBagLayout());
        cardFiltros.setBorder(new EmptyBorder(20, 25, 20, 25));
        GridBagConstraints gbcF = new GridBagConstraints();
        gbcF.insets = new Insets(8, 10, 8, 10);
        gbcF.fill = GridBagConstraints.HORIZONTAL;

        // Fila 0: Tipo de filtro
        gbcF.gridx = 0; gbcF.gridy = 0;
        JLabel lblFiltro = new JLabel("🔍 Filtrar por:");
        lblFiltro.setFont(getEmojiFriendlyFont());
        lblFiltro.setFont(lblFiltro.getFont().deriveFont(Font.BOLD, 13));
        cardFiltros.add(lblFiltro, gbcF);
        gbcF.gridx = 1;
        cbFiltro = new JComboBox<>(new String[]{"📋 Todas", "📅 Rango de fechas", "👤 Cliente"});
        cbFiltro.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbFiltro.addActionListener(e -> ajustarCamposFiltro());
        cardFiltros.add(cbFiltro, gbcF);

        // Fila 1: Fechas
        gbcF.gridx = 0; gbcF.gridy = 1;
        JLabel lblFechaInicio = new JLabel("📅 Fecha inicio:");
        lblFechaInicio.setFont(getEmojiFriendlyFont());
        lblFechaInicio.setFont(lblFechaInicio.getFont().deriveFont(Font.BOLD, 13));
        cardFiltros.add(lblFechaInicio, gbcF);
        gbcF.gridx = 1;
        txtFechaInicio = new JTextField(12);
        txtFechaInicio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtFechaInicio.putClientProperty("JTextField.placeholderText", "YYYY-MM-DD");
        txtFechaInicio.setEnabled(false);
        cardFiltros.add(txtFechaInicio, gbcF);
        gbcF.gridx = 2;
        JLabel lblFechaFin = new JLabel("📅 Fecha fin:");
        lblFechaFin.setFont(getEmojiFriendlyFont());
        lblFechaFin.setFont(lblFechaFin.getFont().deriveFont(Font.BOLD, 13));
        cardFiltros.add(lblFechaFin, gbcF);
        gbcF.gridx = 3;
        txtFechaFin = new JTextField(12);
        txtFechaFin.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtFechaFin.putClientProperty("JTextField.placeholderText", "YYYY-MM-DD");
        txtFechaFin.setEnabled(false);
        cardFiltros.add(txtFechaFin, gbcF);

        // Fila 2: Cliente
        gbcF.gridx = 0; gbcF.gridy = 2;
        JLabel lblCliente = new JLabel("👤 Cliente (nombre o cuenta):");
        lblCliente.setFont(getEmojiFriendlyFont());
        lblCliente.setFont(lblCliente.getFont().deriveFont(Font.BOLD, 13));
        cardFiltros.add(lblCliente, gbcF);
        gbcF.gridx = 1; gbcF.gridwidth = 3;
        txtCliente = new JTextField(20);
        txtCliente.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCliente.putClientProperty("JTextField.placeholderText", "Ej: Juan o juan123");
        txtCliente.setEnabled(false);
        cardFiltros.add(txtCliente, gbcF);
        gbcF.gridwidth = 1;

        // Botones de filtro
        gbcF.gridx = 0; gbcF.gridy = 3;
        gbcF.gridwidth = 4;
        gbcF.anchor = GridBagConstraints.CENTER;
        JPanel panelBotonesFiltro = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelBotonesFiltro.setOpaque(false);
        btnFiltrar = new ModernButton("🔍 Aplicar filtro", new java.awt.Color(52, 152, 219));
        btnLimpiar = new ModernButton("🧹 Limpiar filtros", new java.awt.Color(149, 165, 166));
        panelBotonesFiltro.add(btnFiltrar);
        panelBotonesFiltro.add(btnLimpiar);
        cardFiltros.add(panelBotonesFiltro, gbcF);
        gbcF.gridwidth = 1;

        panelCentral.add(cardFiltros, gbc);

        // Tarjeta de la tabla
        gbc.gridy = 1;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        RoundedPanel cardTabla = new RoundedPanel(15, 3, java.awt.Color.WHITE);
        cardTabla.setLayout(new BorderLayout());
        cardTabla.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Tabla resumen
        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{
            "ID", "Fecha", "Total", "Cliente", "Empleado"
        }) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(34);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setForeground(new java.awt.Color(44, 62, 80));
        tabla.setSelectionBackground(new java.awt.Color(223, 240, 255));
        tabla.setSelectionForeground(new java.awt.Color(41, 128, 185));
        tabla.setShowVerticalLines(false);
        tabla.setIntercellSpacing(new Dimension(10, 5));
        tabla.setGridColor(new java.awt.Color(240, 242, 245));

        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setForeground(new java.awt.Color(52, 73, 94));
        header.setBackground(new java.awt.Color(245, 248, 250));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        header.setReorderingAllowed(false);

        // Selección de fila
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                ventaSeleccionadaId = (int) modeloTabla.getValueAt(tabla.getSelectedRow(), 0);
            }
        });
        // Doble clic para ver detalles
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2 && tabla.getSelectedRow() != -1) {
                    mostrarDetalleVenta();
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(java.awt.Color.WHITE);
        scroll.setCorner(JScrollPane.UPPER_RIGHT_CORNER, null);
        cardTabla.add(scroll, BorderLayout.CENTER);

        // Botón ver detalles debajo de la tabla
        JPanel panelBotonDetalle = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        panelBotonDetalle.setOpaque(false);
        JButton btnDetalle = new ModernButton("🔍 Ver detalles de venta seleccionada", new java.awt.Color(46, 204, 113));
        btnDetalle.addActionListener(e -> mostrarDetalleVenta());
        panelBotonDetalle.add(btnDetalle);
        cardTabla.add(panelBotonDetalle, BorderLayout.SOUTH);

        panelCentral.add(cardTabla, gbc);
        add(panelCentral, BorderLayout.CENTER);

        // Eventos
        btnFiltrar.addActionListener(e -> aplicarFiltro());
        btnLimpiar.addActionListener(e -> limpiarFiltros());
    }

    private void ajustarCamposFiltro() {
        String seleccion = (String) cbFiltro.getSelectedItem();
        boolean rango = seleccion != null && seleccion.contains("Rango");
        boolean cliente = seleccion != null && seleccion.contains("Cliente");
        txtFechaInicio.setEnabled(rango);
        txtFechaFin.setEnabled(rango);
        txtCliente.setEnabled(cliente);
        if (!rango) {
            txtFechaInicio.setText("");
            txtFechaFin.setText("");
        }
        if (!cliente) {
            txtCliente.setText("");
        }
    }

    private void limpiarFiltros() {
        cbFiltro.setSelectedIndex(0);
        txtFechaInicio.setText("");
        txtFechaFin.setText("");
        txtCliente.setText("");
        ajustarCamposFiltro();
        cargarReporte();
    }

    private void aplicarFiltro() {
        String seleccion = (String) cbFiltro.getSelectedItem();
        if (seleccion == null) return;
        if (seleccion.contains("Todas")) {
            cargarReporte();
        } else if (seleccion.contains("Rango")) {
            String inicio = txtFechaInicio.getText().trim();
            String fin = txtFechaFin.getText().trim();
            if (inicio.isEmpty() || fin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese ambas fechas (YYYY-MM-DD)");
                return;
            }
            cargarReportePorFechas(inicio, fin);
        } else if (seleccion.contains("Cliente")) {
            String cliente = txtCliente.getText().trim();
            if (cliente.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese nombre o cuenta del cliente");
                return;
            }
            cargarReportePorCliente(cliente);
        }
    }

    private void cargarReporte() {
        String sql = "SELECT v.idVenta, v.fecha, v.total, c.cuenta AS cliente, "
                + "CONCAT(pe.nombres, ' ', pe.apellidoPaterno) AS empleado "
                + "FROM tbl_venta v "
                + "JOIN tbl_cliente c ON v.idCliente = c.idCliente "
                + "JOIN tbl_empleado e ON v.idEmpleado = e.idEmpleado "
                + "JOIN tbl_persona pe ON e.idEmpleado = pe.idEmpleado "
                + "ORDER BY v.idVenta DESC";
        ejecutarConsulta(sql);
    }

    private void cargarReportePorFechas(String inicio, String fin) {
        String sql = "SELECT v.idVenta, v.fecha, v.total, c.cuenta AS cliente, "
                + "CONCAT(pe.nombres, ' ', pe.apellidoPaterno) AS empleado "
                + "FROM tbl_venta v "
                + "JOIN tbl_cliente c ON v.idCliente = c.idCliente "
                + "JOIN tbl_empleado e ON v.idEmpleado = e.idEmpleado "
                + "JOIN tbl_persona pe ON e.idEmpleado = pe.idEmpleado "
                + "WHERE v.fecha BETWEEN ? AND ? "
                + "ORDER BY v.idVenta DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(inicio));
            pstmt.setDate(2, Date.valueOf(fin));
            ejecutarConsultaPreparada(pstmt);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void cargarReportePorCliente(String cliente) {
        String sql = "SELECT v.idVenta, v.fecha, v.total, c.cuenta AS cliente, "
                + "CONCAT(pe.nombres, ' ', pe.apellidoPaterno) AS empleado "
                + "FROM tbl_venta v "
                + "JOIN tbl_cliente c ON v.idCliente = c.idCliente "
                + "JOIN tbl_empleado e ON v.idEmpleado = e.idEmpleado "
                + "JOIN tbl_persona pe ON e.idEmpleado = pe.idEmpleado "
                + "JOIN tbl_persona pc ON c.idCliente = pc.idCliente "
                + "WHERE c.cuenta LIKE ? OR CONCAT(pc.nombres, ' ', pc.apellidoPaterno) LIKE ? "
                + "ORDER BY v.idVenta DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String patron = "%" + cliente + "%";
            pstmt.setString(1, patron);
            pstmt.setString(2, patron);
            ejecutarConsultaPreparada(pstmt);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void ejecutarConsulta(String sql) {
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            modeloTabla.setRowCount(0);
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                    rs.getInt("idVenta"),
                    rs.getDate("fecha"),
                    "$" + rs.getBigDecimal("total"),
                    rs.getString("cliente"),
                    rs.getString("empleado")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar reporte: " + e.getMessage());
        }
    }

    private void ejecutarConsultaPreparada(PreparedStatement pstmt) {
        try (ResultSet rs = pstmt.executeQuery()) {
            modeloTabla.setRowCount(0);
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                    rs.getInt("idVenta"),
                    rs.getDate("fecha"),
                    "$" + rs.getBigDecimal("total"),
                    rs.getString("cliente"),
                    rs.getString("empleado")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al aplicar filtro: " + e.getMessage());
        }
    }

    private void mostrarDetalleVenta() {
        if (ventaSeleccionadaId == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una venta primero");
            return;
        }

        String sqlCabecera = "SELECT v.idVenta, v.fecha, v.total, c.cuenta AS cliente, "
                + "CONCAT(pe.nombres, ' ', pe.apellidoPaterno) AS empleado "
                + "FROM tbl_venta v "
                + "JOIN tbl_cliente c ON v.idCliente = c.idCliente "
                + "JOIN tbl_empleado e ON v.idEmpleado = e.idEmpleado "
                + "JOIN tbl_persona pe ON e.idEmpleado = pe.idEmpleado "
                + "WHERE v.idVenta = ?";

        String sqlDetalles = "SELECT p.nombre, dv.cantidad, p.precio, dv.monto "
                + "FROM tbl_detalle_venta dv "
                + "JOIN tbl_producto p ON dv.idProducto = p.idProducto "
                + "WHERE dv.idVenta = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmtCab = conn.prepareStatement(sqlCabecera);
             PreparedStatement pstmtDet = conn.prepareStatement(sqlDetalles)) {

            pstmtCab.setInt(1, ventaSeleccionadaId);
            ResultSet rsCab = pstmtCab.executeQuery();
            if (!rsCab.next()) {
                JOptionPane.showMessageDialog(this, "Venta no encontrada");
                return;
            }

            int idVenta = rsCab.getInt("idVenta");
            Date fecha = rsCab.getDate("fecha");
            BigDecimal total = rsCab.getBigDecimal("total");
            String cliente = rsCab.getString("cliente");
            String empleado = rsCab.getString("empleado");
            rsCab.close();

            // Obtener el frame padre
            Frame parent = JOptionPane.getFrameForComponent(this);
            if (parent == null) parent = new Frame();
            
            JDialog dialog = new JDialog(parent, "🧾 Detalle de Venta #" + idVenta, true);
            dialog.setBackground(new java.awt.Color(245, 248, 250));
            
            JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
            mainPanel.setBackground(new java.awt.Color(245, 248, 250));
            mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
            
            // ========== TARJETA DE CABECERA ==========
            JPanel headerPanel = new JPanel(new GridBagLayout());
            headerPanel.setBackground(new java.awt.Color(52, 152, 219));
            headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
            GridBagConstraints gbcHead = new GridBagConstraints();
            gbcHead.insets = new Insets(5, 15, 5, 15);
            gbcHead.fill = GridBagConstraints.HORIZONTAL;
            
            Font emojiFontBold = getEmojiFriendlyFont().deriveFont(Font.BOLD, 18);
            Font emojiFontNormal = getEmojiFriendlyFont().deriveFont(Font.PLAIN, 14);
            Font emojiFontLabel = getEmojiFriendlyFont().deriveFont(Font.BOLD, 13);
            
            JLabel lblTitle = new JLabel("🧾 VENTA REGISTRADA");
            lblTitle.setFont(emojiFontBold);
            lblTitle.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 0; gbcHead.gridy = 0;
            gbcHead.gridwidth = 2;
            headerPanel.add(lblTitle, gbcHead);
            gbcHead.gridwidth = 1;
            
            JLabel lblId = new JLabel("🆔 N°:");
            lblId.setFont(emojiFontLabel);
            lblId.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 0; gbcHead.gridy = 1;
            headerPanel.add(lblId, gbcHead);
            JLabel lblIdVal = new JLabel(String.valueOf(idVenta));
            lblIdVal.setFont(emojiFontNormal);
            lblIdVal.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 1;
            headerPanel.add(lblIdVal, gbcHead);
            
            JLabel lblFecha = new JLabel("📅 Fecha:");
            lblFecha.setFont(emojiFontLabel);
            lblFecha.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 2;
            headerPanel.add(lblFecha, gbcHead);
            JLabel lblFechaVal = new JLabel(fecha.toString());
            lblFechaVal.setFont(emojiFontNormal);
            lblFechaVal.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 3;
            headerPanel.add(lblFechaVal, gbcHead);
            
            JLabel lblCliente = new JLabel("👤 Cliente:");
            lblCliente.setFont(emojiFontLabel);
            lblCliente.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 0; gbcHead.gridy = 2;
            headerPanel.add(lblCliente, gbcHead);
            JLabel lblClienteVal = new JLabel(cliente);
            lblClienteVal.setFont(emojiFontNormal);
            lblClienteVal.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 1; gbcHead.gridwidth = 3;
            headerPanel.add(lblClienteVal, gbcHead);
            gbcHead.gridwidth = 1;
            
            JLabel lblEmpleado = new JLabel("👔 Empleado:");
            lblEmpleado.setFont(emojiFontLabel);
            lblEmpleado.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 0; gbcHead.gridy = 3;
            headerPanel.add(lblEmpleado, gbcHead);
            JLabel lblEmpleadoVal = new JLabel(empleado);
            lblEmpleadoVal.setFont(emojiFontNormal);
            lblEmpleadoVal.setForeground(java.awt.Color.WHITE);
            gbcHead.gridx = 1; gbcHead.gridwidth = 3;
            headerPanel.add(lblEmpleadoVal, gbcHead);
            gbcHead.gridwidth = 1;
            
            JLabel lblTotal = new JLabel("💰 TOTAL:");
            lblTotal.setFont(emojiFontLabel.deriveFont(Font.BOLD, 16));
            lblTotal.setForeground(new java.awt.Color(255, 215, 0));
            gbcHead.gridx = 0; gbcHead.gridy = 4;
            headerPanel.add(lblTotal, gbcHead);
            JLabel lblTotalVal = new JLabel("$" + total.toString());
            lblTotalVal.setFont(emojiFontLabel.deriveFont(Font.BOLD, 20));
            lblTotalVal.setForeground(new java.awt.Color(255, 215, 0));
            gbcHead.gridx = 1; gbcHead.gridwidth = 3;
            headerPanel.add(lblTotalVal, gbcHead);
            
            mainPanel.add(headerPanel, BorderLayout.NORTH);
            
            // ========== TABLA DE PRODUCTOS ==========
            DefaultTableModel model = new DefaultTableModel(new Object[][]{}, new String[]{"📦 Producto", "🔢 Cantidad", "💰 Precio Unit.", "💵 Subtotal"}) {
                @Override
                public boolean isCellEditable(int row, int col) { return false; }
            };
            JTable table = new JTable(model);
            table.setRowHeight(34);
            table.setFont(getEmojiFriendlyFont());
            table.setForeground(new java.awt.Color(44, 62, 80));
            table.setSelectionBackground(new java.awt.Color(223, 240, 255));
            table.setSelectionForeground(new java.awt.Color(41, 128, 185));
            table.setShowVerticalLines(false);
            table.setIntercellSpacing(new Dimension(12, 4));
            table.setGridColor(new java.awt.Color(240, 242, 245));
            
            javax.swing.table.JTableHeader headerTabla = table.getTableHeader();
            headerTabla.setFont(getEmojiFriendlyFont().deriveFont(Font.BOLD, 13));
            headerTabla.setForeground(new java.awt.Color(52, 73, 94));
            headerTabla.setBackground(new java.awt.Color(245, 248, 250));
            headerTabla.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            headerTabla.setReorderingAllowed(false);
            
            pstmtDet.setInt(1, idVenta);
            ResultSet rsDet = pstmtDet.executeQuery();
            while (rsDet.next()) {
                model.addRow(new Object[]{
                    rsDet.getString("nombre"),
                    rsDet.getInt("cantidad"),
                    "$" + rsDet.getBigDecimal("precio"),
                    "$" + rsDet.getBigDecimal("monto")
                });
            }
            rsDet.close();
            
            JScrollPane scroll = new JScrollPane(table);
            scroll.setBorder(BorderFactory.createEmptyBorder());
            scroll.getViewport().setBackground(java.awt.Color.WHITE);
            
            RoundedPanel tableWrapper = new RoundedPanel(15, 3, java.awt.Color.WHITE);
            tableWrapper.setLayout(new BorderLayout());
            tableWrapper.setBorder(new EmptyBorder(10, 10, 10, 10));
            tableWrapper.add(scroll, BorderLayout.CENTER);
            
            mainPanel.add(tableWrapper, BorderLayout.CENTER);
            
            // Botón cerrar
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 15));
            buttonPanel.setOpaque(false);
            JButton btnCerrar = new ModernButton("✔️ Cerrar", new java.awt.Color(52, 152, 219));
            btnCerrar.addActionListener(e -> dialog.dispose());
            buttonPanel.add(btnCerrar);
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);
            
            dialog.setContentPane(mainPanel);
            dialog.pack();
            dialog.setSize(750, 550);
            dialog.setLocationRelativeTo(parent);
            dialog.setVisible(true);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar detalle: " + e.getMessage());
        }
    }

    public void actualizarReporte() {
    System.out.println(">>> actualizarReporte() llamado");
    // Limpiar cualquier filtro visualmente
    cbFiltro.setSelectedIndex(0);
    txtFechaInicio.setText("");
    txtFechaFin.setText("");
    txtCliente.setText("");
    ajustarCamposFiltro();
    // Recargar todas las ventas
    cargarReporte();
    // Forzar repintado y actualización de la tabla
    tabla.revalidate();
    tabla.repaint();
    System.out.println(">>> actualizarReporte() completado");
}
}