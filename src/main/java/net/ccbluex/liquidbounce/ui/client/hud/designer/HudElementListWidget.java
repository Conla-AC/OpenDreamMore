package net.ccbluex.liquidbounce.ui.client.hud.designer;

import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.HudAnchorSwitchMaps;
import net.ccbluex.liquidbounce.ui.client.hud.HudFactory;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudVerticalAnchor;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class HudElementListWidget extends MinecraftInstance {
    private int the;
    private int be;
    private int and;
    private boolean of;
    private int a;
    private int in;
    private boolean to;
    private boolean pendingClick;
    private boolean capturedLeft;
    private int clickX;
    private int clickY;
    private int inputX;
    private int inputY;
    private int inputHeight = 200;
    private int have;
    private boolean it;
    private AbstractHudElement I;
    private final HudEditorScreen editorScreen;
    private int recoveredField_4433dc7b2104;
    private int you;

    public final int the() {
        return this.the;
    }

    public final int be() {
        return this.be;
    }

    public final int and() {
        return this.and;
    }

    public final boolean of() {
        return this.it;
    }

    public final void the(boolean flag) {
        this.it = flag;
    }

    public final void the(int intValue, int intValue2, int intValue3) {
        this.of(intValue, intValue2);
        if (!Intrinsics.areEqual(this.I, this.editorScreen.the())) this.have = 0;
        this.I = this.editorScreen.the();
        this.have = Math.max(Math.min(0, this.have), -Math.max(0, this.and - 200));
        if (containsBody(intValue, intValue2) && intValue3 != 0) {
            this.have = Math.max(-Math.max(0, this.and - 200), Math.min(0, this.have + (intValue3 > 0 ? 12 : -12)));
        }
        this.inputHeight = Math.min(200, Math.max(12, this.and));
        this.inputX = this.pendingClick ? this.clickX : intValue;
        this.inputY = this.pendingClick ? this.clickY : intValue2;
        GL11.glPushMatrix();
        GL11.glPushAttrib(GL11.GL_SCISSOR_BIT);
        try {
            // Clip the complete viewport, including the fixed header, on every frame.
            RenderUtilities.a(this.recoveredField_4433dc7b2104, this.you,
                    this.recoveredField_4433dc7b2104 + this.the, this.you + 200);
            GL11.glEnable(GL11.GL_SCISSOR_TEST);
            RenderUtilities.the(this.recoveredField_4433dc7b2104, this.you + 12,
                    this.recoveredField_4433dc7b2104 + this.the, this.you + Math.min(200, this.and), new Color(27, 34, 40).getRGB());
            if (this.it) this.the(this.inputX, this.inputY);
            else if (this.I != null) this.and(this.inputX, this.inputY);
            else this.be(this.inputX, this.inputY);
            int maxScroll = Math.max(0, this.and - 200);
            this.have = Math.max(-maxScroll, Math.min(0, this.have));
            if (maxScroll > 0) {
                float thumbHeight = Math.max(10.0F, 185.0F * 185.0F / (this.and - 15.0F));
                float thumbY = this.you + 15 + (185.0F - thumbHeight) * (-this.have / (float) maxScroll);
                RenderUtilities.the(this.recoveredField_4433dc7b2104 + this.the - 5, this.you + 15,
                        this.recoveredField_4433dc7b2104 + this.the - 2, this.you + 200, new Color(41, 41, 41).getRGB());
                RenderUtilities.of(this.recoveredField_4433dc7b2104 + this.the - 5.0F, thumbY,
                        this.recoveredField_4433dc7b2104 + this.the - 2.0F, thumbY + thumbHeight, new Color(37, 126, 255).getRGB());
            }
        } finally {
            GL11.glPopAttrib();
            GL11.glPopMatrix();
            this.to = Mouse.isButtonDown(0);
            this.pendingClick = false;
        }
    }

    private final void the(int intValue, int intValue2) {
        this.be = 15 + this.have;
        int you = 15;

        byte byteValue = 15;
        this.and = byteValue;
        you = 23592960;

        byte byteValue2 = 90;
        this.the = byteValue2;
        HudFactory hudFactory = HUD.the;

        for (Class type : hudFactory.the()) {
            HudElementInfo annotation = (HudElementInfo) type.getAnnotation(HudElementInfo.class);
            if (annotation != null) {
                if (annotation.be()) {
                    List valueList = LiquidBounce.INSTANCE.getHud().the();

                    boolean flag;
                    if (valueList instanceof Collection && ((Collection) valueList).isEmpty()) {
                        flag = false;
                    } else {
                        Iterator iterator = valueList.iterator();

                        while (true) {
                            if (!iterator.hasNext()) {
                                flag = false;
                                break;
                            }

                            if (Intrinsics.areEqual(((AbstractHudElement) iterator.next()).getClass(), type)) {
                                flag = true;
                                break;
                            }
                        }
                    }

                    if (flag) {
                        continue;
                    }
                }

                String text = annotation.the();
                IFontRenderer fontRenderer = FontCatalog.be;
                float recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + 2.0F;
                float floatValue = (float) this.you + this.be;
                Color color = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

                fontRenderer.drawString(text, recoveredField_4433dc7b2104, floatValue, color.getRGB());
                int stringWidth = FontCatalog.be.getStringWidth(text);
                if (this.the < stringWidth + 8) {
                    this.the = stringWidth + 8;
                }

                if (this.hasBodyClick()
                        && intValue >= this.recoveredField_4433dc7b2104
                        && intValue <= this.recoveredField_4433dc7b2104 + this.the
                        && intValue2 >= this.you + this.be) {
                    you = this.you + this.be;

                    if (intValue2 < you + 10) {
                        try {
                            AbstractHudElement able2 = (AbstractHudElement) type.newInstance();
                            if (able2.that()) {
                                HUD hud = LiquidBounce.INSTANCE.getHud();
                                Intrinsics.checkExpressionValueIsNotNull(able2, "");

                                hud.the(able2);
                                this.editorScreen.the(able2);
                                this.it = false;
                                this.have = 0;
                            }
                        } catch (InstantiationException instantiationException) {
                            instantiationException.printStackTrace();
                        } catch (IllegalAccessException illegalAccessException) {
                            illegalAccessException.printStackTrace();
                        }

                        this.it = false;
                    }
                }

                this.be = this.be + 10;

                this.and = this.and + 10;
            }
        }

        int recoveredField_4433dc7b21042 = this.recoveredField_4433dc7b2104;
        you = this.you;
        int intValue3 = this.recoveredField_4433dc7b2104 + this.the;

        int you2 = this.you + 12;
        Color color2 = ClickGUI.the();
        Intrinsics.checkExpressionValueIsNotNull(color2, "");

        RenderUtilities.the(recoveredField_4433dc7b21042, you, intValue3, you2, color2.getRGB());
        IFontRenderer fontRenderer2 = FontCatalog.be;
        float recoveredField_4433dc7b21043 = this.recoveredField_4433dc7b2104 + 2.0F;
        float you3 = this.you;

        float floatValue2 = you3 + 3.5F;
        Color color3 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

        fontRenderer2.drawString("§lCreate element", recoveredField_4433dc7b21043, floatValue2, color3.getRGB());
    }

    private final void be(int intValue, int intValue2) {
        this.be = 15 + this.have;

        this.and = 15;

        this.the = 120;

        float f = (float) this.recoveredField_4433dc7b2104 + 2.0f;

        float floatValue = (float) this.you + (float) this.be;
        Color color = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color, "");

        FontCatalog.be.drawString("§lCreate element", f, floatValue, color.getRGB());
        if (this.hasBodyClick()
                && intValue >= this.recoveredField_4433dc7b2104
                && intValue <= this.recoveredField_4433dc7b2104 + this.the
                && intValue2 >= this.you + this.be
                && intValue2 < this.you + this.be + 10) {
            this.it = true;
        }

        this.be = this.be + 10;

        this.and = this.and + 10;

        float recoveredField_4433dc7b2104 = (float) this.recoveredField_4433dc7b2104 + 2.0F;

        float floatValue2 = (float) this.you + (float) this.be;
        Color color3 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color3, "");

        FontCatalog.be.drawString("§lReset", recoveredField_4433dc7b2104, floatValue2, color3.getRGB());
        if (this.hasBodyClick()
                && intValue >= this.recoveredField_4433dc7b2104
                && intValue <= this.recoveredField_4433dc7b2104 + this.the
                && intValue2 >= this.you + this.be
                && intValue2 < this.you + this.be + 10) {
            HUD hUD = HUD.the.be();

            LiquidBounce.INSTANCE.setHud(hUD);
        }

        this.be = this.be + 15;

        this.and = this.and + 15;

        float recoveredField_4433dc7b21042 = (float) this.recoveredField_4433dc7b2104 + 2.0f;

        float floatValue3 = (float) this.you + (float) this.be;
        Color color5 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color5, "");

        FontCatalog.be.drawString("§lAvailable Elements", recoveredField_4433dc7b21042, floatValue3, color5.getRGB());

        this.be = this.be + 10;

        this.and = this.and + 10;

        Iterator iterator2 = LiquidBounce.INSTANCE.getHud().the().iterator();
        while (true) {
            AbstractHudElement able2;
            Color color7;
            if (!iterator2.hasNext()) {
                int recoveredField_4433dc7b21043 = this.recoveredField_4433dc7b2104;

                int you = this.you;

                int intValue3 = this.recoveredField_4433dc7b2104 + this.the;

                int you2 = this.you + 12;
                Color color8 = ClickGUI.the();
                Intrinsics.checkExpressionValueIsNotNull(color8, "");

                RenderUtilities.the(recoveredField_4433dc7b21043, you, intValue3, you2, color8.getRGB());
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);

                float recoveredField_4433dc7b21044 = (float) this.recoveredField_4433dc7b2104 + 2.0f;

                float you3 = (float) this.you + 3.5F;
                Color color10 = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color10, "");

                FontCatalog.be.drawString("§lEditor", recoveredField_4433dc7b21044, you3, color10.getRGB());
                return;
            }
            String text = (able2 = (AbstractHudElement) iterator2.next()).and();
            int recoveredField_4433dc7b21045 = this.recoveredField_4433dc7b2104 + 2;
            int intValue4 = this.you + this.be;
            Color colorValue = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(colorValue, "");
            color7 = colorValue;
            FontCatalog.be.drawString(text, recoveredField_4433dc7b21045, intValue4, color7.getRGB());
            AbstractHudElement able4 = able2;
            int stringWidth = FontCatalog.be.getStringWidth(able4.and());
            if (this.the < stringWidth + 8) {
                this.the = stringWidth + 8;
            }
            if (this.hasBodyClick()
                    && intValue >= this.recoveredField_4433dc7b2104
                    && intValue <= this.recoveredField_4433dc7b2104 + this.the
                    && intValue2 >= this.you + this.be
                    && intValue2 < this.you + this.be + 10) {
                AbstractHudElement able5 = able2;

                this.editorScreen.the(able5);
            }

            this.be = this.be + 10;

            this.and = this.and + 10;
        }
    }

    private final void and(int intValue, int intValue2) {
        byte byteValue = 10;
        byte byteValue2 = 8;
        String text;

        int you;

        int recoveredField_4433dc7b2104;
        byte byteValue3 = 2;

        this.be = this.have + 15;

        byte byteValue4 = 15;
        this.and = byteValue4;
        int intValue3 = this.the;
        byte byteValue5 = 100;
        this.the = byteValue5;
        if (this.I != null) {
            AbstractHudElement able2 = this.I;
            IFontRenderer fontRenderer = FontCatalog.be;

            StringBuilder textBuilder = new StringBuilder().append("X: ");
            String text2 = "%.2f";
            Object[] valueArray = new Object[] {able2.of()};
            StringBuilder textBuilder2 = textBuilder;
            IFontRenderer fontRenderer2 = fontRenderer;

            text = String.format(text2, Arrays.copyOf(valueArray, valueArray.length));
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            String text3 = text;

            StringBuilder textBuilder3 = textBuilder2.append(text3).append(" (");
            text2 = "%.2f";
            valueArray = new Object[] {able2.on()};
            textBuilder2 = textBuilder3;

            text = String.format(text2, Arrays.copyOf(valueArray, valueArray.length));
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            text3 = text;
            StringBuilder textBuilder4 = textBuilder2.append(text3);

            int rgb;

            String text4 = textBuilder4.append(')').toString();
            recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
            int intValue4 = this.you + this.be;
            Color color = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

            fontRenderer2.drawString(text4, recoveredField_4433dc7b2104, intValue4, color.getRGB());

            this.be = this.be + byteValue;

            this.and = this.and + byteValue;
            IFontRenderer fontRenderer3 = FontCatalog.be;

            StringBuilder textBuilder5 = new StringBuilder().append("Y: ");
            text2 = "%.2f";
            valueArray = new Object[] {able2.a()};
            textBuilder2 = textBuilder5;
            fontRenderer2 = fontRenderer3;

            text = String.format(text2, Arrays.copyOf(valueArray, valueArray.length));
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            text3 = text;

            StringBuilder textBuilder6 = textBuilder2.append(text3).append(" (");
            text2 = "%.2f";
            valueArray = new Object[] {able2.recoveredMethod_65ea33ed25a7()};
            textBuilder2 = textBuilder6;

            text = String.format(text2, Arrays.copyOf(valueArray, valueArray.length));
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            text3 = text;

            String text5 = textBuilder2.append(text3).append(')').toString();
            recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
            int intValue5 = this.you + this.be;
            Color color2 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

            fontRenderer2.drawString(text5, recoveredField_4433dc7b2104, intValue5, color2.getRGB());

            this.be = this.be + byteValue;

            this.and = this.and + byteValue;
            IFontRenderer fontRenderer4 = FontCatalog.be;

            StringBuilder textBuilder7 = new StringBuilder().append("Scale: ");
            text2 = "%.2f";
            valueArray = new Object[] {able2.be()};
            textBuilder2 = textBuilder7;
            fontRenderer2 = fontRenderer4;

            text = String.format(text2, Arrays.copyOf(valueArray, valueArray.length));
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            text3 = text;
            String text6 = textBuilder2.append(text3).toString();
            recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
            int intValue6 = this.you + this.be;
            Color color3 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

            fontRenderer2.drawString(text6, recoveredField_4433dc7b2104, intValue6, color3.getRGB());

            this.be = this.be + byteValue;

            this.and = this.and + byteValue;
            IFontRenderer fontRenderer5 = FontCatalog.be;
            recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
            int intValue7 = this.you + this.be;
            Color color4 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

            fontRenderer5.drawString("H:", recoveredField_4433dc7b2104, intValue7, color4.getRGB());
            IFontRenderer fontRenderer6 = FontCatalog.be;

            String text7 = able2.say().the().the();

            recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + 12;
            int intValue8 = this.you + this.be;
            Color color5 = Color.GRAY;
            Intrinsics.checkExpressionValueIsNotNull(Color.GRAY, "");

            fontRenderer6.drawString(text7, recoveredField_4433dc7b2104, intValue8, color5.getRGB());
            if (this.hasBodyClick()
                    && intValue >= this.recoveredField_4433dc7b2104
                    && intValue <= this.recoveredField_4433dc7b2104 + this.the
                    && intValue2 >= this.you + this.be
                    && intValue2 < this.you + this.be + byteValue) {
                HudHorizontalAnchor[] hudHorizontalAnchorArray = HudHorizontalAnchor.values();

                int intValue9 = ArraysKt___ArraysKt.indexOf(hudHorizontalAnchorArray, able2.say().the());
                double doubleValue = able2.of();

                able2.say().the(hudHorizontalAnchorArray[intValue9 + 1 >= hudHorizontalAnchorArray.length ? 0 : intValue9 + 1]);

                HudHorizontalAnchor hudHorizontalAnchor = able2.say().the();
                you = HudAnchorSwitchMaps.the[hudHorizontalAnchor.ordinal()];

                double doubleValue2;
                switch (you) {
                    case 2:
                        IClassProvider classProvider = MinecraftInstance.classProvider;
                        IMinecraft minecraft = MinecraftInstance.mc;
                        Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc, "");
                        doubleValue2 = classProvider.createScaledResolution(minecraft).getScaledWidth() / byteValue3 - doubleValue;
                        break;
                    case 3:
                        IClassProvider classProvider2 = MinecraftInstance.classProvider;
                        IMinecraft minecraft2 = MinecraftInstance.mc;
                        Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc, "");
                        doubleValue2 = classProvider2.createScaledResolution(minecraft2).getScaledWidth() - doubleValue;
                        break;
                    case 1:
                        doubleValue2 = doubleValue;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }

                able2.and(doubleValue2);
            }

            this.be = this.be + byteValue;

            this.and = this.and + byteValue;
            IFontRenderer fontRenderer7 = FontCatalog.be;
            recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
            int intValue10 = this.you + this.be;
            Color color6 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

            fontRenderer7.drawString("V:", recoveredField_4433dc7b2104, intValue10, color6.getRGB());
            IFontRenderer fontRenderer8 = FontCatalog.be;

            String text8 = able2.say().be().the();

            recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + 12;
            int intValue11 = this.you + this.be;
            Color color7 = Color.GRAY;
            Intrinsics.checkExpressionValueIsNotNull(Color.GRAY, "");

            fontRenderer8.drawString(text8, recoveredField_4433dc7b2104, intValue11, color7.getRGB());
            if (this.hasBodyClick()
                    && intValue >= this.recoveredField_4433dc7b2104
                    && intValue <= this.recoveredField_4433dc7b2104 + this.the
                    && intValue2 >= this.you + this.be
                    && intValue2 < this.you + this.be + byteValue) {
                HudVerticalAnchor[] hudVerticalAnchorArray = HudVerticalAnchor.values();

                int intValue12 = ArraysKt___ArraysKt.indexOf(hudVerticalAnchorArray, able2.say().be());
                double doubleValue3 = able2.a();

                able2.say().the(hudVerticalAnchorArray[intValue12 + 1 >= hudVerticalAnchorArray.length ? 0 : intValue12 + 1]);

                HudVerticalAnchor hudVerticalAnchor = able2.say().be();
                you = HudAnchorSwitchMaps.be[hudVerticalAnchor.ordinal()];

                double doubleValue4;
                switch (you) {
                    case 3:
                        IClassProvider classProvider3 = MinecraftInstance.classProvider;
                        IMinecraft minecraft3 = MinecraftInstance.mc;
                        Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc, "");
                        doubleValue4 = classProvider3.createScaledResolution(minecraft3).getScaledHeight() - doubleValue3;
                        break;
                    case 2:
                        IClassProvider classProvider4 = MinecraftInstance.classProvider;
                        IMinecraft minecraft4 = MinecraftInstance.mc;
                        Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc, "");
                        doubleValue4 = classProvider4.createScaledResolution(minecraft4).getScaledHeight() / byteValue3 - doubleValue3;
                        break;
                    case 1:
                        doubleValue4 = doubleValue3;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }

                able2.of(doubleValue4);
            }

            this.be = this.be + byteValue;

            this.and = this.and + byteValue;

            for (Value value : able2.I()) {
                if (value instanceof BoolValue) {
                    IFontRenderer fontRenderer9 = FontCatalog.be;
                    String name = value.getName();
                    recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
                    int intValue13 = this.you + this.be;

                    if (!(Boolean) ((BoolValue) value).get()) {
                        Color color8 = Color.GRAY;
                        Intrinsics.checkExpressionValueIsNotNull(Color.GRAY, "");

                        rgb = color8.getRGB();
                    } else {
                        Color color9 = Color.WHITE;
                        Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

                        rgb = color9.getRGB();
                    }

                    fontRenderer9.drawString(name, recoveredField_4433dc7b2104, intValue13, rgb);
                    int stringWidth = FontCatalog.be.getStringWidth(value.getName());
                    if (this.the < stringWidth + byteValue2) {
                        this.the = stringWidth + byteValue2;
                    }

                    if (this.hasBodyClick()
                            && intValue >= this.recoveredField_4433dc7b2104
                            && intValue <= this.recoveredField_4433dc7b2104 + this.the
                            && intValue2 >= this.you + this.be
                            && intValue2 < this.you + this.be + byteValue) {
                        BoolValue boolValue;
                        BoolValue boolValue2 = boolValue = (BoolValue) value;

                        Boolean flag = !((Boolean) boolValue.get());

                        boolValue2.set(flag);
                    }

                    this.be = this.be + byteValue;

                    this.and = this.and + byteValue;
                } else if (value instanceof FloatValue) {
                    float floatValue = ((Number) ((FloatValue) value).get()).floatValue();

                    float floatValue2 = ((FloatValue) value).be();

                    float floatValue3 = ((FloatValue) value).and();

                    StringBuilder textBuilder8 = new StringBuilder().append(value.getName()).append(": §c");

                    Object[] valueArray2 = new Object[] {floatValue};

                    text = String.format("%.2f", Arrays.copyOf(valueArray2, valueArray2.length));
                    Intrinsics.checkExpressionValueIsNotNull(text, "");

                    String text9 = textBuilder8.append(text).toString();
                    IFontRenderer fontRenderer10 = FontCatalog.be;
                    recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
                    int intValue14 = this.you + this.be;
                    Color color10 = Color.WHITE;
                    Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

                    fontRenderer10.drawString(text9, recoveredField_4433dc7b2104, intValue14, color10.getRGB());
                    int stringWidth2 = FontCatalog.be.getStringWidth(text9);
                    if (this.the < stringWidth2 + byteValue2) {
                        this.the = stringWidth2 + byteValue2;
                    }

                    float recoveredField_4433dc7b21042 = this.recoveredField_4433dc7b2104 + 8.0F;
                    float floatValue4 = this.you + this.be;

                    float floatValue5 = floatValue4 + 12.0F;
                    float floatValue6 = this.recoveredField_4433dc7b2104 + intValue3 - 8.0F;
                    float floatValue7 = this.you + this.be;

                    RenderUtilities.the(recoveredField_4433dc7b21042, floatValue5, floatValue6, floatValue7 + 13.0F, Color.WHITE);
                    float recoveredField_4433dc7b21043 = this.recoveredField_4433dc7b2104;
                    float floatValue8 = intValue3;

                    float floatValue9 = recoveredField_4433dc7b21043 + (floatValue8 - 18.0F) * (floatValue - floatValue2) / (floatValue3 - floatValue2);
                    float floatValue10 = 8.0F + floatValue9;
                    float floatValue11 = this.you + this.be;

                    RenderUtilities.of(floatValue10, floatValue11 + 9.0F, floatValue9 + 11.0F, this.you + this.be + 15.0F, new Color(37, 126, 255).getRGB());
                    if (intValue >= this.recoveredField_4433dc7b2104 + byteValue2
                            && intValue <= this.recoveredField_4433dc7b2104 + intValue3) {
                        you = this.you + this.be;

                        if (intValue2 >= you + 9
                                && intValue2 <= this.you + this.be + 15
                                && this.isDraggingValue()) {
                            float floatValue12 = intValue - this.recoveredField_4433dc7b2104 - 8.0F;
                            float floatValue13 = intValue3;

                            float floatValue14 = floatValue12 / (floatValue13 - 18.0F);

                            float floatValue15 = (!(floatValue14 < 0.0F)) ? (!(floatValue14 > 1.0F) ? floatValue14 : 1.0F) : 0.0F;
                            FloatValue floatValue16 = (FloatValue) value;
                            Float floatValue17 = floatValue2 + (floatValue3 - floatValue2) * floatValue15;

                            floatValue16.set(floatValue17);
                        }
                    }

                    this.be = this.be + 20;

                    this.and = this.and + 20;
                } else if (value instanceof IntegerValue) {
                    int intValue15 = ((Number) ((IntegerValue) value).get()).intValue();

                    int intValue16 = ((IntegerValue) value).be();

                    int intValue17 = ((IntegerValue) value).and();
                    String text10 = "" + value.getName() + ": §c" + intValue15;
                    IFontRenderer fontRenderer11 = FontCatalog.be;
                    recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
                    int intValue18 = this.you + this.be;
                    Color color11 = Color.WHITE;
                    Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

                    fontRenderer11.drawString(text10, recoveredField_4433dc7b2104, intValue18, color11.getRGB());
                    int stringWidth3 = FontCatalog.be.getStringWidth(text10);
                    if (this.the < stringWidth3 + byteValue2) {
                        this.the = stringWidth3 + byteValue2;
                    }

                    float recoveredField_4433dc7b21044 = this.recoveredField_4433dc7b2104 + 8.0F;
                    float floatValue18 = this.you + this.be;

                    float floatValue19 = floatValue18 + 12.0F;
                    float floatValue20 = this.recoveredField_4433dc7b2104 + intValue3 - 8.0F;
                    float floatValue21 = this.you + this.be;

                    RenderUtilities.the(recoveredField_4433dc7b21044, floatValue19, floatValue20, floatValue21 + 13.0F, Color.WHITE);
                    float recoveredField_4433dc7b21045 = this.recoveredField_4433dc7b2104;
                    float floatValue22 = intValue3;

                    float floatValue23 = recoveredField_4433dc7b21045 + (floatValue22 - 18.0F) * (intValue15 - intValue16) / (intValue17 - intValue16);
                    float floatValue24 = 8.0F + floatValue23;
                    float floatValue25 = this.you + this.be + 9.0F;
                    float floatValue26 = floatValue23 + 11.0F;
                    float floatValue27 = this.you + this.be;

                    RenderUtilities.of(floatValue24, floatValue25, floatValue26, floatValue27 + 15.0F, new Color(37, 126, 255).getRGB());
                    if (intValue >= this.recoveredField_4433dc7b2104 + byteValue2
                            && intValue <= this.recoveredField_4433dc7b2104 + intValue3) {
                        you = this.you + this.be;

                        if (intValue2 >= you + 9
                                && intValue2 <= this.you + this.be + 15
                                && this.isDraggingValue()) {
                            float floatValue28 = intValue - this.recoveredField_4433dc7b2104 - 8.0F;
                            float floatValue29 = intValue3;

                            float floatValue30 = floatValue28 / (floatValue29 - 18.0F);

                            float floatValue31 = (!(floatValue30 < 0.0F)) ? (!(floatValue30 > 1.0F) ? floatValue30 : 1.0F) : 0.0F;
                            IntegerValue integerValue = (IntegerValue) value;
                            Integer intValue19 = (int)(intValue16 + (intValue17 - intValue16) * floatValue31);

                            integerValue.set(intValue19);
                        }
                    }

                    this.be = this.be + 20;

                    this.and = this.and + 20;
                } else if (value instanceof ListValue) {
                    IFontRenderer fontRenderer12 = FontCatalog.be;
                    String name2 = value.getName();
                    recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
                    int intValue20 = this.you + this.be;
                    Color color12 = Color.WHITE;
                    Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

                    fontRenderer12.drawString(name2, recoveredField_4433dc7b2104, intValue20, color12.getRGB());

                    this.be = this.be + byteValue;

                    this.and = this.and + byteValue;

                    String[] values = ((ListValue) value).getValues();
                    int length = values.length;
                    int index = 0;

                    for (; (index < length); index++) {
                        String text11 = values[index];
                        String text12 = "§c> §r" + text11;
                        IFontRenderer fontRenderer13 = FontCatalog.be;
                        recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
                        int intValue21 = this.you + this.be;

                        if (!Intrinsics.areEqual(text11, (String) ((ListValue) value).get())) {
                            Color color13 = Color.GRAY;
                            Intrinsics.checkExpressionValueIsNotNull(Color.GRAY, "");

                            rgb = color13.getRGB();
                        } else {
                            Color color14 = Color.WHITE;
                            Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

                            rgb = color14.getRGB();
                        }

                        fontRenderer13.drawString(text12, recoveredField_4433dc7b2104, intValue21, rgb);
                        int stringWidth4 = FontCatalog.be.getStringWidth(text12);
                        if (this.the < stringWidth4 + byteValue2) {
                            this.the = stringWidth4 + byteValue2;
                        }

                        if (this.hasBodyClick()
                                && intValue >= this.recoveredField_4433dc7b2104
                                && intValue <= this.recoveredField_4433dc7b2104 + this.the
                                && intValue2 >= this.you + this.be
                                && intValue2 < this.you + this.be + byteValue) {
                            ((ListValue) value).set(text11);
                        }

                        this.be = this.be + byteValue;

                        this.and = this.and + byteValue;
                    }
                } else if (value instanceof FontValue) {
                    IFontRenderer fontRenderer14 = (IFontRenderer) ((FontValue) value).get();
                    if (!fontRenderer14.isGameFontRenderer()) {
                        text = Intrinsics.areEqual(fontRenderer14, FontCatalog.the) ? "Font: Minecraft" : "Font: Unknown";
                    } else {
                        text = "Font: " + fontRenderer14.getGameFontRenderer().be().be().getName() + " - " + fontRenderer14.getGameFontRenderer().be().be().getSize();
                    }

                    String text13 = text;
                    IFontRenderer fontRenderer15 = FontCatalog.be;
                    recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + byteValue3;
                    int intValue22 = this.you + this.be;
                    Color color15 = Color.WHITE;
                    Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

                    fontRenderer15.drawString(text13, recoveredField_4433dc7b2104, intValue22, color15.getRGB());
                    int stringWidth5 = FontCatalog.be.getStringWidth(text13);
                    if (this.the < stringWidth5 + byteValue2) {
                        this.the = stringWidth5 + byteValue2;
                    }

                    if (this.hasBodyClick()
                            && intValue >= this.recoveredField_4433dc7b2104
                            && intValue <= this.recoveredField_4433dc7b2104 + this.the
                            && intValue2 >= this.you + this.be
                            && intValue2 < this.you + this.be + byteValue) {
                        List valueList = FontCatalog.be();
                        Intrinsics.checkExpressionValueIsNotNull(valueList, "");
                        Iterable iterable = valueList;

                        int intValue23 = 0;

                        for (Object value2 : iterable) {
                            int intValue24;

                            int intValue25 = intValue23;
                            intValue23++;
                            intValue24 = intValue25;

                            if (intValue24 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            if (Intrinsics.areEqual((IFontRenderer) value2, fontRenderer14)) {
                                FontValue fontValue = (FontValue) value;
                                Object value3 = valueList.get(intValue24 + 1 >= valueList.size() ? 0 : intValue24 + 1);
                                Intrinsics.checkExpressionValueIsNotNull(value3, "");

                                fontValue.set(value3);
                            }
                        }
                    }

                    this.be = this.be + byteValue;

                    this.and = this.and + byteValue;
                }
            }

            int recoveredField_4433dc7b21046 = this.recoveredField_4433dc7b2104;
            you = this.you;
            recoveredField_4433dc7b2104 = this.recoveredField_4433dc7b2104 + this.the;

            int you2 = this.you + 12;
            Color color16 = ClickGUI.the();
            Intrinsics.checkExpressionValueIsNotNull(color16, "");

            RenderUtilities.the(recoveredField_4433dc7b21046, you, recoveredField_4433dc7b2104, you2, color16.getRGB());
            IFontRenderer fontRenderer16 = FontCatalog.be;
            String text14 = "§l" + able2.and();
            float recoveredField_4433dc7b21047 = this.recoveredField_4433dc7b2104 + 2.0F;
            float you3 = this.you;

            float floatValue32 = you3 + 3.5F;
            Color color17 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

            fontRenderer16.drawString(text14, recoveredField_4433dc7b21047, floatValue32, color17.getRGB());
            if (!able2.the().and()) {
                float floatValue33 = this.recoveredField_4433dc7b2104 + this.the - FontCatalog.be.getStringWidth("§lDelete") - 2.0F;
                IFontRenderer fontRenderer17 = FontCatalog.be;
                float you4 = this.you;

                float floatValue34 = you4 + 3.5F;
                Color color18 = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "");

                fontRenderer17.drawString("§lDelete", floatValue33, floatValue34, color18.getRGB());
                if (this.pendingClick
                        && intValue >= floatValue33
                        && intValue <= this.recoveredField_4433dc7b2104 + this.the
                        && intValue2 >= this.you
                        && intValue2 <= this.you + byteValue) {
                    LiquidBounce.INSTANCE.getHud().be(able2);
                }
            }
        }
    }

    private final void of(int intValue, int intValue2) {
        if (this.of && this.capturedLeft && Mouse.isButtonDown(0)) {
            this.recoveredField_4433dc7b2104 = intValue - this.a;
            this.you = intValue2 - this.in;
        } else if (!this.capturedLeft || !Mouse.isButtonDown(0)) {
            this.of = false;
        }
    }

    public final int a() {
        return this.recoveredField_4433dc7b2104;
    }

    public final void the(int intValue) {
        this.recoveredField_4433dc7b2104 = intValue;
    }

    public final int in() {
        return this.you;
    }

    public final void be(int intValue) {
        this.you = intValue;
    }


    public boolean contains(int mouseX, int mouseY) {
        return mouseX >= this.recoveredField_4433dc7b2104 && mouseX < this.recoveredField_4433dc7b2104 + this.the
                && mouseY >= this.you && mouseY < this.you + Math.min(200, Math.max(12, this.and));
    }

    private boolean containsBody(int mouseX, int mouseY) {
        // The layout builder resets and increments `and` while drawing rows.
        // Hit testing must use the viewport captured before that rebuild.
        return mouseX >= this.recoveredField_4433dc7b2104 && mouseX < this.recoveredField_4433dc7b2104 + this.the
                && mouseY >= this.you + 12 && mouseY < this.you + this.inputHeight;
    }

    private boolean hasBodyClick() {
        return this.pendingClick && containsBody(this.inputX, this.inputY);
    }

    private boolean isDraggingValue() {
        return (this.pendingClick || this.capturedLeft && Mouse.isButtonDown(0)) && containsBody(this.inputX, this.inputY);
    }

    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (button != 0 || !contains(mouseX, mouseY)) return;
        this.pendingClick = true;
        this.capturedLeft = true;
        this.clickX = mouseX;
        this.clickY = mouseY;
        boolean delete = this.I != null && !this.I.the().and()
                && mouseX >= this.recoveredField_4433dc7b2104 + this.the - FontCatalog.be.getStringWidth("§lDelete") - 2;
        if (mouseY < this.you + 12 && !delete) {
            this.of = true;
            this.a = mouseX - this.recoveredField_4433dc7b2104;
            this.in = mouseY - this.you;
        }
    }

    public void mouseReleased(int button) {
        if (button == 0) {
            this.capturedLeft = false;
            this.of = false;
        }
    }

    public HudElementListWidget(@NotNull HudEditorScreen maybe2, int intValue, int intValue2) {
        Intrinsics.checkParameterIsNotNull(maybe2, "");
        this.editorScreen = maybe2;
        this.recoveredField_4433dc7b2104 = intValue;
        this.you = intValue2;
        this.the = 80;
        this.be = 20;
        this.and = 20;
    }
}
