package net.ccbluex.liquidbounce.ui.animation;

public enum AnimationDirection {
    FORWARDS,
    BACKWARDS;

    public AnimationDirection the() {
        if (this == FORWARDS) {
            return BACKWARDS;
        }
        return FORWARDS;
    }
}
