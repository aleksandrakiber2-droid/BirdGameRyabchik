package test.com.Screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import test.com.MyGdxGame;
import test.com.components.MovingBackground;
import test.com.components.TextButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ScreenRestart implements Screen {

    MyGdxGame myGdxGame;
    MovingBackground background;
    TextButton buttonRestart;
    TextButton buttonMenu;
    Vector3 touchPoint;

    int currentPoints;
    BitmapFont font;
    Preferences prefs;
    List<Integer> topScores;

    public ScreenRestart(MyGdxGame myGdxGame, int points) {
        this.myGdxGame = myGdxGame;
        this.currentPoints = points;

        background = new MovingBackground("game_night.png");
        buttonRestart = new TextButton(700, 350, "Restart");
        buttonMenu = new TextButton(700, 100, "Menu");
        touchPoint = new Vector3();

        font = new BitmapFont();
        font.getData().setScale(3f);
        font.setColor(Color.WHITE);

        prefs = Gdx.app.getPreferences("FlappyBirdScores");
        topScores = loadScores();
        addScoreToList(currentPoints);
    }

    private List<Integer> loadScores() {
        List<Integer> scores = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            scores.add(prefs.getInteger("score_" + i, 0));
        }
        return scores;
    }

    private void addScoreToList(int newScore) {
        topScores.add(newScore);
        Collections.sort(topScores, Collections.reverseOrder());

        while (topScores.size() > 5) {
            topScores.remove(5);
        }

        for (int i = 0; i < topScores.size(); i++) {
            prefs.putInteger("score_" + i, topScores.get(i));
        }
        prefs.flush();
    }

    @Override
    public void show() {}

    @Override
    public void render(float delta) {
        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        if (Gdx.input.justTouched()) {
            touchPoint.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            myGdxGame.camera.unproject(touchPoint);

            if (touchPoint.x >= buttonRestart.x && touchPoint.x <= buttonRestart.x + buttonRestart.buttonWidth &&
                touchPoint.y >= buttonRestart.y && touchPoint.y <= buttonRestart.y + buttonRestart.buttonHeight) {
                myGdxGame.screenGame = new ScreenGame(myGdxGame);
                myGdxGame.setScreen(myGdxGame.screenGame);
            }

            if (touchPoint.x >= buttonMenu.x && touchPoint.x <= buttonMenu.x + buttonMenu.buttonWidth &&
                touchPoint.y >= buttonMenu.y && touchPoint.y <= buttonMenu.y + buttonMenu.buttonHeight) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
            }
        }

        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        buttonRestart.draw(myGdxGame.batch);
        buttonMenu.draw(myGdxGame.batch);

        font.draw(myGdxGame.batch, "Your Score: " + currentPoints, 150, 600);
        font.draw(myGdxGame.batch, "TOP 5:", 150, 520);

        for (int i = 0; i < topScores.size(); i++) {
            if (topScores.get(i) > 0) {
                String text = (i + 1) + ". " + topScores.get(i);
                font.draw(myGdxGame.batch, text, 150, 460 - (i * 40));
            }
        }

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {}
    @Override
    public void pause() {}
    @Override
    public void resume() {}
    @Override
    public void hide() {}

    @Override
    public void dispose() {
        background.dispose();
        buttonRestart.dispose();
        buttonMenu.dispose();
        font.dispose();
    }
}
