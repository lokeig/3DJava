package engine.core;

import static engine.ui.highlevel.UINode.*;
import static engine.ui.highlevel.UISize.*;

import engine.ui.highlevel.UINode;

public class UILayout {

    private final UINode viewport = box().color(0f, 0f, 1f);

    private final UINode root = column(
            box().height(px(60)).color(1f, 0f, 0f), // header

            row(
                    viewport,
                    box().width(px(300)).color(0.2f, 0.2f, 0.2f) // toolbar
            ).color(0f, 1f, 0f, 0.5f),

            box().height(px(40)).color(1f, 1f, 0f) // footer
    );

    public void resize(int windowWidth, int windowHeight) {
        root.layout(0, 0, windowWidth, windowHeight);
    }

    public UINode root() {
        return root;
    }

    public UINode viewport() {
        return viewport;
    }
}