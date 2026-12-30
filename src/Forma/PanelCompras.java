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
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class PanelCompras extends JPanel {

    // Combos de catálogos
    private JComboBox<garment.modelo.Color> cbColor;
    private JComboBox<Talla> cbTalla;
    private JComboBox<Marca> cbMarca;
    private JComboBox<Categoria> cbCategoria;

    private JComboBox<Proveedor> cbProveedores;
    private JTextField txtBuscarProducto;
    private JButton btnBuscar;
    private JLabel lblProductoInfo;
    private JTextField txtCantidad;
    private JButton btnAgregar, btnNuevoProducto;
    private JTable tablaDetalle;
    private DefaultTableModel modeloTabla;
    private JButton btnRegistrarCompra, btnLimpiar, btnEliminarDetalle;

    private List<DetalleCompraTemp> detalles = new ArrayList<>();
    private FormaCasa home;
    private Producto productoActual = null; // producto cargado por búsqueda

    private class DetalleCompraTemp {
        Integer idProducto;
        String nombre;
        int cantidad;
        // Para productos nuevos
        BigDecimal precioVenta;
        int idColor, idTalla, idMarca, idCategoria;
        int stockInicial;

        // Constructor para producto existente
        DetalleCompraTemp(Integer idProducto, String nombre, int cantidad) {
            this.idProducto = idProducto;
            this.nombre = nombre;
            this.cantidad = cantidad;
        }

        // Constructor para producto nuevo
        DetalleCompraTemp(String nombre, int cantidad, BigDecimal precioVenta, int idColor, int idTalla, int idMarca, int idCategoria, int stockInicial) {
            this.idProducto = null;
            this.nombre = nombre;
            this.cantidad = cantidad;
            this.precioVenta = precioVenta;
            this.idColor = idColor;
            this.idTalla = idTalla;
            this.idMarca = idMarca;
            this.idCategoria = idCategoria;
            this.stockInicial = stockInicial;
        }
    }

    public PanelCompras(FormaCasa home) {
        this.home = home;
        initComponentes();
        cargarProveedores();
        cargarCombosCatalogos();
        limpiarTodo();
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

        JLabel lblTitulo = new JLabel("🛒 Gestión de Compras (Productos y Catálogos)");
        lblTitulo.setFont(getEmojiFriendlyFont().deriveFont(Font.BOLD, 22f));
        lblTitulo.setForeground(new java.awt.Color(44, 62, 80));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 15, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;

        // ========== TARJETA PRINCIPAL ==========
        gbc.gridy = 0;
        gbc.weighty = 0;
        RoundedPanel cardForm = new RoundedPanel(20, 5, java.awt.Color.WHITE);
        cardForm.setLayout(new GridBagLayout());
        cardForm.setBorder(new EmptyBorder(20, 25, 20, 25));
        GridBagConstraints gbcForm = new GridBagConstraints();
        gbcForm.insets = new Insets(8, 10, 8, 10);
        gbcForm.fill = GridBagConstraints.HORIZONTAL;

        // ---- Proveedor (sin botón +) ----
        gbcForm.gridx = 0; gbcForm.gridy = 0;
        cardForm.add(new JLabel("🏢 Proveedor:"), gbcForm);
        gbcForm.gridx = 1; gbcForm.gridwidth = 3;
        cbProveedores = new JComboBox<>();
        cbProveedores.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(cbProveedores, gbcForm);
        gbcForm.gridwidth = 1;

        // ---- Fila 1: Color y Talla con botones + ----
        gbcForm.gridx = 0; gbcForm.gridy = 1;
        cardForm.add(new JLabel("🎨 Color:"), gbcForm);
        gbcForm.gridx = 1;
        cbColor = new JComboBox<>();
        cardForm.add(cbColor, gbcForm);
        gbcForm.gridx = 2;
        JButton btnNuevoColor = new ModernButton("➕", new java.awt.Color(52, 152, 219));
        btnNuevoColor.setToolTipText("Nuevo color");
        btnNuevoColor.addActionListener(e -> nuevoColor());
        cardForm.add(btnNuevoColor, gbcForm);

        gbcForm.gridx = 3;
        cardForm.add(new JLabel("📏 Talla:"), gbcForm);
        gbcForm.gridx = 4;
        cbTalla = new JComboBox<>();
        cardForm.add(cbTalla, gbcForm);
        gbcForm.gridx = 5;
        JButton btnNuevoTalla = new ModernButton("➕", new java.awt.Color(52, 152, 219));
        btnNuevoTalla.addActionListener(e -> nuevaTalla());
        cardForm.add(btnNuevoTalla, gbcForm);

        // ---- Fila 2: Marca y Categoría con botones + ----
        gbcForm.gridx = 0; gbcForm.gridy = 2;
        cardForm.add(new JLabel("🏷️ Marca:"), gbcForm);
        gbcForm.gridx = 1;
        cbMarca = new JComboBox<>();
        cardForm.add(cbMarca, gbcForm);
        gbcForm.gridx = 2;
        JButton btnNuevoMarca = new ModernButton("➕", new java.awt.Color(52, 152, 219));
        btnNuevoMarca.addActionListener(e -> nuevaMarca());
        cardForm.add(btnNuevoMarca, gbcForm);

        gbcForm.gridx = 3;
        cardForm.add(new JLabel("📂 Categoría:"), gbcForm);
        gbcForm.gridx = 4;
        cbCategoria = new JComboBox<>();
        cardForm.add(cbCategoria, gbcForm);
        gbcForm.gridx = 5;
        JButton btnNuevoCategoria = new ModernButton("➕", new java.awt.Color(52, 152, 219));
        btnNuevoCategoria.addActionListener(e -> nuevaCategoria());
        cardForm.add(btnNuevoCategoria, gbcForm);

        // ---- Buscar producto existente ----
        gbcForm.gridx = 0; gbcForm.gridy = 3;
        cardForm.add(new JLabel("🔎 Producto (ID o nombre):"), gbcForm);
        gbcForm.gridx = 1; gbcForm.gridwidth = 3;
        txtBuscarProducto = new JTextField(20);
        txtBuscarProducto.putClientProperty("JTextField.placeholderText", "Ej: 101 o Camisa");
        cardForm.add(txtBuscarProducto, gbcForm);
        gbcForm.gridx = 4;
        btnBuscar = new ModernButton("🔍 Buscar", new java.awt.Color(52, 152, 219));
        cardForm.add(btnBuscar, gbcForm);
        gbcForm.gridwidth = 1;

        // ---- Información del producto encontrado ----
        gbcForm.gridx = 0; gbcForm.gridy = 4;
        cardForm.add(new JLabel("📦 Producto:"), gbcForm);
        gbcForm.gridx = 1; gbcForm.gridwidth = 5;
        lblProductoInfo = new JLabel("Ninguno");
        lblProductoInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblProductoInfo.setForeground(new java.awt.Color(44, 62, 80));
        cardForm.add(lblProductoInfo, gbcForm);
        gbcForm.gridwidth = 1;

        // ---- Cantidad a comprar ----
        gbcForm.gridx = 0; gbcForm.gridy = 5;
        cardForm.add(new JLabel("🔢 Cantidad a comprar:"), gbcForm);
        gbcForm.gridx = 1;
        txtCantidad = new JTextField(6);
        txtCantidad.putClientProperty("JTextField.placeholderText", "Cant.");
        cardForm.add(txtCantidad, gbcForm);

        // ---- Botones "Agregar" y "Nuevo Producto" ----
        gbcForm.gridx = 4; gbcForm.gridy = 5;
        btnAgregar = new ModernButton("➕ Agregar a compra", new java.awt.Color(46, 204, 113));
        cardForm.add(btnAgregar, gbcForm);
        gbcForm.gridx = 5;
        btnNuevoProducto = new ModernButton("✨ Nuevo Producto", new java.awt.Color(155, 89, 182));
        btnNuevoProducto.addActionListener(e -> nuevoProducto());
        cardForm.add(btnNuevoProducto, gbcForm);

        panelCentral.add(cardForm, gbc);

        // ========== TARJETA DE TABLA DE DETALLES ==========
        gbc.gridy = 1;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        RoundedPanel cardTabla = new RoundedPanel(15, 3, java.awt.Color.WHITE);
        cardTabla.setLayout(new BorderLayout());
        cardTabla.setBorder(new EmptyBorder(15, 15, 15, 15));

        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Producto", "Cantidad"}) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tablaDetalle = new JTable(modeloTabla);
        tablaDetalle.setRowHeight(34);
        tablaDetalle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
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
        cardTabla.add(scrollDetalle, BorderLayout.CENTER);
        panelCentral.add(cardTabla, gbc);

        // ========== TARJETA INFERIOR (botones) ==========
        gbc.gridy = 2;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        RoundedPanel cardBotones = new RoundedPanel(15, 2, new java.awt.Color(52, 152, 219));
        cardBotones.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        cardBotones.setBorder(new EmptyBorder(10, 20, 10, 20));

        btnEliminarDetalle = new ModernButton("🗑️ Eliminar producto", new java.awt.Color(231, 76, 60));
        btnLimpiar = new ModernButton("🧹 Limpiar todo", new java.awt.Color(149, 165, 166));
        btnRegistrarCompra = new ModernButton("💾 Registrar Compra", new java.awt.Color(46, 204, 113));
        cardBotones.add(btnEliminarDetalle);
        cardBotones.add(btnLimpiar);
        cardBotones.add(btnRegistrarCompra);

        panelCentral.add(cardBotones, gbc);
        add(panelCentral, BorderLayout.CENTER);

        // Eventos
        btnBuscar.addActionListener(e -> buscarProducto());
        btnAgregar.addActionListener(e -> agregarProducto());
        btnRegistrarCompra.addActionListener(e -> registrarCompra());
        btnLimpiar.addActionListener(e -> limpiarTodo());
        btnEliminarDetalle.addActionListener(e -> eliminarDetalleSeleccionado());
    }

    // ==================== CARGA DE DATOS ====================
    private void cargarProveedores() {
        try {
            ProveedorDAO dao = new ProveedorDAO();
            List<Proveedor> proveedores = dao.listar();
            cbProveedores.removeAllItems();
            for (Proveedor p : proveedores) cbProveedores.addItem(p);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando proveedores: " + e.getMessage());
        }
    }

    private void cargarCombosCatalogos() {
        try {
            ColorDAO colorDAO = new ColorDAO();
            List<garment.modelo.Color> colores = colorDAO.listar();
            cbColor.removeAllItems();
            for (garment.modelo.Color c : colores) cbColor.addItem(c);

            TallaDAO tallaDAO = new TallaDAO();
            List<Talla> tallas = tallaDAO.listar();
            cbTalla.removeAllItems();
            for (Talla t : tallas) cbTalla.addItem(t);

            MarcaDAO marcaDAO = new MarcaDAO();
            List<Marca> marcas = marcaDAO.listar();
            cbMarca.removeAllItems();
            for (Marca m : marcas) cbMarca.addItem(m);

            CategoriaDAO categoriaDAO = new CategoriaDAO();
            List<Categoria> categorias = categoriaDAO.listar();
            cbCategoria.removeAllItems();
            for (Categoria cat : categorias) cbCategoria.addItem(cat);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando catálogos: " + e.getMessage());
        }
    }

    private void habilitarCombos(boolean enabled) {
        cbColor.setEnabled(enabled);
        cbTalla.setEnabled(enabled);
        cbMarca.setEnabled(enabled);
        cbCategoria.setEnabled(enabled);
    }

    // ==================== MÉTODOS PARA AGREGAR NUEVOS CATÁLOGOS ====================
    private void nuevoColor() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del color:");
        if (nombre == null || nombre.trim().isEmpty()) return;
        try {
            garment.modelo.Color c = new garment.modelo.Color();
            c.setNombreColor(nombre.trim());
            new ColorDAO().insertar(c);
            cargarCombosCatalogos();
            JOptionPane.showMessageDialog(this, "Color agregado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void nuevaTalla() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre de la talla (ej: M, XL):");
        if (nombre == null || nombre.trim().isEmpty()) return;
        try {
            Talla t = new Talla();
            t.setNombreTalla(nombre.trim());
            new TallaDAO().insertar(t);
            cargarCombosCatalogos();
            JOptionPane.showMessageDialog(this, "Talla agregada");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void nuevaMarca() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre de la marca:");
        if (nombre == null || nombre.trim().isEmpty()) return;
        try {
            Marca m = new Marca();
            m.setNombreMarca(nombre.trim());
            new MarcaDAO().insertar(m);
            cargarCombosCatalogos();
            JOptionPane.showMessageDialog(this, "Marca agregada");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void nuevaCategoria() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre de la categoría:");
        if (nombre == null || nombre.trim().isEmpty()) return;
        try {
            Categoria c = new Categoria();
            c.setNombreCategoria(nombre.trim());
            new CategoriaDAO().insertar(c);
            cargarCombosCatalogos();
            JOptionPane.showMessageDialog(this, "Categoría agregada");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // ==================== BÚSQUEDA DE PRODUCTO EXISTENTE ====================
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
                JOptionPane.showMessageDialog(this, "Producto no encontrado. Puede crearlo con el botón 'Nuevo Producto'.");
                lblProductoInfo.setText("Ninguno");
                productoActual = null;
                habilitarCombos(true);
                return;
            }
            productoActual = p;
            lblProductoInfo.setText(p.getNombre() + " (Stock actual: " + p.getStock() + ")");
            // Sincronizar combos
            seleccionarComboPorId(cbColor, p.getIdColor());
            seleccionarComboPorId(cbTalla, p.getIdTalla());
            seleccionarComboPorId(cbMarca, p.getIdMarca());
            seleccionarComboPorId(cbCategoria, p.getIdCategoria());
            habilitarCombos(false);
            txtCantidad.requestFocus();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage());
        }
    }

    private <T> void seleccionarComboPorId(JComboBox<T> combo, int id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            T item = combo.getItemAt(i);
            if (item instanceof garment.modelo.Color && ((garment.modelo.Color) item).getIdColor() == id) {
                combo.setSelectedIndex(i);
                return;
            } else if (item instanceof Talla && ((Talla) item).getIdTalla() == id) {
                combo.setSelectedIndex(i);
                return;
            } else if (item instanceof Marca && ((Marca) item).getIdMarca() == id) {
                combo.setSelectedIndex(i);
                return;
            } else if (item instanceof Categoria && ((Categoria) item).getIdCategoria() == id) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    // ==================== AGREGAR PRODUCTO EXISTENTE A LA COMPRA ====================
    private void agregarProducto() {
        if (productoActual == null) {
            JOptionPane.showMessageDialog(this, "Primero busque un producto existente");
            return;
        }
        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad válida requerida (mayor a 0)");
            return;
        }
        detalles.add(new DetalleCompraTemp(productoActual.getIdProducto(), productoActual.getNombre(), cantidad));
        modeloTabla.addRow(new Object[]{productoActual.getIdProducto(), productoActual.getNombre(), cantidad});
        txtCantidad.setText("");
    }

    // ==================== CREACIÓN DE NUEVO PRODUCTO (diálogo simplificado) ====================
    private void nuevoProducto() {
        // Diálogo para ingresar datos del producto
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "✨ Nuevo Producto", true);
        dialog.setLayout(new BorderLayout());
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtNombre = new JTextField(20);
        JTextField txtPrecioVenta = new JTextField(10);
        JTextField txtStockInicial = new JTextField(10);
        // Valores por defecto de los combos actuales
        garment.modelo.Color colorSel = (garment.modelo.Color) cbColor.getSelectedItem();
        Talla tallaSel = (Talla) cbTalla.getSelectedItem();
        Marca marcaSel = (Marca) cbMarca.getSelectedItem();
        Categoria catSel = (Categoria) cbCategoria.getSelectedItem();

        JComboBox<garment.modelo.Color> cbColorD = new JComboBox<>();
        JComboBox<Talla> cbTallaD = new JComboBox<>();
        JComboBox<Marca> cbMarcaD = new JComboBox<>();
        JComboBox<Categoria> cbCategoriaD = new JComboBox<>();
        cargarCombosDialog(cbColorD, cbTallaD, cbMarcaD, cbCategoriaD);
        if (colorSel != null) cbColorD.setSelectedItem(colorSel);
        if (tallaSel != null) cbTallaD.setSelectedItem(tallaSel);
        if (marcaSel != null) cbMarcaD.setSelectedItem(marcaSel);
        if (catSel != null) cbCategoriaD.setSelectedItem(catSel);

        g.gridx = 0; g.gridy = 0;
        panel.add(new JLabel("Nombre:"), g);
        g.gridx = 1; g.gridwidth = 3;
        panel.add(txtNombre, g);
        g.gridwidth = 1;

        g.gridx = 0; g.gridy = 1;
        panel.add(new JLabel("Precio de venta:"), g);
        g.gridx = 1;
        panel.add(txtPrecioVenta, g);
        g.gridx = 2;
        panel.add(new JLabel("Stock inicial:"), g);
        g.gridx = 3;
        panel.add(txtStockInicial, g);

        g.gridx = 0; g.gridy = 2;
        panel.add(new JLabel("Color:"), g);
        g.gridx = 1;
        panel.add(cbColorD, g);
        g.gridx = 2;
        panel.add(new JLabel("Talla:"), g);
        g.gridx = 3;
        panel.add(cbTallaD, g);

        g.gridx = 0; g.gridy = 3;
        panel.add(new JLabel("Marca:"), g);
        g.gridx = 1;
        panel.add(cbMarcaD, g);
        g.gridx = 2;
        panel.add(new JLabel("Categoría:"), g);
        g.gridx = 3;
        panel.add(cbCategoriaD, g);

        JButton btnGuardar = new ModernButton("✅ Guardar y agregar a compra", new java.awt.Color(46, 204, 113));
        JButton btnCancelar = new ModernButton("❌ Cancelar", new java.awt.Color(149, 165, 166));
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(panelBotones, BorderLayout.SOUTH);
        dialog.pack();
        dialog.setLocationRelativeTo(this);

        btnGuardar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            BigDecimal precioVenta;
            int stockInicial;
            try {
                precioVenta = new BigDecimal(txtPrecioVenta.getText().trim());
                stockInicial = Integer.parseInt(txtStockInicial.getText().trim());
                if (precioVenta.compareTo(BigDecimal.ZERO) <= 0 || stockInicial <= 0) throw new NumberFormatException();
                if (nombre.isEmpty()) throw new IllegalArgumentException();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Complete todos los campos con valores válidos (positivos)");
                return;
            }

            garment.modelo.Color color = (garment.modelo.Color) cbColorD.getSelectedItem();
            Talla talla = (Talla) cbTallaD.getSelectedItem();
            Marca marca = (Marca) cbMarcaD.getSelectedItem();
            Categoria categoria = (Categoria) cbCategoriaD.getSelectedItem();
            if (color == null || talla == null || marca == null || categoria == null) {
                JOptionPane.showMessageDialog(dialog, "Debe seleccionar color, talla, marca y categoría");
                return;
            }

            // La cantidad comprada es el stock inicial
            int cantidad = stockInicial;
            detalles.add(new DetalleCompraTemp(nombre, cantidad, precioVenta,
                    color.getIdColor(), talla.getIdTalla(), marca.getIdMarca(), categoria.getIdCategoria(), stockInicial));
            modeloTabla.addRow(new Object[]{"Nuevo", nombre, cantidad});
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "Producto agregado a la compra. Se creará al registrar la compra.");
            // Limpiar campos de búsqueda
            productoActual = null;
            lblProductoInfo.setText("Ninguno");
            txtBuscarProducto.setText("");
            habilitarCombos(true);
            txtCantidad.setText("");
        });
        btnCancelar.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }

    private void cargarCombosDialog(JComboBox<garment.modelo.Color> cbColor, JComboBox<Talla> cbTalla, JComboBox<Marca> cbMarca, JComboBox<Categoria> cbCategoria) {
        try {
            List<garment.modelo.Color> colores = new ColorDAO().listar();
            for (garment.modelo.Color c : colores) cbColor.addItem(c);
            List<Talla> tallas = new TallaDAO().listar();
            for (Talla t : tallas) cbTalla.addItem(t);
            List<Marca> marcas = new MarcaDAO().listar();
            for (Marca m : marcas) cbMarca.addItem(m);
            List<Categoria> categorias = new CategoriaDAO().listar();
            for (Categoria cat : categorias) cbCategoria.addItem(cat);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando catálogos: " + e.getMessage());
        }
    }

    // ==================== ELIMINAR DETALLE SELECCIONADO ====================
    private void eliminarDetalleSeleccionado() {
        int fila = tablaDetalle.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla");
            return;
        }
        detalles.remove(fila);
        modeloTabla.removeRow(fila);
    }

    // ==================== REGISTRAR COMPRA ====================
    private void registrarCompra() {
        if (detalles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agregue al menos un producto");
            return;
        }
        Proveedor proveedor = (Proveedor) cbProveedores.getSelectedItem();
        if (proveedor == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un proveedor");
            return;
        }
        try {
            // 1. Crear productos nuevos (si los hay) y actualizar detalles
            for (DetalleCompraTemp detalle : detalles) {
                if (detalle.idProducto == null) {
                    Producto p = new Producto();
                    p.setNombre(detalle.nombre);
                    p.setStock(0); // se actualizará con la compra
                    p.setPrecio(detalle.precioVenta);
                    p.setIdColor(detalle.idColor);
                    p.setIdTalla(detalle.idTalla);
                    p.setIdMarca(detalle.idMarca);
                    p.setIdCategoria(detalle.idCategoria);
                    new ProductoDAO().insertar(p);
                    detalle.idProducto = p.getIdProducto();
                    // Actualizar tabla con el ID real
                    int idx = detalles.indexOf(detalle);
                    modeloTabla.setValueAt(p.getIdProducto(), idx, 0);
                }
            }

            // 2. Registrar compra y actualizar stock
            Compra compra = new Compra();
            compra.setFecha(Date.valueOf(LocalDate.now()));
            compra.setIdProveedor(proveedor.getIdProveedor());
            compra.setDescuento(null);
            List<DetalleCompra> detallesReales = new ArrayList<>();
            for (DetalleCompraTemp detalle : detalles) {
                DetalleCompra dc = new DetalleCompra();
                dc.setIdProducto(detalle.idProducto);
                dc.setCantidad(detalle.cantidad);
                dc.setMonto(BigDecimal.ZERO); // No usamos precio de compra, monto 0
                detallesReales.add(dc);
            }
            CompraDAO compraDAO = new CompraDAO();
            compraDAO.registrarCompra(compra, detallesReales);

            JOptionPane.showMessageDialog(this, "✅ Compra registrada exitosamente");
            if (home != null) {
                home.actualizarEstadisticas();
                home.actualizarUltimasVentas();
            }
            limpiarTodo();
            cargarProveedores();
            cargarCombosCatalogos();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al registrar compra: " + e.getMessage());
        }
    }

    private void limpiarTodo() {
        detalles.clear();
        modeloTabla.setRowCount(0);
        productoActual = null;
        lblProductoInfo.setText("Ninguno");
        txtBuscarProducto.setText("");
        txtCantidad.setText("");
        habilitarCombos(true);
    }

    public void actualizarProveedores() {
        cargarProveedores();
    }
}
