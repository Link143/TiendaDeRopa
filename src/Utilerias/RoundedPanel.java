/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utilerias; // o el paquete que uses para utilerías

import javax.swing.*;
import java.awt.*;

public class RoundedPanel extends JPanel {
    private int cornerRadius;
    private int shadowSize;
    private Color bgColor;

    public RoundedPanel(int radius, int shadow, Color bg) {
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

        // Fondo gradiente suave
        GradientPaint grad = new GradientPaint(0, 0, bgColor, w, h, bgColor.brighter());
        g2d.setPaint(grad);
        g2d.fillRoundRect(0, 0, w, h, cornerRadius, cornerRadius);

        // Sombra
        g2d.setColor(new Color(0, 0, 0, 20));
        for (int i = 0; i < shadowSize; i++) {
            g2d.drawRoundRect(i, i, w - i * 2, h - i * 2, cornerRadius, cornerRadius);
        }
        g2d.dispose();
        super.paintComponent(g);
    }
}
