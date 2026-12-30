/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Componente;

import Swing.SearchText;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Header extends JPanel {

    private SearchText searchText;
    private javax.swing.JLabel jLabel1; // icono de lupa
    private javax.swing.JLabel jLabel2; // icono de menú

    public Header() {
        initComponents();
        setOpaque(false);
    }

    private void initComponents() {
        setBackground(Color.WHITE);
        setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));

        jLabel1 = new javax.swing.JLabel();
        jLabel1.setIcon(new ImageIcon(getClass().getResource("/com/raven/icon/search.png")));
        add(jLabel1);

        searchText = new SearchText();
        searchText.setPreferredSize(new java.awt.Dimension(400, 30));
        add(searchText);

        jLabel2 = new javax.swing.JLabel();
        jLabel2.setIcon(new ImageIcon(getClass().getResource("/com/raven/icon/menu.png")));
        jLabel2.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        add(jLabel2);
    }

    @Override
    protected void paintComponent(Graphics grphcs) {
        Graphics2D g2 = (Graphics2D) grphcs;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        g2.fillRect(0, 0, 25, getHeight());
        g2.fillRect(getWidth() - 25, getHeight() - 25, getWidth(), getHeight());
        super.paintComponent(grphcs);
    }

    // Método para obtener el texto de búsqueda (útil para agregar funcionalidad)
    public String getSearchText() {
        return searchText.getText();
    }

    // Método para agregar un listener cuando se presiona Enter en el campo de búsqueda
    public void addSearchListener(Runnable action) {
        searchText.addActionListener(e -> action.run());
    }
}
