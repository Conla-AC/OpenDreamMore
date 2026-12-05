package net.ccbluex.liquidbounce.event;

public final class EventStateSwitchMap {
    public static final int[] the;

    static {
        the = new int[EventState.values().length];
        EventState eventState = EventState.PRE;
        EventStateSwitchMap.the[((Enum) eventState).ordinal()] = 1;
        EventState eventState2 = EventState.POST;
        EventStateSwitchMap.the[((Enum) eventState2).ordinal()] = 2;
    }
}
