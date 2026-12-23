package engine.core;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL.*;

import org.lwjgl.glfw.*;

public class Window {

    private final long windowId;

    public Window(int width, int height, String name) {
        if (!glfwInit()) {
            throw new IllegalStateException("Failed to initialize GLFW");
        }
        windowId = glfwCreateWindow(width, height, name, NULL, NULL);
        if (windowId == NULL) {
            throw new RuntimeException("Failed to create window");
        }
        glfwMakeContextCurrent(windowId);
        glfwSwapInterval(1);
        glfwSetInputMode(windowId, GLFW_CURSOR, GLFW_CURSOR_DISABLED);
        createCapabilities();
    }

    public long windowId() {
        return windowId;
    }

    public boolean shouldClose() {
        return glfwWindowShouldClose(windowId);
    }

    public void fullScreen() {
        long monitor = glfwGetPrimaryMonitor();
        GLFWVidMode mode = glfwGetVideoMode(monitor);
        glfwSetWindowMonitor(windowId, monitor, 0, 0, mode.width(), mode.height(), mode.refreshRate());
    }

    public void setResizeCallback(GLFWFramebufferSizeCallbackI callback) {
        glfwSetFramebufferSizeCallback(windowId, callback);
    }

    public void update() {
        glfwSwapBuffers(windowId);
    }

    public void destroy() {
        glfwDestroyWindow(windowId);
        glfwTerminate();
    }

}
