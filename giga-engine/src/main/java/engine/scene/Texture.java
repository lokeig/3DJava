package engine.scene;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL13.*;
import static org.lwjgl.opengl.GL30.*;

import java.nio.ByteBuffer;

public class Texture {

    private final int id;

    public Texture(String path) {
        Image image = ImageLoader.load(path);

        id = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, id);

        int width = image.width();
        int height = image.height();
        ByteBuffer pixels = image.pixels();

        glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, width, height, 0, GL_RGBA, GL_UNSIGNED_BYTE, pixels);
        glGenerateMipmap(GL_TEXTURE_2D);

        image.close();
    }

    public void bind(int value) {
        glActiveTexture(GL_TEXTURE0 + value);
        glBindTexture(GL_TEXTURE_2D, id);
    }

    public int id() {
        return id;
    }
}
