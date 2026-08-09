package com.balitechy.spacewar.view;

import java.awt.Color;
import java.awt.Graphics;

public class VectorBullet implements BulletView {

    @Override
    public void render(Graphics g, double x, double y) {

        int bx = (int) x;
        int by = (int) y;

        // Color de la bala
        g.setColor(Color.RED);

        // Cuerpo de la bala
        g.drawLine(
                bx + 5, by,
                bx + 5, by + 21
        );

        // Punta de la bala
        g.drawLine(
                bx + 5, by,
                bx + 1, by + 6
        );

        g.drawLine(
                bx + 5, by,
                bx + 9, by + 6
        );

        // Detalle central
        g.drawLine(
                bx + 2, by + 10,
                bx + 8, by + 10
        );
    }
}