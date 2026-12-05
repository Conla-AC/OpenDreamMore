package net.ccbluex.liquidbounce.ui.font.managed;

public enum FontResource {
    FIXEDSYS("tahoma.ttf"),
    ICONFONT("stylesicons.ttf"),
    Check("check.ttf"),
    SF("SF.ttf"),
    SFBOLD("SFBOLD.ttf"),
    JelloMedium("jellomedium.ttf"),
    Tahoma("tahoma.ttf"),
    JelloLight("jellolight.ttf"),
    csgoicon("icomoon.ttf");

    private final String resourcePath;
    private static final FontResource[] that;

    private FontResource(String text) {
        this.resourcePath = text;
    }

    public String the() {
        return this.resourcePath;
    }

    static {
        FontResource[] fontResourceArray = new FontResource[] { FIXEDSYS, ICONFONT, Check, SF, SFBOLD, JelloMedium, Tahoma, JelloLight, csgoicon };

        that = fontResourceArray;
    }
}
