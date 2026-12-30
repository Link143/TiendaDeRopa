/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import garment.Vista.*;
import utilerias.RoundedPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelCatalogos extends JPanel {

    private JPanel panelSubmenu;
    private JPanel panelCentral;
    private CardLayout cardLayout;
    private ModernButton btnColores, btnTallas, btnMarcas, btnCategorias;

    public PanelCatalogos() {
        initComponentes();
        mostrarColores();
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

        // Panel lateral (submenú) con tarjeta redondeada
        RoundedPanel cardSubmenu = new RoundedPanel(20, 5, Color.WHITE);
        cardSubmenu.setLayout(new BorderLayout());
        cardSubmenu.setBorder(new EmptyBorder(15, 15, 15, 15));

        panelSubmenu = new JPanel();
        panelSubmenu.setLayout(new javax.swing.BoxLayout(panelSubmenu, javax.swing.BoxLayout.Y_AXIS));
        panelSubmenu.setOpaque(false);
        panelSubmenu.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Título del submenú
        javax.swing.JLabel lblTituloSubmenu = new javax.swing.JLabel("📋 Catálogos");
        lblTituloSubmenu.setFont(getEmojiFriendlyFont());
        lblTituloSubmenu.setFont(lblTituloSubmenu.getFont().deriveFont(Font.BOLD, 16f));
        lblTituloSubmenu.setForeground(new Color(44, 62, 80));
        lblTituloSubmenu.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        panelSubmenu.add(lblTituloSubmenu);
        panelSubmenu.add(javax.swing.Box.createRigidArea(new Dimension(0, 20)));

        // Botones del submenú con ModernButton y emojis
        btnColores = new ModernButton("🎨 Colores", new Color(52, 152, 219));
        btnTallas = new ModernButton("📏 Tallas", new Color(52, 152, 219));
        btnMarcas = new ModernButton("🏷️ Marcas", new Color(52, 152, 219));
        btnCategorias = new ModernButton("📂 Categorías", new Color(52, 152, 219));

        // Personalizar tamaño de los botones para que queden bien en el menú
        btnColores.setMaximumSize(new Dimension(180, 42));
        btnTallas.setMaximumSize(new Dimension(180, 42));
        btnMarcas.setMaximumSize(new Dimension(180, 42));
        btnCategorias.setMaximumSize(new Dimension(180, 42));
        btnColores.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        btnTallas.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        btnMarcas.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        btnCategorias.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);

        panelSubmenu.add(btnColores);
        panelSubmenu.add(javax.swing.Box.createRigidArea(new Dimension(0, 12)));
        panelSubmenu.add(btnTallas);
        panelSubmenu.add(javax.swing.Box.createRigidArea(new Dimension(0, 12)));
        panelSubmenu.add(btnMarcas);
        panelSubmenu.add(javax.swing.Box.createRigidArea(new Dimension(0, 12)));
        panelSubmenu.add(btnCategorias);

        cardSubmenu.add(panelSubmenu, BorderLayout.NORTH);
        add(cardSubmenu, BorderLayout.WEST);

        // Panel central con CardLayout (envuelto en tarjeta redondeada)
        RoundedPanel cardCentral = new RoundedPanel(20, 5, Color.WHITE);
        cardCentral.setLayout(new BorderLayout());
        cardCentral.setBorder(new EmptyBorder(15, 15, 15, 15));

        cardLayout = new CardLayout();
        panelCentral = new JPanel(cardLayout);
        panelCentral.setOpaque(false);
        panelCentral.setBorder(BorderFactory.createEmptyBorder());

        // Agregar los paneles internos (se mantienen igual, no se modifican)
        panelCentral.add(new PanelColor(), "colores");
        panelCentral.add(new PanelTalla(), "tallas");
        panelCentral.add(new PanelMarca(), "marcas");
        panelCentral.add(new PanelCategoria(), "categorias");

        cardCentral.add(panelCentral, BorderLayout.CENTER);
        add(cardCentral, BorderLayout.CENTER);

        // Eventos
        btnColores.addActionListener(e -> cardLayout.show(panelCentral, "colores"));
        btnTallas.addActionListener(e -> cardLayout.show(panelCentral, "tallas"));
        btnMarcas.addActionListener(e -> cardLayout.show(panelCentral, "marcas"));
        btnCategorias.addActionListener(e -> cardLayout.show(panelCentral, "categorias"));
    }

    private void mostrarColores() {
        if (cardLayout != null && panelCentral != null) {
            cardLayout.show(panelCentral, "colores");
        }
    }
}