package engine.scene;

import org.joml.Vector3f;

public class  MaterialNode {

    private final Vector3f color = new Vector3f();
    private Texture texture;

    public MaterialNode(float color) {
        setColor(color, color, color);
    }

    public MaterialNode(float red, float green, float blue) {
        setColor(red, green, blue);
    }

    public MaterialNode(Texture texture) {
        setTexture(texture);
    }

    public void setTexture(Texture texture) {
        this.texture = texture;
    }

    public void setColor(float red, float green, float blue) {
        color.set(red, green, blue);
    }

    public boolean isTexture() {
        return texture != null;
    }

    public Vector3f color() {
        return color;
    }

    public Texture texture() {
        return texture;
    }

    public void destroy() {
        if (texture != null) {
            texture.destroy();
        }
    }
}
