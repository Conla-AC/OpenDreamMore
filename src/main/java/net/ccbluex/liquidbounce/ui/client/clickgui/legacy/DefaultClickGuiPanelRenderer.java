package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import java.awt.Color;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.ui.font.AwtGlyphFontRenderer;
import net.ccbluex.liquidbounce.ui.font.LegacyFontRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.ui.font.managed.FontMetadata;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.StringUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Mouse;

@SideOnly(value = Side.CLIENT)
public class DefaultClickGuiPanelRenderer extends ClickGuiPanelRenderer {
    private boolean the;
    private boolean be;

    @Override
    public void the(int intValue, int intValue2, ClickGuiPanelBase within2) {
        Color color = new Color(97, 95, 95, 34);
        Color color2 = new Color(20, 20, 20, 174);
        RenderUtilities.and(
                within2.and(),
                (float) within2.of() - 3.0F,
                (float) within2.and() + (float) within2.a(),
                (float) within2.of() + 17.0F,
                3.0F,
                color.getRGB(),
                color2.getRGB());

        StringBuilder textBuilder = new StringBuilder();

        String text = StringUtils.func_76338_a(within2.be());
        StringBuilder textBuilder2 = textBuilder.append("§f");
        float f = FontCatalog.t.getStringWidth(((Object) textBuilder2.append(text)).toString());

        StringBuilder textBuilder3 = new StringBuilder();

        String text2 = within2.be();
        StringBuilder textBuilder4 = textBuilder3.append("§f");

        FontCatalog.t.drawString(((Object) textBuilder4.append(text2)).toString(), (int)((float) within2.and() - (f - 100.0F) / 2.0f), within2.of() + 7, -16777216);

        if (!within2.to()) {
            return;
        }

        if (within2.that() <= 0) {
            return;
        }

        RenderUtilities.of(within2.and() - 2, within2.of() + 21, within2.and(), within2.of() + 16 + within2.that(), Integer.MAX_VALUE);

        Class<ClickGUI> type = ClickGUI.class;

        Integer intValue3 = (Integer)((Value)((ClickGUI) Objects.requireNonNull(LiquidBounce.moduleManager.requireModule(type))).a).get();

        Class<ClickGUI> type2 = ClickGUI.class;

        Integer intValue4 = (Integer)((Value)((ClickGUI) Objects.requireNonNull(LiquidBounce.moduleManager.requireModule(type2))).a).get();

        RenderUtilities.of(
                within2.and() - 2,
                (float) (within2.of() + 30)
                        + ((float) within2.that() - 24.0F)
                                / (float) (within2.I().size() - ((Number) intValue3).intValue())
                                * (float) within2.recoveredMethod_46d6e4f41df3()
                        - 10.0F,
                within2.and(),
                (float) (within2.of() + 40)
                        + ((float) within2.that() - 24.0F)
                                / (float) (within2.I().size() - ((Number) intValue4).intValue())
                                * (float) within2.recoveredMethod_46d6e4f41df3(),
                Integer.MIN_VALUE);

        Color color3 = new Color(33, 33, 33, 65);
        Color color4 = new Color(29, 29, 29, 86);
        RenderUtilities.and(
                within2.and(),
                (float) within2.of() + 17.0F,
                (float) within2.and() + (float) within2.a(),
                within2.of() + 19 + within2.that(),
                3.0F,
                color3.getRGB(),
                color4.getRGB());

        Color color5 = new Color(47, 46, 46, 0);
        Color color6 = new Color(20, 20, 20, 0);
        RenderUtilities.and(
                within2.and(),
                within2.of() + 17 + within2.that(),
                (float) within2.and() + (float) within2.a(),
                within2.of() + 19 + within2.that() + 5,
                3.0F,
                color5.getRGB(),
                color6.getRGB());
    }

    @Override
    public void the(int intValue, int intValue2, String text) {
        int stringWidth = FontCatalog.t.getStringWidth(text);
        Color color = new Color(255, 255, 255, 89);
        RenderUtilities.and(intValue + 9, intValue2, intValue + stringWidth + 14, intValue2 + FontCatalog.t.getFontHeight() + 3, 1.0f, color.getRGB(), Integer.MIN_VALUE);
        GlStateManager.func_179117_G();
        FontCatalog.t.drawString(text, intValue + 12, intValue2 + FontCatalog.t.getFontHeight() / 2, Integer.MAX_VALUE);
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiElementBase grow2) {
        GlStateManager.func_179117_G();

        FontCatalog.t.drawString(
                grow2.the(),
                (int)
                        ((float) ((ClickGuiElement) grow2).of()
                                - ((float) FontCatalog.t.getStringWidth(grow2.the()) - 100.0F)
                                        / 2.0f),
                ((ClickGuiElement) grow2).a() + 6,
                grow2.and());
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiModuleRow clickGuiModuleRow) {
        String text;
        int intValue3;

        byte byteValue = 14;

        byte byteValue2 = 8;
        byte byteValue3 = 6;
        byte byteValue4 = 5;

        byte byteValue5 = 4;

        byte byteValue6 = 2;
        byte byteValue7 = -1;
        int intValue4 = Integer.MIN_VALUE;

        int intValue5 = Integer.MAX_VALUE;

        int rgb = ClickGUI.the().getRGB();
        GlStateManager.func_179117_G();
        IFontRenderer fontRenderer = FontCatalog.t;
        text = clickGuiModuleRow.the();
        float floatValue = clickGuiModuleRow.of();
        float stringWidth = FontCatalog.t.getStringWidth(clickGuiModuleRow.the());

        intValue3 = (int) (floatValue - (stringWidth - 100.0F) / 2.0F);

        fontRenderer.drawString(text, intValue3, clickGuiModuleRow.a() + byteValue3, !clickGuiModuleRow.have().getState() ? intValue5 : rgb);

        List values = clickGuiModuleRow.have().getValues();
        if (!values.isEmpty()) {
            IFontRenderer fontRenderer2 = FontCatalog.t;
            intValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() - byteValue2;

            fontRenderer2.drawString("+", intValue3, clickGuiModuleRow.a() + clickGuiModuleRow.be() / byteValue6, Color.WHITE.getRGB());
            if (clickGuiModuleRow.it()) {
                int intValue6 = clickGuiModuleRow.a() + byteValue5;

                for (Value<?> value : (List<Value<?>>) (List<?>) values) {
                    boolean flag = value.get() instanceof Number;
                    if (flag) {
                        AwtGlyphFontRenderer.the.the(false);
                    }

                    if (value instanceof BoolValue) {
                        String name = value.getName();
                        float stringWidth2 = FontCatalog.t.getStringWidth(name);
                        if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                < stringWidth2 + 8.0F) {
                            clickGuiModuleRow.the(stringWidth2 + 8.0F);
                        }

                        RenderUtilities.of(
                                clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5,
                                intValue6 + byteValue6,
                                clickGuiModuleRow.of()
                                        + clickGuiModuleRow.in()
                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                intValue6 + byteValue,
                                intValue4);
                        if (intValue >= clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5
                                && intValue
                                        <= clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                && intValue2 >= intValue6 + byteValue6
                                && intValue2 <= intValue6 + byteValue
                                && Mouse.isButtonDown(0)
                                && clickGuiModuleRow.I()) {
                            BoolValue boolValue = (BoolValue) value;

                            Boolean flag2 = !((Boolean) boolValue.get());
                            boolValue.set(flag2);
                            MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                        }

                        GlStateManager.func_179117_G();
                        IFontRenderer fontRenderer3 = FontCatalog.t;
                        intValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;

                        fontRenderer3.drawString(name, intValue3, intValue6 + byteValue5, !((Boolean)((BoolValue) value).get()) ? intValue5 : rgb);
                        intValue6 += 12;
                    } else if (!(value instanceof ListValue)) {
                        if (value instanceof FloatValue) {
                            FloatValue floatValue2 = (FloatValue) value;
                            String text2 = "" + value.getName() + "§f: §c" + this.the(((Float) floatValue2.get()).floatValue());
                            float stringWidth3 = FontCatalog.t.getStringWidth(text2);
                            if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                    < stringWidth3 + 8.0F) {
                                clickGuiModuleRow.the(stringWidth3 + 8.0F);
                            }

                            float floatValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5;
                            float floatValue4 = intValue6 + byteValue6;

                            RenderUtilities.of(
                                    floatValue3,
                                    floatValue4,
                                    clickGuiModuleRow.of()
                                            + clickGuiModuleRow.in()
                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                    intValue6 + 24,
                                    intValue4);
                            float floatValue5 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue2;
                            float floatValue6 = intValue6 + 18;

                            RenderUtilities.of(
                                    floatValue5,
                                    floatValue6,
                                    clickGuiModuleRow.of()
                                            + clickGuiModuleRow.in()
                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            - 4.0F,
                                    intValue6 + 19,
                                    intValue5);
                            float floatValue7 = clickGuiModuleRow.of() + clickGuiModuleRow.in();

                            float floatValue8 =
                                    floatValue7
                                            + (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                            - 12.0F)
                                                    * (((Float) floatValue2.get()).floatValue()
                                                            - floatValue2.be())
                                                    / (floatValue2.and() - floatValue2.be());
                            float floatValue9 = 8.0F + floatValue8;

                            float floatValue10 = intValue6 + 15;

                            RenderUtilities.of(floatValue9, floatValue10, floatValue8 + 11.0F, intValue6 + 21, rgb);
                            if (intValue
                                    >= clickGuiModuleRow.of()
                                            + clickGuiModuleRow.in()
                                            + byteValue5) {
                                float floatValue11 = intValue;

                                if (floatValue11
                                                <= clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                        - 4.0F
                                        && intValue2 >= intValue6 + 15
                                        && intValue2 <= intValue6 + 21
                                        && Mouse.isButtonDown(0)) {
                                    double doubleValue =
                                            WMathHelper.clamp_double(
                                                    (intValue
                                                                    - clickGuiModuleRow.of()
                                                                    - clickGuiModuleRow.in()
                                                                    - byteValue2)
                                                            / (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                    - 12.0F),
                                                    0.0,
                                                    1.0);

                                    Float floatValue12 = this.the((float)(floatValue2.be() + (floatValue2.and() - floatValue2.be()) * doubleValue)).floatValue();
                                    floatValue2.set(floatValue12);
                                }
                            }

                            GlStateManager.func_179117_G();
                            FontCatalog.t.drawString(text2, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue6 + byteValue5, 16777215);
                            intValue6 += 22;
                        } else if (!(value instanceof IntegerValue)) {
                            if (!(value instanceof FontValue)) {
                                StringBuilder textBuilder = new StringBuilder().append(value.getName()).append("§f: §c");
                                Object value2 = value.get();

                                String text3 = textBuilder.append(value2).toString();
                                float stringWidth4 = FontCatalog.t.getStringWidth(text3);
                                if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                        < stringWidth4 + 8.0F) {
                                    clickGuiModuleRow.the(stringWidth4 + 8.0F);
                                }

                                RenderUtilities.of(
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + byteValue5,
                                        intValue6 + byteValue6,
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                        intValue6 + byteValue,
                                        intValue4);
                                GlStateManager.func_179117_G();
                                FontCatalog.t.drawString(text3, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue6 + byteValue5, 16777215);
                                intValue6 += 12;
                            } else {
                                FontValue fontValue = (FontValue) value;
                                IFontRenderer renderer = (IFontRenderer) fontValue.get();
                                RenderUtilities.of(
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + byteValue5,
                                        intValue6 + byteValue6,
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                        intValue6 + byteValue,
                                        intValue4);
                                String text4 = "Font: Unknown";
                                if (!renderer.isGameFontRenderer()) {
                                    if (renderer == FontCatalog.the) {
                                        text4 = "Font: Minecraft";
                                    } else {
                                        FontMetadata fontMetadata = FontCatalog.the(renderer);
                                        if (fontMetadata != null) {
                                            StringBuilder textBuilder2 = new StringBuilder().append(fontMetadata.the());
                                            if (fontMetadata.be() != byteValue7) {
                                                text = " - " + fontMetadata.be();
                                            } else {
                                                text = "";
                                            }

                                            text4 = textBuilder2.append(text).toString();
                                        }
                                    }
                                } else {
                                    LegacyFontRenderer gameFontRenderer = renderer.getGameFontRenderer();
                                    text4 = "Font: " + gameFontRenderer.be().be().getName() + " - " + gameFontRenderer.be().be().getSize();
                                }

                                IFontRenderer fontRenderer4 = FontCatalog.t;
                                intValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;

                                fontRenderer4.drawString(text4, intValue3, intValue6 + byteValue5, Color.WHITE.getRGB());
                                int stringWidth5 = FontCatalog.t.getStringWidth(text4);
                                if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                        < stringWidth5 + byteValue2) {
                                    float floatValue13 = stringWidth5 + byteValue2;
                                    clickGuiModuleRow.the(floatValue13);
                                }

                                if (!((!Mouse.isButtonDown(0) || this.the)
                                                && (!Mouse.isButtonDown(1) || this.be))
                                        && intValue
                                                >= clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + byteValue5
                                        && intValue
                                                <= clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                        && intValue2 >= intValue6 + byteValue5
                                        && intValue2 <= intValue6 + 12) {
                                    List valueList = FontCatalog.be();
                                    if (!Mouse.isButtonDown(0)) {
                                        for (int intValue7 = valueList.size() - 1;
                                                intValue7 >= 0;
                                                intValue7--) {
                                            if (((IFontRenderer) valueList.get(intValue7)).equals(renderer)) {
                                                if (--intValue7 >= valueList.size()) {
                                                    intValue7 = 0;
                                                }

                                                if (intValue7 < 0) {
                                                    intValue7 = valueList.size() - 1;
                                                }

                                                fontValue.set(valueList.get(intValue7));
                                                break;
                                            }
                                        }
                                    } else {
                                        int intValue8 = 0;

                                        for (; (intValue8 < valueList.size()); intValue8++) {
                                            if (((IFontRenderer) valueList.get(intValue8)).equals(renderer)) {
                                                if (++intValue8 >= valueList.size()) {
                                                    intValue8 = 0;
                                                }

                                                fontValue.set(valueList.get(intValue8));
                                                break;
                                            }
                                        }
                                    }
                                }

                                intValue6 += 11;
                            }
                        } else {
                            IntegerValue integerValue = (IntegerValue) value;

                            StringBuilder textBuilder3 = new StringBuilder().append(value.getName()).append("§f: §c");
                            Object displayValue;
                            if (value instanceof ClickGuiIntegerValue) {
                                StringBuilder textBuilder4 = new StringBuilder().append(BlockUtils.getBlockName(((Integer) integerValue.get()).intValue())).append(" (");
                                Object value3 = integerValue.get();

                                displayValue = textBuilder4.append(value3).append(")").toString();
                            } else {
                                displayValue = (Serializable) ((Value) integerValue).get();
                            }

                            String text5 = textBuilder3.append(displayValue).toString();
                            float stringWidth6 = FontCatalog.t.getStringWidth(text5);

                            if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            - (stringWidth6 + 8.0F)
                                    < 0) {
                                clickGuiModuleRow.the(stringWidth6 + 8.0F);
                            }

                            float floatValue14 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5;
                            float floatValue15 = intValue6 + byteValue6;

                            RenderUtilities.of(
                                    floatValue14,
                                    floatValue15,
                                    clickGuiModuleRow.of()
                                            + clickGuiModuleRow.in()
                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                    intValue6 + 24,
                                    intValue4);
                            float floatValue16 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue2;

                            float floatValue17 = intValue6 + 18;

                            RenderUtilities.of(
                                    floatValue16,
                                    floatValue17,
                                    clickGuiModuleRow.of()
                                            + clickGuiModuleRow.in()
                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            - 4.0F,
                                    intValue6 + 19,
                                    intValue5);
                            float floatValue18 = clickGuiModuleRow.of() + clickGuiModuleRow.in();

                            float floatValue19 =
                                    floatValue18
                                            + (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                            - 12.0F)
                                                    * (((Integer) integerValue.get()).intValue()
                                                            - integerValue.be())
                                                    / (integerValue.and() - integerValue.be());
                            float floatValue20 = 8.0F + floatValue19;

                            float floatValue21 = intValue6 + 15;

                            RenderUtilities.of(floatValue20, floatValue21, floatValue19 + 11.0F, intValue6 + 21, rgb);
                            if (intValue
                                            >= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + byteValue5
                                    && intValue
                                            <= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                    && intValue2 >= intValue6 + 15
                                    && intValue2 <= intValue6 + 21
                                    && Mouse.isButtonDown(0)) {
                                double doubleValue2 =
                                        WMathHelper.clamp_double(
                                                (intValue
                                                                - clickGuiModuleRow.of()
                                                                - clickGuiModuleRow.in()
                                                                - byteValue2)
                                                        / (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                - 12.0F),
                                                0.0,
                                                1.0);
                                Integer intValue9 = (int)(integerValue.be() + (integerValue.and() - integerValue.be()) * doubleValue2);
                                integerValue.set(intValue9);
                            }

                            GlStateManager.func_179117_G();
                            FontCatalog.t.drawString(text5, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue6 + byteValue5, 16777215);
                            intValue6 += 22;
                        }
                    } else {
                        ListValue listValue = (ListValue) value;
                        String name2 = value.getName();
                        float stringWidth7 = FontCatalog.t.getStringWidth(name2);
                        float floatValue22 = clickGuiModuleRow.recoveredMethod_0be22566a78e();

                        int intValue10;
                        if (floatValue22 < stringWidth7 + 16.0F) {
                            clickGuiModuleRow.the(stringWidth7 + 16.0F);
                        }

                        RenderUtilities.of(
                                clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5,
                                intValue6 + byteValue6,
                                clickGuiModuleRow.of()
                                        + clickGuiModuleRow.in()
                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                intValue6 + byteValue,
                                intValue4);
                        GlStateManager.func_179117_G();

                        FontCatalog.t.drawString("§c" + name2, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue6 + byteValue5, 16777215);
                        FontCatalog.t.drawString(
                                !listValue.and ? "+" : "-",
                                (int)
                                        (clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                - (!listValue.and ? byteValue3 : byteValue4)),
                                intValue6 + byteValue5,
                                16777215);
                        if (intValue >= clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5
                                && intValue
                                        <= clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                && intValue2 >= intValue6 + byteValue6
                                && intValue2 <= intValue6 + byteValue
                                && Mouse.isButtonDown(0)
                                && clickGuiModuleRow.I()) {
                            boolean flag3 = !listValue.and;
                            listValue.and = flag3;
                            MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                        }

                        intValue6 += 12;
                        String[] values2 = listValue.getValues();
                        int length = values2.length;
                        int index = 0;

                        for (; (index < length); index++) {
                            String text6 = values2[index];

                            float stringWidth8 = FontCatalog.t.getStringWidth(">" + text6);

                            if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            - (stringWidth8 + 8.0F)
                                    < 0) {
                                clickGuiModuleRow.the(stringWidth8 + 8.0F);
                            }

                            if (listValue.and) {
                                RenderUtilities.of(
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + byteValue5,
                                        intValue6 + byteValue6,
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                        intValue6 + byteValue,
                                        intValue4);
                                if (intValue
                                                >= clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + byteValue5
                                        && intValue
                                                <= clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                        && intValue2 >= intValue6 + byteValue6
                                        && intValue2 <= intValue6 + byteValue
                                        && Mouse.isButtonDown(0)
                                        && clickGuiModuleRow.I()) {
                                    listValue.set(text6);
                                    MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                                }

                                IFontRenderer fontRenderer5;
                                int intValue11;

                                GlStateManager.func_179117_G();
                                FontCatalog.t.drawString(">", clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue6 + byteValue5, intValue5);
                                fontRenderer5 = FontCatalog.t;
                                intValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue;
                                intValue11 = intValue6 + byteValue5;
                                if (listValue.get() != null
                                        && ((String) listValue.get()).equalsIgnoreCase(text6)) {
                                    intValue10 = rgb;
                                } else {
                                    intValue10 = intValue5;
                                }

                                fontRenderer5.drawString(text6, intValue3, intValue11, intValue10);
                                intValue6 += 12;
                            }
                        }
                    }

                    if (flag) {
                        AwtGlyphFontRenderer.the.the(true);
                    }
                }

                clickGuiModuleRow.that();

                this.the = Mouse.isButtonDown(0);

                this.be = Mouse.isButtonDown(1);
                if (clickGuiModuleRow.recoveredMethod_0be22566a78e() > 0.0F
                        && intValue6 > clickGuiModuleRow.a() + byteValue5) {
                    RenderUtilities.and(
                            (float) (clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5),
                            (float) (clickGuiModuleRow.a() + byteValue3),
                            clickGuiModuleRow.of()
                                    + clickGuiModuleRow.in()
                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                            (float) (intValue6 + byteValue6),
                            1.0F,
                            intValue4,
                            0);
                }
            }
        }
    }

    private BigDecimal the(float f) {
        return new BigDecimal(Float.toString(f)).setScale(2, 4);
    }
}
