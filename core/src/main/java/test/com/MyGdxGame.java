package test.com;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import test.com.Screens.ScreenGame;
import test.com.Screens.ScreenMenu;

public class MyGdxGame extends Game {

    public static final int SCR_WIDTH = 1280;
    public static final int SCR_HEIGHT = 720;

    public SpriteBatch batch;
    public OrthographicCamera camera;

    public ScreenGame screenGame;
    public ScreenMenu screenMenu;


    @Override
    public void create() {
        batch = new SpriteBatch();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);


        screenGame = new ScreenGame(this);
        screenMenu = new ScreenMenu(this);


        setScreen(screenMenu);
    }

    @Override
    public void dispose() {
        screenGame.dispose();
        screenMenu.dispose();
        batch.dispose();
    }
}
