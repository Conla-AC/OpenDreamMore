package net.ccbluex.liquidbounce.ui.client.clickgui;

public enum ClickGuiInputEvent {
    DRAW,
    CLICK,
    RELEASE;

    private static final ClickGuiInputEvent[] of;

    static {
        ClickGuiInputEvent[] clickGuiInputEventArray = new ClickGuiInputEvent[] {DRAW, CLICK, RELEASE};

        of = clickGuiInputEventArray;
    }
}
