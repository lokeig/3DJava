package engine.scene;

import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Camera {

    private float fov;
    private float aspect;
    private float near;
    private float far;

    private final Vector3f position;
    private final Vector3f angle;

    private final Vector3f localDirection;

    private final Matrix4f projectionMatrix;
    private final Matrix4f viewMatrix;

    public Camera(float fov, float aspect, float near, float far) {
        this.fov = fov;
        this.aspect = aspect;
        this.near = near;
        this.far = far;

        projectionMatrix = new Matrix4f();
        updateProjectionMatrix();

        position = new Vector3f();
        angle = new Vector3f();
        localDirection = new Vector3f();

        viewMatrix = new Matrix4f();
    }

    public Vector3f position() {
        return position;
    }

    public Vector3f angle() {
        return angle;
    }

    public Vector3f forward() {
        return localDirection.set(0, 0, -1).rotateX(angle.x).rotateY(angle.y).normalize();
    }

    public Vector3f right() {
        return localDirection.set(1, 0, 0).rotateZ(angle.z).rotateY(angle.y).normalize();
    }

    public void setAspect(float aspect) {
        this.aspect = aspect;
        updateProjectionMatrix();
    }

    private void updateProjectionMatrix() {
        projectionMatrix.identity().perspective(fov, aspect, near, far);
    }

    public Matrix4f getViewMatrix() {
        return viewMatrix.identity().translate(position).rotateY(angle.y).rotateX(angle.x).rotateZ(angle.z).invert();
    }

    public Matrix4f getProjectionMatrix() {
        return projectionMatrix;
    }
}
