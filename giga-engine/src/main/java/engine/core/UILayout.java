package engine.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import engine.ui.highlevel.UIElement;
import static engine.ui.highlevel.UIElement.box;
import static engine.ui.highlevel.UIElement.column;
import static engine.ui.highlevel.UIElement.row;
import static engine.ui.highlevel.UISize.px;

public class UILayout {

    private final UIElement viewport = box();

    private final Collection<UIElement> viewports = new ArrayList<>(Arrays.asList(viewport));

    private final UIElement root = column(
            // Header
            box().height(px(60)).color(1.0f, 0.0f, 0.0f),
            // Middle
            row(
                    viewport, // Viewport
                    box().width(px(300)).color(0.2f, 0.2f, 0.2f) // Toolbar
            ).color(0f, 1f, 0f, 0.5f),
            // Footer
            box().height(px(40)).color(1.0f, 1.0f, 0.0f)
    );

    public void resize(int windowWidth, int windowHeight) {
        root.layout(0, 0, windowWidth, windowHeight);
    }

    public UIElement root() {
        return root;
    }

    public Collection<UIElement> viewports() {
        return viewports;
    }
}
