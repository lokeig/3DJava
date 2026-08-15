package engine;

public class MeshMaker {

    public static Mesh cube() {
        float r = 1.0f;
        float g = 1.0f;
        float b = 1.0f;
        Vertex[] vertices = {
                // Front
                new Vertex(-1, -1, -1, r, g, b, 0, 0, -1),
                new Vertex(1, -1, -1, r, g, b, 0, 0, -1),
                new Vertex(1, 1, -1, r, g, b, 0, 0, -1),
                new Vertex(-1, 1, -1, r, g, b, 0, 0, -1),

                // Back
                new Vertex(1, -1, 1, r, g, b, 0, 0, 1),
                new Vertex(-1, -1, 1, r, g, b, 0, 0, 1),
                new Vertex(-1, 1, 1, r, g, b, 0, 0, 1),
                new Vertex(1, 1, 1, r, g, b, 0, 0, 1),

                // Left
                new Vertex(-1, -1, 1, r, g, b, b, 0, 0),
                new Vertex(-1, -1, -1, r, g, b, b, 0, 0),
                new Vertex(-1, 1, -1, r, g, b, b, 0, 0),
                new Vertex(-1, 1, 1, r, g, b, b, 0, 0),

                // Right
                new Vertex(1, -1, -1, r, g, b, 1, 0, 0),
                new Vertex(1, -1, 1, r, g, b, 1, 0, 0),
                new Vertex(1, 1, 1, r, g, b, 1, 0, 0),
                new Vertex(1, 1, -1, r, g, b, 1, 0, 0),

                // Bottom
                new Vertex(-1, -1, 1, r, g, b, 0, -1, 0),
                new Vertex(1, -1, 1, r, g, b, 0, -1, 0),
                new Vertex(1, -1, -1, r, g, b, 0, -1, 0),
                new Vertex(-1, -1, -1, r,g, b, 0, -1, 0),

                // Top
                new Vertex(-1, 1, -1, r, g, b, 0, 1, 0),
                new Vertex(1, 1, -1, r, g, b, 0, 1, 0),
                new Vertex(1, 1, 1, r, g, b, 0, 1, 0),
                new Vertex(-1, 1, 1, r, g, b, 0, 1, 0)
        };
        int[] indices = {
                // Front
                0, 2, 1,
                2, 0, 3,

                // Back
                4, 6, 5,
                6, 4, 7,

                // Left
                8, 10, 9,
                10, 8, 11,

                // Right
                12, 14, 13,
                14, 12, 15,

                // Bottom
                16, 18, 17,
                18, 16, 19,

                // Top
                20, 22, 21,
                22, 20, 23
        };
        return new Mesh(vertices, indices);
    }

    // public static Model pyramid() {
    // Vertex[] vertices = new Vertex[] {
    // new Vertex(-1.0f, -1.0f, -1.0f, 1, 0, 0, ),
    // new Vertex(1.0f, -1.0f, -1.0f, 0, 1, 0, ),
    // new Vertex(-1.0f, -1.0f, 1.0f, 0, 0, 1, ),
    // new Vertex(1.0f, -1.0f, 1.0f, 0, 0, 1, ),
    // new Vertex(0.0f, 1.0f, 0.0f, 1, 1, 0, ),
    // };
    // int[] indices = {
    // 0, 1, 4,
    // 0, 2, 4,
    // 1, 3, 4,
    // 2, 3, 4,

    // 0, 1, 2,
    // 1, 2, 3

    // };
    // Mesh mesh = new Mesh(vertices, indices);
    // pyramid = new Model(mesh);
    // pyramid.position().z = -2;
    // }
}