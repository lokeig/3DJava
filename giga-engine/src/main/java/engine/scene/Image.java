package engine.scene;

import java.nio.ByteBuffer;

import org.lwjgl.stb.STBImage;

public class Image {

    private final ByteBuffer pixels;
    private final int width;
    private final int height;

    public Image(ByteBuffer pixels, int width, int height) {
        this.pixels = pixels;
        this.width = width;
        this.height = height;
    }

    public ByteBuffer pixels() {
        return pixels;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public void close() {
        STBImage.stbi_image_free(pixels);
    }
}