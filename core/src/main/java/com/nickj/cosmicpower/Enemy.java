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

    private final float baseWidth = 64f;
    private final float baseHeight = 64f;

    private final float minScale = 0.25f;
    private final float maxScale = 1.1f;

    public Enemy(Texture texture) {
        this.texture = texture;
        reset();
    }

    public void update(float delta) {
        z -= speed * delta;

        if (z <= 120f) {
            reset();
        }
    }

    public void render(SpriteBatch batch) {
        float scale = getScale();

        float drawWidth = baseWidth * scale;
        float drawHeight = baseHeight * scale;

        float drawX = x - drawWidth / 2f;
        float drawY = y - drawHeight / 2f;

        batch.draw(texture, drawX, drawY, drawWidth, drawHeight);
    }

    private float getScale() {
        float t = 1f - (z / maxDepth);
        return minScale + t * (maxScale - minScale);
    }

    public void reset() {
        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();

        x = 80f + random.nextFloat() * (screenWidth - 160f);
        y = 250f + random.nextFloat() * (screenHeight - 320f);
        z = maxDepth;
    }
}
