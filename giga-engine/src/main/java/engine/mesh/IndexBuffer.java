package engine.mesh;

import static org.lwjgl.opengl.GL15.*;

public class IndexBuffer {

    private final int id;
    private final int count;

    public IndexBuffer(int[] indices) {
        count = indices.length;
        id = glGenBuffers();

        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, id);
        glBufferData(GL_ELEMENT_ARRAY_BUFFER, indices, GL_STATIC_DRAW);
    }

    public int id() {
        return id;
    }

    public int count() {
        return count;
    }

    public void bind() {
        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, id);
    }

    public void unbind() {
        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, 0);
    }

    public void dispose() {
        glDeleteBuffers(id);
    }
}
