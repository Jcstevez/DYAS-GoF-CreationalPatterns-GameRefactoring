package com.balitechy.spacewar.factory;

import com.balitechy.spacewar.view.BackgroundRenderer;
import com.balitechy.spacewar.view.BulletView;
import com.balitechy.spacewar.view.PlayerView;

public interface AbstractVisualFactory {

    PlayerView createPlayerView();

    BulletView createBulletView();

    BackgroundRenderer createBackgroundRenderer();
}