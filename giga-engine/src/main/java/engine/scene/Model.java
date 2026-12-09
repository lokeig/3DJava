package engine.scene;

import org.joml.Matrix4f;
import org.joml.Vector3f;

import engine.mesh.Mesh;

public class Model {

    private final Mesh mesh;
    private final Vector3f position;
    private final Vector3f rotation;
    private final Vector3f scale;
    private final Matrix4f projection;
    private final Material material;

    public Model(Mesh mesh, Material material) {
        this.mesh = mesh;
        this.material = material;

        position = new Vector3f();
        rotation = new Vector3f();
        scale = new Vector3f(1, 1, 1);
        projection = new Matrix4f();
    }

    public Mesh mesh() {
        return mesh;
    }

    public Vector3f position() {
        return position;
    }

    public Vector3f rotation() {
        return rotation;
    }

    public Vector3f scale() {
        return scale;
    }

    public Material material() {
        return material;
    }

    public Matrix4f getMatrix() {
        return projection.identity().translate(position).rotateXYZ(rotation).scale(scale);
    }

    public Matrix4f normalMatrix() {
        return getMatrix().invert().transpose();
    }
}
