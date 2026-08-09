package com.balitechy.spacewar.view;

import com.balitechy.spacewar.factory.AbstractVisualFactory;

public class VectorVisualFactory implements AbstractVisualFactory {

    @Override
    public PlayerView createPlayerView() {
        return new VectorPlayer();
    }

    @Override
    public BulletView createBulletView() {
        return new VectorBullet();
    }

    @Override
    public BackgroundRenderer createBackgroundRenderer() {
        return new VectorBackgroundRenderer();
    }
}