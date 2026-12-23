package engine.input;

import static org.lwjgl.glfw.GLFW.*;

import java.util.Arrays;

public class InputManager {

    private final boolean[] keysDown;
    private final boolean[] keysPressed;
    private final boolean[] mouseButtons;

    private double mouseX;
    private double mouseY;
    private double mouseDeltaX;
    private double mouseDeltaY;
    private boolean mouseInitialized;

    public InputManager(long windowId) {
        keysDown = new boolean[GLFW_KEY_LAST + 1];
        keysPressed = new boolean[GLFW_KEY_LAST + 1];

        mouseButtons = new boolean[GLFW_MOUSE_BUTTON_LAST + 1];

        glfwSetKeyCallback(windowId, (window, key, scancode, action, mods) -> {
            if (key < 0 || key > GLFW_KEY_LAST) {
                return;
            }
            if (action == GLFW_PRESS) {
                keysDown[key] = true;
                keysPressed[key] = true;
            }
            else if (action == GLFW_RELEASE) {
                keysDown[key] = false;
            }
        });
        glfwSetMouseButtonCallback(windowId, (window, button, action, mods) -> {
            mouseButtons[button] = action != GLFW_RELEASE;
        });
        glfwSetCursorPosCallback(windowId, (window, x, y) -> {
            if (!mouseInitialized) {
                mouseX = x;
                mouseY = y;
                mouseInitialized = true;
            }
            mouseDeltaX += x - mouseX;
            mouseDeltaY += y - mouseY;

            mouseX = x;
            mouseY = y;
        });
    }

    public boolean isKeyDown(int key) {
        return keysDown[key];
    }

    public boolean isKeyPressed(int key) {
        return keysPressed[key];
    }

    public boolean isMouseButtonDown(int key) {
        return mouseButtons[key];
    }

    public double mouseDeltaX() {
        return mouseDeltaX;
    }

    public double mouseDeltaY() {
        return mouseDeltaY;
    }

    private void resetMouseDelta() {
        mouseDeltaX = 0;
        mouseDeltaY = 0;
    }

    public void refresh() {
        Arrays.fill(keysPressed, false);
        resetMouseDelta();
    }
}
