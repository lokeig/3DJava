package engine.lighting;

import org.joml.Vector3f;

public class PointLight {

    private final Vector3f position = new Vector3f();
    private final Vector3f color = new Vector3f(1, 1, 1);

    private float intensity = 1.0f;
    private float distance = 1.0f;

    public Vector3f getPosition() {
        return position;
    }

    public void setPosition(float x, float y, float z) {
        position.set(x, y, z);
    }

    public Vector3f getColor() {
        return color;
    }

    public void setColor(float r, float g, float b) {
        color.set(r, g, b);
    }

    public float getIntensity() {
        return intensity;
    }

    public void setIntensity(float intensity) {
        this.intensity = intensity;
    }

    public float getDistance() {
        return distance;
    }

    public void setDistance(float constant) {
        this.distance = constant;
    }
}