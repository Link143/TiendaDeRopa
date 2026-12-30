/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import garment.dao.*;
import garment.modelo.*;
import utilerias.RoundedPanel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class PanelInventario extends JPanel {

    private JTextField txtBuscar;
    private JButton btnBuscar, btnRecargar, btnEliminar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    public PanelInventario() {
        initComponentes();
        cargarTabla();
    }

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
        JLabel lblTitulo = new JLabel("📦 Control de Inventario");
        lblTitulo.setFont(getEmojiFriendlyFont().deriveFont(Font.BOLD, 22f));
        lblTitulo.setForeground(new java.awt.Color(44, 62, 80));
        add(lblTitulo, BorderLayout.NORTH);

        // Panel superior (búsqueda y botones)
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setOpaque(false);
        panelSuperior.setBorder(new EmptyBorder(10, 0, 15, 0));

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelBusqueda.setOpaque(false);
        panelBusqueda.add(new JLabel("🔎 Buscar:"));
        txtBuscar = new JTextField(20);
        txtBuscar.putClientProperty("JTextField.placeholderText", "ID o nombre del producto");
        panelBusqueda.add(txtBuscar);
        btnBuscar = new ModernButton("Buscar", new java.awt.Color(52, 152, 219));
        panelBusqueda.add(btnBuscar);
        panelSuperior.add(panelBusqueda, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setOpaque(false);
        btnRecargar = new ModernButton("🔄 Mostrar todos", new java.awt.Color(46, 204, 113));
        btnEliminar = new ModernButton("🗑️ Eliminar producto", new java.awt.Color(231, 76, 60));
        panelBotones.add(btnRecargar);
        panelBotones.add(btnEliminar);
        panelSuperior.add(panelBotones, BorderLayout.EAST);

        add(panelSuperior, BorderLayout.NORTH);

        // Tabla
        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Nombre", "Stock", "Precio", "Color", "Talla", "Marca", "Categoría"}) {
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

        // Resaltar bajo stock
        tabla.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                int stock = (int) modeloTabla.getValueAt(row, 2);
                if (!isSelected && stock < 5) {
                    c.setBackground(new java.awt.Color(255, 200, 200));
                } else if (!isSelected) {
                    c.setBackground(java.awt.Color.WHITE);
                }
                return c;
            }
        });

        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setForeground(new java.awt.Color(52, 73, 94));
        header.setBackground(new java.awt.Color(245, 248, 250));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        header.setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(java.awt.Color.WHITE);
        add(scroll, BorderLayout.CENTER);

        // Eventos
        btnBuscar.addActionListener(e -> buscarProducto());
        btnRecargar.addActionListener(e -> cargarTabla());
        btnEliminar.addActionListener(e -> eliminarProducto());

        // Selección de fila
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                idSeleccionado = (int) modeloTabla.getValueAt(tabla.getSelectedRow(), 0);
            } else {
                idSeleccionado = -1;
            }
        });
    }

    private void cargarTabla() {
        try {
            ProductoDAO dao = new ProductoDAO();
            List<Producto> productos = dao.listar();
            modeloTabla.setRowCount(0);
            for (Producto p : productos) {
                modeloTabla.addRow(new Object[]{
                    p.getIdProducto(),
                    p.getNombre(),
                    p.getStock(),
                    "$" + p.getPrecio(),
                    obtenerNombreColor(p.getIdColor()),
                    obtenerNombreTalla(p.getIdTalla()),
                    obtenerNombreMarca(p.getIdMarca()),
                    obtenerNombreCategoria(p.getIdCategoria())
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar inventario: " + e.getMessage());
        }
    }

    private void buscarProducto() {
        String texto = txtBuscar.getText().trim().toLowerCase();
        if (texto.isEmpty()) {
            cargarTabla();
            return;
        }
        try {
            ProductoDAO dao = new ProductoDAO();
            List<Producto> productos = dao.listar();
            modeloTabla.setRowCount(0);
            for (Producto p : productos) {
                if (p.getNombre().toLowerCase().contains(texto) || String.valueOf(p.getIdProducto()).equals(texto)) {
                    modeloTabla.addRow(new Object[]{
                        p.getIdProducto(),
                        p.getNombre(),
                        p.getStock(),
                        "$" + p.getPrecio(),
                        obtenerNombreColor(p.getIdColor()),
                        obtenerNombreTalla(p.getIdTalla()),
                        obtenerNombreMarca(p.getIdMarca()),
                        obtenerNombreCategoria(p.getIdCategoria())
                    });
                }
            }
            if (modeloTabla.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron productos");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage());
        }
    }

    private void eliminarProducto() {
    if (idSeleccionado == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione un producto");
        return;
    }
    String nombre = (String) modeloTabla.getValueAt(tabla.getSelectedRow(), 1);
    int confirm = JOptionPane.showConfirmDialog(this,
            "¿Eliminar el producto \"" + nombre + "\"?\n" +
            "Se eliminarán también sus registros de compra (detalles).\n" +
            "No se permite si tiene ventas asociadas.",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
    if (confirm != JOptionPane.YES_OPTION) return;

    try {
        // Verificar si tiene ventas
        if (tieneVentas(idSeleccionado)) {
            JOptionPane.showMessageDialog(this,
                    "No se puede eliminar el producto porque tiene ventas registradas.\n" +
                    "Para mantener la integridad de los datos, no se permite su eliminación.",
                    "Eliminación no permitida", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Eliminar detalles de compra asociados (si los hay)
        eliminarDetallesCompra(idSeleccionado);
        
        // Ahora eliminar el producto
        new ProductoDAO().eliminar(idSeleccionado);
        JOptionPane.showMessageDialog(this, "✅ Producto eliminado correctamente");
        cargarTabla();
        txtBuscar.setText("");
        idSeleccionado = -1;
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
    }
}

private void eliminarDetallesCompra(int idProducto) throws SQLException {
    String sql = "DELETE FROM tbl_detalle_compra WHERE idProducto = ?";
    try (Connection conn = garment.db.ConexionBD.obtenerConexion();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, idProducto);
        int eliminados = pstmt.executeUpdate();
        if (eliminados > 0) {
            System.out.println("Se eliminaron " + eliminados + " detalles de compra del producto " + idProducto);
        }
    }
}

    private boolean tieneVentas(int idProducto) throws SQLException {
        String sql = "SELECT COUNT(*) FROM tbl_detalle_venta WHERE idProducto = ?";
        try (Connection conn = garment.db.ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idProducto);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    // Métodos auxiliares para obtener nombres de catálogos
    private String obtenerNombreColor(int id) {
        try { return new ColorDAO().obtenerPorId(id).getNombreColor(); } catch (Exception e) { return "N/A"; }
    }
    private String obtenerNombreTalla(int id) {
        try { return new TallaDAO().obtenerPorId(id).getNombreTalla(); } catch (Exception e) { return "N/A"; }
    }
    private String obtenerNombreMarca(int id) {
        try { return new MarcaDAO().obtenerPorId(id).getNombreMarca(); } catch (Exception e) { return "N/A"; }
    }
    private String obtenerNombreCategoria(int id) {
        try { return new CategoriaDAO().obtenerPorId(id).getNombreCategoria(); } catch (Exception e) { return "N/A"; }
    }

    public void actualizarInventario() {
        cargarTabla();
    }
}