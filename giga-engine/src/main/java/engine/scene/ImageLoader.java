package engine.scene;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

import org.lwjgl.stb.STBImage;

public class ImageLoader {

    public static Image load(String path) {
        try (InputStream inputStream = ImageLoader.class.getClassLoader().getResourceAsStream(path)) {
            if (inputStream == null) {
                throw new RuntimeException("Image not found: " + path);
            }
            byte[] bytes = inputStream.readAllBytes();
            ByteBuffer imageData = ByteBuffer.allocateDirect(bytes.length).put(bytes);
            imageData.flip();

            int[] width = new int[1];
            int[] height = new int[1];
            int[] channels = new int[1];

            ByteBuffer pixels = STBImage.stbi_load_from_memory(imageData, width, height, channels, 4);
            if (pixels == null) {
                throw new RuntimeException("Failed to load image with STB: " + STBImage.stbi_failure_reason());
            }
            return new Image(pixels, width[0], height[0]);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load image: " + path, e);
        }
    }
}
