/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;

import Evento.EventMenuSelected;
import Forma.PanelEmpleados;
import Forma.FormaCasa;
import garment.Vista.PanelProducto;
import Forma.PanelCatalogos;
import Forma.PanelClientes;
import Forma.PanelVentas;
import Forma.PanelInventario;
import Forma.PanelReporteVentas;
import Forma.PanelProveedores;
import Forma.PanelCompras;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import com.formdev.flatlaf.FlatLaf;
import java.awt.Color;
import java.awt.Font;
import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.UIManager;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.*;

public class Main extends javax.swing.JFrame {

    private FormaCasa home;
    private PanelEmpleados form3;
    private PanelClientes form1;
    private PanelVentas panelVentas;
    private PanelInventario panelInventario;
    private PanelReporteVentas panelReportes;
    private PanelProveedores panelProveedores;
    private PanelCompras panelCompras;
    private PanelProducto panelProducto;
    

    public Main() {
        initComponents();
        setBackground(new Color(0, 0, 0, 0));
        home = new FormaCasa();
        form3 = new PanelEmpleados();
        form1 = new PanelClientes();
        panelVentas = new PanelVentas(home, panelReportes);
        panelInventario = new PanelInventario();
        panelReportes = new PanelReporteVentas();
        panelProveedores = new PanelProveedores();
        panelCompras = new PanelCompras(home);
        panelProducto = new PanelProducto();
        panelReportes = new PanelReporteVentas();
        panelVentas = new PanelVentas(home, panelReportes);

        menu.initMoving(Main.this);
       menu.addEventMenuSelected(new EventMenuSelected() {
    @Override
    public void selected(int index) {
        if (index == 0) { // Dashboard
            setForm(new FormaCasa());
        } else if (index == 1) { // Clientes
            setForm(form1);
        } else if (index == 2) { // Ventas
            setForm(panelVentas);
            panelVentas.actualizarClientes();
            panelVentas.actualizarEmpleados();
        } else if (index == 3) { // Empleados
            setForm(form3);
        } else if (index == 4) { // Inventario
            setForm(panelInventario);
            panelInventario.actualizarInventario();
        } else if (index == 5) { // Reportes
            setForm(panelReportes);
        } else if (index == 6) { // Proveedores
            setForm(panelProveedores);
        } else if (index == 7) { // Compras (unificado)
            setForm(panelCompras);
            panelCompras.actualizarProveedores(); // refrescar combos
        } else {
            setForm(home);
        }
    }
});

        // Configurar búsqueda en el HEADER
        header2.addSearchListener(() -> {
            String texto = header2.getSearchText();
            if (texto.isEmpty()) return;
            try {
                int idVenta = Integer.parseInt(texto);
                if (mainPanel.getComponent(0) instanceof FormaCasa) {
                    ((FormaCasa) mainPanel.getComponent(0)).buscarVentaPorId(idVenta);
                } else {
                    JOptionPane.showMessageDialog(Main.this,
                        "La búsqueda solo está disponible en la pantalla de inicio",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(Main.this,
                    "Ingrese un número de ID de venta válido",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void setForm(JComponent com) {
        mainPanel.removeAll();
        mainPanel.add(com);
        mainPanel.repaint();
        mainPanel.revalidate();

        if (com instanceof FormaCasa) {
            header2.setVisible(true);
        } else {
            header2.setVisible(false);
        }
    }

  public static void main(String args[]) {
    try {
        // 1. Establecer FlatLightLaf como base
        FlatLightLaf.setup();

        // *** CONFIGURACIÓN MEJORADA PARA EMOJIS Y ESTILO ***
        
        // A. Fuente base que SÍ incluye emojis y texto normal (Windows)
        Font baseFont;
        try {
            // 'Segoe UI Symbol' es la mejor opción: tiene letras y emojis
            baseFont = new Font("Segoe UI Symbol", Font.PLAIN, 13);
        } catch (Exception e) {
            // Fallback por si acaso
            baseFont = new Font("Segoe UI", Font.PLAIN, 13);
        }
        UIManager.put("defaultFont", baseFont);
        
        // B. Redondeo global para botones
        UIManager.put("Button.arc", 20);
        UIManager.put("Component.arc", 12);
        
        // C. Hover inteligente (se genera desde el color del botón)
        UIManager.put("Button.hoverBackground", null);
        
        // D. Colores de botones por defecto
        UIManager.put("Button.default.background", new Color(52, 152, 219));
        UIManager.put("Button.default.foreground", Color.WHITE);
        UIManager.put("Button.default.hoverBackground", new Color(41, 128, 185));
        
        UIManager.put("Button.background", new Color(240, 242, 245));
        UIManager.put("Button.foreground", new Color(52, 73, 94));
        
        // E. Acentos y bordes
        UIManager.put("Component.accentColor", new Color(52, 152, 219));
        UIManager.put("Button.default.borderColor", new Color(41, 128, 185));
        UIManager.put("Button.borderColor", new Color(200, 200, 200));
        
        // F. Eliminar borde de foco molesto
        UIManager.put("Button.focusWidth", 0);
        UIManager.put("Button.focusedBorderColor", new Color(0, 0, 0, 0));
        
        // G. Redondear combos y campos de texto
        UIManager.put("ComboBox.arc", 12);
        UIManager.put("TextComponent.arc", 12);
        
    } catch (Exception ex) {
        System.err.println("Error al configurar FlatLaf: " + ex.getMessage());
        ex.printStackTrace();
    }

    java.awt.EventQueue.invokeLater(() -> {
        new Main().setVisible(true);
    });
}
  
  

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new Swing.PanelBorder();
        menu = new Componente.Menu();
        header2 = new Componente.Header();
        mainPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        panelBorder1.setBackground(new java.awt.Color(242, 242, 242));

        header2.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        mainPanel.setOpaque(false);
        mainPanel.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(header2, javax.swing.GroupLayout.DEFAULT_SIZE, 965, Short.MAX_VALUE)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu, javax.swing.GroupLayout.DEFAULT_SIZE, 657, Short.MAX_VALUE)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addComponent(header2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Componente.Header header2;
    private javax.swing.JPanel mainPanel;
    private Componente.Menu menu;
    private Swing.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
