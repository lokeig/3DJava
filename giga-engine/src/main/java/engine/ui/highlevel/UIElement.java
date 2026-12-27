package engine.ui.highlevel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import engine.ui.lowlevel.UIRenderer;

public class UIElement {

    private final List<UIElement> children = new ArrayList<>();
    private UIDirection direction = UIDirection.COLUMN;

    private UISize width = UISize.fill();
    private UISize height = UISize.fill();

    private float r, g, b, a;
    private float x, y, w, h;

    private boolean visible;

    public static UIElement box() {
        return new UIElement();
    }

    public static UIElement column(UIElement... children) {
        return new UIElement().direction(UIDirection.COLUMN).addChildren(children);
    }

    public static UIElement row(UIElement... children) {
        return new UIElement().direction(UIDirection.ROW).addChildren(children);
    }

    public UIElement direction(UIDirection direction) {
        this.direction = direction;
        return this;
    }

    public UIElement width(UISize width) {
        this.width = width;
        return this;
    }

    public UIElement height(UISize height) {
        this.height = height;
        return this;
    }

    public UIElement color(float r, float g, float b, float a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
        return this;
    }

    public UIElement color(float r, float g, float b) {
        return color(r, g, b, 1.0f);
    }

    public UIElement addChildren(UIElement... children) {
        this.children.addAll(Arrays.asList(children));
        return this;
    }

    public void setVisible(boolean status) {
        visible = status;
    }

    public boolean isVisible() {
        return visible;
    }

    public void layout(float x, float y, float w, float h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        if (children.isEmpty()) {
            return;
        }
        if (direction == UIDirection.ROW) {
            layoutRow();
        } else {
            layoutColumn();
        }

    }

    private void layoutRow() {
        float used = 0;
        float totalWeight = 0;

        for (UIElement child : children) {
            if (child.width.type() == UISizeType.FILL) {
                totalWeight += child.width.value();
            } else {
                used += child.width.resolve(w);
            }
        }
        float remaining = Math.max(0, w - used);

        float currentX = x;
        for (UIElement child : children) {
            float childWidth;
            if (child.width.type() == UISizeType.FILL) {
                childWidth = totalWeight > 0 ? remaining * child.width.value() / totalWeight : 0;
            } else {
                childWidth = child.width.resolve(w);
            }
            float childHeight;
            if (child.height.type() == UISizeType.FILL) {
                childHeight = h;
            } else {
                childHeight = child.height.resolve(h);
            }
            child.layout(currentX, y, childWidth, childHeight);
            currentX += childWidth;
        }
    }

    private void layoutColumn() {
        float used = 0;
        float totalWeight = 0;

        for (UIElement child : children) {
            if (child.height.type() == UISizeType.FILL) {
                totalWeight += child.height.value();
            } else {
                used += child.height.resolve(w);
            }
        }
        float remaining = Math.max(0, h - used);

        float currentY = y;
        for (UIElement child : children) {
            float childHeight;
            if (child.height.type() == UISizeType.FILL) {
                childHeight = totalWeight > 0 ? remaining * child.height.value() / totalWeight : 0;
            } else {
                childHeight = child.height.resolve(h);
            }
            float childWidth;
            if (child.width.type() == UISizeType.FILL) {
                childWidth = w;
            } else {
                childWidth = child.width.resolve(w);
            }
            child.layout(x, currentY, childWidth, childHeight);
            currentY += childHeight;
        }
    }

    public void render(UIRenderer renderer) {
        if (!visible) {
            return;
        }
        if (a > 0) {
            renderer.drawRectangle(x, y, w, h, r, g, b, a);
        }
        for (UIElement child : children) {
            child.render(renderer);
        }
    }

    public List<UIElement> children() {
        return children;
    }

    public float x() {
        return x;
    }

    public float y() {
        return y;
    }

    public float w() {
        return w;
    }

    public float h() {
        return h;
    }

    public float r() {
        return r;
    }

    public float g() {
        return g;
    }

    public float b() {
        return b;
    }

    public float a() {
        return a;
    }
}
