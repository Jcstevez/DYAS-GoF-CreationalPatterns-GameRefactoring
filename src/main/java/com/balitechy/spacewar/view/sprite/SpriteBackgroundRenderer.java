package com.balitechy.spacewar.view.sprite;

import com.balitechy.spacewar.view.BackgroundRenderer;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class SpriteBackgroundRenderer implements BackgroundRenderer {

    private final BufferedImage image;

    public SpriteBackgroundRenderer(BufferedImage image) {
        this.image = image;
    }

    @Override
    public void render(Graphics g, int width, int height, Component observer) {
        g.drawImage(image, 0, 0, width, height, observer);
    }
}