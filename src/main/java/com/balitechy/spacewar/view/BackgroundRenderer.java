package com.balitechy.spacewar.view;

import java.awt.Component;
import java.awt.Graphics;

public interface BackgroundRenderer {

    void render(Graphics g, int width, int height, Component observer);
}