package engine.core;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

import engine.input.*;
import engine.lighting.LightManager;
import engine.rendering.*;
import engine.scene.*;

public class Engine {

    private final Window window;
    private final Renderer renderer;
    private final Camera camera;
    private final ModelManager models;
    private final LightManager lights;
    private final InputManager input;

    public Engine() {
        int width = 1280;
        int height = 720;

        window = new Window(width, height, "3DJava");

        float fov = (float) Math.toRadians(75.0);
        float aspect = width / (float) height;
        camera = new Camera(fov, aspect, 0.001f, 5e20f);
        
        window.setResizeCallback((window, newWidth, newHeight) -> {
            glViewport(0, 0, newWidth, newHeight);
            camera.setAspect(newWidth / (float) newHeight);
        });        
        lights = new LightManager();
        models = new ModelManager();
        SceneSetup.init(lights, models);

        renderer = new Renderer(lights);
        input = new InputManager(window.windowId());
    }

    public void start() {
        double lastTime = glfwGetTime();
        while (!window.shouldClose()) {
            if (input.isKeyDown(GLFW_KEY_ESCAPE)) {
                break;
            }
            double currentTime = glfwGetTime();
            float deltaTime = (float) (currentTime - lastTime);
            lastTime = currentTime;
            update(deltaTime);
        }
        window.destroy();
    }

    private void update(float deltaTime) {
        models.getModel("cube1").rotation().x += deltaTime;
        models.getModel("cube2").rotation().y += deltaTime;
        models.getModel("cube2").rotation().z += deltaTime;
        // models.get(1).scale().x += deltaTime * 0.1;

        renderer.clearScreen();
        for (Model model : models.getModels()) {
            renderer.render(model, camera);
        }
        handleControls(deltaTime);
        renderer.setBackgroundColor(0.6f, 0.3f, 0.3f);
        window.update();
    }

    private void handleControls(float deltaTime) {
        float sensitivity = 0.001f;
        camera.angle().y -= (float) input.mouseDeltaX() * sensitivity;
        camera.angle().x -= (float) input.mouseDeltaY() * sensitivity;
        input.resetMouseDelta();
        float speed = 5.0f;
        if (input.isKeyDown(GLFW_KEY_W)) {
            camera.position().fma(speed * deltaTime, camera.forward());
        }
        if (input.isKeyDown(GLFW_KEY_S)) {
            camera.position().fma(-speed * deltaTime, camera.forward());
        }
        if (input.isKeyDown(GLFW_KEY_D)) {
            camera.position().fma(speed * deltaTime, camera.right());
        }
        if (input.isKeyDown(GLFW_KEY_A)) {
            camera.position().fma(-speed * deltaTime, camera.right());
        }
        float cameraSpeed = 1.0f;
        if (input.isKeyDown(GLFW_KEY_LEFT)) {
            camera.angle().z += cameraSpeed * deltaTime;
        }
        if (input.isKeyDown(GLFW_KEY_RIGHT)) {
            camera.angle().z -= cameraSpeed * deltaTime;
        }

        if (input.isKeyDown(GLFW_KEY_F)) {
            window.fullScreen();
        }
    }
}