/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.Vista;

import garment.dao.CategoriaDAO;
import garment.modelo.Categoria;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PanelCategoria extends JPanel {
    private JTextField txtNombre;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar, btnCargar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    public PanelCategoria() {
        initComponentes();
        cargarTabla();
    }

    private void initComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelForm.setBackground(Color.WHITE);
        panelForm.add(new JLabel("Nombre Categoría:"));
        txtNombre = new JTextField(20);
        panelForm.add(txtNombre);

        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        btnCargar = new JButton("Cargar");

        panelForm.add(btnAgregar);
        panelForm.add(btnActualizar);
        panelForm.add(btnEliminar);
        panelForm.add(btnLimpiar);
        panelForm.add(btnCargar);

        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "Nombre"}) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(25);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                idSeleccionado = (int) modeloTabla.getValueAt(tabla.getSelectedRow(), 0);
                txtNombre.setText((String) modeloTabla.getValueAt(tabla.getSelectedRow(), 1));
            }
        });
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        add(panelForm, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> agregar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        btnCargar.addActionListener(e -> cargarTabla());
    }

    private void agregar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) { JOptionPane.showMessageDialog(this, "Ingrese un nombre"); return; }
        try {
            Categoria c = new Categoria();
            c.setNombreCategoria(nombre);
            new CategoriaDAO().insertar(c);
            JOptionPane.showMessageDialog(this, "Categoría agregada");
            limpiar(); cargarTabla();
        } catch (SQLException e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void actualizar() {
        if (idSeleccionado == -1) { JOptionPane.showMessageDialog(this, "Seleccione una categoría"); return; }
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) { JOptionPane.showMessageDialog(this, "Ingrese un nombre"); return; }
        try {
            Categoria c = new Categoria();
            c.setIdCategoria(idSeleccionado);
            c.setNombreCategoria(nombre);
            new CategoriaDAO().actualizar(c);
            JOptionPane.showMessageDialog(this, "Categoría actualizada");
            limpiar(); cargarTabla();
        } catch (SQLException e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void eliminar() {
        if (idSeleccionado == -1) { JOptionPane.showMessageDialog(this, "Seleccione una categoría"); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar categoría?");
        if (confirm == JOptionPane.YES_OPTION) {
            try { new CategoriaDAO().eliminar(idSeleccionado);
                JOptionPane.showMessageDialog(this, "Categoría eliminada");
                limpiar(); cargarTabla();
            } catch (SQLException e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
        }
    }

    private void limpiar() { txtNombre.setText(""); idSeleccionado = -1; tabla.clearSelection(); }
    private void cargarTabla() {
        try {
            List<Categoria> lista = new CategoriaDAO().listar();
            modeloTabla.setRowCount(0);
            for (Categoria c : lista) modeloTabla.addRow(new Object[]{c.getIdCategoria(), c.getNombreCategoria()});
        } catch (SQLException e) { JOptionPane.showMessageDialog(this, "Error al cargar: " + e.getMessage()); }
    }
}