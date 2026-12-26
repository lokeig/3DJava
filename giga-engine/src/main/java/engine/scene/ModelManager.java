package engine.scene;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ModelManager {

    private Map<String, Model> models = new HashMap<>();

    public void addModel(String name, Model model) {
        models.put(name, model);
    }

    public Model getModel(String name) {
        return models.get(name);
    }

    public void removeModel(String name) {
        models.remove(name);
    }

    public Collection<Model> getModels() {
        return models.values();
    }

    public void destroy() {
        for (Model model : models.values()) {
            model.mesh().destroy();
            model.material().destroy();
        }
        models.clear();
    }
}
