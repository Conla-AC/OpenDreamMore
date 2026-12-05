package net.ccbluex.liquidbounce.ui.animation.layout;

public enum LayoutAnimationDirection {
    FORWARDS,
    BACKWARDS;

    public LayoutAnimationDirection the() {
        if (this == FORWARDS) {
            return BACKWARDS;
        }
        return FORWARDS;
    }
}
