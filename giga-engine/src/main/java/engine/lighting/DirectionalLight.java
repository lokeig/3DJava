package engine.lighting;

import org.joml.Vector3f;

public class DirectionalLight {

    private final Vector3f color; 
    private final Vector3f direction;
    private float intensity;

    public DirectionalLight() {
        color = new Vector3f(1.0f);
        direction = new Vector3f(-1.0f);
        intensity = 1.0f;
    }
    
    public Vector3f getColor() {
        return color;
    }

    public void setColor(float r, float g, float b) {
        color.set(r, g, b);
    }

    public Vector3f color() {
        return color;
    }

    public Vector3f direction() {
        return direction;
    }

    public void setDirection(float x, float y, float z) {
        direction.set(x, y, z).normalize();
    }

    public float intensity() {
        return intensity;
    }

    public void setIntensity(float intensity) {
        this.intensity = intensity;
    }
}