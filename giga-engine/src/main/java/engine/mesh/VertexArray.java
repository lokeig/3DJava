package engine.mesh;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.opengl.GL30.*;

public class VertexArray {

    private static final int stride = Vertex.FLOATCOUNT * Float.BYTES;

    private final int id = glGenVertexArrays();

    public int id() {
        return id;
    }

    public void bind() {
        glBindVertexArray(id);
    }

    public void unbind() {
        glBindVertexArray(0);
    }

    public void addPositionAttribute() {
        glVertexAttribPointer(0, 3, GL_FLOAT, false, stride, 0L);
        glEnableVertexAttribArray(0);
    }

    public void addColorAttribute() {
        glVertexAttribPointer(1, 3, GL_FLOAT, false, stride, 3L * Float.BYTES);
        glEnableVertexAttribArray(1);
    }

    public void addNormalAttribute() {
        glVertexAttribPointer(2, 3, GL_FLOAT, false, stride, 6L * Float.BYTES);
        glEnableVertexAttribArray(2);
    }

    public void addUVAttribute() {
        glVertexAttribPointer(3, 2, GL_FLOAT, false, stride, 9L * Float.BYTES);
        glEnableVertexAttribArray(3);
    }

    public void addTangentAttribute() {
        glVertexAttribPointer(4, 3, GL_FLOAT, false, stride, 11L * Float.BYTES);
        glEnableVertexAttribArray(4);
    }

    public void dispose() {
        glDeleteVertexArrays(id);
    }
}