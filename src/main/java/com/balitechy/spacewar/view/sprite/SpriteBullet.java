package com.balitechy.spacewar.view.sprite;

import com.balitechy.spacewar.view.BulletView;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class SpriteBullet implements BulletView {

    private final BufferedImage image;

    public SpriteBullet(BufferedImage image) {
        this.image = image;
    }

    @Override
    public void render(Graphics g, double x, double y) {
        g.drawImage(image, (int) x, (int) y, null);
    }
}