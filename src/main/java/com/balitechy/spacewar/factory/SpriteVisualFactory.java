package com.balitechy.spacewar.factory;

import com.balitechy.spacewar.view.BackgroundRenderer;
import com.balitechy.spacewar.view.BulletView;
import com.balitechy.spacewar.view.PlayerView;
import com.balitechy.spacewar.view.sprite.SpriteBackgroundRenderer;
import com.balitechy.spacewar.view.sprite.SpriteBullet;
import com.balitechy.spacewar.view.sprite.SpritePlayer;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class SpriteVisualFactory implements AbstractVisualFactory {

    private final BufferedImage playerImage;
    private final BufferedImage bulletImage;
    private final BufferedImage backgroundImage;

    /**
     * Constructor utilizado por VisualFactoryProvider.
     * Carga los recursos necesarios para la familia Sprite.
     */
    public SpriteVisualFactory() {

        try {

            BufferedImage sprites =
                    ImageIO.read(
                            SpriteVisualFactory.class
                                    .getResource("/sprites.png")
                    );

            BufferedImage background =
                    ImageIO.read(
                            SpriteVisualFactory.class
                                    .getResource("/bg.png")
                    );

            playerImage = sprites.getSubimage(
                    219,
                    304,
                    56,
                    28
            );

            bulletImage = sprites.getSubimage(
                    35,
                    52,
                    11,
                    21
            );

            backgroundImage = background.getSubimage(
                    0,
                    0,
                    640,
                    480
            );

        } catch (IOException e) {

            throw new IllegalStateException(
                    "No se pudieron cargar los recursos del estilo Sprite.",
                    e
            );
        }
    }

    @Override
    public PlayerView createPlayerView() {
        return new SpritePlayer(playerImage);
    }

    @Override
    public BulletView createBulletView() {
        return new SpriteBullet(bulletImage);
    }

    @Override
    public BackgroundRenderer createBackgroundRenderer() {
        return new SpriteBackgroundRenderer(backgroundImage);
    }
}