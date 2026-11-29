package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class HealthBar {

    Texture heartFull;
    Texture heartEmpty;

    int x, y;
    int size = 56, gap = 14;
    int maxHp;

    static final Color COLOR_FULL  = new Color(0.90f, 0.15f, 0.20f, 1f); // красный
    static final Color COLOR_EMPTY = new Color(0.30f, 0.30f, 0.30f, 0.85f); // серый

    public HealthBar(int x, int y, int maxHp) {
        this.x = x;
        this.y = y;
        this.maxHp = maxHp;

        heartFull  = createHeartTexture(size, COLOR_FULL);
        heartEmpty = createHeartTexture(size, COLOR_EMPTY);
    }

    public void draw(Batch batch, int hp) {
        for (int i = 0; i < maxHp; i++) {
            Texture t = (i < hp) ? heartFull : heartEmpty;
            batch.draw(t, x + i * (size + gap), y, size, size);
        }
    }

    public void dispose() {
        heartFull.dispose();
        heartEmpty.dispose();
    }

    /** Рисует сердце через классическую кривую (x²+y²−1)³ − x²·y³ ≤ 0. */
    private static Texture createHeartTexture(int size, Color color) {
        Pixmap pm = new Pixmap(size, size, Pixmap.Format.RGBA8888);
        pm.setColor(color);

        float cx = size / 2f;
        float cy = size / 2f;
        float scale = size / 2.5f;
        float yShift = 0.13f; // центрирование по вертикали

        for (int py = 0; py < size; py++) {
            for (int px = 0; px < size; px++) {
                float x = (px - cx) * (1f / scale);
                float y = (cy - py) * (1f / scale) + yShift;
                float t = x * x + y * y - 1f;
                if (t * t * t - x * x * y * y * y <= 0f) {
                    pm.drawPixel(px, py);
                }
            }
        }

        Texture tex = new Texture(pm);
        pm.dispose();
        return tex;
    }
}