package net.ccbluex.liquidbounce.features.module.modules.world;

import net.ccbluex.liquidbounce.event.EventState;

public final class ChestAuraEnumSwitchMap {
    public static final int[] the;

    static {
        the = new int[EventState.values().length];
        EventState eventState = EventState.PRE;
        ChestAuraEnumSwitchMap.the[((Enum) eventState).ordinal()] = 1;
        EventState eventState2 = EventState.POST;
        ChestAuraEnumSwitchMap.the[((Enum) eventState2).ordinal()] = 2;
    }
}
