package test.com.Screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import test.com.MyGdxGame;
import test.com.components.MovingBackground;
import test.com.components.TextButton;

public class ScreenMenu implements Screen {

    MyGdxGame myGdxGame;
    MovingBackground background;

    TextButton buttonStart;
    TextButton buttonExit;
    Vector3 touchPoint;

    public ScreenMenu(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        background = new MovingBackground("menu_bg.png");


        buttonStart = new TextButton(410, 420, "Start");
        buttonExit = new TextButton(410, 200, "Exit");

        touchPoint = new Vector3();
    }

    @Override
    public void show() {}

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);


        if (Gdx.input.justTouched()) {
            touchPoint.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            myGdxGame.camera.unproject(touchPoint);

            if (buttonStart.isHit((int)touchPoint.x, (int)touchPoint.y)) {
                myGdxGame.screenGame = new ScreenGame(myGdxGame);
                myGdxGame.setScreen(myGdxGame.screenGame);
            }

            if (buttonExit.isHit((int)touchPoint.x, (int)touchPoint.y)) {
                Gdx.app.exit();
            }
        }

        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        buttonStart.draw(myGdxGame.batch);
        buttonExit.draw(myGdxGame.batch);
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
        buttonStart.dispose();
        buttonExit.dispose();
    }
}
