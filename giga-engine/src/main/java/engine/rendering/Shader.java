package engine.rendering;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL20.*;

import java.util.HashMap;
import java.util.Map;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class Shader {

    private final int programId;
    private final Map<String, Integer> uniformIds;
    private final float[] matrixBuffer = new float[16];

    public Shader(String vertexPath, String fragmentPath) {
        programId = createShaderProgram(vertexPath, fragmentPath);
        uniformIds = new HashMap<>();
    }

    private int createShaderProgram(String vertexPath, String fragmentPath) {
        String vertexSource = ShaderLoader.load(vertexPath);
        String fragmentSource = ShaderLoader.load(fragmentPath);

        int vertexShader = compileShader(GL_VERTEX_SHADER, vertexSource);
        int fragmentShader = compileShader(GL_FRAGMENT_SHADER, fragmentSource);

        int program = glCreateProgram();
        glAttachShader(program, vertexShader);
        glAttachShader(program, fragmentShader);
        glLinkProgram(program);
        if (glGetProgrami(program, GL_LINK_STATUS) == GL_FALSE) {
            String log = glGetProgramInfoLog(program);
            throw new RuntimeException("Shader linking failed: " + log);
        }
        glDeleteShader(vertexShader);
        glDeleteShader(fragmentShader);

        return program;
    }

    private int compileShader(int code, String source) {
        int shader = glCreateShader(code);
        glShaderSource(shader, source);
        glCompileShader(shader);
        if (glGetShaderi(shader, GL_COMPILE_STATUS) == GL_FALSE) {
            String log = glGetShaderInfoLog(shader);
            throw new RuntimeException("Code: " + code + " Compiling shader failed: " + log);
        }
        return shader;
    }

    private int getUniformLocation(String name) {
        Integer cachedLocation = uniformIds.get(name);
        if (cachedLocation == null) {
            int newValue = glGetUniformLocation(programId, name);
            uniformIds.put(name, newValue);
            return newValue;
        }
        return cachedLocation;
    }

    public void use() {
        glUseProgram(programId);
    }

    public void setMatrix4f(String name, Matrix4f data) {
        data.get(matrixBuffer);
        glUniformMatrix4fv(getUniformLocation(name), false, matrixBuffer);
    }

    public void setVector3f(String name, Vector3f data) {
        glUniform3f(getUniformLocation(name), data.x, data.y, data.z);
    }

    public void setVector4f(String name, Vector4f data) {
        glUniform4f(getUniformLocation(name), data.x, data.y, data.z, data.w);
    }

    public void setVector4f(String name, float x, float y, float z, float w) {
        glUniform4f(getUniformLocation(name), x, y, z, w);
    }

    public void setInt(String name, int data) {
        glUniform1i(getUniformLocation(name), data);
    }

    public void setFloat(String name, float data) {
        glUniform1f(getUniformLocation(name), data);
    }

    public void setBool(String name, boolean data) {
        glUniform1i(getUniformLocation(name), data ? 1 : 0);
    }

    public void destroy() {
        glDeleteProgram(programId);
        uniformIds.clear();
    }
}
