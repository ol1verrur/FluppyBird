package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public class PointCounter {

    int x, y; // x — центр по горизонтали, y — базовая линия
    BitmapFont font;
    GlyphLayout layout = new GlyphLayout();

    public PointCounter(int centerX, int baselineY, BitmapFont font) {
        this.x = centerX;
        this.y = baselineY;
        this.font = font;
    }

    public void draw(Batch batch, int points) {
        layout.setText(font, String.valueOf(points));
        font.draw(batch, layout, x - layout.width / 2f, y);
    }

    /** Шрифт общий (из MyGdxGame) — dispose не нужен. */
    public void dispose() { }
}