package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.Value;
import org.lwjgl.opengl.GL11;

final class ScoreboardTextRenderCallback extends Lambda implements Function0 {
    final Scoreboard the;
    final int be;
    final int and;
    final IFontRenderer of;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        int rgb;

        GL11.glPushMatrix();

        Scoreboard expect2 = this.the;

        Scoreboard expect3 = this.the;
        GL11.glTranslated(((AbstractHudElement) expect2).of(), ((AbstractHudElement) expect3).a(), 0.0);

        Scoreboard expect4 = this.the;

        Scoreboard expect5 = this.the;

        Scoreboard expect6 = this.the;
        GL11.glScalef(((AbstractHudElement) expect4).be(), ((AbstractHudElement) expect5).be(), ((AbstractHudElement) expect6).be());

        HudAnchor everything2 = ((AbstractHudElement) this.the).say();
        float f = (float) this.be + (everything2.the() == HudHorizontalAnchor.LEFT ? 2.0f : (-2.0F));
        float floatValue = -2.0F;

        float floatValue2 = ((AbstractHudElement) this.the).say().the() == HudHorizontalAnchor.LEFT ? (-5.0F) : 5.0F;

        float floatValue3 = this.and + this.of.getFontHeight();

        if (!StringsKt__StringsJVMKt.equals((String)((Value) Scoreboard.the(this.the)).get(), "background", true)) {
            Number number = (Number) ((Value) Scoreboard.a(this.the)).get();

            Number number2 = (Number) ((Value) Scoreboard.in(this.the)).get();

            Number number3 = (Number) ((Value) Scoreboard.to(this.the)).get();

            rgb = new Color(number.intValue(), number2.intValue(), number3.intValue()).getRGB();
        } else {
            Number number = (Number) ((Value) Scoreboard.be(this.the)).get();

            Number number4 = (Number) ((Value) Scoreboard.and(this.the)).get();

            Number number5 = (Number) ((Value) Scoreboard.of(this.the)).get();

            rgb = new Color(number.intValue(), number4.intValue(), number5.intValue()).getRGB();
        }
        RenderUtilities.and(f, floatValue, floatValue2, floatValue3, rgb);
        GL11.glPopMatrix();
    }

    ScoreboardTextRenderCallback(
            Scoreboard expect2, int intValue, int intValue2, IFontRenderer iFontRenderer) {
        super(0);
        this.the = expect2;
        this.be = intValue;
        this.and = intValue2;
        this.of = iFontRenderer;
    }
}
