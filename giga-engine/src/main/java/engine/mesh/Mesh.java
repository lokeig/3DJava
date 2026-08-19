package engine.mesh;

public class Mesh {

    private final VertexBuffer vertexBuffer; // VBO (Pure vertex data)
    private final IndexBuffer indexBuffer;   // EBO (Information on which vertices form triangles)
    private final VertexArray vertexArray;   // VAO (Information on how data is packaged)

    public Mesh(Vertex[] vertices, int[] indices) {
        this.vertexBuffer = new VertexBuffer(flattenVertices(vertices));
        this.indexBuffer = new IndexBuffer(indices);
        this.vertexArray = new VertexArray();

        vertexArray.bind();
        vertexBuffer.bind();
        indexBuffer.bind();

        vertexArray.addPositionAttribute();
        vertexArray.addColorAttribute();
        vertexArray.addNormalAttribute();
        
        vertexArray.unbind();
    }

    private float[] flattenVertices(Vertex[] vertices) {
        float[] data = new float[vertices.length * Vertex.FLOATCOUNT];
        for (int i = 0; i < vertices.length; i++) {
            vertices[i].addData(data, i * Vertex.FLOATCOUNT);
        }
        return data;
    }

    public VertexBuffer vertexBuffer() {
        return vertexBuffer;
    }

    public IndexBuffer indexBuffer() {
        return indexBuffer;
    }

    public VertexArray vertexArray() {
        return vertexArray;
    }

    public void dispose() {
        vertexBuffer.dispose();
        indexBuffer.dispose();
        vertexArray.dispose();
    }
}
