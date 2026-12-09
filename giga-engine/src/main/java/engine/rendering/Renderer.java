package engine.rendering;

import static org.lwjgl.opengl.GL.*;
import static org.lwjgl.opengl.GL11.*;

import java.util.Collection;

import engine.lighting.*;
import engine.scene.*;

public class Renderer {

    private Shader shader;
    private final LightManager lights;

    public Renderer(LightManager lights) {
        createCapabilities();

        glEnable(GL_DEPTH_TEST);
        glEnable(GL_CULL_FACE);
        glCullFace(GL_BACK);
        glFrontFace(GL_CCW);

        String shaders = "resources/shaders/";
        shader = new Shader(shaders + "vertex.glsl", shaders + "fragment.glsl");
        this.lights = lights;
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

    private void setMaterialValue(String name, MaterialNode materialNode, int number) {
        if (materialNode.isTexture()) {
            materialNode.texture().bind(number);
            shader.setInt(name + ".image", number);
            shader.setBool(name + ".usesImage", true);
        } else {
            shader.setVector3f(name + ".color", materialNode.color());
            shader.setBool(name + ".usesImage", false);
        }
    }

    public void render(Model model, Camera camera) {
        shader.use();

        shader.setMatrix4f("modelTransformation", model.getMatrix());
        shader.setMatrix4f("cameraProjection", camera.getProjectionMatrix());
        shader.setMatrix4f("cameraView", camera.getViewMatrix());
        shader.setVector3f("viewPos", camera.position());
        Material material = model.material();

        setMaterialValue("material.ambient", material.ambient(), 0);
        setMaterialValue("material.diffuse", material.diffuse(), 1);
        setMaterialValue("material.specular", material.specular(), 2);
        setMaterialValue("material.normal", material.normal(), 3);
        shader.setFloat("material.shininess", material.shininess());

        Collection<DirectionalLight> directionalLights = lights.getDirectionals();
        Collection<PointLight> pointLights = lights.getPoints();

        shader.setInt("numDirectionalLights", directionalLights.size());
        shader.setInt("numPointLights", pointLights.size());

        int i = 0;
        for (DirectionalLight light : directionalLights) {
            String prefix = "directionalLights[" + i++ + "]";

            shader.setVector3f(prefix + ".color", light.color());
            shader.setVector3f(prefix + ".direction", light.direction());
            shader.setFloat(prefix + ".intensity", light.intensity());
        }
        i = 0;
        for (PointLight light : pointLights) {
            String prefix = "pointLights[" + i++ + "]";

            shader.setVector3f(prefix + ".color", light.color());
            shader.setVector3f(prefix + ".position", light.position());
            shader.setFloat(prefix + ".intensity", light.intensity());
            shader.setFloat(prefix + ".range", light.range());
        }
        AmbientLight ambient = lights.getAmbientLight();
        shader.setVector3f("ambientLight.color", ambient.color());
        shader.setFloat("ambientLight.intensity", ambient.intensity());

        shader.setMatrix4f("normalMatrix", model.normalMatrix());

        model.mesh().vertexArray().bind();
        glDrawElements(GL_TRIANGLES, model.mesh().indexBuffer().count(), GL_UNSIGNED_INT, 0);

    }
}
