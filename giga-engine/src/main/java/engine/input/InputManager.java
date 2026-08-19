package engine.input;

import static org.lwjgl.glfw.GLFW.*;

public class InputManager {

    private final boolean[] keys;
    private final boolean[] mouseButtons;

    private double mouseX;
    private double mouseY;
    private double mouseDeltaX;
    private double mouseDeltaY;
    private boolean mouseInitialized;

    public InputManager(long windowId) {
        keys = new boolean[GLFW_KEY_LAST + 1];
        mouseButtons = new boolean[GLFW_MOUSE_BUTTON_LAST + 1];

        glfwSetKeyCallback(windowId, (window, key, scancode, action, mods) -> {
            keys[key] = action != GLFW_RELEASE;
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
        return keys[key];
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

    public void resetMouseDelta() {
        mouseDeltaX = 0;
        mouseDeltaY = 0;
    }
}
