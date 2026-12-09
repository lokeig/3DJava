package engine.lighting;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class LightManager {

    private AmbientLight ambient;
    private List<DirectionalLight> directionals = new ArrayList<>();
    private List<PointLight> points = new ArrayList<>();

    public void addDirectionalLight(DirectionalLight directionalLight) {
        this.directionals.add(directionalLight);
    }

    public void removeDirectionalLight(DirectionalLight directionalLight) {
        this.directionals.remove(directionalLight);
    }

    public void addPointLight(PointLight pointLight) {
        this.points.add(pointLight);
    }

    public void removePointLight(PointLight pointLight) {
        this.points.remove(pointLight);
    }

    public void setAmbientLight(AmbientLight ambientLight) {
        this.ambient = ambientLight;
    }

    public Collection<DirectionalLight> getDirectionals() {
        return directionals;
    }

    public Collection<PointLight> getPoints() {
        return points;
    }

    public AmbientLight getAmbientLight() {
        return ambient;
    }
}
