
package engine.ui.lowlevel;

import org.joml.Matrix4f;

public class UIProjection {

    private final Matrix4f projection = new Matrix4f();

    private int width;
    private int height;

    public UIProjection(int width, int height) {
        resize(width, height);
    }

    public void resize(int width, int height) {
        this.width = width;
        this.height = height;

        projection.identity();
        projection.ortho2D(0, width, height, 0);
    }

    public Matrix4f matrix() {
        return projection;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }
}
