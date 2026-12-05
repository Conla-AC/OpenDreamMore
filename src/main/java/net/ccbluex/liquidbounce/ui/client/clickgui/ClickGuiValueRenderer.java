package net.ccbluex.liquidbounce.ui.client.clickgui;

import java.awt.Color;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiElementBase;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiModuleRow;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiPanelBase;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiPanelRenderer;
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
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.StringUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Mouse;

@SideOnly(value = Side.CLIENT)
public class ClickGuiValueRenderer extends ClickGuiPanelRenderer {
    private boolean the;
    private boolean be;

    public static float the(
            float f,
            float floatValue,
            float floatValue2,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            Color color) {
        float floatValue3 = Math.max(floatValue, Math.min(f, floatValue2));
        float floatValue4 = (float) intValue + (float) intValue3 * (floatValue3 - floatValue) / (floatValue2 - floatValue);
        RenderUtilities.the(intValue, intValue2, intValue + intValue3, intValue2 + 2, Integer.MAX_VALUE);
        RenderUtilities.the((float) intValue, (float) intValue2, floatValue4, (float)(intValue2 + 2), color);
        RenderUtilities.the((int) floatValue4, intValue2 + 1, 3.0F, color);
        if (intValue4 < intValue) return f;
        if (intValue4 > intValue + intValue3) return f;
        if (intValue5 < intValue2) return f;
        if (intValue5 > intValue2 + 3) return f;
        if (!Mouse.isButtonDown(0)) {
            return f;
        }
        double d = WMathHelper.clamp_double(((double) intValue4 - (double) intValue) / ((double) intValue3 - 3.0D), 0.0, 1.0);
        BigDecimal bigDecimal = new BigDecimal(Double.toString((double) floatValue + (double)(floatValue2 - floatValue) * d));

        return ((Number) (bigDecimal = bigDecimal.setScale(2, 4))).floatValue();
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiPanelBase within2) {
        Color color = new Color(42, 57, 79);
        Color color2 = new Color(42, 57, 79);
        RenderUtilities.and(
                within2.and(),
                (float) within2.of() - 3.0F,
                (float) within2.and() + (float) within2.a(),
                (float) within2.of() + 17.0F,
                3.0F,
                color.getRGB(),
                color2.getRGB());

        if (within2.that() > 0) {
            Color color3 = new Color(54, 71, 96);
            Color color4 = new Color(54, 71, 96);
            RenderUtilities.and(
                    within2.and(),
                    (float) within2.of() + 17.0F,
                    (float) within2.and() + (float) within2.a(),
                    within2.of() + 19 + within2.that(),
                    3.0F,
                    color3.getRGB(),
                    color4.getRGB());

            Color color5 = new Color(42, 57, 79);
            Color color6 = new Color(42, 57, 79);
            RenderUtilities.and(
                    within2.and(),
                    within2.of() + 17 + within2.that(),
                    (float) within2.and() + (float) within2.a(),
                    within2.of() + 19 + within2.that() + 5,
                    3.0F,
                    color5.getRGB(),
                    color6.getRGB());
        }
        GlStateManager.func_179117_G();

        StringBuilder textBuilder = new StringBuilder();

        String text = StringUtils.func_76338_a(within2.be());
        StringBuilder textBuilder2 = textBuilder.append("§f");
        float f = FontCatalog.be.getStringWidth(((Object) textBuilder2.append(text)).toString());

        Color color7 = Color.WHITE;
        FontCatalog.be.drawString(within2.be(), (int)((float) within2.and() - (f - 100.0F) / 2.0f), within2.of() + 7 - 3, color7.getRGB());
    }

    @Override
    public void the(int intValue, int intValue2, String text) {
        int stringWidth = FontCatalog.be.getStringWidth(text);
        Color color = new Color(42, 57, 79);
        Color color2 = new Color(42, 57, 79);
        RenderUtilities.and(intValue + 9, intValue2, intValue + stringWidth + 14, intValue2 + FontCatalog.be.getFontHeight() + 3, 3.0F, color.getRGB(), color2.getRGB());
        GlStateManager.func_179117_G();
        Color color3 = Color.WHITE;
        FontCatalog.be.drawString(text, intValue + 12, intValue2 + FontCatalog.be.getFontHeight() / 2, color3.getRGB());
    }

    @Override
    public void the(int mouseX, int mouseY, ClickGuiElementBase widget) {

        Gui.func_73734_a(
                widget.of() - 1,
                widget.a() - 1,
                widget.of() + widget.in() + 1,
                widget.a() + widget.be() + 1,
                this.the(widget.and() != Integer.MAX_VALUE ? new Color(7, 152, 252) : new Color(54, 71, 96), widget.of).getRGB());
        GlStateManager.func_179117_G();

        FontCatalog.be.drawString(widget.the(), widget.of() + 5, widget.a() + 5, Color.WHITE.getRGB());
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiModuleRow clickGuiModuleRow) {
        int intValue3;
        byte byteValue = 12;

        int intValue4;

        byte byteValue2 = 8;

        byte byteValue3 = 6;

        byte byteValue4 = 5;
        byte byteValue5 = 4;

        byte byteValue6 = 3;

        int intValue5;

        byte byteValue7 = 2;

        byte byteValue8 = -1;
        intValue5 = clickGuiModuleRow.of() - 1;
        intValue4 = clickGuiModuleRow.a() - 1;
        int intValue6 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + 1;
        intValue3 = clickGuiModuleRow.a() + clickGuiModuleRow.be() + 1;

        Gui.func_73734_a(intValue5, intValue4, intValue6, intValue3, this.the(new Color(54, 71, 96), clickGuiModuleRow.of).getRGB());
        intValue5 = clickGuiModuleRow.of() - 1;
        intValue4 = clickGuiModuleRow.a() - 1;
        int intValue7 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + 1;
        intValue3 = clickGuiModuleRow.a() + clickGuiModuleRow.be() + 1;

        Gui.func_73734_a(intValue5, intValue4, intValue7, intValue3, this.the(new Color(7, 152, 252, clickGuiModuleRow.a), clickGuiModuleRow.of).getRGB());
        GlStateManager.func_179117_G();
        IFontRenderer fontRenderer = FontCatalog.be;
        String text = clickGuiModuleRow.the();
        int intValue8 = clickGuiModuleRow.of() + byteValue4;
        intValue3 = clickGuiModuleRow.a() + byteValue4;

        fontRenderer.drawString(text, intValue8, intValue3, Color.WHITE.getRGB());

        List<Value<?>> values = clickGuiModuleRow.have().getValues();
        if (!values.isEmpty()) {
            IFontRenderer fontRenderer2 = FontCatalog.be;
            int intValue9 = clickGuiModuleRow.of() + clickGuiModuleRow.in() - byteValue2;
            intValue3 = clickGuiModuleRow.a() + byteValue4;

            fontRenderer2.drawString(">", intValue9, intValue3, Color.WHITE.getRGB());
            if (clickGuiModuleRow.it()) {
                if (clickGuiModuleRow.recoveredMethod_0be22566a78e() > 0.0F
                        && clickGuiModuleRow.the > clickGuiModuleRow.a() + byteValue3) {
                    float floatValue = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5;
                    float floatValue2 = clickGuiModuleRow.a() + byteValue3;
                    float floatValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();
                    float floatValue4 = clickGuiModuleRow.the + byteValue7;

                    int rgb;

                    rgb = new Color(54, 71, 96).getRGB();

                    RenderUtilities.and(floatValue, floatValue2, floatValue3, floatValue4, 3.0F, rgb, new Color(54, 71, 96).getRGB());
                }

                int intValue10 = clickGuiModuleRow.a() + byteValue3;
                clickGuiModuleRow.the = intValue10;

                for (Value<?> value : values) {
                    boolean flag = value.get() instanceof Number;
                    if (flag) {
                        AwtGlyphFontRenderer.the.the(false);
                    }

                    if (!(value instanceof BoolValue)) {
                        if (value instanceof ListValue) {
                            ListValue listValue = (ListValue) value;
                            String name = value.getName();
                            float stringWidth = FontCatalog.be.getStringWidth(name);
                            float floatValue5 = clickGuiModuleRow.recoveredMethod_0be22566a78e();

                            int rgb2;

                            if (floatValue5 - (stringWidth + 16.0F) < 0) {
                                clickGuiModuleRow.the(stringWidth + 16.0F);
                            }

                            FontCatalog.be.drawString(name, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, clickGuiModuleRow.the + byteValue7, 16777215);
                            FontCatalog.be.drawString(
                                    !listValue.and ? "+" : "-",
                                    (int)
                                            (clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                    - (!listValue.and ? byteValue3 : byteValue4)),
                                    clickGuiModuleRow.the + byteValue7,
                                    16777215);
                            if (intValue
                                            >= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + byteValue5
                                    && intValue
                                            <= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                    && intValue2 >= clickGuiModuleRow.the
                                    && intValue2
                                            <= clickGuiModuleRow.the
                                                    + FontCatalog.be.getFontHeight()
                                    && Mouse.isButtonDown(0)
                                    && clickGuiModuleRow.I()) {
                                boolean flag2 = !listValue.and;
                                listValue.and = flag2;
                                MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                            }

                            int intValue11 = clickGuiModuleRow.the + FontCatalog.be.getFontHeight() + 1;
                            clickGuiModuleRow.the = intValue11;

                            for (String text2 : listValue.getValues()) {
                                float stringWidth2 = FontCatalog.be.getStringWidth("> " + text2);

                                if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                - (stringWidth2 + 12.0F)
                                        < 0) {
                                    clickGuiModuleRow.the(stringWidth2 + 12.0F);
                                }

                                if (listValue.and) {
                                    if (intValue
                                            >= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + byteValue5) {
                                        float floatValue6;
                                        intValue5 =
                                                (floatValue6 =
                                                                        intValue
                                                                                - (clickGuiModuleRow.of()
                                                                                        + clickGuiModuleRow.in()
                                                                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e()))
                                                                == 0.0F
                                                        ? 0
                                                        : (floatValue6 < 0.0F ? -1 : 1);
                                        if (intValue5 <= 0
                                                && intValue2 >= clickGuiModuleRow.the + byteValue7
                                                && intValue2 <= clickGuiModuleRow.the + 14
                                                && Mouse.isButtonDown(0)
                                                && clickGuiModuleRow.I()) {
                                            listValue.set(text2);
                                            MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                                        }
                                    }

                                    IFontRenderer fontRenderer3;
                                    String text3;
                                    int intValue12;

                                    GlStateManager.func_179117_G();
                                    fontRenderer3 = FontCatalog.be;
                                    text3 = "> " + text2;
                                    intValue12 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;
                                    intValue3 = clickGuiModuleRow.the + byteValue7;
                                    if (listValue.get() != null
                                            && ((String) listValue.get()).equalsIgnoreCase(text2)) {
                                        rgb2 = Color.WHITE.getRGB();
                                    } else {

                                        rgb2 = Integer.MAX_VALUE;
                                    }

                                    fontRenderer3.drawString(text3, intValue12, intValue3, rgb2);
                                    int intValue13 = clickGuiModuleRow.the + FontCatalog.be.getFontHeight() + 1;
                                    clickGuiModuleRow.the = intValue13;
                                }
                            }

                            if (!listValue.and) {
                                int intValue14 = clickGuiModuleRow.the + 1;
                                clickGuiModuleRow.the = intValue14;
                            }
                        } else if (value instanceof FloatValue) {
                            FloatValue floatValue7 = (FloatValue) value;
                            String text4 = "" + value.getName() + "§f: " + this.the(((Float) floatValue7.get()).floatValue());
                            float stringWidth3 = FontCatalog.be.getStringWidth(text4);
                            if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                    < stringWidth3 + 8.0F) {
                                clickGuiModuleRow.the(stringWidth3 + 8.0F);
                            }

                            float floatValue8 = ((Float) floatValue7.get()).floatValue();
                            float floatValue9 = floatValue7.be();
                            float floatValue10 = floatValue7.and();
                            intValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue2;

                            float floatValue11 =
                                    the(
                                            floatValue8,
                                            floatValue9,
                                            floatValue10,
                                            intValue3,
                                            clickGuiModuleRow.the + 14,
                                            (int) clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                    - byteValue,
                                            intValue,
                                            intValue2,
                                            new Color(7, 152, 252));

                            if (floatValue11 != ((Float) floatValue7.get()).floatValue()) {
                                Float floatValue12 = floatValue11;
                                floatValue7.set(floatValue12);
                            }

                            FontCatalog.be.drawString(text4, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, clickGuiModuleRow.the + byteValue6, 16777215);
                            int intValue15 = clickGuiModuleRow.the + 19;
                            clickGuiModuleRow.the = intValue15;
                        } else if (!(value instanceof IntegerValue)) {
                            if (!(value instanceof FontValue)) {
                                StringBuilder textBuilder = new StringBuilder().append(value.getName()).append("§f: ");
                                Object value2 = value.get();

                                String text5 = textBuilder.append(value2).toString();
                                float stringWidth4 = FontCatalog.be.getStringWidth(text5);
                                if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                        < stringWidth4 + 8.0F) {
                                    clickGuiModuleRow.the(stringWidth4 + 8.0F);
                                }

                                GlStateManager.func_179117_G();
                                FontCatalog.be.drawString(text5, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, clickGuiModuleRow.the + byteValue5, 16777215);
                                int intValue16 = clickGuiModuleRow.the + byteValue;
                                clickGuiModuleRow.the = intValue16;
                            } else {
                                FontValue fontValue = (FontValue) value;
                                IFontRenderer renderer = (IFontRenderer) fontValue.get();
                                String text6 = "Font: Unknown";

                                if (renderer.isGameFontRenderer()) {
                                    LegacyFontRenderer gameFontRenderer = renderer.getGameFontRenderer();
                                    text6 = "Font: " + gameFontRenderer.be().be().getName() + " - " + gameFontRenderer.be().be().getSize();
                                } else if (renderer == FontCatalog.the) {
                                    text6 = "Font: Minecraft";
                                } else {
                                    FontMetadata fontMetadata = FontCatalog.the(renderer);
                                    if (fontMetadata != null) {
                                        StringBuilder textBuilder2 = new StringBuilder().append(fontMetadata.the());
                                        String text7;
                                        if (fontMetadata.be() != byteValue8) {
                                            text7 = " - " + fontMetadata.be();
                                        } else {
                                            text7 = "";
                                        }

                                        text6 = textBuilder2.append(text7).toString();
                                    }
                                }

                                IFontRenderer fontRenderer4 = FontCatalog.be;
                                int intValue17 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;
                                intValue3 = clickGuiModuleRow.the + byteValue7;

                                fontRenderer4.drawString(text6, intValue17, intValue3, Color.WHITE.getRGB());
                                int stringWidth5 = FontCatalog.be.getStringWidth(text6);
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
                                        && intValue2 >= clickGuiModuleRow.the
                                        && intValue2 <= clickGuiModuleRow.the + byteValue) {
                                    List valueList = FontCatalog.be();
                                    if (!Mouse.isButtonDown(0)) {
                                        for (int intValue18 = valueList.size() - 1;
                                                intValue18 >= 0;
                                                intValue18--) {
                                            if (((IFontRenderer) valueList.get(intValue18)).equals(renderer)) {
                                                intValue18 -= 46;
                                                int intValue19 = intValue18 + 45;
                                                if (intValue19 >= valueList.size()) {
                                                    intValue19 = 0;
                                                }

                                                if (intValue19 < 0) {
                                                    intValue19 = valueList.size() - 1;
                                                }

                                                fontValue.set(valueList.get(intValue19));
                                                break;
                                            }
                                        }
                                    } else {
                                        for (int intValue20 = 0;
                                                intValue20 < valueList.size();
                                                intValue20++) {
                                            if (((IFontRenderer) valueList.get(intValue20)).equals(renderer)) {
                                                if (++intValue20 >= valueList.size()) {
                                                    intValue20 = 0;
                                                }

                                                fontValue.set(valueList.get(intValue20));
                                                break;
                                            }
                                        }
                                    }
                                }

                                int intValue21 = clickGuiModuleRow.the + 11;
                                clickGuiModuleRow.the = intValue21;
                            }
                        } else {
                            IntegerValue integerValue = (IntegerValue) value;

                            StringBuilder textBuilder3 = new StringBuilder().append(value.getName()).append("§f: ");
                            Object value3;
                            if (!(value instanceof ClickGuiIntegerValue)) {
                                value3 = (Serializable) integerValue.get();
                            } else {
                                StringBuilder textBuilder4 = new StringBuilder().append(BlockUtils.getBlockName(((Integer) integerValue.get()).intValue())).append(" (");
                                Object value4 = integerValue.get();

                                value3 = textBuilder4.append(value4).append(")").toString();
                            }

                            String text8 = textBuilder3.append(value3).toString();
                            float stringWidth6 = FontCatalog.be.getStringWidth(text8);
                            if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                    < stringWidth6 + 8.0F) {
                                clickGuiModuleRow.the(stringWidth6 + 8.0F);
                            }

                            float floatValue14 = ((Integer) integerValue.get()).intValue();
                            float floatValue15 = integerValue.be();
                            float floatValue16 = integerValue.and();
                            intValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue2;

                            float floatValue17 =
                                    the(
                                            floatValue14,
                                            floatValue15,
                                            floatValue16,
                                            intValue3,
                                            clickGuiModuleRow.the + 14,
                                            (int) clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                    - byteValue,
                                            intValue,
                                            intValue2,
                                            new Color(7, 152, 252));

                            if (floatValue17 != ((Integer) integerValue.get()).intValue()) {
                                Integer intValue22 = (int) floatValue17;
                                integerValue.set(intValue22);
                            }

                            FontCatalog.be.drawString(text8, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, clickGuiModuleRow.the + byteValue6, 16777215);

                            int intValue23 = clickGuiModuleRow.the + 19;
                            clickGuiModuleRow.the = intValue23;
                        }
                    } else {
                        String name2 = value.getName();
                        float stringWidth7 = FontCatalog.be.getStringWidth(name2);
                        if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                < stringWidth7 + 8.0F) {
                            clickGuiModuleRow.the(stringWidth7 + 8.0F);
                        }

                        if (intValue >= clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5
                                && intValue
                                        <= clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                && intValue2 >= clickGuiModuleRow.the
                                && intValue2 <= clickGuiModuleRow.the + byteValue
                                && Mouse.isButtonDown(0)
                                && clickGuiModuleRow.I()) {
                            BoolValue boolValue = (BoolValue) value;

                            boolean flag3 = (Boolean) boolValue.get();
                            Boolean flag4 = !flag3;
                            boolValue.set(flag4);
                            MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                        }

                        IFontRenderer fontRenderer5 = FontCatalog.be;
                        int intValue24 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;
                        intValue3 = clickGuiModuleRow.the + byteValue7;

                        Boolean flag5 = (Boolean) ((BoolValue) value).get();
                        int rgb3;
                        if (!flag5) {
                            rgb3 = Integer.MAX_VALUE;
                        } else {
                            rgb3 = Color.WHITE.getRGB();
                        }

                        fontRenderer5.drawString(name2, intValue24, intValue3, rgb3);

                        int intValue25 = clickGuiModuleRow.the + 11;
                        clickGuiModuleRow.the = intValue25;
                    }

                    if (flag) {
                        AwtGlyphFontRenderer.the.the(true);
                    }
                }

                clickGuiModuleRow.that();

                this.the = Mouse.isButtonDown(0);

                this.be = Mouse.isButtonDown(1);
            }
        }
    }

    private BigDecimal the(float floatValue) {
        BigDecimal bigDecimal = new BigDecimal(Float.toString(floatValue));

        byte byteValue = 4;
        byte byteValue2 = 2;
        return bigDecimal.setScale(byteValue2, byteValue);
    }

    private Color the(Color color, int intValue) {
        int intValue2 = color.getRed() - intValue * 2;

        int intValue3 = color.getGreen() - intValue * 2;

        int intValue4 = color.getBlue() - intValue * 2;

        return new Color(Math.max(intValue2, 0), Math.max(intValue3, 0), Math.max(intValue4, 0), color.getAlpha());
    }
}
