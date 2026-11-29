package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.MathUtils;

public class Bird {

    float x, y;
    float velocityY;
    float invulnTimer;

    int width, height;
    int frameCounter;
    Texture[] framesArray;

    // обычная физика
    static final float GRAVITY      = -1600f;
    static final float JUMP_IMPULSE =  620f;
    static final float MAX_FALL     = -1100f;

    // физика во время неуязвимости (после удара)
    static final float INVULN_GRAVITY_SCALE  = 0.30f;  // гравитация в 3.3 раза слабее
    static final float INVULN_MAX_FALL_SCALE = 0.35f;  // и падение медленнее
    static final float INVULN_TIME           = 1.5f;
    static final float DAMAGE_BOOST_Y        = 350f;   // подскок при ударе

    static final int FRAME_DURATION = 6;

    public Bird(int x, int y, int width, int height) {
        this.x = x; this.y = y;
        this.width = width; this.height = height;
        frameCounter = 0;

        framesArray = new Texture[]{
                new Texture("birdTiles/bird0.png"),
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/bird2.png"),
                new Texture("birdTiles/bird1.png"),
        };
    }

    public void reset(float startY) {
        y = startY;
        velocityY = 0;
        invulnTimer = 0;
        frameCounter = 0;
    }

    /** ВАЖНО: клик работает и во время неуязвимости — игрок должен спасать птицу. */
    public void onClick() {
        velocityY = JUMP_IMPULSE;
    }

    public void update(float delta) {
        boolean invuln = invulnTimer > 0;

        float gravity = invuln ? GRAVITY * INVULN_GRAVITY_SCALE : GRAVITY;
        velocityY += gravity * delta;

        float maxFall = invuln ? MAX_FALL * INVULN_MAX_FALL_SCALE : MAX_FALL;
        if (velocityY < maxFall) velocityY = maxFall;

        y += velocityY * delta;

        if (invuln) invulnTimer -= delta;

        if (frameCounter++ >= framesArray.length * FRAME_DURATION - 1) frameCounter = 0;
    }

    public boolean canTakeDamage() {
        return invulnTimer <= 0;
    }

    public void takeDamage() {
        invulnTimer = INVULN_TIME;
        velocityY   = Math.max(velocityY, DAMAGE_BOOST_Y); // подбрасываем вверх
    }

    public boolean isVisible() {
        if (invulnTimer <= 0) return true;
        return ((int)(invulnTimer * 15f)) % 2 == 0;
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;
        return true;
    }

    public void draw(Batch batch) {
        if (!isVisible()) return;

        Texture tex = framesArray[frameCounter / FRAME_DURATION];
        float rotation = MathUtils.clamp(velocityY / 12f, -30f, 30f);
        float ox = width / 2f;
        float oy = height / 2f;

        // тень
        batch.setColor(0, 0, 0, 0.25f);
        batch.draw(tex, x + 8, y - 8, ox, oy, width, height, 1, 1, rotation,
                0, 0, tex.getWidth(), tex.getHeight(), false, false);
        batch.setColor(1, 1, 1, 1);

        // птица
        batch.draw(tex, x, y, ox, oy, width, height, 1, 1, rotation,
                0, 0, tex.getWidth(), tex.getHeight(), false, false);
    }

    public void dispose() {
        for (Texture t : framesArray) t.dispose();
    }
}