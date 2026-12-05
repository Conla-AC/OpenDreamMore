package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.enums.MaterialType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.render.entity.IRenderItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudVerticalAnchor;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf.SfFont15;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf.SfFont18;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "Armor")
public final class Armor extends AbstractHudElement {
    private final ListValue alignmentValue;
    @NotNull private final IntegerValue redValue;
    @NotNull private final IntegerValue greenValue;
    @NotNull private final IntegerValue blueValue;
    @NotNull private final IntegerValue alphaValue;

    @NotNull
    public final IntegerValue getRedValue() {
        return this.redValue;
    }

    @NotNull
    public final IntegerValue getGreenValue() {
        return this.greenValue;
    }

    @NotNull
    public final IntegerValue getBlueValue() {
        return this.blueValue;
    }

    @NotNull
    public final IntegerValue but() {
        return this.alphaValue;
    }

    @Override
    @NotNull
    public Border you() {
        Border border;

        if (MinecraftInstance.mc.getPlayerController().isNotCreative()) {
            GL11.glPushMatrix();
            IRenderItem iRenderItem = MinecraftInstance.mc.getRenderItem();
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            boolean insideOfMaterial = player.isInsideOfMaterial(MinecraftInstance.classProvider.getMaterialEnum(MaterialType.WATER));

            Number number = (Number) ((Value) this.redValue).get();

            Number number2 = (Number) ((Value) this.greenValue).get();

            Number number3 = (Number) ((Value) this.blueValue).get();

            Number number4 = (Number) ((Value) this.alphaValue).get();

            int rgb = new Color(number.intValue(), number2.intValue(), number3.intValue(), number4.intValue()).getRGB();
            int intValue = 1;
            int intValue2 = !insideOfMaterial ? 0 : -10;

            Number number5 = (Number) ((Value) CustomColor.the).get();

            Number number6 = (Number) ((Value) CustomColor.be).get();

            Number number7 = (Number) ((Value) CustomColor.and).get();

            Number number8 = (Number) ((Value) CustomColor.to).get();
            new Color(number5.intValue(), number6.intValue(), number7.intValue(), number8.intValue());

            Number number9 = (Number) ((Value) CustomColor.the).get();

            Number number10 = (Number) ((Value) CustomColor.be).get();

            Number number11 = (Number) ((Value) CustomColor.and).get();

            Number number12 = (Number) ((Value) CustomColor.to).get();
            new Color(number9.intValue(), number10.intValue(), number11.intValue(), number12.intValue());

            Number number13 = (Number) ((Value) CustomColor.of).get();

            Number number14 = (Number) ((Value) CustomColor.a).get();

            Number number15 = (Number) ((Value) CustomColor.in).get();

            Number number16 = (Number) ((Value) CustomColor.have).get();
            new Color(number13.intValue(), number14.intValue(), number15.intValue(), number16.intValue());

            Number number17 = (Number) ((Value) CustomColor.of).get();

            Number number18 = (Number) ((Value) CustomColor.a).get();

            Number number19 = (Number) ((Value) CustomColor.in).get();

            Number number20 = (Number) ((Value) CustomColor.have).get();
            new Color(number17.intValue(), number18.intValue(), number19.intValue(), number20.intValue());

            String alignment = (String) ((Value) this.alignmentValue).get();

            Number number21 = (Number) ((Value) CustomColor.it).get();
            ShapeRenderer.the((float) intValue - 2.0f, -12.0F, 75.0F, 40.0F, number21.floatValue(), new Color(0, 0, 0, 200));
            Color color6 = new Color(255, 255, 255);
            FontCatalog.of.drawString("r", (float) intValue + 14.0F, -8.0F, color6.getRGB());
            SfFont18.RENDERER.the((CharSequence) "Armor", (float) intValue + 25.0F, -8.0F, rgb);
            int intValue3 = 3;

            while (true) {

                ItemStack itemStack;
                IItemStack iItemStack;
                if (intValue3 < 0) {
                    MinecraftInstance.classProvider.getGlStateManager().enableAlpha();
                    MinecraftInstance.classProvider.getGlStateManager().disableBlend();
                    MinecraftInstance.classProvider.getGlStateManager().disableLighting();
                    MinecraftInstance.classProvider.getGlStateManager().disableCull();
                    GL11.glPopMatrix();
                    break;
                }
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }
                iItemStack = (IItemStack) player2.getInventory().getArmorInventory().get(intValue3);
                if (iItemStack != null) {
                    Object itemStackValue = MinecraftInstance.mc2.field_71439_g.field_71071_by.field_70460_b.get(intValue3);
                    Intrinsics.checkExpressionValueIsNotNull(itemStackValue, "");
                    itemStack = (ItemStack) itemStackValue;
                    iRenderItem.renderItemIntoGUI(iItemStack, intValue, intValue2);
                    iRenderItem.renderItemOverlays(MinecraftInstance.mc.getFontRendererObj(), iItemStack, intValue, intValue2);
                    GlStateManager.func_179094_E();
                    CharSequence charSequence = String.valueOf(itemStack.func_77958_k() - iItemStack.getItemDamage());
                    float f = (float) intValue + 2.0f;
                    float floatValue = (float) intValue2 + 15.0F;
                    FontRenderer themselves2 = SfFont15.RENDERER;
                    Intrinsics.checkExpressionValueIsNotNull(themselves2, "");
                    SfFont15.RENDERER.the(charSequence, f, floatValue + (float) themselves2.be(), rgb);
                    GlStateManager.func_179121_F();
                    if (!StringsKt__StringsJVMKt.equals(alignment, "Horizontal", true)) {
                        if (StringsKt__StringsJVMKt.equals(alignment, "Vertical", true)) {
                            intValue2 += 18;
                        }
                    } else {
                        intValue += 18;
                    }
                }

                intValue3--;
            }
        }

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.alignmentValue).get(), "Horizontal", true)) {
            border = new Border(0.0f, 0.0f, 18.0F, 72.0F);
            return border;
        }
        border = new Border(0.0f, 0.0f, 72.0F, 17.0F);
        return border;
    }

    private static HudAnchor checkedEverything(HudAnchor value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        return value;
    }

    public Armor(double d, double doubleValue, float f, @NotNull HudAnchor everything2) {
        super(d, doubleValue, f, checkedEverything(everything2));

        this.alignmentValue = new ListValue("Alignment", new String[] {"Horizontal", "Vertical"}, "Horizontal");
        this.redValue = new IntegerValue("Red", 255, 0, 255);
        this.greenValue = new IntegerValue("Green", 255, 0, 255);
        this.blueValue = new IntegerValue("Blue", 255, 0, 255);
        this.alphaValue = new IntegerValue("Alpha", 255, 0, 255);
    }

    public Armor(
            double d,
            double doubleValue,
            float f,
            HudAnchor everything2,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (intValue & 1) != 0 ? (-8.0D) : d,
                (intValue & 2) != 0 ? 57.0D : doubleValue,
                (intValue & 4) != 0 ? 1.0f : f,
                (intValue & 8) != 0
                        ? new HudAnchor(HudHorizontalAnchor.MIDDLE, HudVerticalAnchor.DOWN)
                        : everything2);
    }

    public Armor() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }
}
