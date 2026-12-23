package engine.core;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL.destroy;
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
    private final CameraController cameraController;

    private double lastTime;

    public Engine() {
        int width = 1280;
        int height = 720;
        float fov = (float) Math.toRadians(75.0);
        float aspect = width / (float) height;

        camera = new Camera(fov, aspect, 0.1f, 1000.0f);
        window = new Window(width, height, "3DJava");

        window.setResizeCallback((window, newWidth, newHeight) -> {
            glViewport(0, 0, newWidth, newHeight);
            camera.setAspect(newWidth / (float) newHeight);
        });
        lights = new LightManager();
        models = new ModelManager();

        renderer = new Renderer(lights);
        input = new InputManager(window.windowId());
        cameraController = new CameraController();

        SceneSetup.init(lights, models);
    }

    public void start() {
        lastTime = glfwGetTime();
        try {
            while (!window.shouldClose()) {
                glfwPollEvents();

                if (input.isKeyDown(GLFW_KEY_ESCAPE)) {
                    break;
                }
                float deltaTime = calculateDeltaTime();

                processInput(deltaTime);
                SceneSetup.update(deltaTime, models);
                
                render();
                window.update();

                input.refresh();
            }
        } finally {
            destroy();
        }
    }

    private float calculateDeltaTime() {
        double currentTime = glfwGetTime();
        float deltaTime = (float) (currentTime - lastTime);
        lastTime = currentTime;
        return deltaTime;
    }

    private void render() {
        renderer.clearScreen();
        renderer.beginFrame(camera);
        for (Model model : models.getModels()) {
            renderer.render(model);
        }
    }

    private void processInput(float deltaTime) {
        cameraController.handleInput(deltaTime, input, camera);
    }

    public void dispose() {
        renderer.destroy();
        models.destroy();
        window.destroy();
    }
}