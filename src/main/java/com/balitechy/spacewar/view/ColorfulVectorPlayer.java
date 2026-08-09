package com.balitechy.spacewar.view;

import java.awt.Color;
import java.awt.Graphics;

public class ColorfulVectorPlayer implements PlayerView {

    @Override
    public void render(Graphics g, double x, double y) {

        int px = (int) x;
        int py = (int) y;

        // Cuerpo de la nave
        g.setColor(Color.CYAN);

        g.drawLine(
                px + 28, py,
                px + 5, py + 28
        );

        g.drawLine(
                px + 28, py,
                px + 51, py + 28
        );

        g.drawLine(
                px + 5, py + 28,
                px + 51, py + 28
        );

        // Alas
        g.setColor(Color.BLUE);

        g.drawLine(
                px + 5, py + 28,
                px, py + 20
        );

        g.drawLine(
                px + 51, py + 28,
                px + 56, py + 20
        );

        // Cabina
        g.setColor(Color.YELLOW);

        g.drawOval(
                px + 22, py + 8,
                12, 10
        );

        // Motores
        g.setColor(Color.ORANGE);

        g.drawLine(
                px + 18, py + 28,
                px + 21, py + 20
        );

        g.drawLine(
                px + 38, py + 28,
                px + 35, py + 20
        );
    }
}