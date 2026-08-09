package com.balitechy.spacewar.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;

public class VectorBackgroundRenderer implements BackgroundRenderer {

    @Override
    public void render(Graphics g, int width, int height, Component observer) {

        // Fondo negro
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, width, height);

        // Estrellas blancas
        g.setColor(Color.WHITE);

        for (int i = 0; i < 80; i++) {

            int x = (i * 47) % width;
            int y = (i * 83) % height;

            g.fillRect(x, y, 2, 2);
        }

        // Elementos decorativos
        g.setColor(Color.GRAY);

        g.drawOval(width / 4, height / 4, 80, 80);
        g.drawOval(
                width / 4 + 20,
                height / 4 + 20,
                40,
                40
        );

        g.drawOval(
                width * 3 / 4,
                height / 2,
                60,
                60
        );

        g.drawLine(
                width * 3 / 4,
                height / 2 + 30,
                width * 3 / 4 + 60,
                height / 2 + 30
        );
    }
}