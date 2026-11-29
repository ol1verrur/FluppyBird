package ru.samsung.gamestudio;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;

import ru.samsung.gamestudio.screens.ScreenGame;
import ru.samsung.gamestudio.screens.ScreenMenu;
import ru.samsung.gamestudio.screens.ScreenRestart;

public class MyGdxGame extends Game {

    public SpriteBatch batch;
    public OrthographicCamera camera;

    public static final int SCR_WIDTH  = 1920;
    public static final int SCR_HEIGHT = 1080;

    public ScreenGame screenGame;
    public ScreenMenu screenMenu;
    public ScreenRestart screenRestart;

    public BitmapFont fontSmall;
    public BitmapFont fontMedium;
    public BitmapFont fontLarge;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

        fontSmall  = createFont(32);
        fontMedium = createFont(56);
        fontLarge  = createFont(96);

        screenGame    = new ScreenGame(this);
        screenMenu    = new ScreenMenu(this);
        screenRestart = new ScreenRestart(this);

        setScreen(screenMenu);
    }

    /** Красиво, если есть ttf. Если нет — fallback на дефолтный BitmapFont. */
    private BitmapFont createFont(int size) {
        FileHandle ttf = Gdx.files.internal("fonts/Roboto-Bold.ttf");
        if (ttf.exists()) {
            FreeTypeFontGenerator gen = new FreeTypeFontGenerator(ttf);
            FreeTypeFontParameter p = new FreeTypeFontParameter();
            p.size = size;
            p.color = Color.WHITE;
            p.borderWidth = Math.max(2, size / 14f);
            p.borderColor = new Color(0, 0, 0, 0.85f);
            p.shadowOffsetX = Math.max(2, size / 20);
            p.shadowOffsetY = Math.max(2, size / 20);
            p.shadowColor = new Color(0, 0, 0, 0.55f);
            BitmapFont f = gen.generateFont(p);
            gen.dispose();
            return f;
        }
        BitmapFont f = new BitmapFont();
        f.getData().setScale(size / 15f);
        f.setColor(Color.WHITE);
        return f;
    }

    @Override
    public void dispose() {
        if (screenGame    != null) screenGame.dispose();
        if (screenMenu    != null) screenMenu.dispose();
        if (screenRestart != null) screenRestart.dispose();
        fontSmall.dispose();
        fontMedium.dispose();
        fontLarge.dispose();
        batch.dispose();
    }
}