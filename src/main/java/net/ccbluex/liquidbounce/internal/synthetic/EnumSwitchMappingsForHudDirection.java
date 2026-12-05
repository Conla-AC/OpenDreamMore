package net.ccbluex.liquidbounce.internal.synthetic;

import net.ccbluex.liquidbounce.ui.client.hud.element.elements.TabGuiAction;

public final class EnumSwitchMappingsForHudDirection {
    public static final int[] the;

    static {
        the = new int[TabGuiAction.values().length];
        TabGuiAction sense$the = TabGuiAction.UP;
        EnumSwitchMappingsForHudDirection.the[((Enum) sense$the).ordinal()] = 1;
        TabGuiAction sense$the2 = TabGuiAction.DOWN;
        EnumSwitchMappingsForHudDirection.the[((Enum) sense$the2).ordinal()] = 2;
        TabGuiAction sense$the3 = TabGuiAction.LEFT;
        EnumSwitchMappingsForHudDirection.the[((Enum) sense$the3).ordinal()] = 3;
        TabGuiAction sense$the4 = TabGuiAction.RIGHT;
        EnumSwitchMappingsForHudDirection.the[((Enum) sense$the4).ordinal()] = 4;
        TabGuiAction sense$the5 = TabGuiAction.TOGGLE;
        EnumSwitchMappingsForHudDirection.the[((Enum) sense$the5).ordinal()] = 5;
    }
}
