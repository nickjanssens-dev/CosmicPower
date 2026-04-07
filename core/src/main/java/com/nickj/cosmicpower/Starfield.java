package com.nickj.cosmicpower;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import java.util.Random;

public class Starfield {
    private static class Star {
        float x, y, z;
    }

    private final Star[] stars;
    private final Random random = new Random();

    private final float maxDepth = 500f;

    public Starfield(int count) {
        stars = new Star[count];

        for (int i = 0; i < count; i++) {
            stars[i] = new Star();
            resetStar(stars[i]);
        }
    }

    public void resetStar(Star star) {
        star.x = random.nextFloat() * Gdx.graphics.getWidth();
        star.y = random.nextFloat() * Gdx.graphics.getHeight();
        star.z = random.nextFloat() * maxDepth;
    }

    public void update(float delta) {
        for (Star star : stars) {
            star.z -= 200f * delta;

            if (star.z <= 0) {
                resetStar(star);
                star.z = maxDepth;
            }
        }
    }

    public void render(ShapeRenderer renderer) {
        renderer.begin(ShapeRenderer.ShapeType.Filled);

        for (Star star : stars) {
            float scale = (maxDepth - star.z) / maxDepth;
            float size = 2f + 4f * scale;

            renderer.circle(star.x, star.y, size);
        }

        renderer.end();
    }
}
