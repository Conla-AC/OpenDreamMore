package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

public enum TabGuiAction {
    UP,
    DOWN,
    LEFT,
    RIGHT,
    TOGGLE;

    private static final TabGuiAction[] in;

    static {
        TabGuiAction[] tabGuiActionArray = new TabGuiAction[] {UP, DOWN, LEFT, RIGHT, TOGGLE};

        in = tabGuiActionArray;
    }
}
