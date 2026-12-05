package net.ccbluex.liquidbounce.ui.client.hud.element;

import java.awt.Color;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum NotificationStatus {
    SUCCESS(new Color(0, 157, 255, 240)),
    ERROR(new Color(255, 0, 0, 200)),
    WARNING(new Color(16121088)),
    INFO(new Color(16121088));

    private static final NotificationStatus[] a;
    @NotNull private Color in;

    static {
        NotificationStatus[] notificationStatusArray = new NotificationStatus[] {SUCCESS, ERROR, WARNING, INFO};

        a = notificationStatusArray;
    }

    @NotNull
    public final Color the() {
        return this.in;
    }

    public final void the(@NotNull Color color) {
        Intrinsics.checkParameterIsNotNull(color, "");
        this.in = color;
    }

    private NotificationStatus(Color color) {
        this.in = color;
    }
}
