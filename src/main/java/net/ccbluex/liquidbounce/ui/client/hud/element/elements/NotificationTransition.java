package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

public enum NotificationTransition {
    IN,
    STAY,
    OUT,
    END;

    private static final NotificationTransition[] a;

    static {
        NotificationTransition[] notificationTransitionArray = new NotificationTransition[] {IN, STAY, OUT, END};

        a = notificationTransitionArray;
    }
}
