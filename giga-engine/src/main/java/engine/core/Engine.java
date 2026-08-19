package engine.core;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

import java.util.ArrayList;
import java.util.List;

import org.joml.Vector3f;

import engine.input.*;
import engine.mesh.*;
import engine.rendering.*;
import engine.scene.*;

public class Engine {

    private final Window window;
    private final Renderer renderer;
    private final Camera camera;
    private final List<Model> models;
    private final InputManager input;

    public Engine() {
        int width = 1280;
        int height = 720;

        window = new Window(width, height, "3DJava");

        float fov = (float) Math.toRadians(75.0);
        float aspect = width / (float) height;
        camera = new Camera(fov, aspect, 0.001f, 10000.0f);

        renderer = new Renderer();

        window.setResizeCallback((window, newWidth, newHeight) -> {
            glViewport(0, 0, newWidth, newHeight);
            camera.setAspect(newWidth / (float) newHeight);
        });
        input = new InputManager(window.windowId());
        models = new ArrayList<>();
        setupModels();
    }

    private void setupModels() {
        Vector3f ambient = new Vector3f(0.1f);
        Vector3f diffuse = new Vector3f(0.5f);
        Vector3f specular = new Vector3f(0.5f);

        Material defaultMat = new Material(ambient, diffuse, specular, 32.0f);

        Model cube1 = new Model(MeshMaker.cube(), defaultMat);
        cube1.position().z = 5;
        Model cube2 = new Model(MeshMaker.cube(), defaultMat);
        cube2.position().z = -5;

        Model cube3 = new Model(MeshMaker.cube(), defaultMat);
        cube3.position().x = 5;
        Model cube4 = new Model(MeshMaker.cube(), defaultMat);
        cube4.position().x = -5;

        Model cube5 = new Model(MeshMaker.cube(), defaultMat);
        cube5.position().y = 5;
        Model cube6 = new Model(MeshMaker.cube(), defaultMat);
        cube6.position().y = -5;

        models.add(cube1);
        models.add(cube2);
        models.add(cube3);
        models.add(cube4);
        models.add(cube5);
        models.add(cube6);
    }

    public void start() {
        double lastTime = glfwGetTime();
        while (!window.shouldClose()) {
            double currentTime = glfwGetTime();
            float deltaTime = (float) (currentTime - lastTime);
            lastTime = currentTime;

            models.get(0).rotation().x += deltaTime;

            models.get(1).rotation().y += deltaTime;
            models.get(1).rotation().z += deltaTime;
            models.get(1).scale().x += deltaTime * 0.1;

            renderer.clearScreen();
            for (Model model : models) {
                renderer.render(model, camera);
            }
            handleControls(deltaTime);
            if (input.isKeyDown(GLFW_KEY_ESCAPE)) {
                break;
            }
            renderer.setBackgroundColor(0.6f, 0.3f, 0.3f);
            window.update();
        }
        window.destroy();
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