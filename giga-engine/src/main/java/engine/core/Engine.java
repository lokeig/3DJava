package engine.core;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.glViewport;

import engine.input.*;
import engine.lighting.LightManager;
import engine.rendering.*;
import engine.scene.*;
import engine.ui.UIElement;
import engine.ui.UIViewport;
import engine.ui.lowlevel.*;

public class Engine {

    private final Camera camera;
    private final Window window;

    private final ModelManager models;
    private final LightManager lights;
    private final Renderer renderer;

    private final UIProjection uiProjection;
    private final UIRenderer uiRenderer;
    private final UIManager uiManager;

    private final InputManager input;
    private final CameraController cameraController;

    private int screenWidth, screenHeight;
    private double lastTime;

    public Engine() {
        screenWidth = 1280;
        screenHeight = 720;

        float fov = (float) Math.toRadians(75.0);
        float aspect = screenWidth / (float) screenHeight;

        camera = new Camera(fov, aspect, 0.1f, 1000.0f);
        window = new Window(screenWidth, screenHeight, "3DJava");

        models = new ModelManager();
        lights = new LightManager();
        renderer = new Renderer(lights);

        input = new InputManager(window.windowId());
        cameraController = new CameraController();

        uiProjection = new UIProjection(screenWidth, screenHeight);
        uiRenderer = new UIRenderer(uiProjection);
        uiManager = new UIManager();

        SceneSetup.init(lights, models);

        window.setResizeCallback((window, newWidth, newHeight) -> {
            uiProjection.resize(newWidth, newHeight);
            screenWidth = newWidth;
            screenHeight = newHeight;
        });

        UILayout layout = new UILayout();
        for (UINode element : layout.elements()) {
            uiManager.addChildren(element);
        }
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
        uiManager.calculateLayout(screenWidth, screenHeight);

        renderer.clearScreen();

        for (UIViewport viewport : uiManager.getViewports()) {
            setupViewport(viewport, camera);
            for (Model model : models.getModels()) {
                renderer.render(model);
            }
        }
        uiRenderer.begin(screenWidth, screenHeight);
        uiManager.render(uiRenderer);
        uiRenderer.end();
    }

    private void setupViewport(UIViewport viewport, Camera camera) {
        int viewportWidth = (int) viewport.drawWidth();
        int viewportHeight = (int) viewport.drawHeight();

        int viewportX = (int) viewport.drawX();
        int viewportY = screenHeight - (int) viewport.drawY() - (int) viewportHeight;

        if (viewportWidth <= 0 || viewportHeight <= 0) {
            return;
        }
        glViewport(viewportX, viewportY, viewportWidth, viewportHeight);

        camera.setAspect(viewportWidth / (float) viewportHeight);
        renderer.beginFrame(camera);
    }

    private void processInput(float deltaTime) {
        cameraController.handleInput(deltaTime, input, camera, window.cursorLocked());
        if (input.isKeyPressed(GLFW_KEY_F)) {
            window.fullScreen();
        }
        if (input.isMouseButtonPressed(GLFW_MOUSE_BUTTON_LEFT)) {
            window.toggleCursor();
        }
    }

    public void destroy() {
        renderer.destroy();
        models.destroy();
        window.destroy();
        uiRenderer.destroy();
    }
}