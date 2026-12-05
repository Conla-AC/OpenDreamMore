package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.render.entity.IRenderItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import org.jetbrains.annotations.NotNull;

@HudElementInfo(the = "Inventory")
public final class Inventory extends AbstractHudElement {
    private final ListValue rectModeValue;

    @NotNull
    @Override
    public Border you() {
        double doubleValue;
        short shortValue;
        float floatValue;
        float floatValue2;
        IFontRenderer fontRenderer;

        shortValue = 255;
        int intValue = ((Number) CustomColor.the.get()).intValue();
        int intValue2 = ((Number) CustomColor.be.get()).intValue();
        int intValue3 = ((Number) CustomColor.and.get()).intValue();
        Number number = (Number) CustomColor.to.get();
        new Color(intValue, intValue2, intValue3, number.intValue());
        int intValue4 = ((Number) CustomColor.the.get()).intValue();
        intValue2 = ((Number) CustomColor.be.get()).intValue();
        int intValue5 = ((Number) CustomColor.and.get()).intValue();
        Number number2 = (Number) CustomColor.to.get();
        new Color(intValue4, intValue2, intValue5, number2.intValue());
        int intValue6 = ((Number) CustomColor.of.get()).intValue();
        intValue2 = ((Number) CustomColor.a.get()).intValue();
        int intValue7 = ((Number) CustomColor.in.get()).intValue();
        Number number3 = (Number) CustomColor.have.get();
        new Color(intValue6, intValue2, intValue7, number3.intValue());
        int intValue8 = ((Number) CustomColor.of.get()).intValue();
        intValue2 = ((Number) CustomColor.a.get()).intValue();
        int intValue9 = ((Number) CustomColor.in.get()).intValue();
        Number number4 = (Number) CustomColor.have.get();
        new Color(intValue8, intValue2, intValue9, number4.intValue());
        doubleValue = -12.0D;
        float floatValue3 = (float) doubleValue;

        floatValue = 174.0F;

        floatValue2 = ((Number) CustomColor.it.get()).floatValue();

        ShapeRenderer.the(0.0F, floatValue3, floatValue, 76.0F, floatValue2, new Color(0, 0, 0, 200));
        fontRenderer = FontCatalog.from;

        floatValue = 53.0F;
        if (!((String) this.rectModeValue.get()).equals("SB")
                && !((String) this.rectModeValue.get()).equals("None")) {
            floatValue2 = 4.0F;
        } else {
            floatValue2 = 7.0F;
        }

        fontRenderer.drawString("m", floatValue, (float)(doubleValue + floatValue2), new Color((int) shortValue, (int) shortValue, (int) shortValue, (int) shortValue).getRGB());
        fontRenderer = FontCatalog.by;
        floatValue = 65.0F;
        if (!((String) this.rectModeValue.get()).equals("SB")
                && !((String) this.rectModeValue.get()).equals("None")) {
            floatValue2 = 4.0F;
        } else {
            floatValue2 = 6.0F;
        }

        float floatValue4 = (float) (doubleValue + floatValue2);

        fontRenderer.drawString("Inventory", floatValue, floatValue4, new Color((int) shortValue, (int) shortValue, (int) shortValue, (int) shortValue).getRGB());
        RenderHelper.func_74520_c();

        this.the(9, 17, 6, 6);

        this.the(18, 26, 6, 24);

        this.the(27, 35, 6, 42);
        RenderHelper.func_74518_a();
        GlStateManager.func_179141_d();
        GlStateManager.func_179084_k();
        GlStateManager.func_179140_f();
        floatValue4 = (float) doubleValue;

        floatValue2 = 174.0F;

        return new Border(0.0F, floatValue4, floatValue2, 66.0F);
    }

    private final void the(int intValue, int intValue2, int intValue3, int intValue4) {
        int intValue5 = intValue3;
        int intValue6 = intValue;

        if (intValue6 <= intValue2) {
            while (true) {
                intValue5 += 18;
                IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                if (player == null) {
                    Intrinsics.throwNpe();
                }
                IItemStack iItemStack;
                if ((iItemStack = player.getInventoryContainer().getSlot(intValue6).getStack())
                        != null) {
                    MinecraftInstance.mc.getRenderItem().renderItemAndEffectIntoGUI(iItemStack, intValue5 - 18, intValue4);
                    IRenderItem iRenderItem = MinecraftInstance.mc.getRenderItem();
                    IFontRenderer iFontRenderer = FontCatalog.at;
                    Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");
                    iRenderItem.renderItemOverlays(iFontRenderer, iItemStack, intValue5 - 18, intValue4);
                }
                if (intValue6 == intValue2) break;
                ++intValue6;
            }
        }
    }

    public Inventory(double d, double doubleValue) {
        super(d, doubleValue, 0.0f, null, 12, null);
        this.rectModeValue = new ListValue("RectMode", new String[] {"SB", "None"}, "SB");
    }

    public Inventory(
            double d,
            double doubleValue,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this((intValue & 1) != 0 ? 300.0D : d, (intValue & 2) != 0 ? 50.0D : doubleValue);
    }

    public Inventory() {
        this(0.0, 0.0, 3, (DefaultConstructorMarker) null);
    }
}
