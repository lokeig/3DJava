package engine.scene;

public class Material {

    private final MaterialNode ambient;
    private final MaterialNode diffuse;
    private final MaterialNode specular;
    private final MaterialNode normal;
    private final float shininess;

    public Material(
            MaterialNode ambient,
            MaterialNode diffuse,
            MaterialNode specular,
            MaterialNode normal,
            float shininess) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.specular = specular;
        this.normal = normal;
        this.shininess = shininess;
    }

    public MaterialNode ambient() {
        return ambient;
    }

    public MaterialNode diffuse() {
        return diffuse;
    }

    public MaterialNode specular() {
        return specular;
    }

    public MaterialNode normal() {
        return normal;
    }

    public float shininess() {
        return shininess;
    }

    public void destroy() {
        ambient.destroy();
        diffuse.destroy();
        specular.destroy();
        normal.destroy();
    }
}
