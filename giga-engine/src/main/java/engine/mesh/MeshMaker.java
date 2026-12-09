package engine.mesh;

import org.joml.Vector2f;
import org.joml.Vector3f;

public class MeshMaker {

        public static Vector3f calculateTangent(Vertex v1, Vertex v2, Vertex v3) {
                Vector3f edge1 = new Vector3f(
                                v2.x() - v1.x(),
                                v2.y() - v1.y(),
                                v2.z() - v1.z());
                Vector3f edge2 = new Vector3f(
                                v3.x() - v1.x(),
                                v3.y() - v1.y(),
                                v3.z() - v1.z());
                Vector2f deltaUV1 = new Vector2f(
                                v2.u() - v1.u(),
                                v2.v() - v1.v());
                Vector2f deltaUV2 = new Vector2f(
                                v3.u() - v1.u(),
                                v3.v() - v1.v());
                float f = 1.0f / (deltaUV1.x * deltaUV2.y - deltaUV2.x * deltaUV1.y);

                return new Vector3f(
                                f * (deltaUV2.y * edge1.x - deltaUV1.y * edge2.x),
                                f * (deltaUV2.y * edge1.y - deltaUV1.y * edge2.y),
                                f * (deltaUV2.y * edge1.z - deltaUV1.y * edge2.z)).normalize();
        }

        public static Mesh createMesh(Vertex[] vertices, int[] indices) {
                for (int i = 0; i < indices.length; i += 3) {
                        Vertex v1 = vertices[indices[i + 0]];
                        Vertex v2 = vertices[indices[i + 1]];
                        Vertex v3 = vertices[indices[i + 2]];
                        Vector3f tangent = calculateTangent(v1, v2, v3);
                        v1.setTangent(tangent.x, tangent.y, tangent.z);
                        v2.setTangent(tangent.x, tangent.y, tangent.z);
                        v3.setTangent(tangent.x, tangent.y, tangent.z);
                }
                return new Mesh(vertices, indices);
        }

        public static Mesh cube() {
                float r = 1.0f;
                float g = 1.0f;
                float b = 1.0f;

                Vertex[] vertices = {
                                // Front
                                new Vertex(-1, -1, -1, r, g, b, 0, 0, -1, 0, 0),
                                new Vertex(1, -1, -1, r, g, b, 0, 0, -1, 1, 0),
                                new Vertex(1, 1, -1, r, g, b, 0, 0, -1, 1, 1),
                                new Vertex(-1, 1, -1, r, g, b, 0, 0, -1, 0, 1),

                                // Back
                                new Vertex(1, -1, 1, r, g, b, 0, 0, 1, 0, 0),
                                new Vertex(-1, -1, 1, r, g, b, 0, 0, 1, 1, 0),
                                new Vertex(-1, 1, 1, r, g, b, 0, 0, 1, 1, 1),
                                new Vertex(1, 1, 1, r, g, b, 0, 0, 1, 0, 1),

                                // Left
                                new Vertex(-1, -1, 1, r, g, b, -1, 0, 0, 0, 0),
                                new Vertex(-1, -1, -1, r, g, b, -1, 0, 0, 1, 0),
                                new Vertex(-1, 1, -1, r, g, b, -1, 0, 0, 1, 1),
                                new Vertex(-1, 1, 1, r, g, b, -1, 0, 0, 0, 1),

                                // Right
                                new Vertex(1, -1, -1, r, g, b, 1, 0, 0, 0, 0),
                                new Vertex(1, -1, 1, r, g, b, 1, 0, 0, 1, 0),
                                new Vertex(1, 1, 1, r, g, b, 1, 0, 0, 1, 1),
                                new Vertex(1, 1, -1, r, g, b, 1, 0, 0, 0, 1),

                                // Bottom
                                new Vertex(-1, -1, 1, r, g, b, 0, -1, 0, 0, 0),
                                new Vertex(1, -1, 1, r, g, b, 0, -1, 0, 1, 0),
                                new Vertex(1, -1, -1, r, g, b, 0, -1, 0, 1, 1),
                                new Vertex(-1, -1, -1, r, g, b, 0, -1, 0, 0, 1),

                                // Top
                                new Vertex(-1, 1, -1, r, g, b, 0, 1, 0, 0, 0),
                                new Vertex(1, 1, -1, r, g, b, 0, 1, 0, 1, 0),
                                new Vertex(1, 1, 1, r, g, b, 0, 1, 0, 1, 1),
                                new Vertex(-1, 1, 1, r, g, b, 0, 1, 0, 0, 1)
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
                return createMesh(vertices, indices);
        }
}