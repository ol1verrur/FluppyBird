package ru.samsung.gamestudio.screens;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.Random;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.characters.Bird;
import ru.samsung.gamestudio.characters.Tube;
import ru.samsung.gamestudio.components.HealthBar;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.PointCounter;

public class ScreenGame implements Screen {

    MyGdxGame game;

    Bird bird;
    PointCounter pointCounter;
    MovingBackground background;
    HealthBar healthBar;

    int tubeCount = 4;
    Tube[] tubes;
    Texture upperTubeTex, downTubeTex;
    Random random = new Random();

    int gamePoints;
    int hp;
    static final int MAX_HP = 3;
    boolean isGameOver;

    // управление скоростью мира
    float worldSpeedMultiplier = 1f;
    static final float SLOWDOWN_FACTOR = 0.15f; // до какой скорости замедляемся
    static final float RECOVERY_SPEED  = 1.2f;  // как быстро возвращаемся к 1

    public ScreenGame(MyGdxGame game) {
        this.game = game;

        upperTubeTex = new Texture("tubes/tube_flipped.png");
        downTubeTex  = new Texture("tubes/tube.png");

        background   = new MovingBackground("backgrounds/game_bg.png");
        bird         = new Bird(160, SCR_HEIGHT / 2, 140, 110);
        pointCounter = new PointCounter(SCR_WIDTH / 2, SCR_HEIGHT - 80, game.fontLarge);
        healthBar    = new HealthBar(40, SCR_HEIGHT - 100, MAX_HP);

        initTubes();
    }

    @Override
    public void show() {
        gamePoints = 0;
        hp = MAX_HP;
        isGameOver = false;
        worldSpeedMultiplier = 1f;
        bird.reset(SCR_HEIGHT / 2f);
        for (int i = 0; i < tubeCount; i++) tubes[i].reset(i);
    }

    @Override
    public void render(float delta) {
        if (isGameOver) {
            game.screenRestart.setPoints(gamePoints);
            game.setScreen(game.screenRestart);
            return;
        }

        if (Gdx.input.justTouched()) bird.onClick();

        // плавное восстановление скорости мира после замедления
        if (worldSpeedMultiplier < 1f) {
            worldSpeedMultiplier = MathUtils.lerp(worldSpeedMultiplier, 1f, delta * RECOVERY_SPEED);
            if (worldSpeedMultiplier > 0.99f) worldSpeedMultiplier = 1f;
        }

        // трубы и фон двигаются с учётом множителя
        background.move(delta * worldSpeedMultiplier);
        bird.update(delta); // птица двигается только по Y

        if (!bird.isInField()) isGameOver = true;

        for (Tube tube : tubes) {
            tube.move(delta * worldSpeedMultiplier);

            if (tube.isHit(bird) && bird.canTakeDamage()) {
                hp--;
                bird.takeDamage();                       // мигание + подскок по Y
                worldSpeedMultiplier = SLOWDOWN_FACTOR;  // мир резко замедляется
                if (hp <= 0) isGameOver = true;
            } else if (tube.needAddPoint(bird)) {
                gamePoints++;
                tube.setPointReceived();
            }
        }

        ScreenUtils.clear(0.53f, 0.81f, 0.92f, 1f);
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);
        game.batch.begin();

        background.draw(game.batch);
        for (Tube tube : tubes) tube.draw(game.batch);
        bird.draw(game.batch);
        pointCounter.draw(game.batch, gamePoints);
        healthBar.draw(game.batch, hp);

        game.batch.end();
    }

    @Override public void resize(int width, int height) { }
    @Override public void pause() { }
    @Override public void resume() { }
    @Override public void hide() { }

    @Override
    public void dispose() {
        bird.dispose();
        background.dispose();
        pointCounter.dispose();
        healthBar.dispose();
        upperTubeTex.dispose();
        downTubeTex.dispose();
    }

    private void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i, upperTubeTex, downTubeTex, random);
        }
    }
}