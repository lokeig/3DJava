package engine.ui.highlevel;

public class UISize {

    private final UISizeType type;
    private final float value;

    private UISize(UISizeType type, float value) {
        this.type = type;
        this.value = value;
    }

    public float resolve(float parentSize) {
        return type == UISizeType.PERCENT ? parentSize * value : value;
    }

    public UISizeType type() {
        return type;
    }

    public float value() {
        return value;
    }

    public static UISize px(float pixels) {
        return new UISize(UISizeType.PIXELS, pixels);
    }

    public static UISize fill(float weight) {
        return new UISize(UISizeType.FILL, weight);
    }

    public static UISize fill() {
        return fill(1.0f);
    }

    public static UISize percent(float percent) {
        return new UISize(UISizeType.PERCENT, percent);
    }

}
