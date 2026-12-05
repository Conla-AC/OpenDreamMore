package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

final class ScoreboardBackgroundRenderCallback extends Lambda implements Function0 {
    final Scoreboard the;
    final int be;
    final int and;
    final IFontRenderer of;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        GL11.glPushMatrix();

        Scoreboard expect2 = this.the;

        Scoreboard expect3 = this.the;
        GL11.glTranslated(((AbstractHudElement) expect2).of(), ((AbstractHudElement) expect3).a(), 0.0);

        Scoreboard expect4 = this.the;

        Scoreboard expect5 = this.the;

        Scoreboard expect6 = this.the;
        GL11.glScalef(((AbstractHudElement) expect4).be(), ((AbstractHudElement) expect5).be(), ((AbstractHudElement) expect6).be());
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);

        HudAnchor everything2 = ((AbstractHudElement) this.the).say();

        HudAnchor everything3 = ((AbstractHudElement) this.the).say();

        RenderUtilities.and(
                (float) this.be + (everything2.the() == HudHorizontalAnchor.LEFT ? 2.0f : (-2.0F)),
                -2.0F,
                everything3.the() == HudHorizontalAnchor.LEFT ? (-5.0F) : 5.0F,
                this.and + this.of.getFontHeight());
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GL11.glPopMatrix();
    }

    ScoreboardBackgroundRenderCallback(
            Scoreboard expect2, int intValue, int intValue2, IFontRenderer iFontRenderer) {
        super(0);
        this.the = expect2;
        this.be = intValue;
        this.and = intValue2;
        this.of = iFontRenderer;
    }
}
