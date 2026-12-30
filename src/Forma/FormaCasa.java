/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import Swing.ScrollBar;
import garment.dao.ProductoDAO;
import garment.dao.VentaDAO;
import garment.modelo.Producto;
import garment.modelo.Venta;
import garment.db.ConexionBD;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class FormaCasa extends JPanel {

    private JPanel panelTarjetas;
    private JPanel panelTabla;
    private JTable table;
    private JLabel lblBienvenida;

    public FormaCasa() {
        setLayout(new BorderLayout(0, 0));
        setBackground(new java.awt.Color(245, 248, 250));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Cabecera con saludo (NORTE)
        JPanel panelCabecera = new JPanel(new BorderLayout());
        panelCabecera.setOpaque(false);
        lblBienvenida = new JLabel();
        lblBienvenida.setFont(getEmojiFriendlyFont().deriveFont(java.awt.Font.BOLD, 18f));
        lblBienvenida.setForeground(new java.awt.Color(44, 62, 80));
        actualizarSaludo();
        panelCabecera.add(lblBienvenida, BorderLayout.WEST);
        add(panelCabecera, BorderLayout.NORTH);

        // Tarjetas (también en NORTE, pero debajo del saludo)
        // Para eso, creamos un panel vertical que contenga saludo + tarjetas
        JPanel panelSuperior = new JPanel(new BorderLayout(0, 15));
        panelSuperior.setOpaque(false);
        panelSuperior.add(panelCabecera, BorderLayout.NORTH);
        initTarjetas();
        panelSuperior.add(panelTarjetas, BorderLayout.CENTER);
        add(panelSuperior, BorderLayout.NORTH);

        // Tabla (CENTRO)
        initTabla();
        add(panelTabla, BorderLayout.CENTER);

        cargarEstadisticas();
        cargarUltimasVentas();
    }

    // Fuente compatible con emojis
    private java.awt.Font getEmojiFriendlyFont() {
        try {
            return new java.awt.Font("Segoe UI Symbol", java.awt.Font.PLAIN, 13);
        } catch (Exception e) {
            return new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13);
        }
    }

    private void actualizarSaludo() {
        LocalDate hoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy");
        String fechaFormateada = hoy.format(formatter);
        lblBienvenida.setText("🏠 Panel de Control · " + fechaFormateada);
    }

    private void initTarjetas() {
        panelTarjetas = new JPanel(new GridLayout(1, 3, 25, 0));
        panelTarjetas.setOpaque(false);
        // Altura fija para las tarjetas (150 píxeles para que se vean bien)
        panelTarjetas.setPreferredSize(new Dimension(getWidth(), 150));

        RoundedPanel card1 = new RoundedPanel(25, 8, new java.awt.Color(52, 152, 219));
        RoundedPanel card2 = new RoundedPanel(25, 8, new java.awt.Color(230, 126, 34));
        RoundedPanel card3 = new RoundedPanel(25, 8, new java.awt.Color(46, 204, 113));

        panelTarjetas.add(card1);
        panelTarjetas.add(card2);
        panelTarjetas.add(card3);

        actualizarTarjeta(card1, "📦 Total Productos", "0", "En inventario");
        actualizarTarjeta(card2, "⚠️ Productos Bajo Stock", "0", "Stock < 5");
        actualizarTarjeta(card3, "💰 Ventas Hoy", "$0", "Total del día");
    }

    private void actualizarTarjeta(RoundedPanel card, String titulo, String valor, String descripcion) {
        card.removeAll();
        card.setLayout(new BorderLayout(10, 5));
        card.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel contentPanel = new JPanel(new BorderLayout(10, 5));
        contentPanel.setOpaque(false);

        // Icono (primeros dos caracteres que son el emoji)
        JLabel iconLabel = new JLabel(titulo.substring(0, 2));
        iconLabel.setFont(getEmojiFriendlyFont().deriveFont(java.awt.Font.PLAIN, 36));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        contentPanel.add(iconLabel, BorderLayout.WEST);

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 3));
        textPanel.setOpaque(false);
        JLabel tituloLabel = new JLabel(titulo.substring(2));
        tituloLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        tituloLabel.setForeground(java.awt.Color.WHITE);
        JLabel valorLabel = new JLabel(valor);
        valorLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 28));
        valorLabel.setForeground(java.awt.Color.WHITE);
        textPanel.add(tituloLabel);
        textPanel.add(valorLabel);
        contentPanel.add(textPanel, BorderLayout.CENTER);

        JLabel descLabel = new JLabel(descripcion);
        descLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        descLabel.setForeground(new java.awt.Color(255, 255, 255, 200));
        descLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        contentPanel.add(descLabel, BorderLayout.EAST);
        card.add(contentPanel);
    }

    private void initTabla() {
        panelTabla = new RoundedPanel(20, 5, java.awt.Color.WHITE);
        panelTabla.setLayout(new BorderLayout());
        panelTabla.setBorder(new EmptyBorder(20, 20, 15, 20));

        JLabel lblTituloTabla = new JLabel("📋 Últimas Ventas Registradas");
        lblTituloTabla.setFont(getEmojiFriendlyFont().deriveFont(java.awt.Font.BOLD, 18f));
        lblTituloTabla.setForeground(new java.awt.Color(52, 73, 94));
        panelTabla.add(lblTituloTabla, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"ID Venta", "Fecha", "Total", "Cliente", "Empleado"}
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        table.setForeground(new java.awt.Color(44, 62, 80));
        table.setSelectionBackground(new java.awt.Color(223, 240, 255));
        table.setSelectionForeground(new java.awt.Color(41, 128, 185));
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(12, 5));
        table.setGridColor(new java.awt.Color(240, 242, 245));

        JTableHeader header = table.getTableHeader();
        header.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        header.setForeground(new java.awt.Color(52, 73, 94));
        header.setBackground(new java.awt.Color(245, 248, 250));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        header.setReorderingAllowed(false);

        JScrollPane spTable = new JScrollPane(table);
        spTable.setBorder(BorderFactory.createEmptyBorder());
        spTable.getViewport().setBackground(java.awt.Color.WHITE);
        spTable.setCorner(JScrollPane.UPPER_RIGHT_CORNER, null);
        try {
            spTable.setVerticalScrollBar(new ScrollBar());
        } catch (Exception e) {}

        panelTabla.add(spTable, BorderLayout.CENTER);
    }

    private void cargarEstadisticas() {
        try {
            ProductoDAO productoDAO = new ProductoDAO();
            List<Producto> productos = productoDAO.listar();
            int totalProductos = productos.size();
            int bajoStock = 0;
            for (Producto p : productos) {
                if (p.getStock() < 5) bajoStock++;
            }

            VentaDAO ventaDAO = new VentaDAO();
            LocalDate hoy = LocalDate.now();
            Date fechaSql = Date.valueOf(hoy);
            BigDecimal ventasHoy = BigDecimal.ZERO;
            for (Venta v : ventaDAO.listar()) {
                if (v.getFecha().equals(fechaSql)) {
                    ventasHoy = ventasHoy.add(v.getTotal());
                }
            }

            Component[] comps = panelTarjetas.getComponents();
            if (comps.length >= 3) {
                actualizarTarjeta((RoundedPanel) comps[0], "📦 Total Productos", String.valueOf(totalProductos), "En inventario");
                actualizarTarjeta((RoundedPanel) comps[1], "⚠️ Productos Bajo Stock", String.valueOf(bajoStock), "Stock < 5");
                actualizarTarjeta((RoundedPanel) comps[2], "💰 Ventas Hoy", "$" + ventasHoy.toString(), "Total del día");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void cargarUltimasVentas() {
        try {
            String sql = "SELECT v.idVenta, v.fecha, v.total, " +
                         "c.cuenta, " +
                         "CONCAT(pc.nombres, ' ', pc.apellidoPaterno) AS clienteNombre, " +
                         "CONCAT(pe.nombres, ' ', pe.apellidoPaterno) AS empleadoNombre " +
                         "FROM tbl_venta v " +
                         "JOIN tbl_cliente c ON v.idCliente = c.idCliente " +
                         "JOIN tbl_persona pc ON c.idCliente = pc.idCliente " +
                         "JOIN tbl_empleado e ON v.idEmpleado = e.idEmpleado " +
                         "JOIN tbl_persona pe ON e.idEmpleado = pe.idEmpleado " +
                         "ORDER BY v.idVenta DESC LIMIT 10";
            try (Connection conn = ConexionBD.obtenerConexion();
                 PreparedStatement pstmt = conn.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.setRowCount(0);
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("idVenta"),
                        rs.getDate("fecha"),
                        "$" + rs.getBigDecimal("total"),
                        rs.getString("clienteNombre") + " (" + rs.getString("cuenta") + ")",
                        rs.getString("empleadoNombre")
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al cargar últimas ventas: " + e.getMessage());
        }
    }

    public void actualizarUltimasVentas() {
        cargarUltimasVentas();
    }

    public void actualizarEstadisticas() {
        cargarEstadisticas();
    }

    public void buscarVentaPorId(int idVenta) {
        try {
            String sql = "SELECT v.idVenta, v.fecha, v.total, " +
                         "c.cuenta, " +
                         "CONCAT(pc.nombres, ' ', pc.apellidoPaterno) AS clienteNombre, " +
                         "CONCAT(pe.nombres, ' ', pe.apellidoPaterno) AS empleadoNombre " +
                         "FROM tbl_venta v " +
                         "JOIN tbl_cliente c ON v.idCliente = c.idCliente " +
                         "JOIN tbl_persona pc ON c.idCliente = pc.idCliente " +
                         "JOIN tbl_empleado e ON v.idEmpleado = e.idEmpleado " +
                         "JOIN tbl_persona pe ON e.idEmpleado = pe.idEmpleado " +
                         "WHERE v.idVenta = ?";
            try (Connection conn = ConexionBD.obtenerConexion();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, idVenta);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        String info = "ID Venta: " + rs.getInt("idVenta") +
                                      "\nFecha: " + rs.getDate("fecha") +
                                      "\nTotal: " + rs.getBigDecimal("total") +
                                      "\nCliente: " + rs.getString("clienteNombre") +
                                      "\nCuenta: " + rs.getString("cuenta") +
                                      "\nEmpleado: " + rs.getString("empleadoNombre");
                        JOptionPane.showMessageDialog(this, info, "Detalles de Venta", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "Venta no encontrada", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage());
        }
    }

    // ==================== CLASE INTERNA ROUNDEDPANEL ====================
    class RoundedPanel extends JPanel {
        private int cornerRadius;
        private int shadowSize;
        private java.awt.Color bgColor;

        public RoundedPanel(int radius, int shadow, java.awt.Color bg) {
            this.cornerRadius = radius;
            this.shadowSize = shadow;
            this.bgColor = bg;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();

            GradientPaint grad = new GradientPaint(0, 0, bgColor, w, h, bgColor.brighter().brighter());
            g2d.setPaint(grad);
            g2d.fillRoundRect(0, 0, w, h, cornerRadius, cornerRadius);

            g2d.setColor(new java.awt.Color(0, 0, 0, 25));
            for (int i = 1; i <= shadowSize; i++) {
                g2d.drawRoundRect(i, i, w - i * 2, h - i * 2, cornerRadius, cornerRadius);
            }
            g2d.dispose();
            super.paintComponent(g);
        }
    }
}