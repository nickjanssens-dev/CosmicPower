package com.nickj.cosmicpower;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Bullet {
    private final Texture texture;
    private float x;
    private float y;
    private final float speed;

    private final float width;
    private final float height;
    private boolean active;

    public Bullet(Texture texture, float x, float y, float speed, float width, float height) {
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
        this.active = true;
    }

    public void update(float delta) {
        y += speed * delta;

        if (y > 800) {
            active = false;
        }
    }

    public void render(SpriteBatch batch) {
        batch.draw(texture, x, y, width, height);
    }

    public boolean isActive() {
        return active;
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

    public void deactivate() {
        active = false;
    }
}
