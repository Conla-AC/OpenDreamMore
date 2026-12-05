package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.client.render.entity.IRenderItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.injection.backend.ExtractedFunctionsImpl;
import net.ccbluex.liquidbounce.render.PrimitiveRenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.ColorUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "TargetHud")
public final class TargetHud extends AbstractHudElement {
    private final ListValue styleValue;
    private final BoolValue blurValue;
    private final BoolValue cFontValue;
    private final BoolValue outlineValue;
    private final DecimalFormat a;
    private final FloatValue fadeSpeedValue;
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;
    private final IntegerValue r2Value;
    private final IntegerValue g2Value;
    private final IntegerValue b2Value;
    private float you;
    private IFontRenderer he;
    @Nullable private IEntityLivingBase with;
    private float on;

    public final IFontRenderer recoveredMethod_6659769c8084() {
        return this.he;
    }

    public final void the(IFontRenderer iFontRenderer) {
        this.he = iFontRenderer;
    }

    @Nullable
    public final IEntityLivingBase they() {
        return this.with;
    }

    public final void the(@Nullable IEntityLivingBase iEntityLivingBase) {
        this.with = iEntityLivingBase;
    }

    public final float at() {
        return this.on;
    }

    public final void of(float f) {
        this.on = f;
    }

    public final float the(float f, float floatValue, long l, int intValue) {
        float floatValue2 = floatValue;
        long longValue = l;
        float floatValue3 = floatValue2 - f;
        if (longValue < 1L) {
            longValue = 1L;
        }
        double d;
        if (floatValue3 > (float) intValue) {
            d = (double)((long) intValue * longValue / 16L) < 0.25D ? 0.5D : (double)((long) intValue * longValue / 16L);
            if (!((floatValue2 = (float) ((double) floatValue2 - d)) < f)) return floatValue2;
            return f;
        }
        if (!(floatValue3 < (float) (-intValue))) return f;

        d = (double)((long) intValue * longValue / 16L) < 0.25D ? 0.5D : (double)((long) intValue * longValue / 16L);
        if (!((floatValue2 = (float) ((double) floatValue2 + d)) > f)) return floatValue2;
        return f;
    }

    @Override
    @NotNull
    public Border you() {
        float f;
        float floatValue;
        IEntityLivingBase entity;
        String style;
        int intValue;
        IEntityLivingBase entity2;
        int intValue2;
        String style2;
        int intValue3;
        int intValue4;
        int intValue5;
        int intValue6;
        int intValue7;
        int intValue8;
        int intValue9;
        int intValue10;
        intValue5 = 38;
        intValue3 = 100;
        if (((Boolean) ((Value) this.cFontValue).get()).booleanValue()) {
            this.he = FontCatalog.t;
        } else {
            this.he = MinecraftInstance.mc.getFontRendererObj();
        }
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<KillAura> type = KillAura.class;
        Module module2 = he2.getModuleManager().getModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }
        IEntityLivingBase entity3 = ((KillAura) module2).getTarget();
        if (entity3 == null) {
            entity3 = !MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen()) ? null : MinecraftInstance.mc.getThePlayer();
        }
        IEntityLivingBase entity4 = entity3;
        String style3 = (String) ((Value) this.styleValue).get();
        String text = style3;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        if (text2.equals("liquidwing")) {
            floatValue = 150.0F;
        } else {
            style3 = (String) ((Value) this.styleValue).get();

            String text3 = style3;
            if (text3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text4 = text3.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text4, "");
            if (text4.equals("astro")) {
                floatValue = 90.0F;
            } else {
                style3 = (String) ((Value) this.styleValue).get();

                String text5 = style3;
                if (text5 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }

                String text6 = text5.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text6, "");
                if (text6.equals("wtf")) {
                    floatValue = 100.0F;
                } else {
                    style3 = (String) ((Value) this.styleValue).get();

                    String text7 = style3;
                    if (text7 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text8 = text7.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text8, "");
                    if (text8.equals("nameless")) {
                        floatValue = 100.0F;
                    } else {
                        style3 = (String) ((Value) this.styleValue).get();

                        String text9 = style3;
                        if (text9 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String text10 = text9.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(text10, "");
                        if (text10.equals("vape")) {
                            floatValue = 90.0F;
                        } else {
                            style3 = (String) ((Value) this.styleValue).get();

                            String text11 = style3;
                            if (text11 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }

                            String text12 = text11.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(text12, "");
                            floatValue = !text12.equals("Tenacity") ? 128.0F : 150.0F;
                        }
                    }
                }
            }
        }
        String style4 = (String) ((Value) this.styleValue).get();
        String text13 = style4;
        if (text13 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text14 = text13.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text14, "");
        if (text14.equals("liquidwing")) {
            f = 40.0F;
        } else {
            style4 = (String) ((Value) this.styleValue).get();

            String text15 = style4;
            if (text15 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text16 = text15.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text16, "");
            if (text16.equals("astro")) {
                f = 40.0F;
            } else {
                style4 = (String) ((Value) this.styleValue).get();

                String text17 = style4;
                if (text17 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }

                String text18 = text17.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text18, "");
                if (text18.equals("wtf")) {
                    f = 44.0F;
                } else {
                    style4 = (String) ((Value) this.styleValue).get();

                    String text19 = style4;
                    if (text19 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text20 = text19.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text20, "");
                    if (text20.equals("nameless")) {
                        f = 36.0F;
                    } else {
                        style4 = (String) ((Value) this.styleValue).get();

                        String text21 = style4;
                        if (text21 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String text22 = text21.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(text22, "");
                        if (text22.equals("vape")) {
                            f = 36.0F;
                        } else {
                            style4 = (String) ((Value) this.styleValue).get();

                            String text23 = style4;
                            if (text23 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }

                            String text24 = text23.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(text24, "");
                            f = !text24.equals("Tenacity") ? 36.0F : 36.0F;
                        }
                    }
                }
            }
        }
        float floatValue2 = (entity4 != null ? 0.0f : 1.0f) - this.on;
        this.on = this.on + floatValue2 / (float) Math.pow(2.0f, 4.5F) * (float) RenderUtilities.the;
        this.on = RangesKt___RangesKt.coerceIn(this.on, 0.0f, 1.0f);
        if (entity4 != null) {
            this.with = entity4;
        } else {
            if (this.on >= 1.0f) {
                IEntityLivingBase entity5 = null;

                this.with = entity5;
            }
        }
        if (this.with == null) {
            this.you = 0.0f;
            return new Border(0.0f, 0.0f, floatValue, f);
        }
        style2 = (String) ((Value) this.styleValue).get();
        String text25 = style2;
        if (text25 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text26 = text25.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text26, "");
        if ((text26.equals("liquidwing"))) {
            int intValue11 = intValue5;
            IEntityLivingBase entity6 = this.with;
            if (entity6 == null) {
                Intrinsics.throwNpe();
            }
            String name = entity6.getName();
            if (name != null) {
                style2 = name;
                IFontRenderer iFontRenderer2 = MinecraftInstance.mc.getFontRendererObj();
                int intValue12 = intValue11;

                style = style2;

                int stringWidth = iFontRenderer2.getStringWidth(style);
                intValue11 = intValue12;
                intValue10 = stringWidth;
            } else {
                intValue10 = 0;
            }
            floatValue = RangesKt___RangesKt.coerceAtLeast(intValue11 + intValue10, 80);
        } else {
            style2 = (String) ((Value) this.styleValue).get();
            String text27 = style2;
            if (text27 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String text28 = text27.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text28, "");
            if ((text28.equals("astro"))) {
                int intValue13 = intValue5;
                IEntityLivingBase entity7 = this.with;
                if (entity7 == null) {
                    Intrinsics.throwNpe();
                }
                String name2 = entity7.getName();
                if (name2 != null) {
                    style2 = name2;
                    IFontRenderer iFontRenderer3 = MinecraftInstance.mc.getFontRendererObj();
                    int intValue14 = intValue13;

                    style = style2;

                    int stringWidth2 = iFontRenderer3.getStringWidth(style);
                    intValue13 = intValue14;
                    intValue9 = stringWidth2;
                } else {
                    intValue9 = 0;
                }
                floatValue = RangesKt___RangesKt.coerceAtLeast(intValue13 + intValue9, 90);
            } else {
                style2 = (String) ((Value) this.styleValue).get();
                String text29 = style2;
                if (text29 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String text30 = text29.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text30, "");
                if ((text30.equals("wtf"))) {
                    int intValue15 = intValue5;
                    IEntityLivingBase entity8 = this.with;
                    if (entity8 == null) {
                        Intrinsics.throwNpe();
                    }
                    String name3 = entity8.getName();
                    if (name3 != null) {
                        style2 = name3;
                        IFontRenderer iFontRenderer4 = MinecraftInstance.mc.getFontRendererObj();
                        int intValue16 = intValue15;

                        style = style2;

                        int stringWidth3 = iFontRenderer4.getStringWidth(style);
                        intValue15 = intValue16;
                        intValue8 = stringWidth3;
                    } else {
                        intValue8 = 0;
                    }
                    floatValue = RangesKt___RangesKt.coerceAtLeast(intValue15 + intValue8, intValue3);
                } else {
                    style2 = (String) ((Value) this.styleValue).get();
                    String text31 = style2;
                    if (text31 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String text32 = text31.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text32, "");
                    if ((text32.equals("nameless"))) {
                        int intValue17 = intValue5;
                        IEntityLivingBase entity9 = this.with;
                        if (entity9 == null) {
                            Intrinsics.throwNpe();
                        }
                        String name4 = entity9.getName();
                        if (name4 != null) {
                            style2 = name4;
                            IFontRenderer iFontRenderer5 = MinecraftInstance.mc.getFontRendererObj();
                            int intValue18 = intValue17;

                            style = style2;

                            int stringWidth4 = iFontRenderer5.getStringWidth(style);
                            intValue17 = intValue18;
                            intValue7 = stringWidth4;
                        } else {
                            intValue7 = 0;
                        }
                        floatValue = RangesKt___RangesKt.coerceAtLeast(intValue17 + intValue7, intValue3);
                    } else {
                        style2 = (String) ((Value) this.styleValue).get();
                        String text33 = style2;
                        if (text33 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String text34 = text33.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(text34, "");
                        if ((text34.equals("vape"))) {
                            int intValue19 = intValue5;
                            IEntityLivingBase entity10 = this.with;
                            if (entity10 == null) {
                                Intrinsics.throwNpe();
                            }
                            String name5 = entity10.getName();
                            if (name5 != null) {
                                style2 = name5;
                                IFontRenderer iFontRenderer6 = MinecraftInstance.mc.getFontRendererObj();
                                int intValue20 = intValue19;

                                style = style2;

                                int stringWidth5 = iFontRenderer6.getStringWidth(style);
                                intValue19 = intValue20;
                                intValue6 = stringWidth5;
                            } else {
                                intValue6 = 0;
                            }
                            floatValue = RangesKt___RangesKt.coerceAtLeast(intValue19 + intValue6, intValue3);
                        } else {
                            style2 = (String) ((Value) this.styleValue).get();
                            String text35 = style2;
                            if (text35 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                            String text36 = text35.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(text36, "");
                            if (!(text36.equals("Tenacity"))) {
                                intValue2 = intValue5;
                                entity2 = this.with;
                                if ((entity2 == null)) {

                                    Intrinsics.throwNpe();
                                }

                                String name7 = entity2.getName();
                                if (name7 != null) {
                                    style2 = name7;
                                    IFontRenderer iFontRenderer8 = MinecraftInstance.mc.getFontRendererObj();
                                    int intValue23 = intValue2;

                                    style = style2;

                                    int stringWidth7 = iFontRenderer8.getStringWidth(style);
                                    intValue2 = intValue23;
                                    intValue = stringWidth7;
                                } else {
                                    intValue = 0;
                                }
                                floatValue = RangesKt___RangesKt.coerceAtLeast(intValue2 + intValue, intValue3);

                            } else {
                                int intValue21 = intValue5;
                                IEntityLivingBase entity11 = this.with;
                                if (entity11 == null) {
                                    Intrinsics.throwNpe();
                                }
                                String name6 = entity11.getName();
                                if (name6 != null) {
                                    style2 = name6;
                                    IFontRenderer iFontRenderer7 = MinecraftInstance.mc.getFontRendererObj();
                                    int intValue22 = intValue21;

                                    style = style2;

                                    int stringWidth6 = iFontRenderer7.getStringWidth(style);
                                    intValue21 = intValue22;
                                    intValue4 = stringWidth6;
                                } else {
                                    intValue4 = 0;
                                }
                                floatValue = RangesKt___RangesKt.coerceAtLeast(intValue21 + intValue4, intValue3);
                            }
                        }
                    }
                }
            }
        }
        if (((Boolean) ((Value) this.blurValue).get()).booleanValue()) {
            GL11.glTranslated(-((AbstractHudElement) this).of(), -((AbstractHudElement) this).a(), 0.0);
            GL11.glPushMatrix();

            PrimitiveRenderUtils.the(-((float)((AbstractHudElement) this).of()), -((float)((AbstractHudElement) this).a()), floatValue, f);
            GL11.glPopMatrix();

            GL11.glTranslated(((AbstractHudElement) this).of(), ((AbstractHudElement) this).a(), 0.0);
        }
        float floatValue3 = this.on;
        float floatValue4 = this.on;
        float floatValue5 = floatValue / 2.0f * floatValue3;
        float floatValue6 = f / 2.0f * floatValue4;
        GL11.glPushMatrix();
        GL11.glTranslatef(floatValue5, floatValue6, 0.0f);
        GL11.glScalef(1.0f - floatValue3, 1.0f - floatValue4, 1.0f - floatValue3);
        style = (String) ((Value) this.styleValue).get();
        String text37 = style;
        if (text37 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text38 = text37.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text38, "");
        if ((text38.equals("astro"))) {
            IEntityLivingBase entity12 = this.with;
            if (entity12 == null) {
                Intrinsics.throwNpe();
            }
            this.of(entity12, floatValue, f);
        } else {
            style = (String) ((Value) this.styleValue).get();
            String text39 = style;
            if (text39 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String text40 = text39.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text40, "");
            if ((text40.equals("wtf"))) {
                IEntityLivingBase entity13 = this.with;
                if (entity13 == null) {
                    Intrinsics.throwNpe();
                }
                this.a(entity13, floatValue, f);
            } else {
                style = (String) ((Value) this.styleValue).get();
                String text41 = style;
                if (text41 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String text42 = text41.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text42, "");
                if ((text42.equals("nameless"))) {
                    IEntityLivingBase entity14 = this.with;
                    if (entity14 == null) {
                        Intrinsics.throwNpe();
                    }
                    this.in(entity14, floatValue, f);
                } else {
                    style = (String) ((Value) this.styleValue).get();
                    String text43 = style;
                    if (text43 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String text44 = text43.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text44, "");
                    if ((text44.equals("vape"))) {
                        IEntityLivingBase entity15 = this.with;
                        if (entity15 == null) {
                            Intrinsics.throwNpe();
                        }
                        this.and(entity15, floatValue, f);
                    } else {
                        style = (String) ((Value) this.styleValue).get();
                        String text45 = style;
                        if (text45 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String text46 = text45.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(text46, "");
                        if (!(text46.equals("Tenacity"))) {
                            entity = this.with;
                            if ((entity == null)) {

                                Intrinsics.throwNpe();
                            }

                            this.be(entity, floatValue, f);

                        } else {
                            IEntityLivingBase entity16 = this.with;
                            if (entity16 == null) {
                                Intrinsics.throwNpe();
                            }
                            this.the(entity16, floatValue, f);
                        }
                    }
                }
            }
        }
        GL11.glPopMatrix();
        GlStateManager.func_179117_G();
        return new Border(0.0f, 0.0f, floatValue, f);
    }

    private final void the(
            IEntityLivingBase entityLivingBase, float floatValue, float floatValue2) {
        byte byteValue = 2;
        if (entityLivingBase != null) {
            Module hUDModule = LiquidBounce.INSTANCE.getModuleManager().requireModule(HUD.class);
            if (hUDModule == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.HUD");
            }

            HUD hUDModule2 = (HUD) hUDModule;
            new TargetHudPrimaryColorSupplier(hUDModule2);
            new TargetHudSecondaryColorSupplier(hUDModule2);

            PrimitiveRenderUtils.the(0.0F, 0.0F, floatValue, floatValue2, 4.0F, 8.0F);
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
                locationSkin = playerInfo.getLocationSkin();

                float floatValue3 = (entityLivingBase.getHurtTime() - (entityLivingBase.getHurtTime() == 0 ? 0.0F : Minecraft.func_71410_x().field_71428_T.field_194147_b)) / 10.0F;
                GL11.glColor4f(1.0F, 1 - floatValue3, 1 - floatValue3, 1.0F);
                float floatValue4;

                if (floatValue3 != 0.0F) {
                    float floatValue5;
                    int intValue = (floatValue5 = floatValue3 - 0.5F) == 0.0F ? 0 : (floatValue5 < 0.0F ? -1 : 1);
                    if (intValue >= 0) {
                        floatValue4 = 0.8F + 0.2F * (floatValue3 - 0.5F) * byteValue;

                    } else {
                        float floatValue6 = 1;
                        floatValue4 = floatValue6 - 0.2F * floatValue3 * byteValue;
                    }
                } else {

                    floatValue4 = 1.0F;
                }

                float floatValue7 = floatValue4;

                byte byteValue2 = 30;
                GL11.glPushMatrix();
                GL11.glScalef(floatValue7, floatValue7, floatValue7);
                float floatValue8 = byteValue2;

                float floatValue9 = floatValue8 * 0.5F * (1 - floatValue7) / floatValue7;
                float floatValue10 = byteValue2;

                GL11.glTranslatef(floatValue9, floatValue10 * 0.5F * (1 - floatValue7) / floatValue7, 0.0F);
                MinecraftInstance.mc.getTextureManager().bindTexture(locationSkin);

                RenderUtilities.the(byteValue, byteValue, 8.0F, 8.0F, 8, 8, byteValue2, byteValue2, 64.0F, 64.0F);
                GL11.glPopMatrix();
            }
        }
    }

    private final void be(IEntityLivingBase iEntityLivingBase, float f, float floatValue) {

        float floatValue2;
        IResourceLocation iResourceLocation;

        float floatValue3;
        if (iEntityLivingBase == null) return;
        if (!(!(this.you < 0.0f || this.you > iEntityLivingBase.getMaxHealth())
                && !((double) Math.abs(this.you - iEntityLivingBase.getHealth()) < 0.01D))) {
            this.you = iEntityLivingBase.getHealth();
        }
        Color color = new Color(0, 0, 0, 70);
        RenderUtilities.be(0.0, 0.0, (double) f, (double) floatValue, color.getRGB());
        Number number = (Number) ((Value) this.rValue).get();
        Number number2 = (Number) ((Value) this.gValue).get();
        Number number3 = (Number) ((Value) this.bValue).get();
        Color color2 = new Color(number.intValue(), number2.intValue(), number3.intValue());
        Number number4 = (Number) ((Value) this.r2Value).get();
        Number number5 = (Number) ((Value) this.g2Value).get();
        Number number6 = (Number) ((Value) this.b2Value).get();
        Color color3 = new Color(number4.intValue(), number5.intValue(), number6.intValue());
        double doubleValue = f;
        RenderUtilities.of(
                0.0,
                (double) floatValue - 2.0D,
                0.0 + (double) (this.you / iEntityLivingBase.getMaxHealth()) * doubleValue,
                (double) floatValue,
                color3.getRGB(),
                color2.getRGB());
        float floatValue4 = 10.0F - ((Number) ((Value) this.fadeSpeedValue).get()).floatValue();
        float floatValue5 = iEntityLivingBase.getHealth() - this.you;
        this.you = this.you + floatValue5 / (float) Math.pow(2.0f, floatValue4) * (float) RenderUtilities.the;
        String name = iEntityLivingBase.getName();
        if (name != null) {
            this.he.drawStringWithShadow(name, 36, 7, 0xFFFFFF);
        }
        IFontRenderer iFontRenderer = this.he;
        StringBuilder textBuilder = new StringBuilder().append("Distance: ");
        DecimalFormat decimalFormat = this.a;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue2 = EntityUtils.the((IEntity) player, iEntityLivingBase);
        iFontRenderer.drawStringWithShadow(((Object) textBuilder.append(((NumberFormat) decimalFormat).format(doubleValue2))).toString(), 36, 19, 0xFFFFFF);
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        INetworkPlayerInfo iNetworkPlayerInfo = iINetHandlerPlayClient.getPlayerInfo(player2.getUniqueID());
        if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
            iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.getUniqueID());
        }
        if (iNetworkPlayerInfo == null) return;
        iResourceLocation = iNetworkPlayerInfo.getLocationSkin();
        floatValue3 = ((float) iEntityLivingBase.getHurtTime() - (iEntityLivingBase.getHurtTime() == 0 ? 0.0f : Minecraft.func_71410_x().field_71428_T.field_194147_b)) / 10.0F;
        GL11.glColor4f(1.0f, 1.0f - floatValue3, 1.0f - floatValue3, 1.0f);
        if (floatValue3 != 0.0f) {
            if (!(floatValue3 < 0.5F)) {
                floatValue2 = 0.8F + 0.2F * (floatValue3 - 0.5F) * 2.0F;

            } else {
                floatValue2 = 1.0f - 0.2F * floatValue3 * 2.0F;
            }
        } else {
            floatValue2 = 1.0f;
        }

        float floatValue6 = floatValue2;

        GL11.glPushMatrix();
        GL11.glScalef(floatValue6, floatValue6, floatValue6);
        GL11.glTranslatef((float) 30 * 0.5F * (1.0f - floatValue6) / floatValue6, (float) 30 * 0.5F * (1.0f - floatValue6) / floatValue6, 0.0f);
        MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
        RenderUtilities.the(2, 2, 8.0F, 8.0F, 8, 8, 30, 30, 64.0F, 64.0F);
        GL11.glPopMatrix();
    }

    private final void and(IEntityLivingBase iEntityLivingBase, float f, float floatValue) {
        IFontRenderer iFontRenderer = FontCatalog.t;
        Color color = ColorUtils.the(iEntityLivingBase.getHealth(), iEntityLivingBase.getMaxHealth(), 0, 4, null);

        Color color3 = ColorUtils.be.be(color, 0.6F);
        float floatValue2 = 43.0F + (float)(MathKt__MathJVMKt.roundToInt(iEntityLivingBase.getHealth() / iEntityLivingBase.getMaxHealth() * 10000.0F) / 168);

        RenderUtilities.of(0.0f, 0.0f, 140.0F, 40.0F, new Color(30, 30, 30, 230).getRGB());
        Color color5 = new Color(45, 45, 45, 230);
        Color color6 = new Color(86, 86, 86);
        RenderUtilities.the(2.0D, 2.0D, 40.0D, 38.0D, 0.5D, color5.getRGB(), color6.getRGB());
        Color color7 = new Color(45, 45, 45, 230);
        Color color8 = new Color(86, 86, 86);
        RenderUtilities.the(43.0D, 12.0D, 103.0D, 18.0D, 0.5D, color7.getRGB(), color8.getRGB());
        String name = iEntityLivingBase.getName();
        if (name == null) {
            Intrinsics.throwNpe();
        }
        Color color9 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color9, "");

        iFontRenderer.drawStringWithShadow(name, 43, 2, color9.getRGB());
        ExtractedFunctionsImpl.INSTANCE.enableStandardItemLighting();
        int intValue = 0;

        while (true) {
            if (intValue > 4) {
                ExtractedFunctionsImpl.INSTANCE.disableStandardItemLighting();
                GL11.glPushMatrix();
                GL11.glScalef(0.7F, 0.7F, 0.7F);

                String text = "" + (int) iEntityLivingBase.getHealth() + "hp";
                Color color11 = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color11, "");

                iFontRenderer.drawStringWithShadow(text, 150, 18, color11.getRGB());
                GL11.glPopMatrix();
                RenderUtilities.the(20, 35, 15, iEntityLivingBase);

                RenderUtilities.the(floatValue2, 13.0F, 43.0F + (float)(MathKt__MathJVMKt.roundToInt(this.you / iEntityLivingBase.getMaxHealth() * 10000.0F) / 168), 17.0F, color3);

                float floatValue3 = 10.0F - ((Number)((Value) this.fadeSpeedValue).get()).floatValue();
                float floatValue4 = iEntityLivingBase.getHealth() - this.you;

                this.you = this.you + floatValue4 / (float) Math.pow(2.0f, floatValue3) * (float) RenderUtilities.the;
                RenderUtilities.the(44.0F, 13.0F, floatValue2, 17.0F, color);
                return;
            }
            if (iEntityLivingBase.getEquipmentInSlot(intValue) != null) {
                IRenderItem iRenderItem = MinecraftInstance.mc.getRenderItem();
                IItemStack iItemStack = iEntityLivingBase.getEquipmentInSlot(intValue);
                if (iItemStack == null) {
                    Intrinsics.throwNpe();
                }
                iRenderItem.renderItemAndEffectIntoGUI(iItemStack, 43 + intValue * 20, 22);
            }
            Color color13 = new Color(45, 45, 45, 230);
            Color color14 = new Color(86, 86, 86);
            RenderUtilities.the(43.0D + (double) intValue * 20.0D, 22.0D, 59.0D + (double) intValue * 20.0D, 38.0D, 0.5D, color13.getRGB(), color14.getRGB());
            intValue++;
        }
    }

    private final void of(IEntityLivingBase iEntityLivingBase, float f, float floatValue) {
        INetworkPlayerInfo iNetworkPlayerInfo;
        double d;

        d = 2.0D;
        if (iEntityLivingBase == null) return;

        if (!(!(this.you < 0.0f || this.you > iEntityLivingBase.getMaxHealth())
                && !((double) Math.abs(this.you - iEntityLivingBase.getHealth()) < 0.01D))) {
            this.you = iEntityLivingBase.getHealth();
        }

        Number number = (Number) ((Value) this.rValue).get();

        Number number2 = (Number) ((Value) this.gValue).get();

        Number number3 = (Number) ((Value) this.bValue).get();
        Color color = new Color(number.intValue(), number2.intValue(), number3.intValue());

        Number number4 = (Number) ((Value) this.r2Value).get();

        Number number5 = (Number) ((Value) this.g2Value).get();

        Number number6 = (Number) ((Value) this.b2Value).get();
        Color color2 = new Color(number4.intValue(), number5.intValue(), number6.intValue());
        Color color3 = new Color(0, 0, 0, 120);
        RenderUtilities.be(0.0, 0.0, (double) f, (double) floatValue, color3.getRGB());
        Color color4 = new Color(25, 25, 25, 70);
        RenderUtilities.be(d, (double) floatValue - 6.0D, d + (double)(f - 4.0F), (double) floatValue - d, color4.getRGB());

        RenderUtilities.of(
                d,
                (double) floatValue - 6.0D,
                d + (double) (this.you / iEntityLivingBase.getMaxHealth() * (f - 4.0F)),
                (double) floatValue - d,
                color2.getRGB(),
                color.getRGB());

        float floatValue2 = 10.0F - ((Number) ((Value) this.fadeSpeedValue).get()).floatValue();
        float floatValue3 = iEntityLivingBase.getHealth() - this.you;

        this.you = this.you + floatValue3 / (float) Math.pow(2.0f, floatValue2) * (float) RenderUtilities.the;
        String name = iEntityLivingBase.getName();
        if (name != null) {
            this.he.drawStringWithShadow(name, 34, 5, 0xFFFFFF);
        }
        if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
            INetworkPlayerInfo iNetworkPlayerInfo2 = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.getUniqueID());
            if (iNetworkPlayerInfo2 == null) return;

            this.the(iNetworkPlayerInfo2.getLocationSkin(), 30, 30);
            return;
        }
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if ((iNetworkPlayerInfo = iINetHandlerPlayClient.getPlayerInfo(player.getUniqueID()))
                == null) return;

        this.the(iNetworkPlayerInfo.getLocationSkin(), 30, 30);
    }

    private final void a(IEntityLivingBase iEntityLivingBase, float f, float floatValue) {
        int intValue;

        intValue = 255;
        if (iEntityLivingBase == null) return;

        if (!(!(this.you < 0.0f || this.you > iEntityLivingBase.getMaxHealth())
                && !((double) Math.abs(this.you - iEntityLivingBase.getHealth()) < 0.01D))) {
            this.you = iEntityLivingBase.getHealth();
        }

        Number number = (Number) ((Value) this.rValue).get();

        Number number2 = (Number) ((Value) this.gValue).get();

        Number number3 = (Number) ((Value) this.bValue).get();
        Color color = new Color(number.intValue(), number2.intValue(), number3.intValue());

        Number number4 = (Number) ((Value) this.r2Value).get();

        Number number5 = (Number) ((Value) this.g2Value).get();

        Number number6 = (Number) ((Value) this.b2Value).get();
        Color color2 = new Color(number4.intValue(), number5.intValue(), number6.intValue());
        Color color3 = new Color(95, 95, 95, intValue);
        Color color4 = new Color(0, 0, 0, intValue);
        RenderUtilities.be(0.0, 0.0, (double) f, (double) floatValue, 1.0, color3.getRGB(), color4.getRGB());
        Color color5 = new Color(45, 45, 45, intValue);
        Color color6 = new Color(65, 65, 65, intValue);
        RenderUtilities.be(1.5D, 1.5D, (double) f - 1.5D, (double) floatValue - 1.5D, 1.0, color5.getRGB(), color6.getRGB());

        double doubleValue = (double) f - 6.0D * 2.0D;
        Color color7 = new Color(25, 25, 25, intValue);
        RenderUtilities.be(6.0D - 0.5D, 15.5D, 6.0D + doubleValue + 0.5D, 26.5D, color7.getRGB());

        RenderUtilities.of(6.0D, 16.0D, 6.0D + (double)(this.you / iEntityLivingBase.getMaxHealth()) * doubleValue, 26.0D, color2.getRGB(), color.getRGB());
        String text = String.valueOf((float)((int)(iEntityLivingBase.getHealth() * 10.0F)) / 10.0F);

        FontCatalog.t.drawCenteredString("" + text + " HP", f / 2.0f, 19.0F, -1, true);

        float floatValue2 = 10.0F - ((Number) ((Value) this.fadeSpeedValue).get()).floatValue();
        float floatValue3 = iEntityLivingBase.getHealth() - this.you;

        this.you = this.you + floatValue3 / (float) Math.pow(2.0f, floatValue2) * (float) RenderUtilities.the;
        String name = iEntityLivingBase.getName();
        if (name != null) {
            this.he.drawStringWithShadow(name, (int) 6.0D + 2, 6, 0xFFFFFF);
        }

        IFontRenderer iFontRenderer = this.he;

        StringBuilder textBuilder2 = new StringBuilder().append("Distance: ");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        iFontRenderer.drawStringWithShadow(((Object) textBuilder2.append((int) player.getDistanceToEntity(iEntityLivingBase)).append("m")).toString(), (int) 6.0D + 2, 30, 0xFFFFFF);
    }

    private final void in(IEntityLivingBase iEntityLivingBase, float f, float floatValue) {

        float floatValue2;
        IResourceLocation iResourceLocation;
        int intValue;

        float floatValue3;
        intValue = 2;
        if (iEntityLivingBase == null) return;
        if (!(!(this.you < 0.0f || this.you > iEntityLivingBase.getMaxHealth())
                && !((double) Math.abs(this.you - iEntityLivingBase.getHealth()) < 0.01D))) {
            this.you = iEntityLivingBase.getHealth();
        }
        RenderUtilities.of(0.0f, 0.0f, f, floatValue, 2.4F, new Color(0, 0, 0, 100).getRGB());
        Number number = (Number) ((Value) this.rValue).get();
        Number number2 = (Number) ((Value) this.gValue).get();
        Number number3 = (Number) ((Value) this.bValue).get();
        Color color2 = new Color(number.intValue(), number2.intValue(), number3.intValue());
        Number number4 = (Number) ((Value) this.r2Value).get();
        Number number5 = (Number) ((Value) this.g2Value).get();
        Number number6 = (Number) ((Value) this.b2Value).get();
        Color color3 = new Color(number4.intValue(), number5.intValue(), number6.intValue());
        double doubleValue = (double) f - 2.0D * 2.0D;
        RenderUtilities.of(
                2.0D,
                (double) floatValue - 3.0D,
                2.0D + (double) (this.you / iEntityLivingBase.getMaxHealth()) * doubleValue,
                (double) floatValue - 2.0D,
                color3.getRGB(),
                color2.getRGB());
        float floatValue4 = 10.0F - ((Number) ((Value) this.fadeSpeedValue).get()).floatValue();
        float floatValue5 = iEntityLivingBase.getHealth() - this.you;
        this.you = this.you + floatValue5 / (float) Math.pow(2.0f, floatValue4) * (float) RenderUtilities.the;
        String name = iEntityLivingBase.getName();
        if (name != null) {
            this.he.drawStringWithShadow(name, 34, 7, 0xFFFFFF);
        }
        IFontRenderer iFontRenderer = this.he;
        StringBuilder textBuilder = new StringBuilder().append("Distance: ");
        DecimalFormat decimalFormat = this.a;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue2 = EntityUtils.the((IEntity) player, iEntityLivingBase);
        iFontRenderer.drawStringWithShadow(((Object) textBuilder.append(((NumberFormat) decimalFormat).format(doubleValue2))).toString(), 34, 19, 0xFFFFFF);
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        INetworkPlayerInfo iNetworkPlayerInfo = iINetHandlerPlayClient.getPlayerInfo(player2.getUniqueID());
        if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
            iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.getUniqueID());
        }
        if (iNetworkPlayerInfo == null) return;
        iResourceLocation = iNetworkPlayerInfo.getLocationSkin();
        floatValue3 = ((float) iEntityLivingBase.getHurtTime() - (iEntityLivingBase.getHurtTime() == 0 ? 0.0f : Minecraft.func_71410_x().field_71428_T.field_194147_b)) / 10.0F;
        GL11.glColor4f(1.0f, 1.0f - floatValue3, 1.0f - floatValue3, 1.0f);
        if (floatValue3 != 0.0f) {
            if (!(floatValue3 < 0.5F)) {
                floatValue2 = 0.8F + 0.2F * (floatValue3 - 0.5F) * (float) intValue;

            } else {
                floatValue2 = 1.0f - 0.2F * floatValue3 * (float) intValue;
            }
        } else {
            floatValue2 = 1.0f;
        }

        float floatValue6 = floatValue2;

        GL11.glPushMatrix();
        GL11.glScalef(floatValue6, floatValue6, floatValue6);
        GL11.glTranslatef((float) 30 * 0.5F * (1.0f - floatValue6) / floatValue6, (float) 30 * 0.5F * (1.0f - floatValue6) / floatValue6, 0.0f);
        MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
        RenderUtilities.the(intValue, intValue, 8.0F, 8.0F, 8, 8, 30, 30, 64.0F, 64.0F);
        GL11.glPopMatrix();
    }

    private final void the(IResourceLocation iResourceLocation, int intValue, int intValue2) {
        MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
        RenderUtilities.the(2, 2, 8.0F, 8.0F, 8, 8, intValue, intValue2, 64.0F, 64.0F);
    }

    public TargetHud() {
        super(0.0, 0.0, 0.0f, null, 15, null);

        String[] stringArray = new String[] { "LiquidWing", "LiquidBounce", "Astro", "WTF", "Nameless", "Vape", "Tenacity" };

        this.styleValue = new ListValue("Style", stringArray, "LiquidBounce");
        this.blurValue = new BoolValue("Blur", true);
        this.cFontValue = new BoolValue("CFont", false);
        this.outlineValue = new BoolValue("Outline", false);
        this.a = new DecimalFormat("##0.00", new DecimalFormatSymbols(Locale.ENGLISH));
        this.fadeSpeedValue = new FloatValue("HP-FadeSpeed", 2.0f, 1.0f, 9.0F);
        this.rValue = new IntegerValue("R", 0, 0, 255);
        this.gValue = new IntegerValue("G", 111, 0, 255);
        this.bValue = new IntegerValue("B", 255, 0, 255);
        this.r2Value = new IntegerValue("R2", 0, 0, 255);
        this.g2Value = new IntegerValue("G2", 111, 0, 255);
        this.b2Value = new IntegerValue("B2", 255, 0, 255);
        this.he = FontCatalog.by;
    }
}
