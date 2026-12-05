package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ccbluex.liquidbounce.internal.throwable.LegacyThrowableSlotQuestion;
import net.ccbluex.liquidbounce.ui.client.accounts.TextFieldFocusCycler;

public final class NewRadarCompanion {
    private NewRadarCompanion() {}

    public NewRadarCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static Throwable h(Throwable throwable) {
        if (LegacyThrowableSlotQuestion.F != null) {
            Throwable throwable2;
            TextFieldFocusCycler.w = throwable2 = throwable;
        }
        return throwable;
    }
}
