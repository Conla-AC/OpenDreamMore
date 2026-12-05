package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.Format;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.render.PrimitiveRenderUtils;
import net.ccbluex.liquidbounce.render.ShapeDrawUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityUtils;
import net.ccbluex.liquidbounce.utils.render.ColorBlendUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "Target")
public final class Target extends AbstractHudElement {
    private final ListValue styleValue;
    private final BoolValue blurValue;
    private final BoolValue outlineValue;
    private final BoolValue shadowValue;
    private final DecimalFormat a;
    private final FloatValue fadeSpeedValue;
    private float to;
    @NotNull private IFontRenderer have;
    @Nullable private IEntityLivingBase it;
    private float I;
    private final List<Target$RiseParticle> that;

    @NotNull
    public final IFontRenderer recoveredMethod_d107496bbb9c() {
        return this.have;
    }

    public final void the(@NotNull IFontRenderer iFontRenderer) {
        Intrinsics.checkParameterIsNotNull(iFontRenderer, "");

        this.have = iFontRenderer;
    }

    @Nullable
    public final IEntityLivingBase they() {
        return this.it;
    }

    public final void the(@Nullable IEntityLivingBase iEntityLivingBase) {
        this.it = iEntityLivingBase;
    }

    public final float at() {
        return this.I;
    }

    public final void of(float f) {
        this.I = f;
    }

    @NotNull
    @Override
    public Border you() {
        IFontRenderer fontRenderer = FontCatalog.it;
        Intrinsics.checkExpressionValueIsNotNull(FontCatalog.it, "");

        this.have = fontRenderer;

        IEntityLivingBase entity = LiquidBounce.INSTANCE.getCombatManager().getTarget();
        if (MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            entity = MinecraftInstance.mc.getThePlayer();
        }

        if (MinecraftInstance.classProvider.isGuiChat(MinecraftInstance.mc.getCurrentScreen())) {
            entity = MinecraftInstance.mc.getThePlayer();
        }

        float floatValue;

        String style = (String) this.styleValue.get();

        if (style == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text = style.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        float floatValue2;
        if (!Intrinsics.areEqual(text, "liquidwing")) {

            floatValue2 = 128.0F;
        } else {
            floatValue2 = 150.0F;
        }

        floatValue = floatValue2;

        style = (String) this.styleValue.get();

        if (style == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        text = style.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        boolean flag = Intrinsics.areEqual(text, "novoline");
        if (!flag && flag) {}

        String style2 = (String) this.styleValue.get();

        if (style2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        float floatValue3;

        text = style2.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        if (!Intrinsics.areEqual(text, "liquidwing")) {
            floatValue3 = 36.0F;
        } else {
            floatValue3 = 40.0F;
        }

        float floatValue4 = floatValue3;

        String style3 = (String) this.styleValue.get();

        if (style3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        text = style3.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        if (Intrinsics.areEqual(text, "novoline")) {}

        float floatValue5 = entity != null ? 0.0F : 1.0F;
        float floatValue6 = this.I;
        float floatValue7 = floatValue5 - this.I;

        float floatValue8 = 4.5F;

        this.I = floatValue6 + floatValue7 / (float) Math.pow(2.0F, floatValue8) * RenderUtilities.the;

        this.I = RangesKt___RangesKt.coerceIn(this.I, 0.0F, 1.0F);
        if (entity != null) {
            this.it = entity;
        } else {
            if (this.I >= 1.0F) {
                this.it = (IEntityLivingBase) null;
            }
        }

        if (this.it == null) {
            this.to = 0.0F;
            return new Border(0.0F, 0.0F, floatValue, floatValue4);
        }

        String style4 = (String) this.styleValue.get();

        if (style4 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        text = style4.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        if (!text.equals("novoline")) {
            String style5 = (String) this.styleValue.get();

            if (style5 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            text = style5.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            if (!Intrinsics.areEqual(text, "liquidwing")) {

                byte byteValue = 38;
                if (this.it == null) {
                    Intrinsics.throwNpe();
                }

                String name = this.it.getName();
                int intValue;
                if (name != null) {
                    IFontRenderer fontRendererObj = MinecraftInstance.mc.getFontRendererObj();
                    byte byteValue2 = 38;

                    int stringWidth = fontRendererObj.getStringWidth(name);
                    byteValue = byteValue2;
                    intValue = stringWidth;
                } else {
                    intValue = 0;
                }

                floatValue = RangesKt___RangesKt.coerceAtLeast(byteValue + intValue, 100);
            } else {
                byte byteValue3 = 38;
                if (this.it == null) {
                    Intrinsics.throwNpe();
                }

                String name2 = this.it.getName();
                int intValue2;
                if (name2 != null) {
                    IFontRenderer fontRendererObj2 = MinecraftInstance.mc.getFontRendererObj();
                    byte byteValue4 = 38;

                    int stringWidth2 = fontRendererObj2.getStringWidth(name2);
                    byteValue3 = byteValue4;
                    intValue2 = stringWidth2;
                } else {
                    intValue2 = 0;
                }

                floatValue = RangesKt___RangesKt.coerceAtLeast(byteValue3 + intValue2, 80);
            }
        } else {

            byte byteValue5 = 38;
            if (this.it == null) {
                Intrinsics.throwNpe();
            }
            String name3 = this.it.getName();
            int intValue3;
            if (name3 != null) {
                IFontRenderer fontRendererObj3 = MinecraftInstance.mc.getFontRendererObj();
                byte byteValue6 = 38;

                int stringWidth3 = fontRendererObj3.getStringWidth(name3);
                byteValue5 = byteValue6;
                intValue3 = stringWidth3;
            } else {
                intValue3 = 0;
            }
            floatValue = RangesKt___RangesKt.coerceAtLeast(byteValue5 + intValue3, 80);
        }

        float floatValue9 = this.I;
        floatValue8 = this.I;
        float floatValue10 = floatValue / 2.0F * floatValue9;
        float floatValue11 = floatValue4 / 2.0F * floatValue8;
        GL11.glPushMatrix();
        GL11.glTranslatef(floatValue10, floatValue11, 0.0F);
        GL11.glScalef(1.0F - floatValue9, 1.0F - floatValue8, 1.0F - floatValue9);

        String style6 = (String) this.styleValue.get();

        if (style6 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        text = style6.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        if (!text.equals("novoline")) {
            style6 = (String) this.styleValue.get();

            if (style6 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            text = style6.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            if (!Intrinsics.areEqual(text, "liquidwing")) {
                if (this.it == null) {
                    Intrinsics.throwNpe();
                }

                this.the(this.it, floatValue, floatValue4);
            } else {
                if (this.it == null) {
                    Intrinsics.throwNpe();
                }

                this.be(this.it);
            }
        } else {
            if (this.it == null) {
                Intrinsics.throwNpe();
            }

            this.be(this.it, floatValue, floatValue4);
        }

        GL11.glPopMatrix();
        GlStateManager.func_179117_G();
        return new Border(0.0F, 0.0F, floatValue, floatValue4);
    }

    private final void the(IEntityLivingBase iEntity2, float floatValue, float floatValue2) {

        if (!(this.to < 0) && !(this.to > iEntity2.getMaxHealth())) {
            double doubleValue = Math.abs(this.to - iEntity2.getHealth());
            long longValue = 507359145L;
            longValue <<= 23552;
            if (doubleValue
                    < Double.longBitsToDouble(longValue ^ 2019374950L ^ 4576918228668681396L)) {
                this.to = iEntity2.getHealth();
            }
        } else {
            this.to = iEntity2.getHealth();
        }

        if ((Boolean) this.blurValue.get()) {
            GL11.glTranslated(-this.of(), -this.a(), 0.0);
            GL11.glPushMatrix();
            ShapeDrawUtils.the((float) this.of(), (float) this.a(), floatValue, floatValue2);
            GL11.glPopMatrix();
            GL11.glTranslated(this.of(), this.a(), 0.0);
        }

        double doubleValue2 = floatValue;
        double doubleValue3 = floatValue2;

        RenderUtilities.be(0.0, 0.0, doubleValue2, doubleValue3, new Color(0, 0, 0, 70).getRGB());

        Module hUDModule = LiquidBounce.INSTANCE.getModuleManager().getModule(HUD.class);
        if (hUDModule == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.HUD");
        }

        HUD hUDModule2 = (HUD) hUDModule;

        int intValue = ((Number) CustomColor.the.get()).intValue();

        int intValue2 = ((Number) CustomColor.be.get()).intValue();

        Number number = (Number) CustomColor.and.get();
        Color color = new Color(intValue, intValue2, number.intValue());

        int intValue3 = ((Number) CustomColor.of.get()).intValue();

        int intValue4 = ((Number) CustomColor.a.get()).intValue();

        Number number2 = (Number) CustomColor.in.get();
        Color color2 = new Color(intValue3, intValue4, number2.intValue());

        double doubleValue4 = floatValue;

        RenderUtilities.of(0.0, floatValue2 - 2.0D, 0.0 + this.to / iEntity2.getMaxHealth() * doubleValue4, (double) floatValue2, color2.getRGB(), color.getRGB());
        float floatValue3 = this.to;

        this.to = floatValue3 + (iEntity2.getHealth() - this.to) / (float) Math.pow(2.0F, 10.0F - ((Number) this.fadeSpeedValue.get()).floatValue()) * RenderUtilities.the;
        String name = iEntity2.getName();
        if (name != null) {
            this.have.drawStringWithShadow(name, 36, 7, 16777215);
        }

        IFontRenderer have = this.have;

        StringBuilder textBuilder = new StringBuilder().append("Distance: ");
        DecimalFormat decimalFormat = this.a;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        have.drawStringWithShadow(textBuilder.append(decimalFormat.format(EntityUtils.the(player, iEntity2))).toString(), 36, 19, 16777215);
        IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        INetworkPlayerInfo playerInfo = netHandler.getPlayerInfo(player2.getUniqueID());
        if (MinecraftInstance.classProvider.isEntityPlayer(iEntity2)) {
            playerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntity2.getUniqueID());
        }

        if (playerInfo != null) {
            IResourceLocation locationSkin;
            locationSkin = playerInfo.getLocationSkin();

            float floatValue4 = (iEntity2.getHurtTime() - (iEntity2.getHurtTime() == 0 ? 0.0F : Minecraft.func_71410_x().field_71428_T.field_194147_b)) / 10.0F;
            GL11.glColor4f(1.0F, 1 - floatValue4, 1 - floatValue4, 1.0F);
            float floatValue5;

            if (floatValue4 != 0.0F) {
                float floatValue6;
                int intValue5 = (floatValue6 = floatValue4 - 0.5F) == 0.0F ? 0 : (floatValue6 < 0.0F ? -1 : 1);
                if (intValue5 >= 0) {
                    floatValue3 = 0.2F;
                    floatValue3 *= floatValue4 - 0.5F;
                    floatValue5 = 0.8F + floatValue3 * 2;

                } else {
                    float floatValue7 = 1;
                    floatValue3 = 0.2F * floatValue4;
                    floatValue5 = floatValue7 - floatValue3 * 2;
                }
            } else {

                floatValue5 = 1.0F;
            }

            float floatValue8 = floatValue5;

            byte byteValue = 30;
            GL11.glPushMatrix();
            GL11.glScalef(floatValue8, floatValue8, floatValue8);
            float floatValue9 = byteValue;

            float floatValue10 = floatValue9 * 0.5F * (1 - floatValue8) / floatValue8;
            floatValue3 = byteValue;

            GL11.glTranslatef(floatValue10, floatValue3 * 0.5F * (1 - floatValue8) / floatValue8, 0.0F);
            MinecraftInstance.mc.getTextureManager().bindTexture(locationSkin);

            RenderUtilities.the(3, 5, 8.0F, 8.0F, 8, 8, byteValue, byteValue, 64.0F, 64.0F);
            GL11.glPopMatrix();
        }
    }

    private final void be(IEntityLivingBase entityLivingBase, float floatValue, float floatValue2) {
        String name;
        int hurtTime;
        byte byteValue = 2;

        Module hUDModule = LiquidBounce.INSTANCE.getModuleManager().getModule(HUD.class);
        if (hUDModule == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.HUD");
        }

        HUD hUDModule2 = (HUD) hUDModule;
        if (entityLivingBase != null) {
            if (!(!(this.to < 0) && !(this.to > entityLivingBase.getMaxHealth()))
                    || (double) Math.abs(this.to - entityLivingBase.getHealth())
                            < Double.longBitsToDouble(4576918229304087675L << 27648)) {
                this.to = entityLivingBase.getHealth();
            }

            int intValue = ((Number) CustomColor.the.get()).intValue();

            int intValue2 = ((Number) CustomColor.be.get()).intValue();

            Number number = (Number) CustomColor.and.get();
            Color color = new Color(intValue, intValue2, number.intValue());

            intValue = ((Number) CustomColor.of.get()).intValue();

            intValue2 = ((Number) CustomColor.a.get()).intValue();

            Number number2 = (Number) CustomColor.in.get();
            Color color2 = new Color(intValue, intValue2, number2.intValue());
            double doubleValue = floatValue;
            double doubleValue2 = floatValue2;

            int rgb = new Color(0, 0, 0, 30).getRGB();

            Boolean outline = (Boolean) this.outlineValue.get();
            int rgb2;
            if (outline) {
                rgb2 = color.getRGB();

                rgb2 = RenderUtilities.be(rgb2, 0.4F);
            } else {
                rgb2 = new Color(0, 0, 0, 80).getRGB();
            }

            RenderUtilities.be(0.0, 0.0, doubleValue, doubleValue2, 0.5D, rgb, rgb2);

            if ((Boolean) this.shadowValue.get()) {

                RenderUtilities.be(0.0F, 0.0F, (float) floatValue, (float) floatValue2, 255.0F);
            }

            if ((Boolean) this.blurValue.get()) {
                GL11.glTranslated(-this.of(), -this.a(), 0.0);
                PrimitiveRenderUtils.the((float)(this.of() + 0.0F), (float)(this.a() + 0.0F), (float) floatValue, (float) floatValue2);
                GL11.glTranslated(this.of(), this.a(), 0.0);
            }

            RenderUtilities.be(36.0D, 17.0D, (double) floatValue - 4, 27.0D, new Color(35, 35, 35, 20).getRGB());

            RenderUtilities.of(36.0D, 17.0D, 36.0D + this.to / entityLivingBase.getMaxHealth() * (floatValue - 40), 27.0D, color2.getRGB(), color.getRGB());

            this.have.drawCenteredString(
                    ""
                            + String.valueOf((int)(entityLivingBase.getHealth() / entityLivingBase.getMaxHealth() * 1000.0D) / 10.0F)
                            + "%",
                    36.0F + (floatValue - 40) / 2.0F,
                    19.0F,
                    -1,
                    true);

            this.to = this.to + (entityLivingBase.getHealth() - this.to) / (float) Math.pow(2.0F, 10.0F - ((Number) this.fadeSpeedValue.get()).floatValue()) * RenderUtilities.the;
            name = entityLivingBase.getName();
            if (name != null) {
                String text = name;

                this.have.drawStringWithShadow(text, 36, 5, 16777215);
            }

            IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            INetworkPlayerInfo playerInfo = netHandler.getPlayerInfo(player.getUniqueID());
            if (MinecraftInstance.classProvider.isEntityPlayer(entityLivingBase)) {
                playerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(entityLivingBase.getUniqueID());
            }

            if (playerInfo != null) {
                IResourceLocation locationSkin;
                int hurtTime2;
                float field_194147_b;

                locationSkin = playerInfo.getLocationSkin();
                hurtTime2 = entityLivingBase.getHurtTime();
                hurtTime = entityLivingBase.getHurtTime();
                if (hurtTime == 0) {
                    field_194147_b = 0.0F;
                } else {
                    field_194147_b = Minecraft.func_71410_x().field_71428_T.field_194147_b;
                }

                float floatValue3 = (hurtTime2 - field_194147_b) / 10.0F;
                GL11.glColor4f(1.0F, 1 - floatValue3, 1 - floatValue3, 1.0F);
                float floatValue4;
                if (floatValue3 != 0.0F) {

                    if (!(floatValue3 < 0.5F)) {

                        floatValue4 = 0.8F + 0.2F * (floatValue3 - 0.5F) * byteValue;
                    } else {
                        float floatValue5 = 1;

                        floatValue4 = floatValue5 - 0.2F * floatValue3 * byteValue;
                    }
                } else {
                    floatValue4 = 1.0F;
                }

                float floatValue6 = floatValue4;
                byte byteValue2 = 30;
                GL11.glPushMatrix();
                GL11.glScalef(floatValue6, floatValue6, floatValue6);
                float floatValue7 = byteValue2 * 0.5F * (1 - floatValue6) / floatValue6;
                float floatValue8 = byteValue2;

                GL11.glTranslatef(floatValue7, floatValue8 * 0.5F * (1 - floatValue6) / floatValue6, 0.0F);
                MinecraftInstance.mc.getTextureManager().bindTexture(locationSkin);

                RenderUtilities.the(byteValue, byteValue, 8.0F, 8.0F, 8, 8, byteValue2, byteValue2, 64.0F, 64.0F);
                GL11.glPopMatrix();
            }
        }
    }

    private final void be(IEntityLivingBase iEntityLivingBase) {
        String name = iEntityLivingBase.getName();
        if (name == null) {
            Intrinsics.throwNpe();
        }
        float floatValue = 26.0F + (float) RangesKt___RangesKt.coerceAtLeast(FontCatalog.t.getStringWidth(name), 70);

        Number number = (Number) ((Value) CustomColor.the).get();

        Number number2 = (Number) ((Value) CustomColor.be).get();

        Number number3 = (Number) ((Value) CustomColor.and).get();

        Number number4 = (Number) ((Value) CustomColor.to).get();
        Color color = new Color(number.intValue(), number2.intValue(), number3.intValue(), number4.intValue());

        Number number5 = (Number) ((Value) CustomColor.the).get();

        Number number6 = (Number) ((Value) CustomColor.be).get();

        Number number7 = (Number) ((Value) CustomColor.and).get();

        Number number8 = (Number) ((Value) CustomColor.to).get();
        Color color2 = new Color(number5.intValue(), number6.intValue(), number7.intValue(), number8.intValue());

        Number number9 = (Number) ((Value) CustomColor.of).get();

        Number number10 = (Number) ((Value) CustomColor.a).get();

        Number number11 = (Number) ((Value) CustomColor.in).get();

        Number number12 = (Number) ((Value) CustomColor.have).get();
        Color color3 = new Color(number9.intValue(), number10.intValue(), number11.intValue(), number12.intValue());

        Number number13 = (Number) ((Value) CustomColor.of).get();

        Number number14 = (Number) ((Value) CustomColor.a).get();

        Number number15 = (Number) ((Value) CustomColor.in).get();

        Number number16 = (Number) ((Value) CustomColor.have).get();
        Color color4 = new Color(number13.intValue(), number14.intValue(), number15.intValue(), number16.intValue());

        ShapeRenderer.the(0.0f, 0.0f, floatValue, 28.0F, ((Number)((Value) CustomColor.it).get()).floatValue(), ColorBlendUtils.the(color4, 0.85F), color, color3, color2);

        if (this.to > iEntityLivingBase.getHealth()) {
            ShapeRenderer.the(
                    0.0f,
                    0.0f,
                    floatValue * (iEntityLivingBase.getHealth() / iEntityLivingBase.getMaxHealth()),
                    28.0F,
                    4.5F,
                    ColorBlendUtils.the(color4, 0.85F),
                    color,
                    color3,
                    color2);
        }
        float floatValue2 = (float) iEntityLivingBase.getHurtTime() / 10.0F;
        INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.getUniqueID());
        if (iNetworkPlayerInfo != null) {
            this.the(iNetworkPlayerInfo.getLocationSkin(), 24, 24, floatValue2);
        }
        String name2 = iEntityLivingBase.getName();
        if (name2 == null) {
            Intrinsics.throwNpe();
        }

        Color color5 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color5, "");

        FontCatalog.n.drawString(name2, 32.0F, 7.0F, color5.getRGB(), true);

        String text = "HP: " + ((Format) this.a).format(Float.valueOf(iEntityLivingBase.getHealth()));

        Color color7 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color7, "");

        FontCatalog.n.drawString(text, 32.0F, 17.0F, color7.getRGB(), true);

        float floatValue3 = 10.0F - ((Number) ((Value) this.fadeSpeedValue).get()).floatValue();
        float floatValue4 = iEntityLivingBase.getHealth() - this.to;

        this.to = this.to + floatValue4 / (float) Math.pow(2.0f, floatValue3) * (float) RenderUtilities.the;
        Border border = new Border(0.0f, 0.0f, floatValue, 28.0F);

        ((AbstractHudElement) this).the(border);
    }

    private final void the(
            IResourceLocation iResourceLocation, int intValue, int intValue2, float f) {
        GL11.glColor4f(1.0f, 1.0f - f, 1.0f - f, 1.0f);
        MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
        Gui.func_152125_a(2, 2, 8.0F, 8.0F, 8, 8, intValue, intValue2, 64.0F, 64.0F);
    }

    public Target() {
        super(0.0, 0.0, 0.0f, null, 15, null);
        List list;
        String[] stringArray = new String[] {"Novoline", "LiquidWing", "LiquidBounce"};

        this.styleValue = new ListValue("Style", stringArray, "Novoline");
        this.blurValue = new BoolValue("Blur", false);
        this.outlineValue = new BoolValue("Outline", false);
        this.shadowValue = new BoolValue("Shadow", true);
        this.a = new DecimalFormat("##0.00", new DecimalFormatSymbols(Locale.ENGLISH));
        this.fadeSpeedValue = new FloatValue("FadeSpeed", 2.0f, 1.0f, 9.0F);
        IFontRenderer iFontRenderer = FontCatalog.it;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");
        this.have = iFontRenderer;

        this.that = list = (List) new ArrayList();
    }
}
