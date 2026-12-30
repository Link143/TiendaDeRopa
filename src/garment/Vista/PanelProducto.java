/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.Vista;

import garment.dao.*;
import garment.modelo.*;
import Forma.ModernButton;
import utilerias.RoundedPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PanelProducto extends JPanel {

    private JTextField txtId, txtNombre, txtStock, txtPrecio;
    private JComboBox<garment.modelo.Color> cbColor;
    private JComboBox<Talla> cbTalla;
    private JComboBox<Marca> cbMarca;
    private JComboBox<Categoria> cbCategoria;
    private JButton btnBuscar, btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    private JLabel lblResultado;

    public PanelProducto() {
        initComponentes();
        cargarCombos();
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

        // Título con emoji
        JLabel lblTitulo = new JLabel("🛍️ Gestión de Productos");
        lblTitulo.setFont(getEmojiFriendlyFont());
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 22f));
        lblTitulo.setForeground(new java.awt.Color(44, 62, 80));
        add(lblTitulo, BorderLayout.NORTH);

        // Tarjeta del formulario
        RoundedPanel cardForm = new RoundedPanel(20, 5, java.awt.Color.WHITE);
        cardForm.setLayout(new GridBagLayout());
        cardForm.setBorder(new EmptyBorder(20, 25, 20, 25));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 0: ID + Buscar
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblId = new JLabel("🆔 ID Producto:");
        lblId.setFont(getEmojiFriendlyFont());
        lblId.setFont(lblId.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblId, gbc);
        gbc.gridx = 1;
        txtId = new JTextField(10);
        txtId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtId.putClientProperty("JTextField.placeholderText", "Ej: 101");
        cardForm.add(txtId, gbc);
        gbc.gridx = 2;
        btnBuscar = new ModernButton("🔍 Buscar", new java.awt.Color(52, 152, 219));
        cardForm.add(btnBuscar, gbc);
        gbc.gridx = 3;
        lblResultado = new JLabel(" ");
        lblResultado.setFont(getEmojiFriendlyFont());
        lblResultado.setForeground(new java.awt.Color(46, 204, 113));
        cardForm.add(lblResultado, gbc);

        // Fila 1: Nombre
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblNombre = new JLabel("📛 Nombre:");
        lblNombre.setFont(getEmojiFriendlyFont());
        lblNombre.setFont(lblNombre.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblNombre, gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtNombre = new JTextField(30);
        txtNombre.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNombre.putClientProperty("JTextField.placeholderText", "Nombre del producto");
        cardForm.add(txtNombre, gbc);
        gbc.gridwidth = 1;

        // Fila 2: Stock y Precio
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblStock = new JLabel("📊 Stock:");
        lblStock.setFont(getEmojiFriendlyFont());
        lblStock.setFont(lblStock.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblStock, gbc);
        gbc.gridx = 1;
        txtStock = new JTextField(10);
        txtStock.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtStock.putClientProperty("JTextField.placeholderText", "Cantidad");
        cardForm.add(txtStock, gbc);

        gbc.gridx = 2;
        JLabel lblPrecio = new JLabel("💰 Precio:");
        lblPrecio.setFont(getEmojiFriendlyFont());
        lblPrecio.setFont(lblPrecio.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblPrecio, gbc);
        gbc.gridx = 3;
        txtPrecio = new JTextField(10);
        txtPrecio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPrecio.putClientProperty("JTextField.placeholderText", "0.00");
        cardForm.add(txtPrecio, gbc);

        // Fila 3: Color y Talla
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel lblColor = new JLabel("🎨 Color:");
        lblColor.setFont(getEmojiFriendlyFont());
        lblColor.setFont(lblColor.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblColor, gbc);
        gbc.gridx = 1;
        cbColor = new JComboBox<>();
        cbColor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(cbColor, gbc);

        gbc.gridx = 2;
        JLabel lblTalla = new JLabel("📏 Talla:");
        lblTalla.setFont(getEmojiFriendlyFont());
        lblTalla.setFont(lblTalla.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblTalla, gbc);
        gbc.gridx = 3;
        cbTalla = new JComboBox<>();
        cbTalla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(cbTalla, gbc);

        // Fila 4: Marca y Categoría
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel lblMarca = new JLabel("🏷️ Marca:");
        lblMarca.setFont(getEmojiFriendlyFont());
        lblMarca.setFont(lblMarca.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblMarca, gbc);
        gbc.gridx = 1;
        cbMarca = new JComboBox<>();
        cbMarca.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(cbMarca, gbc);

        gbc.gridx = 2;
        JLabel lblCategoria = new JLabel("📂 Categoría:");
        lblCategoria.setFont(getEmojiFriendlyFont());
        lblCategoria.setFont(lblCategoria.getFont().deriveFont(Font.BOLD, 13));
        cardForm.add(lblCategoria, gbc);
        gbc.gridx = 3;
        cbCategoria = new JComboBox<>();
        cbCategoria.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardForm.add(cbCategoria, gbc);

        // Fila 5: Botones de acción
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        panelBotones.setOpaque(false);
        btnAgregar = new ModernButton("➕ Agregar", new java.awt.Color(46, 204, 113));
        btnActualizar = new ModernButton("✏️ Actualizar", new java.awt.Color(52, 152, 219));
        btnEliminar = new ModernButton("🗑️ Eliminar", new java.awt.Color(231, 76, 60));
        btnLimpiar = new ModernButton("🧹 Limpiar", new java.awt.Color(149, 165, 166));
        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        cardForm.add(panelBotones, gbc);

        add(cardForm, BorderLayout.CENTER);

        // Eventos
        btnBuscar.addActionListener(e -> buscarProducto());
        btnAgregar.addActionListener(e -> agregarProducto());
        btnActualizar.addActionListener(e -> actualizarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    // ==================== MÉTODOS DE NEGOCIO ====================
    private void cargarCombos() {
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
            JOptionPane.showMessageDialog(this, "Error al cargar combos: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtStock.setText("");
        txtPrecio.setText("");
        if (cbColor.getItemCount() > 0) cbColor.setSelectedIndex(0);
        if (cbTalla.getItemCount() > 0) cbTalla.setSelectedIndex(0);
        if (cbMarca.getItemCount() > 0) cbMarca.setSelectedIndex(0);
        if (cbCategoria.getItemCount() > 0) cbCategoria.setSelectedIndex(0);
        lblResultado.setText(" ");
    }

    private void buscarProducto() {
        String idTexto = txtId.getText().trim();
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID de producto");
            return;
        }
        try {
            int id = Integer.parseInt(idTexto);
            ProductoDAO dao = new ProductoDAO();
            Producto p = dao.obtenerPorId(id);
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado");
                limpiarCampos();
                return;
            }
            txtNombre.setText(p.getNombre());
            txtStock.setText(String.valueOf(p.getStock()));
            txtPrecio.setText(p.getPrecio().toString());
            for (int i = 0; i < cbColor.getItemCount(); i++) {
                if (cbColor.getItemAt(i).getIdColor() == p.getIdColor()) {
                    cbColor.setSelectedIndex(i);
                    break;
                }
            }
            for (int i = 0; i < cbTalla.getItemCount(); i++) {
                if (cbTalla.getItemAt(i).getIdTalla() == p.getIdTalla()) {
                    cbTalla.setSelectedIndex(i);
                    break;
                }
            }
            for (int i = 0; i < cbMarca.getItemCount(); i++) {
                if (cbMarca.getItemAt(i).getIdMarca() == p.getIdMarca()) {
                    cbMarca.setSelectedIndex(i);
                    break;
                }
            }
            for (int i = 0; i < cbCategoria.getItemCount(); i++) {
                if (cbCategoria.getItemAt(i).getIdCategoria() == p.getIdCategoria()) {
                    cbCategoria.setSelectedIndex(i);
                    break;
                }
            }
            lblResultado.setText("✅ Producto cargado");
            lblResultado.setForeground(new java.awt.Color(46, 204, 113));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID debe ser un número");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage());
        }
    }

    private void agregarProducto() {
        try {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) throw new IllegalArgumentException("Nombre requerido");
            int stock = Integer.parseInt(txtStock.getText().trim());
            BigDecimal precio = new BigDecimal(txtPrecio.getText().trim());
            if (precio.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Precio > 0");

            garment.modelo.Color color = (garment.modelo.Color) cbColor.getSelectedItem();
            Talla talla = (Talla) cbTalla.getSelectedItem();
            Marca marca = (Marca) cbMarca.getSelectedItem();
            Categoria categoria = (Categoria) cbCategoria.getSelectedItem();

            Producto p = new Producto();
            p.setNombre(nombre);
            p.setStock(stock);
            p.setPrecio(precio);
            p.setIdColor(color.getIdColor());
            p.setIdTalla(talla.getIdTalla());
            p.setIdMarca(marca.getIdMarca());
            p.setIdCategoria(categoria.getIdCategoria());

            new ProductoDAO().insertar(p);
            JOptionPane.showMessageDialog(this, "✅ Producto agregado correctamente");
            limpiarCampos();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stock y precio deben ser números válidos");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void actualizarProducto() {
        String idTexto = txtId.getText().trim();
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque un producto primero o ingrese ID");
            return;
        }
        try {
            int id = Integer.parseInt(idTexto);
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) throw new IllegalArgumentException("Nombre requerido");
            int stock = Integer.parseInt(txtStock.getText().trim());
            BigDecimal precio = new BigDecimal(txtPrecio.getText().trim());
            if (precio.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Precio > 0");

            garment.modelo.Color color = (garment.modelo.Color) cbColor.getSelectedItem();
            Talla talla = (Talla) cbTalla.getSelectedItem();
            Marca marca = (Marca) cbMarca.getSelectedItem();
            Categoria categoria = (Categoria) cbCategoria.getSelectedItem();

            Producto p = new Producto();
            p.setIdProducto(id);
            p.setNombre(nombre);
            p.setStock(stock);
            p.setPrecio(precio);
            p.setIdColor(color.getIdColor());
            p.setIdTalla(talla.getIdTalla());
            p.setIdMarca(marca.getIdMarca());
            p.setIdCategoria(categoria.getIdCategoria());

            new ProductoDAO().actualizar(p);
            JOptionPane.showMessageDialog(this, "✅ Producto actualizado");
            limpiarCampos();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID, stock y precio deben ser números válidos");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void eliminarProducto() {
        String idTexto = txtId.getText().trim();
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese ID del producto a eliminar");
            return;
        }
        try {
            int id = Integer.parseInt(idTexto);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar producto ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new ProductoDAO().eliminar(id);
                JOptionPane.showMessageDialog(this, "🗑️ Producto eliminado");
                limpiarCampos();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID debe ser un número");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    public void actualizarCombos() {
        cargarCombos();
    }
}