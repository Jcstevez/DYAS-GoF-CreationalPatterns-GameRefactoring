package com.balitechy.spacewar.view;

import com.balitechy.spacewar.factory.AbstractVisualFactory;

public class ColorfulVectorVisualFactory implements AbstractVisualFactory {

    @Override
    public PlayerView createPlayerView() {
        return new ColorfulVectorPlayer();
    }

    @Override
    public BulletView createBulletView() {
        return new ColorfulVectorBullet();
    }

    @Override
    public BackgroundRenderer createBackgroundRenderer() {
        return new ColorfulVectorBackgroundRenderer();
    }
}