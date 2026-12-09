package engine.scene;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ModelManager {
    
    private Map<String, Model> nameToMesh = new HashMap<>();

    public void addModel(String name, Model model) {
        nameToMesh.put(name, model);
    }

    public Model getModel(String name) {
        return nameToMesh.get(name);
    }

    public void removeModel(String name) {
        nameToMesh.remove(name);
    }

    public Collection<Model> getModels() {
        return nameToMesh.values();
    }
}
