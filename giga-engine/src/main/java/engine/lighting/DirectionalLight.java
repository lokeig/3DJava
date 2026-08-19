package engine.lighting;

import org.joml.Vector3f;

public class DirectionalLight {

    private final Vector3f color = new Vector3f(1, 1, 1);
    private final Vector3f direction = new Vector3f(0, -1, 0);

    private float intensity = 1.0f;

    public Vector3f getColor() {
        return color;
    }

    public void setColor(float r, float g, float b) {
        color.set(r, g, b);
    }

    public float red() {
        return color.x;
    }

    public float green() {
        return color.y;
    }

    public float blue() {
        return color.z;
    }

    public Vector3f getDirection() {
        return direction;
    }

    public void setDirection(float x, float y, float z) {
        direction.set(x, y, z).normalize();
    }

    public float getIntensity() {
        return intensity;
    }

    public void setIntensity(float intensity) {
        this.intensity = intensity;
    }
}