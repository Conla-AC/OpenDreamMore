package net.ccbluex.liquidbounce.internal.synthetic;

import net.ccbluex.liquidbounce.event.EventState;

public final class EnumSwitchMappingsForSneakPhase {
    public static final int[] the;

    static {
        the = new int[EventState.values().length];
        EventState eventState = EventState.PRE;
        EnumSwitchMappingsForSneakPhase.the[((Enum) eventState).ordinal()] = 1;
        EventState eventState2 = EventState.POST;
        EnumSwitchMappingsForSneakPhase.the[((Enum) eventState2).ordinal()] = 2;
    }
}
