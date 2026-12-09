package engine.lighting;

import org.joml.Vector3f;

public abstract class Light {

    private final Vector3f color = new Vector3f(1.0f);
    private float intensity = 1.0f;

    public Vector3f color() {
        return color;
    }

    public void setColor(float r, float g, float b) {
        color.set(r, g, b);
    }

    public float intensity() {
        return intensity;
    }

    public void setIntensity(float intensity) {
        this.intensity = intensity;
    }
}
