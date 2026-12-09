package engine.scene;

import engine.mesh.Mesh;

public class MeshCombo {

    private String name;
    private Mesh mesh;

    public MeshCombo(String name, Mesh mesh) {
        this.name = name;
        this.mesh = mesh;
    }

    public String getName() {
        return name;
    }

    public Mesh getMesh() {
        return mesh;
    }
}