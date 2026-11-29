package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;

import java.util.Random;

public class Tube {

    Texture textureUpperTube;
    Texture textureDownTube;
    Random random;

    float x;
    int gapY;
    int distanceBetweenTubes;
    boolean isPointReceived;

    float speed = 380f;          // пиксели в секунду (до умножения на worldSpeedMultiplier)
    final int width  = 180;
    final int height = 900;
    int gapHeight = 620;         // увеличенный «захват»
    int padding   = 140;

    // Переиспользуемые объекты для проверки коллизий (без new в каждом кадре)
    private final Rectangle topRect    = new Rectangle();
    private final Rectangle bottomRect = new Rectangle();
    private final Circle birdCircle    = new Circle();

    // Защита от повторного урона об одну и ту же трубу
    private boolean birdInside = false;

    public Tube(int tubeCount, int tubeIdx, Texture upper, Texture down, Random random) {
        this.textureUpperTube = upper;
        this.textureDownTube  = down;
        this.random = random;
        this.distanceBetweenTubes = (SCR_WIDTH + width) / Math.max(1, tubeCount - 1);
        reset(tubeIdx);
    }

    /** Возвращает трубу в стартовое состояние (используется в ScreenGame.show()). */
    public void reset(int tubeIdx) {
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;
        gapY = randomGapY();
        isPointReceived = false;
        birdInside = false;
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2f, width, height);
        batch.draw(textureDownTube,  x, gapY - gapHeight / 2f - height, width, height);
    }

    /** delta уже масштабирована в ScreenGame на worldSpeedMultiplier. */
    public void move(float delta) {
        x -= speed * delta;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = randomGapY();
            birdInside = false;
        }
    }

    /**
     * Точная проверка: круг вокруг центра птицы против двух прямоугольников труб.
     * Повторный урон об ту же трубу не наносится, пока птица не выйдет из неё.
     */
    public boolean isHit(Bird bird) {
        topRect.set(x, gapY + gapHeight / 2f, width, height);
        bottomRect.set(x, gapY - gapHeight / 2f - height, width, height);

        float radius = Math.min(bird.width, bird.height) * 0.35f;
        birdCircle.set(
                bird.x + bird.width / 2f,
                bird.y + bird.height / 2f,
                radius
        );

        boolean overlaps = Intersector.overlaps(birdCircle, topRect)
                || Intersector.overlaps(birdCircle, bottomRect);

        if (!overlaps) {
            birdInside = false; // вышли — можно снова получать урон
            return false;
        }
        if (birdInside) return false; // уже были внутри, не бьём повторно
        birdInside = true;
        return true;
    }

    public boolean needAddPoint(Bird bird) {
        return !isPointReceived && bird.x > x + width;
    }

    public void setPointReceived() { isPointReceived = true; }

    /** Текстуры общие (создаются в ScreenGame) — здесь ничего не освобождаем. */
    public void dispose() { /* no-op */ }

    private int randomGapY() {
        int min = gapHeight / 2 + padding;
        int max = SCR_HEIGHT - (gapHeight / 2 + padding);
        if (max <= min) return SCR_HEIGHT / 2; // защита от некорректных размеров
        return min + random.nextInt(max - min);
    }
}