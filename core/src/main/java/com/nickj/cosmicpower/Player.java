package com.nickj.cosmicpower;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Player {
    private final Texture texture;
    private float x;
    private float y;
    private final float speed;

    private final float width;
    private final float height;

    private int health;
    private float invulnerabilityTimer;

    private float hitFlashTimer;

    public Player(Texture texture, float x, float y, float speed, float width, float height) {
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;

        this.health = 100;
        this.invulnerabilityTimer = 0f;

        this.hitFlashTimer = 0f;
    }

    public void update(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT) || Gdx.input.isKeyPressed(Input.Keys.A)) {
            x -= speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D)) {
            x += speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.UP) || Gdx.input.isKeyPressed(Input.Keys.W)) {
            y += speed * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN) || Gdx.input.isKeyPressed(Input.Keys.S)) {
            y -= speed * delta;
        }

        if (invulnerabilityTimer > 0f) {
            invulnerabilityTimer -= delta;
        }

        if (hitFlashTimer > 0f) {
            hitFlashTimer -= delta;
        }

        keepInsideScreen();
    }

    private void keepInsideScreen() {
        if (x < 0) x = 0;
        if (x + width > Gdx.graphics.getWidth()) x = Gdx.graphics.getWidth() - width;
        if (y < 0) y = 0;
        if (y + height > Gdx.graphics.getHeight()) y = Gdx.graphics.getHeight() - height;
    }

    public void render(SpriteBatch batch) {
        if (hitFlashTimer > 0f) {
            batch.setColor(1f, 0.4f, 0.4f, 1f);
        } else {
            batch.setColor(1f, 1f, 1f, 1f);
        }

        batch.draw(texture, x, y, width, height);
        batch.setColor(1f, 1f, 1f, 1f);
    }

    public void takeDamage(int amount) {
        if (invulnerabilityTimer > 0f) {
            return;
        }

        health -= amount;
        if (health < 0) {
            health = 0;
        }

        hitFlashTimer = 0.15f;

        invulnerabilityTimer = 0.5f;

        y -= 8f;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public boolean isInvulnerable() {
        return invulnerabilityTimer > 0f;
    }

    public float getHitboxX() {
        return x + width * 0.5f;
    }

    public float getHitboxY() {
        return y + height * 0.4f;
    }

    public float getHitboxWidth() {
        return width * 0.2f;
    }

    public float getHitboxHeight() {
        return height * 0.3f;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public int getHealth() {
        return health;
    }

    public boolean isHitFlashing() {
        return hitFlashTimer > 0f;
    }
}
