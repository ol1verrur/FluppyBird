package ru.samsung.gamestudio.screens;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenMenu implements Screen {

    MyGdxGame game;
    MovingBackground background;
    TextButton buttonStart;
    TextButton buttonExit;

    final Vector3 tmpTouch = new Vector3();

    public ScreenMenu(MyGdxGame game) {
        this.game = game;

        int bw = 420, bh = 130;
        buttonStart = new TextButton(SCR_WIDTH / 2, SCR_HEIGHT / 2 + 40,  "Start", bw, bh, game.fontMedium);
        buttonExit  = new TextButton(SCR_WIDTH / 2, SCR_HEIGHT / 2 - 220, "Exit",  bw, bh, game.fontMedium);
        background  = new MovingBackground("backgrounds/restart_bg.png");
    }

    @Override
    public void show() { }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            tmpTouch.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            game.camera.unproject(tmpTouch);

            if (buttonStart.isHit((int) tmpTouch.x, (int) tmpTouch.y)) {
                game.setScreen(game.screenGame);
            }
            if (buttonExit.isHit((int) tmpTouch.x, (int) tmpTouch.y)) {
                Gdx.app.exit();
            }
        }

        background.move(delta);

        ScreenUtils.clear(0.53f, 0.81f, 0.92f, 1f);
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);
        game.batch.begin();

        background.draw(game.batch);
        buttonStart.draw(game.batch);
        buttonExit.draw(game.batch);

        game.batch.end();
    }

    @Override public void resize(int width, int height) { }
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }

    @Override
    public void dispose() {
        background.dispose();
        buttonStart.dispose();
        buttonExit.dispose();
    }
}