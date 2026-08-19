package engine.scene;

import org.joml.Vector3f;

public class Material {
    
    private final Vector3f ambient;
    private final Vector3f diffuse;
    private final Vector3f specular;
    private final float shininess;

    public Material(Vector3f ambient, Vector3f diffuse, Vector3f specular, float shininess) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.specular = specular;
        this.shininess = shininess;
    }

    public Vector3f ambient() {
        return ambient;
    }

    public Vector3f diffuse() {
        return diffuse;
    }

    public Vector3f specular() {
        return specular;
    }

    public float shininess() {
        return shininess;
    }
}
