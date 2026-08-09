package com.balitechy.spacewar.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;

public class ColorfulVectorBackgroundRenderer implements BackgroundRenderer {

    @Override
    public void render(Graphics g, int width, int height, Component observer) {

        // Fondo espacial
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, width, height);

        // Estrellas
        for (int i = 0; i < 80; i++) {

            int x = (i * 47) % width;
            int y = (i * 83) % height;

            // Alternar colores de las estrellas
            if (i % 3 == 0) {
                g.setColor(Color.WHITE);
            } else if (i % 3 == 1) {
                g.setColor(Color.CYAN);
            } else {
                g.setColor(Color.YELLOW);
            }

            g.fillRect(x, y, 2, 2);
        }

        // Planeta azul
        g.setColor(Color.BLUE);

        g.drawOval(
                width / 4,
                height / 4,
                80,
                80
        );

        // Anillo del planeta
        g.setColor(Color.CYAN);

        g.drawOval(
                width / 4 + 20,
                height / 4 + 20,
                40,
                40
        );

        // Planeta rojo
        g.setColor(Color.RED);

        g.drawOval(
                width * 3 / 4,
                height / 2,
                60,
                60
        );

        // Anillo del planeta rojo
        g.setColor(Color.ORANGE);

        g.drawLine(
                width * 3 / 4,
                height / 2 + 30,
                width * 3 / 4 + 60,
                height / 2 + 30
        );
    }
}