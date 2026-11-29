package ru.samsung.gamestudio.screens;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenRestart implements Screen {

    MyGdxGame game;
    MovingBackground background;
    PointCounter pointCounter;
    TextButton buttonRestart;
    TextButton buttonMenu;

    int gamePoints;
    final Vector3 tmpTouch = new Vector3();

    public ScreenRestart(MyGdxGame game) {
        this.game = game;

        int bw = 420, bh = 130;
        pointCounter  = new PointCounter(SCR_WIDTH / 2, SCR_HEIGHT - 240, game.fontLarge);
        buttonRestart = new TextButton(SCR_WIDTH / 2, SCR_HEIGHT / 2 - 80,  "Restart", bw, bh, game.fontMedium);
        buttonMenu    = new TextButton(SCR_WIDTH / 2, SCR_HEIGHT / 2 - 260, "Menu",    bw, bh, game.fontMedium);
        background    = new MovingBackground("backgrounds/restart_bg.png");
    }

    public void setPoints(int points) { this.gamePoints = points; }

    @Override
    public void show() { }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            tmpTouch.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            game.camera.unproject(tmpTouch);

            if (buttonRestart.isHit((int) tmpTouch.x, (int) tmpTouch.y)) {
                game.setScreen(game.screenGame);
            }
            if (buttonMenu.isHit((int) tmpTouch.x, (int) tmpTouch.y)) {
                game.setScreen(game.screenMenu);
            }
        }

        background.move(delta);

        ScreenUtils.clear(0.53f, 0.81f, 0.92f, 1f);
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);
        game.batch.begin();

        background.draw(game.batch);
        buttonRestart.draw(game.batch);
        buttonMenu.draw(game.batch);
        pointCounter.draw(game.batch, gamePoints);

        game.batch.end();
    }

    @Override public void resize(int width, int height) { }
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }

    @Override
    public void dispose() {
        background.dispose();
        buttonRestart.dispose();
        buttonMenu.dispose();
        pointCounter.dispose();
    }
}