package net.ccbluex.liquidbounce.ui.client.hud;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Armor;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Arraylist;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Effects;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notifications;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Scoreboard;
import org.jetbrains.annotations.NotNull;

public final class HudFactory {
    @NotNull
    public final Class[] the() {
        return HUD.in();
    }

    @JvmStatic
    @NotNull
    public final HUD be() {
        AbstractHudElement able2 = new Arraylist(0.0, 0.0, 0.0f, null, 15, null);
        HUD hUD = new HUD();
        AbstractHudElement able3 = new Scoreboard(0.0, 0.0, 0.0f, null, 15, null);
        HUD hUD2 = hUD.the(able2);
        AbstractHudElement able4 = new Armor(0.0, 0.0, 0.0f, null, 15, null);
        HUD hUD3 = hUD2.the(able3);
        AbstractHudElement able5 = new Effects(0.0, 0.0, 0.0f, 7, null);
        HUD hUD4 = hUD3.the(able4);
        AbstractHudElement able6 = new Notifications(0.0, 0.0, 0.0f, null, 15, null);

        return hUD4.the(able5).the(able6);
    }

    private HudFactory() {}

    public HudFactory(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
