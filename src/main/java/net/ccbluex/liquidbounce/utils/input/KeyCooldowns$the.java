package net.ccbluex.liquidbounce.utils.input;

public enum KeyCooldowns$the {
    LEFT(0),
    MIDDLE(1),
    RIGHT(2);

    private int of;
    private static final KeyCooldowns$the[] a;

    private KeyCooldowns$the(int intValue) {
        this.of = intValue;
    }

    private int the() {
        return this.of;
    }

    static int the(KeyCooldowns$the value) {
        return value.the();
    }

    static {
        KeyCooldowns$the[] valueArray = new KeyCooldowns$the[] {LEFT, MIDDLE, RIGHT};

        a = valueArray;
    }
}
