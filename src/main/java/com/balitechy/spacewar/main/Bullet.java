package com.balitechy.spacewar.main;

import com.balitechy.spacewar.view.BulletView;
import java.awt.Graphics;

public class Bullet {

    private double x;
    private double y;

    public static final int WIDTH = 11;
    public static final int HEIGHT = 21;

    private BulletView view;

    public Bullet(double x, double y, BulletView view) {
        this.x = x;
        this.y = y;
        this.view = view;
    }

    public void tick() {
        y -= 5;
    }

    public void render(Graphics g) {
        view.render(g, x, y);
    }

    public double getY() {
        return y;
    }
}