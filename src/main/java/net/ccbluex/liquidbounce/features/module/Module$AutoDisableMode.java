package net.ccbluex.liquidbounce.features.module;

public enum Module$AutoDisableMode {
    WORLDCHANGE("WorldChange"),
    DEAD("Dead"),
    LAG("Lag"),
    NONE("None");

    private static final Module$AutoDisableMode[] a;

    static {
        Module$AutoDisableMode[] autoDisableModeArray = new Module$AutoDisableMode[] {WORLDCHANGE, DEAD, LAG, NONE};

        a = autoDisableModeArray;
    }

    private Module$AutoDisableMode(String text) {}
}
