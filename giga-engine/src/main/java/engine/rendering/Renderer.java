package engine.rendering;

import static org.lwjgl.opengl.GL.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL30.*;

import engine.scene.*;

public class Renderer {

    private Shader shader;

    public Renderer() {
        createCapabilities();

        glEnable(GL_DEPTH_TEST);
        glEnable(GL_CULL_FACE);
        glCullFace(GL_BACK);
        glFrontFace(GL_CCW);

        shader = new Shader("resources/shaders/vertex.glsl", "resources/shaders/fragment.glsl");
    }

    public void setShader(Shader shader) {
        this.shader = shader;
    }

    public void setBackgroundColor(float red, float green, float blue) {
        glClearColor(red, green, blue, 1.0f);
    }

    public void clearScreen() {
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    }

    public void render(Model model, Camera camera) {
        shader.use();

        shader.setMatrix4f("modelTransformation", model.getMatrix());
        shader.setMatrix4f("cameraProjection", camera.getProjectionMatrix());
        shader.setMatrix4f("cameraView", camera.getViewMatrix());
        shader.setVector3f("viewPos", camera.position());
        Material material = model.material();
        shader.setVector3f("material.ambient", material.ambient());
        shader.setVector3f("material.diffuse", material.diffuse());
        shader.setVector3f("material.specular", material.specular());
        shader.setFloat("material.shininess", material.shininess());

        shader.setMatrix4f("normalMatrix", model.normalMatrix());

        model.mesh().vertexArray().bind();
        glDrawElements(GL_TRIANGLES, model.mesh().indexBuffer().count(), GL_UNSIGNED_INT, 0);
        glBindVertexArray(0);
    }
}
