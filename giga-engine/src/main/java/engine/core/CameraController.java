package engine.core;

import static org.lwjgl.glfw.GLFW.*;

import engine.input.InputManager;
import engine.scene.Camera;

public class CameraController {
    private float sensitivity;
    private float moveSpeed;
    private float rotationSpeed;

    public CameraController() {
        sensitivity = 0.001f;
        moveSpeed = 5.0f;
        rotationSpeed = 1.0f;
    }

    public CameraController(float sensitivity, float moveSpeed, float rotationSpeed) {
        this.sensitivity = sensitivity;
        this.moveSpeed = moveSpeed;
        this.rotationSpeed = rotationSpeed;
    }

    public void handleInput(float deltaTime, InputManager input, Camera camera, boolean cursorLocked) {
        if (cursorLocked) {
            camera.angle().y -= (float) input.mouseDeltaX() * sensitivity;
            camera.angle().x -= (float) input.mouseDeltaY() * sensitivity;
        }
        float actualMovementSpeed = moveSpeed;
        if (input.isKeyDown(GLFW_KEY_LEFT_CONTROL)) {
            actualMovementSpeed *= 0.2;
        } else if (input.isKeyDown(GLFW_KEY_LEFT_SHIFT)) {
            actualMovementSpeed *= 5;
        }
        
        if (input.isKeyDown(GLFW_KEY_W)) {
            camera.position().fma(actualMovementSpeed * deltaTime, camera.forward());
        }
        if (input.isKeyDown(GLFW_KEY_S)) {
            camera.position().fma(-actualMovementSpeed * deltaTime, camera.forward());
        }
        if (input.isKeyDown(GLFW_KEY_D)) {
            camera.position().fma(actualMovementSpeed * deltaTime, camera.right());
        }
        if (input.isKeyDown(GLFW_KEY_A)) {
            camera.position().fma(-actualMovementSpeed * deltaTime, camera.right());
        }
        if (input.isKeyDown(GLFW_KEY_LEFT)) {
            camera.angle().z += rotationSpeed * deltaTime;
        }
        if (input.isKeyDown(GLFW_KEY_RIGHT)) {
            camera.angle().z -= rotationSpeed * deltaTime;
        }
    }
}
