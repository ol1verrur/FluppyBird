package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public class TextButton {

    String text;
    Texture texture;
    BitmapFont font;

    int x, y; // x — левый край
    int buttonWidth, buttonHeight;
    int textX, textY;

    public TextButton(int centerX, int y, String text,
                      int buttonWidth, int buttonHeight, BitmapFont font) {
        this.text = text;
        this.font = font;
        this.buttonWidth  = buttonWidth;
        this.buttonHeight = buttonHeight;
        this.x = centerX - buttonWidth / 2;
        this.y = y;

        texture = new Texture("button_bg.png");

        GlyphLayout gl = new GlyphLayout(font, text);
        textX = (int) (x + (buttonWidth  - gl.width)  / 2f);
        textY = (int) (y + (buttonHeight + gl.height) / 2f);
    }

    public boolean isHit(int tx, int ty) {
        return tx >= x && tx <= x + buttonWidth
                && ty >= y && ty <= y + buttonHeight;
    }

    public void draw(Batch batch) {
        batch.draw(texture, x, y, buttonWidth, buttonHeight);
        font.draw(batch, text, textX, textY);
    }

    public void dispose() { texture.dispose(); }
}