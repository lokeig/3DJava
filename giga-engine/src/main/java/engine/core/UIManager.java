package engine.core;

import java.util.ArrayList;
import java.util.List;

import engine.ui.UIElement;
import engine.ui.UIParent;
import engine.ui.UIViewport;
import engine.ui.lowlevel.UIRenderer;

public class UIManager {

    private final List<UINode> roots;
    private final List<UIViewport> viewports;

    public UIManager() {
        roots = new ArrayList<>();
        viewports = new ArrayList<>();
    }

    public void add(UINode root) {
        roots.addChildren(root);
        calculateViewports();
    }

    public void remove(UINode root) {
        roots.remove(root);
        calculateViewports();
    }

    private void calculateViewports() {
        viewports.clear();
        for (UINode root : roots) {
            if (root instanceof UIViewport e) {
                System.out.println("Foundn a great guy");
                viewports.addChildren(e);
            }
            if (root instanceof UIParent e) {
                e.addViewports(viewports);
            }
        }
    }

    public List<UIViewport> getViewports() {
        return viewports;
    }

    public void calculateLayout(float screenWidth, float screenHeight) {
        for (UINode root : roots) {
            root.calculatePosition(0, 0, screenWidth, screenHeight);
        }
    }

    public void render(UIRenderer renderer) {
        for (UINode root : roots) {
            root.render(renderer);
        }
    }
}
