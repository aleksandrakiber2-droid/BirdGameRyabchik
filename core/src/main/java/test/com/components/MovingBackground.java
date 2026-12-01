package test.com.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import test.com.MyGdxGame;

public class MovingBackground {
    Texture texture;
    int textureX, textureX2;
    int speed = 2;

    public MovingBackground(String pathToTexture) {
        textureX = 0;
        textureX2 = MyGdxGame.SCR_WIDTH;
        texture = new Texture(pathToTexture);
    }

    public void draw(Batch batch) {
        batch.draw(texture, textureX, 0, MyGdxGame.SCR_WIDTH, MyGdxGame.SCR_HEIGHT);
        batch.draw(texture, textureX2, 0, MyGdxGame.SCR_WIDTH, MyGdxGame.SCR_HEIGHT);
    }

    public void move() {
        textureX -= speed;
        textureX2 -= speed;

        if (textureX <= -MyGdxGame.SCR_WIDTH) {
            textureX = MyGdxGame.SCR_WIDTH;
        }
        if (textureX2 <= -MyGdxGame.SCR_WIDTH) {
            textureX2 = MyGdxGame.SCR_WIDTH;
        }
    }

    public void dispose() {
        texture.dispose();
    }
}
