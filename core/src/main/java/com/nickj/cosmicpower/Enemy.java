package com.nickj.cosmicpower;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.Random;

public class Enemy {
    private final Texture texture;
    private final Random random = new Random();

    private float x;
    private float y;
    private float z;

    private final float maxDepth = 1000f;
    private final float speed = 220f;

    private final float baseWidth = 96f;
    private final float baseHeight = 96f;

    private final float minScale = 0.25f;
    private final float maxScale = 1.1f;

    private final float followStrength = 0.6f;

    public Enemy(Texture texture) {
        this.texture = texture;
        reset();
    }

    public void update(float delta, float targetX, float targetY) {
        z -= speed * delta;

        x += (targetX - x) * followStrength * delta;
        y += (targetY - y) * followStrength * delta;

        /*if (z <= 120f) {
            reset();
        }*/
    }

    public void render(SpriteBatch batch) {
        float drawWidth = getDrawWidth();
        float drawHeight = getDrawHeight();

        float drawX = getDrawX();
        float drawY = getDrawY();

        batch.draw(texture, drawX, drawY, drawWidth, drawHeight);
    }

    private float getScale() {
        float t = 1f - (z / maxDepth);
        return minScale + t * (maxScale - minScale);
    }

    public float getDrawWidth() {
        return baseWidth * getScale();
    }

    public float getDrawHeight() {
        return baseHeight * getScale();
    }

    public float getDrawX() {
        return x - getDrawWidth() / 2f;
    }

    public float getDrawY() {
        return y - getDrawHeight() / 2f;
    }

    public boolean isShootable() {
        return z <= 700f;
    }

    public boolean overlaps(Bullet bullet) {
        if (!isShootable()) {
            return false;
        }

        float enemyX = getDrawX();
        float enemyY = getDrawY();
        float enemyW = getDrawWidth();
        float enemyH = getDrawHeight();

        float bulletX = bullet.getX();
        float bulletY = bullet.getY();
        float bulletW = bullet.getWidth();
        float bulletH = bullet.getHeight();

        return bulletX < enemyX + enemyW &&
            bulletX + bulletW > enemyX &&
            bulletY < enemyY + enemyH &&
            bulletY + bulletH > enemyY;
    }

    public void reset() {
        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();

        x = 80f + random.nextFloat() * (screenWidth - 160f);
        y = screenHeight * 0.55f + random.nextFloat() * (screenHeight * 0.25f);
        z = maxDepth;
    }

    public boolean overlapsPlayer(Player player) {
        float enemyX = getDrawX();
        float enemyY = getDrawY();
        float enemyW = getDrawWidth();
        float enemyH = getDrawHeight();

        float playerX = player.getHitboxX();
        float playerY = player.getHitboxY();
        float playerW = player.getHitboxWidth();
        float playerH = player.getHitboxHeight();

        return enemyX < playerX + playerW &&
            enemyX + enemyW > playerX &&
            enemyY < playerY + playerH &&
            enemyY + enemyH > playerY;
    }

    public boolean hasPassedPlayer() {
        return z <= 0f;
    }

    public float getCenterX() {
        return getDrawX() + getDrawWidth() / 2f;
    }

    public float getBottomY() {
        return getDrawY();
    }
}
