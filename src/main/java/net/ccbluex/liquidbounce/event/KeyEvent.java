package net.ccbluex.liquidbounce.event;

public final class KeyEvent extends Event {
    private final int key;

    public final int getKey() {
        return this.key;
    }

    public KeyEvent(int intValue) {
        this.key = intValue;
    }
}
