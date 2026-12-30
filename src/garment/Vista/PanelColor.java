/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package garment.Vista;

import garment.dao.ColorDAO;
import garment.modelo.Color;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PanelColor extends JPanel {

    private JTextField txtNombre;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar, btnCargar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    public PanelColor() {
        initComponentes();
        cargarTabla();
    }

    private void initComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBackground(java.awt.Color.WHITE);   // ← Usamos java.awt.Color explícitamente
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelForm.setBackground(java.awt.Color.WHITE);  // ← Lo mismo aquí
        panelForm.add(new JLabel("Nombre Color:"));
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
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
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
        scroll.setBorder(BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200))); // ← También aquí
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
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un nombre");
            return;
        }
        try {
            Color color = new Color(); // Ahora se refiere a garment.modelo.Color
            color.setNombreColor(nombre);
            new ColorDAO().insertar(color);
            JOptionPane.showMessageDialog(this, "Color agregado");
            limpiar();
            cargarTabla();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al insertar: " + e.getMessage());
        }
    }

    private void actualizar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un color");
            return;
        }
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un nombre");
            return;
        }
        try {
            Color color = new Color();
            color.setIdColor(idSeleccionado);
            color.setNombreColor(nombre);
            new ColorDAO().actualizar(color);
            JOptionPane.showMessageDialog(this, "Color actualizado");
            limpiar();
            cargarTabla();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }

    private void eliminar() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un color");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar color?");
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                new ColorDAO().eliminar(idSeleccionado);
                JOptionPane.showMessageDialog(this, "Color eliminado");
                limpiar();
                cargarTabla();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        idSeleccionado = -1;
        tabla.clearSelection();
    }

    private void cargarTabla() {
        try {
            List<Color> lista = new ColorDAO().listar();
            modeloTabla.setRowCount(0);
            for (Color c : lista) {
                modeloTabla.addRow(new Object[]{c.getIdColor(), c.getNombreColor()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar: " + e.getMessage());
        }
    }
}