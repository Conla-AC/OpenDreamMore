package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import java.awt.Color;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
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
public class ModuleRowRenderer extends ClickGuiPanelRenderer {
    private boolean the;
    private boolean be;

    @Override
    public void the(int intValue, int intValue2, ClickGuiPanelBase within2) {
        Color color = ClickGUI.the();
        RenderUtilities.of((float) within2.and() - 3.0F, within2.of(), (float) within2.and() + (float) within2.a() + 3.0F, (float) within2.of() + 19.0F, color.getRGB());

        if (within2.that() > 0) {
            RenderUtilities.and(
                    within2.and(),
                    (float) within2.of() + 19.0F,
                    (float) within2.and() + (float) within2.a(),
                    within2.of() + 19 + within2.that(),
                    1.0f,
                    Integer.MIN_VALUE,
                    Integer.MIN_VALUE);
        }
        GlStateManager.func_179117_G();

        StringBuilder textBuilder = new StringBuilder();

        String text = StringUtils.func_76338_a(within2.be());
        StringBuilder textBuilder2 = textBuilder.append("§f");
        float f = FontCatalog.be.getStringWidth(((Object) textBuilder2.append(text)).toString());

        StringBuilder textBuilder3 = new StringBuilder();

        String text2 = within2.be();
        StringBuilder textBuilder4 = textBuilder3.append("§f");

        FontCatalog.be.drawString(((Object) textBuilder4.append(text2)).toString(), (int)((float) within2.and() - (f - 100.0F) / 2.0f), within2.of() + 7, Integer.MAX_VALUE);
    }

    @Override
    public void the(int intValue, int intValue2, String text) {
        int stringWidth = FontCatalog.be.getStringWidth(text);
        Color color = ClickGUI.the();
        RenderUtilities.the(intValue + 9, intValue2, intValue + stringWidth + 14, intValue2 + FontCatalog.be.getFontHeight() + 3, color.getRGB());
        GlStateManager.func_179117_G();
        FontCatalog.be.drawString(text, intValue + 12, intValue2 + FontCatalog.be.getFontHeight() / 2, Integer.MAX_VALUE);
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiElementBase grow2) {
        GlStateManager.func_179117_G();

        FontCatalog.be.drawString(
                grow2.the(),
                (int)
                        ((float) ((ClickGuiElement) grow2).of()
                                - ((float) FontCatalog.be.getStringWidth(grow2.the()) - 100.0F)
                                        / 2.0f),
                ((ClickGuiElement) grow2).a() + 6,
                grow2.and());
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiModuleRow clickGuiModuleRow) {

        byte byteValue = 14;

        byte byteValue2 = 8;
        byte byteValue3 = 6;
        byte byteValue4 = 5;

        byte byteValue5 = 4;

        int intValue3;
        byte byteValue6 = 2;
        byte byteValue7 = -1;

        int intValue4 = Integer.MAX_VALUE;
        int intValue5 = Integer.MIN_VALUE;

        int intValue6;

        int rgb = ClickGUI.the().getRGB();
        GlStateManager.func_179117_G();
        IFontRenderer fontRenderer = FontCatalog.be;
        String text = clickGuiModuleRow.the();
        float floatValue = clickGuiModuleRow.of();
        float stringWidth = FontCatalog.be.getStringWidth(clickGuiModuleRow.the());

        intValue6 = (int) (floatValue - (stringWidth - 100.0F) / 2.0F);
        intValue3 = clickGuiModuleRow.a() + byteValue3;

        fontRenderer.drawString(text, intValue6, intValue3, clickGuiModuleRow.have().getState() ? rgb : intValue4);

        List values = clickGuiModuleRow.have().getValues();
        if (!values.isEmpty()) {
            IFontRenderer fontRenderer2 = FontCatalog.be;
            intValue6 = clickGuiModuleRow.of() + clickGuiModuleRow.in() - byteValue2;
            intValue3 = clickGuiModuleRow.a() + clickGuiModuleRow.be() / byteValue6;

            fontRenderer2.drawString("+", intValue6, intValue3, Color.WHITE.getRGB());
            if (clickGuiModuleRow.it()) {
                int intValue7 = clickGuiModuleRow.a() + byteValue5;

                for (Value<?> value : (List<Value<?>>) (List<?>) values) {
                    boolean flag = value.get() instanceof Number;
                    if (flag) {
                        AwtGlyphFontRenderer.the.the(false);
                    }

                    if (value instanceof BoolValue) {
                        String name = value.getName();
                        float stringWidth2 = FontCatalog.be.getStringWidth(name);
                        if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                < stringWidth2 + 8.0F) {
                            clickGuiModuleRow.the(stringWidth2 + 8.0F);
                        }

                        RenderUtilities.of(
                                clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5,
                                intValue7 + byteValue6,
                                clickGuiModuleRow.of()
                                        + clickGuiModuleRow.in()
                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                intValue7 + byteValue,
                                intValue5);
                        if (intValue >= clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5
                                && intValue
                                        <= clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                && intValue2 >= intValue7 + byteValue6
                                && intValue2 <= intValue7 + byteValue
                                && Mouse.isButtonDown(0)
                                && clickGuiModuleRow.I()) {
                            BoolValue boolValue = (BoolValue) value;

                            Boolean flag2 = !((Boolean) boolValue.get());
                            boolValue.set(flag2);
                            MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                        }

                        GlStateManager.func_179117_G();
                        IFontRenderer fontRenderer3 = FontCatalog.be;
                        intValue6 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;
                        intValue3 = intValue7 + byteValue5;

                        fontRenderer3.drawString(name, intValue6, intValue3, !((Boolean)((BoolValue) value).get()) ? intValue4 : rgb);
                        intValue7 += 12;
                    } else {
                        if (value instanceof ListValue) {
                            ListValue listValue = (ListValue) value;
                            String name2 = value.getName();
                            float stringWidth3 = FontCatalog.be.getStringWidth(name2);
                            float floatValue2 = clickGuiModuleRow.recoveredMethod_0be22566a78e();

                            int intValue8;
                            if (floatValue2 < stringWidth3 + 16.0F) {
                                clickGuiModuleRow.the(stringWidth3 + 16.0F);
                            }

                            RenderUtilities.of(
                                    clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5,
                                    intValue7 + byteValue6,
                                    clickGuiModuleRow.of()
                                            + clickGuiModuleRow.in()
                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                    intValue7 + byteValue,
                                    intValue5);
                            GlStateManager.func_179117_G();

                            FontCatalog.be.drawString("§c" + name2, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue7 + byteValue5, 16777215);
                            FontCatalog.be.drawString(
                                    !listValue.and ? "+" : "-",
                                    (int)
                                            (clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                    - (!listValue.and ? byteValue3 : byteValue4)),
                                    intValue7 + byteValue5,
                                    16777215);
                            if (intValue
                                            >= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + byteValue5
                                    && intValue
                                            <= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                    && intValue2 >= intValue7 + byteValue6
                                    && intValue2 <= intValue7 + byteValue
                                    && Mouse.isButtonDown(0)
                                    && clickGuiModuleRow.I()) {
                                boolean flag3 = !listValue.and;
                                listValue.and = flag3;
                                MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                            }

                            intValue7 += 12;

                            for (String text2 : listValue.getValues()) {
                                float stringWidth4 = FontCatalog.be.getStringWidth(">" + text2);
                                float floatValue3;

                                if (((floatValue3 =
                                                                clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                        - (stringWidth4 + 12.0F))
                                                        == 0.0F
                                                ? 0
                                                : (floatValue3 < 0.0F ? -1 : 1))
                                        < 0) {
                                    clickGuiModuleRow.the(stringWidth4 + 12.0F);
                                }

                                if (listValue.and || listValue.and) {
                                    RenderUtilities.of(
                                            clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + byteValue5,
                                            intValue7 + byteValue6,
                                            clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                            intValue7 + byteValue,
                                            intValue5);
                                    if (intValue
                                                    >= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + byteValue5
                                            && intValue
                                                    <= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            && intValue2 >= intValue7 + byteValue6
                                            && intValue2 <= intValue7 + byteValue
                                            && Mouse.isButtonDown(0)
                                            && clickGuiModuleRow.I()) {
                                        listValue.set(text2);
                                        MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
                                    }

                                    IFontRenderer fontRenderer4;

                                    GlStateManager.func_179117_G();
                                    FontCatalog.be.drawString(">", clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue7 + byteValue5, intValue4);
                                    fontRenderer4 = FontCatalog.be;
                                    intValue6 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue;
                                    intValue3 = intValue7 + byteValue5;
                                    if (!(listValue.get() != null
                                            && ((String) listValue.get()).equalsIgnoreCase(text2))) {
                                        intValue8 = intValue4;
                                    } else {
                                        intValue8 = rgb;
                                    }

                                    fontRenderer4.drawString(text2, intValue6, intValue3, intValue8);
                                    intValue7 += 12;
                                }
                            }
                        } else {
                            if (value instanceof FloatValue) {
                                FloatValue floatValue4 = (FloatValue) value;
                                String text3 = "" + value.getName() + "§f: §c" + this.the(((Float) floatValue4.get()).floatValue());
                                float stringWidth5 = FontCatalog.be.getStringWidth(text3);
                                if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                        < stringWidth5 + 8.0F) {
                                    clickGuiModuleRow.the(stringWidth5 + 8.0F);
                                }

                                RenderUtilities.of(
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + byteValue5,
                                        intValue7 + byteValue6,
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                        intValue7 + 24,
                                        intValue5);
                                float floatValue5 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue2;

                                float floatValue6 = intValue7 + 18;

                                RenderUtilities.of(
                                        floatValue5,
                                        floatValue6,
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                - 4.0F,
                                        intValue7 + 19,
                                        intValue4);
                                float floatValue7 = clickGuiModuleRow.of() + clickGuiModuleRow.in();

                                float floatValue8 =
                                        floatValue7
                                                + (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                - 12.0F)
                                                        * (((Float) floatValue4.get()).floatValue()
                                                                - floatValue4.be())
                                                        / (floatValue4.and() - floatValue4.be());
                                float floatValue9 = 8.0F + floatValue8;

                                float floatValue10 = intValue7 + 15;

                                RenderUtilities.of(floatValue9, floatValue10, floatValue8 + 11.0F, intValue7 + 21, rgb);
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
                                            && intValue2 >= intValue7 + 15
                                            && intValue2 <= intValue7 + 21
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

                                        Float floatValue12 = this.the((float)(floatValue4.be() + (floatValue4.and() - floatValue4.be()) * doubleValue)).floatValue();
                                        floatValue4.set(floatValue12);
                                    }
                                }

                                GlStateManager.func_179117_G();
                                FontCatalog.be.drawString(text3, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue7 + byteValue5, 16777215);
                                intValue7 += 22;
                            } else {
                                if (value instanceof IntegerValue) {
                                    IntegerValue integerValue = (IntegerValue) value;

                                    StringBuilder textBuilder = new StringBuilder().append(value.getName()).append("§f: §c");
                                    Object value2;
                                    if (!(value instanceof ClickGuiIntegerValue)) {
                                        value2 = (Serializable) integerValue.get();
                                    } else {
                                        StringBuilder textBuilder2 = new StringBuilder().append(BlockUtils.getBlockName(((Integer) integerValue.get()).intValue())).append(" (");
                                        Object value3 = integerValue.get();

                                        value2 = textBuilder2.append(value3).append(")").toString();
                                    }

                                    String text4 = textBuilder.append(value2).toString();
                                    float stringWidth6 = FontCatalog.be.getStringWidth(text4);
                                    if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            < stringWidth6 + 8.0F) {
                                        clickGuiModuleRow.the(stringWidth6 + 8.0F);
                                    }

                                    float floatValue13 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5;
                                    float floatValue14 = intValue7 + byteValue6;

                                    RenderUtilities.of(
                                            floatValue13,
                                            floatValue14,
                                            clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                            intValue7 + 24,
                                            intValue5);
                                    float floatValue15 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue2;
                                    float floatValue16 = intValue7 + 18;

                                    RenderUtilities.of(
                                            floatValue15,
                                            floatValue16,
                                            clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                    - 4.0F,
                                            intValue7 + 19,
                                            intValue4);
                                    float floatValue17 = clickGuiModuleRow.of() + clickGuiModuleRow.in();

                                    float floatValue18 =
                                            floatValue17
                                                    + (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                    - 12.0F)
                                                            * (((Integer) integerValue.get()).intValue()
                                                                    - integerValue.be())
                                                            / (integerValue.and()
                                                                    - integerValue.be());
                                    float floatValue19 = 8.0F + floatValue18;

                                    float floatValue20 = intValue7 + 15;

                                    RenderUtilities.of(floatValue19, floatValue20, floatValue18 + 11.0F, intValue7 + 21, rgb);
                                    if (intValue
                                                    >= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + byteValue5
                                            && intValue
                                                    <= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            && intValue2 >= intValue7 + 15
                                            && intValue2 <= intValue7 + 21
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
                                    FontCatalog.be.drawString(text4, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue7 + byteValue5, 16777215);
                                    intValue7 += 22;
                                } else {
                                    if (!(value instanceof FontValue)
                                            && !(value instanceof FontValue)) {
                                        StringBuilder textBuilder3 = new StringBuilder().append(value.getName()).append("§f: §c");
                                        Object value4 = value.get();

                                        String text5 = textBuilder3.append(value4).toString();
                                        float stringWidth7 = FontCatalog.be.getStringWidth(text5);
                                        if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                < stringWidth7 + 8.0F) {
                                            clickGuiModuleRow.the(stringWidth7 + 8.0F);
                                        }

                                        RenderUtilities.of(
                                                clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + byteValue5,
                                                intValue7 + byteValue6,
                                                clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                                intValue7 + byteValue,
                                                intValue5);
                                        GlStateManager.func_179117_G();
                                        FontCatalog.be.drawString(text5, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3, intValue7 + byteValue5, 16777215);
                                        intValue7 += 12;
                                    } else {
                                        FontValue fontValue = (FontValue) value;
                                        IFontRenderer renderer = (IFontRenderer) fontValue.get();
                                        RenderUtilities.of(
                                                clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + byteValue5,
                                                intValue7 + byteValue6,
                                                clickGuiModuleRow.of()
                                                        + clickGuiModuleRow.in()
                                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                                                intValue7 + byteValue,
                                                intValue5);
                                        String text6 = "Font: Unknown";
                                        if (!renderer.isGameFontRenderer()) {
                                            if (renderer == FontCatalog.the) {
                                                text6 = "Font: Minecraft";
                                            } else {
                                                FontMetadata fontMetadata = FontCatalog.the(renderer);
                                                if (fontMetadata != null) {
                                                    StringBuilder textBuilder4 = new StringBuilder().append(fontMetadata.the());
                                                    String text7;
                                                    if (fontMetadata.be() != byteValue7) {
                                                        text7 = " - " + fontMetadata.be();
                                                    } else {
                                                        text7 = "";
                                                    }

                                                    text6 = textBuilder4.append(text7).toString();
                                                }
                                            }
                                        } else {
                                            LegacyFontRenderer gameFontRenderer = renderer.getGameFontRenderer();
                                            text6 = "Font: " + gameFontRenderer.be().be().getName() + " - " + gameFontRenderer.be().be().getSize();
                                        }

                                        IFontRenderer fontRenderer5 = FontCatalog.be;
                                        intValue6 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;
                                        intValue3 = intValue7 + byteValue5;

                                        fontRenderer5.drawString(text6, intValue6, intValue3, Color.WHITE.getRGB());
                                        int stringWidth8 = FontCatalog.be.getStringWidth(text6);
                                        if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                < stringWidth8 + byteValue2) {
                                            float floatValue21 = stringWidth8 + byteValue2;
                                            clickGuiModuleRow.the(floatValue21);
                                        }

                                        if (((Mouse.isButtonDown(0) && !this.the
                                                                || Mouse.isButtonDown(1)
                                                                        && !this.be)
                                                        && intValue
                                                                >= clickGuiModuleRow.of()
                                                                        + clickGuiModuleRow.in()
                                                                        + byteValue5
                                                        && intValue
                                                                <= clickGuiModuleRow.of()
                                                                        + clickGuiModuleRow.in()
                                                                        + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                        && intValue2 >= intValue7 + byteValue5)
                                                && (intValue2 <= intValue7 + 12)) {

                                            List valueList = FontCatalog.be();

                                            if (!Mouse.isButtonDown(0)) {

                                                int intValue10 = valueList.size() - 1;

                                                while (true) {
                                                    if (intValue10 < 0) {
                                                        break;
                                                    }

                                                    if (((IFontRenderer) valueList.get(intValue10)).equals(renderer)) {

                                                        if (--intValue10 >= valueList.size()) {
                                                            intValue10 = 0;
                                                        }

                                                        if (intValue10 < 0) {
                                                            intValue10 = valueList.size() - 1;
                                                        }

                                                        fontValue.set(valueList.get(intValue10));

                                                        break;
                                                    }

                                                    intValue10--;
                                                }

                                            } else {

                                                int intValue11 = 0;

                                                for (;
                                                        (intValue11 < valueList.size());
                                                        intValue11++) {
                                                    if (((IFontRenderer) valueList.get(intValue11)).equals(renderer)) {
                                                        if (++intValue11 >= valueList.size()) {
                                                            intValue11 = 0;
                                                        }

                                                        fontValue.set(valueList.get(intValue11));
                                                        break;
                                                    }
                                                }
                                            }
                                        }

                                        intValue7 += 11;
                                    }
                                }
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
                        && intValue7 > clickGuiModuleRow.a() + byteValue5) {
                    RenderUtilities.and(
                            (float) (clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue5),
                            (float) (clickGuiModuleRow.a() + byteValue3),
                            clickGuiModuleRow.of()
                                    + clickGuiModuleRow.in()
                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e(),
                            (float) (intValue7 + byteValue6),
                            1.0F,
                            intValue5,
                            0);
                }
            }
        }
    }

    private BigDecimal the(float f) {
        return new BigDecimal(Float.toString(f)).setScale(2, 4);
    }
}
