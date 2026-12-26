package engine.ui.lowlevel;

import org.joml.Matrix4f;

import engine.rendering.Shader;

public class UIShader {

    private final Shader shader;

    public UIShader() {
        String shaders = "resources/shaders/ui/ui_";
        shader = new Shader(shaders + "vertex.glsl", shaders + "fragment.glsl");
    }

    public void use() {
        shader.use();
    }

    public void setProjection(UIProjection projection) {
        shader.setMatrix4f("projection", projection.matrix());
    }

    public void setTransformation(Matrix4f matrix) {
        shader.setMatrix4f("transformation", matrix);
    }

    public void setColor(float red, float green, float blue, float alpha) {
        shader.setVector4f("color", red, green, blue, alpha);
    }

    public void destroy() {
        shader.destroy();
    }
}
