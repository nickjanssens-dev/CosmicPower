package com.nickj.cosmicpower;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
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
    private BitmapFont font;
    private int score;
    private Texture enemyBulletTexture;
    private ArrayList<EnemyBullet> enemyBullets;
    private float enemyShootCooldown;
    private boolean gameOver;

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
        font = new BitmapFont();
        score = 0;
        enemyBulletTexture = new Texture("CosmicPowerBulletEnemyStyleOne.png");
        enemyBullets = new ArrayList<>();
        enemyShootCooldown = 0f;
        gameOver = false;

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

        Gdx.gl.glClearColor(0.02f, 0.02f, 0.08f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (!gameOver) {
            shootCooldown -= delta;
            enemyShootCooldown -= delta;

            starfield.update(delta);
            player.update(delta);

            float playerCenterX = player.getX() + player.getWidth() / 2f;
            float playerCenterY = player.getY() + player.getHeight() / 2f;

            enemy.update(delta, playerCenterX, playerCenterY);

            if (enemy.overlapsPlayer(player)) {
                player.takeDamage(10);
                enemy.reset();
            } else if (enemy.hasPassedPlayer()) {
                enemy.reset();
            }

            if (enemy.isShootable() && enemyShootCooldown <= 0f) {
                float bulletWidth = 14f;
                float bulletHeight = 36f;

                float bulletX = enemy.getCenterX() - bulletWidth / 2f;
                float bulletY = enemy.getBottomY() - bulletHeight;

                enemyBullets.add(new EnemyBullet(enemyBulletTexture, bulletX, bulletY, 350f, bulletWidth, bulletHeight));
                enemyShootCooldown = 1.2f;
            }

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

                if (enemy.overlaps(bullet)) {
                    bullet.deactivate();
                    enemy.reset();
                    score++;
                }

                if (!bullet.isActive()) {
                    iterator.remove();
                }
            }

            Iterator<EnemyBullet> enemyBulletIterator = enemyBullets.iterator();
            while (enemyBulletIterator.hasNext()) {
                EnemyBullet enemyBullet = enemyBulletIterator.next();
                enemyBullet.update(delta);

                if (enemyBullet.overlapsPlayer(player)) {
                    player.takeDamage(5);
                    enemyBullet.deactivate();
                }

                if (!enemyBullet.isActive()) {
                    enemyBulletIterator.remove();
                }
            }

            if (!player.isAlive()) {
                gameOver = true;
            }
        } else {
            if (Gdx.input.isKeyJustPressed(Input.Keys.R)) {
                restartGame();
            }
        }

        starfield.render(shapeRenderer);

        batch.begin();

        enemy.render(batch);

        for (Bullet bullet : bullets) {
            bullet.render(batch);
        }

        for (EnemyBullet enemyBullet : enemyBullets) {
            enemyBullet.render(batch);
        }

        player.render(batch);

        font.draw(batch, "Score: " + score, 20, Gdx.graphics.getHeight() - 20);
        font.draw(batch, "Health: " + player.getHealth(), 20, Gdx.graphics.getHeight() - 60);

        if (gameOver) {
            font.getData().setScale(3f);
            font.draw(batch, "GAME OVER", Gdx.graphics.getWidth() / 2f - 140f, Gdx.graphics.getHeight() / 2f + 60f);

            font.getData().setScale(2f);
            font.draw(batch, "Final Score: " + score, Gdx.graphics.getWidth() / 2f - 110f, Gdx.graphics.getHeight() / 2f);
            font.draw(batch, "Press R to Restart", Gdx.graphics.getWidth() / 2f - 130f, Gdx.graphics.getHeight() / 2f - 60f);

            font.getData().setScale(2f);
        }

        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        playerTexture.dispose();
        enemyTexture.dispose();
        bulletTexture.dispose();
        font.dispose();
        enemyBulletTexture.dispose();
    }

    private void restartGame() {
        score = 0;
        gameOver = false;

        bullets.clear();
        enemyBullets.clear();

        player = new Player(
            playerTexture,
            Gdx.graphics.getWidth() / 2f - 96f / 2f,
            50f,
            300f,
            96f,
            96f
        );

        enemy.reset();

        shootCooldown = 0f;
        enemyShootCooldown = 0f;
    }
}

