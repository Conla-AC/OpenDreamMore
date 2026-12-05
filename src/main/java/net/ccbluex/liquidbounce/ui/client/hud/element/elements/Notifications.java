package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudVerticalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.NotificationStatus;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "Notifications", be = true)
public final class Notifications extends AbstractHudElement {
    private final Notification the;

    @Nullable
    @Override
    public Border you() {
        int intValue;
        List valueList = new ArrayList();
        int intValue2 = 0;

        HUD hud = LiquidBounce.INSTANCE.getHud();

        for (Notification notification : (List<Notification>) (List<?>) hud.be()) {
            GL11.glPushMatrix();

            if (notification.the(intValue2, (float) this.of(), (float) this.a(), this.be(), this)) {
                valueList.add(notification);
            }

            GL11.glPopMatrix();
            intValue = intValue2 + 18;
            intValue2 = intValue - 17;
        }

        for (Notification notification2 : (List<Notification>) (List<?>) valueList) {
            LiquidBounce.INSTANCE.getHud().be().remove(notification2);
        }

        if (MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            if (!LiquidBounce.INSTANCE.getHud().be().contains(this.the)) {
                LiquidBounce.INSTANCE.getHud().the(this.the);
            }

            NotificationTransition consider2 = NotificationTransition.STAY;

            this.the.the(consider2);

            this.the.the(System.currentTimeMillis());

            float floatValue = -this.the.and();
            Notification notification3 = this.the;
            return new Border(floatValue, -notification3.of(), 0.0F, 0.0F);
        }

        return null;
    }

    public final void recoveredMethod_8572e9ca2490() {}

    private static HudAnchor checkedMarketEverything(HudAnchor value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        return value;
    }

    public Notifications(double d, double doubleValue, float f, @NotNull HudAnchor everything2) {
        super(d, doubleValue, f, checkedMarketEverything(everything2));
        this.the = new Notification("Notification", "This is example", NotificationStatus.INFO, 0, 0, 24, null);
    }

    public Notifications(
            double d,
            double doubleValue,
            float f,
            HudAnchor everything2,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (intValue & 1) != 0 ? 0.0 : d,
                (intValue & 2) != 0 ? 0.0 : doubleValue,
                (intValue & 4) != 0 ? 1.0f : f,
                (intValue & 8) != 0
                        ? new HudAnchor(HudHorizontalAnchor.RIGHT, HudVerticalAnchor.DOWN)
                        : everything2);
    }

    public Notifications() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }
}
