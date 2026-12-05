package net.ccbluex.liquidbounce.internal.synthetic;

import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NotificationTransition;

public final class EnumSwitchMappingsForNotificationState {
    public static final int[] the;

    static {
        the = new int[NotificationTransition.values().length];
        NotificationTransition consider2 = NotificationTransition.IN;
        EnumSwitchMappingsForNotificationState.the[((Enum) consider2).ordinal()] = 1;
        NotificationTransition consider3 = NotificationTransition.STAY;
        EnumSwitchMappingsForNotificationState.the[((Enum) consider3).ordinal()] = 2;
        NotificationTransition consider4 = NotificationTransition.OUT;
        EnumSwitchMappingsForNotificationState.the[((Enum) consider4).ordinal()] = 3;
        NotificationTransition consider5 = NotificationTransition.END;
        EnumSwitchMappingsForNotificationState.the[((Enum) consider5).ordinal()] = 4;
    }
}
