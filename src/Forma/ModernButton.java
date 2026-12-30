/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Forma;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;

public class ModernButton extends JButton {
    private static final long serialVersionUID = 1L;
    private Color originalColor;

        public ModernButton(String text, java.awt.Color color) {
        super(text);
        this.originalColor = color;
        setBackground(color);
        setForeground(java.awt.Color.WHITE);
        setFocusPainted(false);
        
        // --- Código para forzar la fuente con emojis ---
        Font emojiFont;
        try {
            // 'Segoe UI Symbol' es la fuente más fiable para emojis en Windows.
            emojiFont = new Font("Segoe UI Symbol", Font.BOLD, 13);
        } catch (Exception e) {
            // Si falla por algún motivo, usamos la fuente estándar como plan B.
            emojiFont = new Font("Segoe UI", Font.BOLD, 13);
        }
        setFont(emojiFont);
        // ----------------------------------------------
        
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Eliminamos "setBorder" y usamos la propiedad 'roundRect' para el redondeo
        this.putClientProperty("JButton.buttonType", "roundRect");
        // El padding se puede mantener usando setMargin
        setMargin(new java.awt.Insets(10, 22, 10, 22));
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(originalColor.brighter());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(originalColor);
            }
        });
    }
}