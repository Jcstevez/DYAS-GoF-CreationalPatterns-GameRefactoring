package com.balitechy.spacewar.main;

import com.balitechy.spacewar.factory.AbstractVisualFactory;
import com.balitechy.spacewar.factory.VisualFactoryProvider;
import com.balitechy.spacewar.view.BackgroundRenderer;
import com.balitechy.spacewar.view.BulletView;
import com.balitechy.spacewar.view.PlayerView;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.image.BufferStrategy;

import javax.swing.JFrame;

public class Game extends Canvas implements Runnable {

    private static final long serialVersionUID = 1L;

    public static final int WIDTH = 320;
    public static final int HEIGHT = WIDTH / 12 * 9;
    public static final int SCALE = 2;
    public final String TITLE = "Space War 2D";

    private boolean running = false;
    private Thread thread;

    // Fábrica abstracta
    private AbstractVisualFactory visualFactory;

    // Productos abstractos
    private PlayerView playerView;
    private BulletView bulletView;
    private BackgroundRenderer backgroundRenderer;

    // Componentes del juego
    private Player player;
    private BulletController bullets;

    public void init() {

        requestFocus();

        // Listener del teclado
        addKeyListener(new InputHandler(this));

        // Obtener la fábrica a partir de la configuración
        visualFactory = VisualFactoryProvider.createFactory();

        // Crear las vistas mediante la fábrica abstracta
        playerView = visualFactory.createPlayerView();
        bulletView = visualFactory.createBulletView();
        backgroundRenderer = visualFactory.createBackgroundRenderer();

        // Crear jugador
        player = new Player(
                (WIDTH * SCALE - Player.WIDTH) / 2,
                HEIGHT * SCALE - 50,
                this,
                playerView,
                bulletView
        );

        // Crear controlador de balas
        bullets = new BulletController();
    }

    public BulletController getBullets() {
        return bullets;
    }

    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        switch (key) {

            case KeyEvent.VK_RIGHT:
                player.setVelX(5);
                break;

            case KeyEvent.VK_LEFT:
                player.setVelX(-5);
                break;

            case KeyEvent.VK_UP:
                player.setVelY(-5);
                break;

            case KeyEvent.VK_DOWN:
                player.setVelY(5);
                break;

            case KeyEvent.VK_SPACE:
                player.shoot();
                break;
        }
    }

    public void keyReleased(KeyEvent e) {

        int key = e.getKeyCode();

        switch (key) {

            case KeyEvent.VK_RIGHT:
                player.setVelX(0);
                break;

            case KeyEvent.VK_LEFT:
                player.setVelX(0);
                break;

            case KeyEvent.VK_UP:
                player.setVelY(0);
                break;

            case KeyEvent.VK_DOWN:
                player.setVelY(0);
                break;
        }
    }

    private synchronized void start() {

        if (running) {
            return;
        }

        running = true;

        thread = new Thread(this);
        thread.start();
    }

    private synchronized void stop() {

        if (!running) {
            return;
        }

        running = false;

        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.exit(1);
    }

    @Override
    public void run() {

        init();

        long lastTime = System.nanoTime();

        final double numOfTicks = 60.0;

        double ns = 1000000000 / numOfTicks;
        double delta = 0;

        int updates = 0;
        int frames = 0;

        long timer = System.currentTimeMillis();

        while (running) {

            long now = System.nanoTime();

            delta += (now - lastTime) / ns;

            lastTime = now;

            if (delta >= 1) {

                tick();

                updates++;

                delta--;
            }

            render();

            frames++;

            if (System.currentTimeMillis() - timer > 1000) {

                timer += 1000;

                System.out.println(
                        updates + " ticks, fps " + frames
                );

                updates = 0;
                frames = 0;
            }
        }

        stop();
    }

    public void tick() {

        player.tick();
        bullets.tick();
    }

    public void render() {

        BufferStrategy bs = this.getBufferStrategy();

        if (bs == null) {

            createBufferStrategy(3);

            return;
        }

        Graphics g = bs.getDrawGraphics();

        // Renderizar fondo mediante abstracción
        backgroundRenderer.render(
                g,
                getWidth(),
                getHeight(),
                this
        );

        // Renderizar jugador
        player.render(g);

        // Renderizar balas
        bullets.render(g);

        g.dispose();

        bs.show();
    }

    public static void main(String args[]) {

        Game game = new Game();

        game.setPreferredSize(
                new Dimension(WIDTH * SCALE, HEIGHT * SCALE)
        );

        game.setMaximumSize(
                new Dimension(WIDTH * SCALE, HEIGHT * SCALE)
        );

        game.setMinimumSize(
                new Dimension(WIDTH * SCALE, HEIGHT * SCALE)
        );

        JFrame frame = new JFrame(game.TITLE);

        frame.add(game);

        frame.pack();

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        frame.setResizable(false);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

        game.start();
    }
}