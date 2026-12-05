package net.ccbluex.liquidbounce.internal.synthetic;

import net.ccbluex.liquidbounce.event.EventState;

public final class EnumSwitchMappingsForFlyPhase {
    public static final int[] the;

    static {
        the = new int[EventState.values().length];
        EventState eventState = EventState.PRE;
        EnumSwitchMappingsForFlyPhase.the[((Enum) eventState).ordinal()] = 1;
        EventState eventState2 = EventState.POST;
        EnumSwitchMappingsForFlyPhase.the[((Enum) eventState2).ordinal()] = 2;
    }
}
