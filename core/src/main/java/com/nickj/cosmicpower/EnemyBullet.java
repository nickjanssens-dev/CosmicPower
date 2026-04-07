package com.nickj.cosmicpower;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class EnemyBullet {
    private final Texture texture;
    private float x;
    private float y;
    private final float speed;
    private final float width;
    private final float height;
    private boolean active;

    public EnemyBullet(Texture texture, float x, float y, float speed, float width, float height) {
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
        this.active = true;
    }

    public void update(float delta) {
        y -= speed * delta;

        if (y + height < 0) {
            active = false;
        }
    }

    public void render(SpriteBatch batch) {
        batch.draw(texture, x, y, width, height);
    }

    public boolean overlapsPlayer(Player player) {
        float bulletX = x;
        float bulletY = y;
        float bulletW = width;
        float bulletH = height;

        float playerX = player.getHitboxX();
        float playerY = player.getHitboxY();
        float playerW = player.getHitboxWidth();
        float playerH = player.getHitboxHeight();

        return bulletX < playerX + playerW &&
            bulletX + bulletW > playerX &&
            bulletY < playerY + playerH &&
            bulletY + bulletH > playerY;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        active = false;
    }
}
