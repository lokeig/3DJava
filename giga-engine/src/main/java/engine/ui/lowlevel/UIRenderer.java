package engine.ui.lowlevel;

import static org.lwjgl.opengl.GL11.*;

import org.joml.Matrix4f;

public class UIRenderer {

    private final UIShader shader;
    private final UIRectangle rectangle;
    private final UIProjection projection;

    private final Matrix4f transformation;

    public UIRenderer(UIProjection projection) {
        shader = new UIShader();
        rectangle = new UIRectangle();

        this.projection = projection;

        transformation = new Matrix4f();
    }

    public void begin(int width, int height) {
        shader.use();
        shader.setProjection(projection);
        glEnable(GL_BLEND);
        glDisable(GL_DEPTH_TEST);
        glDisable(GL_CULL_FACE);
        glViewport(0, 0, width, height);
    }

    public void drawRectangle(float x, float y, float width, float height, float r, float g, float b, float a) {
        transformation.identity();
        transformation.translate(x, y, 0).scale(width, height, 1);
        shader.setColor(r, g, b, a);
        shader.setTransformation(transformation);
        rectangle.draw();
    }

    public void end() {
        glDisable(GL_BLEND);
        glEnable(GL_DEPTH_TEST);
        glEnable(GL_CULL_FACE);
    }

    public void destroy() {
        shader.destroy();
        rectangle.destroy();
    }
}
