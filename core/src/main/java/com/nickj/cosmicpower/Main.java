package com.nickj.cosmicpower;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.Input;
import java.util.ArrayList;
import java.util.Iterator;

public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture playerTexture;
    private Player player;
    private ShapeRenderer shapeRenderer;
    private Starfield starfield;
    private Texture enemyTexture;
    private Enemy enemy;
    private Texture bulletTexture;
    private ArrayList<Bullet> bullets;
    private float shootCooldown;

    @Override
    public void create() {
        batch = new SpriteBatch();
        playerTexture = new Texture("CosmicPowerPlayer.png");
        shapeRenderer = new ShapeRenderer();
        starfield = new Starfield(150);
        enemyTexture = new Texture("CosmicPowerEnemyOne.png");
        enemy = new Enemy(enemyTexture);
        bulletTexture = new Texture("CosmicPowerBulletStyleOne.png");
        bullets = new ArrayList<>();
        shootCooldown = 0f;

        float playerWidth = 96f;
        float playerHeight = 128f;

        player = new Player(
            playerTexture,
            Gdx.graphics.getWidth() / 2f - playerWidth / 2f,
            50f,
            300f,
            playerWidth,
            playerHeight
        );
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        shootCooldown -= delta;

        starfield.update(delta);
        player.update(delta);
        enemy.update(delta);

        if (Gdx.input.isKeyPressed(Input.Keys.SPACE) && shootCooldown <= 0f) {
            float bulletWidth = 12f;
            float bulletHeight = 28f;

            float bulletX = player.getX() + player.getWidth() / 2f - bulletWidth / 2f;
            float bulletY = player.getY() + player.getHeight();

            bullets.add(new Bullet(bulletTexture, bulletX, bulletY, 500f, bulletWidth, bulletHeight));
            shootCooldown = 0.2f;
        }

        Iterator<Bullet> iterator = bullets.iterator();
        while (iterator.hasNext()) {
            Bullet bullet = iterator.next();
            bullet.update(delta);

            if (!bullet.isActive()) {
                iterator.remove();
            }
        }

        Gdx.gl.glClearColor(0.02f, 0.02f, 0.08f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        starfield.render(shapeRenderer);

        batch.begin();
        enemy.render(batch);

        for (Bullet bullet : bullets) {
            bullet.render(batch);
        }

        player.render(batch);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        playerTexture.dispose();
        enemyTexture.dispose();
        bulletTexture.dispose();
    }
}

