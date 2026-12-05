package net.ccbluex.liquidbounce.ui.client.clickgui;

import java.awt.Color;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiElement;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiElementBase;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiModuleRow;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiPanelBase;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiPanelRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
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
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Mouse;

@SideOnly(value = Side.CLIENT)
public class ModuleCategorySelector extends ClickGuiPanelRenderer {
    private boolean be;
    private boolean and;
    static final boolean the;

    private Color the(String text) {
        text = text.toLowerCase();

        if (text.equals("combat")) {
            return new Color(231, 75, 58, 175);
        }

        if (text.equals("player")) {
            return new Color(142, 69, 174, 175);
        }

        if (text.equals("movement")) {
            return new Color(46, 205, 111, 175);
        }

        if (text.equals("render")) {
            return new Color(76, 143, 200, 175);
        }

        if (text.equals("world")) {
            return new Color(233, 215, 100, 175);
        }

        if (text.equals("misc")) {
            return new Color(244, 157, 19, 175);
        }
        return ClickGUI.the();
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiPanelBase within2) {
        Color color = this.the(within2.be());
        RenderUtilities.of(
                (float) within2.and() - 3.0F,
                (float) within2.of() - 1.0f,
                (float) within2.and() + (float) within2.a() + 3.0F,
                within2.of() + 22 + within2.that(),
                color.getRGB());

        Color color2 = new Color(17, 17, 17);
        RenderUtilities.the(within2.and() - 2, within2.of(), within2.and() + within2.a() + 2, within2.of() + 21 + within2.that(), color2.getRGB());

        Color color3 = new Color(26, 26, 26);
        RenderUtilities.of(
                (float) within2.and() + 1.0f,
                (float) within2.of() + 19.0F,
                (float) within2.and() + (float) within2.a() - 1.0f,
                within2.of() + 18 + within2.that(),
                color3.getRGB());
        GlStateManager.func_179117_G();

        StringBuilder textBuilder = new StringBuilder();

        String text = within2.be().toLowerCase();
        StringBuilder textBuilder2 = textBuilder.append("§l");

        FontCatalog.but.drawString(((Object) textBuilder2.append(text)).toString(), within2.and() + 2, within2.of() + 6, Integer.MAX_VALUE);
    }

    @Override
    public void the(int intValue, int intValue2, String text) {
        int stringWidth = FontCatalog.but.getStringWidth(text);
        Color color = new Color(26, 26, 26);
        RenderUtilities.the(intValue + 9, intValue2, intValue + stringWidth + 14, intValue2 + FontCatalog.but.getFontHeight() + 3, color.getRGB());
        GlStateManager.func_179117_G();

        FontCatalog.but.drawString(text.toLowerCase(), intValue + 12, intValue2 + FontCatalog.but.getFontHeight() / 2, Integer.MAX_VALUE);
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiElementBase grow2) {
        Color color = this.the(grow2.and() != Integer.MAX_VALUE ? ClickGUI.the() : new Color(26, 26, 26), grow2.of);
        Gui.func_73734_a(
                ((ClickGuiElement) grow2).of() - 1,
                ((ClickGuiElement) grow2).a() + 1,
                ((ClickGuiElement) grow2).of() + ((ClickGuiElement) grow2).in() + 1,
                ((ClickGuiElement) grow2).a() + ((ClickGuiElement) grow2).be() + 2,
                color.getRGB());
        GlStateManager.func_179117_G();

        String text = grow2.the();

        Color color2 = Color.RED;
        FontCatalog.but.drawString(text.toLowerCase(), ((ClickGuiElement) grow2).of() + 3, ((ClickGuiElement) grow2).a() + 6, color2.getRGB());
    }

    @Override
    public void the(int intValue, int intValue2, ClickGuiModuleRow clickGuiModuleRow) {
        byte byteValue = 26;

        int intValue3;

        byte byteValue2 = 14;

        int intValue4;
        byte byteValue3 = 8;

        byte byteValue4 = 6;

        byte byteValue5 = 5;
        byte byteValue6 = 4;

        byte byteValue7 = 3;

        byte byteValue8 = 2;

        intValue3 = Integer.MAX_VALUE;
        int intValue5;

        int intValue6 = Integer.MAX_VALUE;
        int intValue7;

        intValue7 = clickGuiModuleRow.of() + 1;
        intValue5 = clickGuiModuleRow.a() + 1;
        int intValue8 = clickGuiModuleRow.of() + clickGuiModuleRow.in() - 1;
        intValue4 = clickGuiModuleRow.a() + clickGuiModuleRow.be() + byteValue8;

        Gui.func_73734_a(intValue7, intValue5, intValue8, intValue4, this.the(new Color((int) byteValue, (int) byteValue, (int) byteValue), clickGuiModuleRow.of).getRGB());
        intValue7 = clickGuiModuleRow.of() + 1;
        intValue5 = clickGuiModuleRow.a() + 1;
        int intValue9 = clickGuiModuleRow.of() + clickGuiModuleRow.in() - 1;
        intValue4 = clickGuiModuleRow.a() + clickGuiModuleRow.be() + byteValue8;

        int red = this.the(clickGuiModuleRow.have().getCategory().and()).getRed();

        int green = this.the(clickGuiModuleRow.have().getCategory().and()).getGreen();

        Color color = this.the(clickGuiModuleRow.have().getCategory().and());

        Gui.func_73734_a(intValue7, intValue5, intValue9, intValue4, this.the(new Color(red, green, color.getBlue(), clickGuiModuleRow.a), clickGuiModuleRow.of).getRGB());

        int rgb = ClickGUI.the().getRGB();
        GlStateManager.func_179117_G();

        FontCatalog.but.drawString(clickGuiModuleRow.the().toLowerCase(), clickGuiModuleRow.of() + byteValue7, clickGuiModuleRow.a() + 7, intValue6, true);

        List values = clickGuiModuleRow.have().getValues();
        if (!values.isEmpty()) {
            IFontRenderer but = FontCatalog.but;
            int intValue10 = clickGuiModuleRow.of() + clickGuiModuleRow.in() - byteValue3;
            intValue4 = clickGuiModuleRow.a() + clickGuiModuleRow.be() / byteValue8;

            but.drawString("+", intValue10, intValue4, new Color(255, 255, 255, 200).getRGB());
            if (clickGuiModuleRow.it()) {
                int intValue11 = clickGuiModuleRow.a() + byteValue6;

                for (Value<?> value : (List<Value<?>>) (List<?>) values) {
                    if (value instanceof BoolValue) {
                        String name = value.getName();
                        float stringWidth = FontCatalog.but.getStringWidth(name);
                        if (clickGuiModuleRow.recoveredMethod_0be22566a78e() < stringWidth + 8.0F) {
                            clickGuiModuleRow.the(stringWidth + 8.0F);
                        }

                        float floatValue = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6;
                        float floatValue2 = intValue11 + byteValue8;
                        float floatValue3 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();
                        float floatValue4 = intValue11 + byteValue2;

                        RenderUtilities.of(floatValue, floatValue2, floatValue3, floatValue4, new Color((int) byteValue, (int) byteValue, (int) byteValue).getRGB());
                        if (intValue >= clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6
                                && intValue
                                        <= clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                && intValue2 >= intValue11 + byteValue8
                                && intValue2 <= intValue11 + byteValue2
                                && Mouse.isButtonDown(0)
                                && clickGuiModuleRow.I()) {
                            BoolValue boolValue = (BoolValue) value;

                            Boolean flag = !((Boolean) boolValue.get());
                            boolValue.set(flag);
                        }

                        GlStateManager.func_179117_G();
                        IFontRenderer but2 = FontCatalog.but;
                        String text = name.toLowerCase();
                        int intValue12 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue4;
                        intValue4 = intValue11 + byteValue6;

                        but2.drawString(text, intValue12, intValue4, ((Boolean)((BoolValue) value).get()) ? rgb : intValue6);
                        intValue11 += 12;
                    } else {
                        if (value instanceof ListValue) {
                            ListValue listValue = (ListValue) value;
                            String name2 = value.getName();
                            float stringWidth2 = FontCatalog.but.getStringWidth(name2);
                            float floatValue5 = clickGuiModuleRow.recoveredMethod_0be22566a78e();

                            int intValue13;

                            if (floatValue5 < stringWidth2 + 16.0F) {
                                clickGuiModuleRow.the(stringWidth2 + 16.0F);
                            }

                            float floatValue6 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6;
                            float floatValue7 = intValue11 + byteValue8;
                            float floatValue8 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();
                            float floatValue9 = intValue11 + byteValue2;

                            RenderUtilities.of(floatValue6, floatValue7, floatValue8, floatValue9, new Color((int) byteValue, (int) byteValue, (int) byteValue).getRGB());
                            GlStateManager.func_179117_G();

                            FontCatalog.but.drawString("§c" + name2.toLowerCase(), clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue4, intValue11 + byteValue6, 16777215);
                            FontCatalog.but.drawString(
                                    !listValue.and ? "+" : "-",
                                    (int)
                                            (clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                    - (!listValue.and ? byteValue4 : byteValue5)),
                                    intValue11 + byteValue6,
                                    16777215);
                            if (intValue
                                            >= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + byteValue6
                                    && intValue
                                            <= clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                    && intValue2 >= intValue11 + byteValue8
                                    && intValue2 <= intValue11 + byteValue2
                                    && Mouse.isButtonDown(0)
                                    && clickGuiModuleRow.I()) {
                                boolean flag2 = !listValue.and;
                                listValue.and = flag2;
                            }

                            intValue11 += 12;
                            String[] values2 = listValue.getValues();
                            int length = values2.length;
                            int index = 0;

                            for (; (index < length); index++) {
                                String text2 = values2[index];

                                float stringWidth3 = FontCatalog.but.getStringWidth(">" + text2);

                                if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                - (stringWidth3 + 12.0F)
                                        < 0) {
                                    clickGuiModuleRow.the(stringWidth3 + 12.0F);
                                }

                                if (listValue.and) {
                                    float floatValue10 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6;
                                    float floatValue11 = intValue11 + byteValue8;
                                    float floatValue12 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();
                                    float floatValue13 = intValue11 + byteValue2;

                                    RenderUtilities.of(
                                            floatValue10,
                                            floatValue11,
                                            floatValue12,
                                            floatValue13,
                                            new Color((int) byteValue, (int) byteValue, (int) byteValue).getRGB());

                                    if (intValue
                                                    >= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + byteValue6
                                            && intValue
                                                    <= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            && intValue2 >= intValue11 + byteValue8
                                            && intValue2 <= intValue11 + byteValue2
                                            && Mouse.isButtonDown(0)
                                            && clickGuiModuleRow.I()) {
                                        listValue.set(text2);
                                    }

                                    IFontRenderer but3;
                                    String text3;
                                    int intValue14;
                                    int intValue15;

                                    GlStateManager.func_179117_G();
                                    FontCatalog.but.drawString(">", clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue4, intValue11 + byteValue6, intValue6);
                                    but3 = FontCatalog.but;
                                    text3 = text2.toLowerCase();
                                    intValue14 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue2;
                                    intValue13 = intValue11 + byteValue6;
                                    if (listValue.get() != null
                                            && ((String) listValue.get()).equalsIgnoreCase(text2)) {
                                        intValue15 = rgb;
                                    } else {
                                        intValue15 = intValue6;
                                    }

                                    but3.drawString(text3, intValue14, intValue13, intValue15);
                                    intValue11 += 12;
                                }
                            }
                        } else {
                            if (value instanceof FloatValue) {
                                FloatValue floatValue14 = (FloatValue) value;
                                String text4 = "" + value.getName() + "§f: §c" + this.the(((Float) floatValue14.get()).floatValue());
                                float stringWidth4 = FontCatalog.but.getStringWidth(text4);
                                if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                        < stringWidth4 + 8.0F) {
                                    clickGuiModuleRow.the(stringWidth4 + 8.0F);
                                }

                                float floatValue15 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6;
                                float floatValue16 = intValue11 + byteValue8;
                                float floatValue17 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();

                                float floatValue18 = intValue11 + 24;

                                RenderUtilities.of(floatValue15, floatValue16, floatValue17, floatValue18, new Color((int) byteValue, (int) byteValue, (int) byteValue).getRGB());
                                float floatValue19 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;

                                float floatValue20 = intValue11 + 18;

                                RenderUtilities.of(
                                        floatValue19,
                                        floatValue20,
                                        clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                - 4.0F,
                                        intValue11 + 19,
                                        intValue6);
                                float floatValue21 = clickGuiModuleRow.of() + clickGuiModuleRow.in();

                                float floatValue22 =
                                        floatValue21
                                                + (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                - 12.0F)
                                                        * (((Float) floatValue14.get()).floatValue()
                                                                - floatValue14.be())
                                                        / (floatValue14.and() - floatValue14.be());
                                float floatValue23 = 8.0F + floatValue22;

                                float floatValue24 = intValue11 + 15;

                                RenderUtilities.of(floatValue23, floatValue24, floatValue22 + 11.0F, intValue11 + 21, rgb);
                                if (intValue
                                        >= clickGuiModuleRow.of()
                                                + clickGuiModuleRow.in()
                                                + byteValue6) {
                                    float floatValue25 = intValue;

                                    if (floatValue25
                                                    <= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                            - 4.0F
                                            && intValue2 >= intValue11 + 15
                                            && intValue2 <= intValue11 + 21
                                            && Mouse.isButtonDown(0)) {
                                        double doubleValue =
                                                MathHelper.func_76131_a(
                                                        (intValue
                                                                        - clickGuiModuleRow.of()
                                                                        - clickGuiModuleRow.in()
                                                                        - byteValue3)
                                                                / (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                        - 12.0F),
                                                        0.0F,
                                                        1.0F);

                                        Float floatValue26 = this.the((float)(floatValue14.be() + (floatValue14.and() - floatValue14.be()) * doubleValue)).floatValue();
                                        floatValue14.set(floatValue26);
                                    }
                                }

                                GlStateManager.func_179117_G();
                                FontCatalog.but.drawString(text4.toLowerCase(), clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue4, intValue11 + byteValue6, 16777215);
                                intValue11 += 22;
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

                                    String text5 = textBuilder.append(value2).toString();
                                    float stringWidth5 = FontCatalog.but.getStringWidth(text5);
                                    if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            < stringWidth5 + 8.0F) {
                                        clickGuiModuleRow.the(stringWidth5 + 8.0F);
                                    }

                                    float floatValue27 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6;
                                    float floatValue28 = intValue11 + byteValue8;
                                    float floatValue29 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();

                                    float floatValue30 = intValue11 + 24;

                                    RenderUtilities.of(
                                            floatValue27,
                                            floatValue28,
                                            floatValue29,
                                            floatValue30,
                                            new Color((int) byteValue, (int) byteValue, (int) byteValue).getRGB());
                                    float floatValue31 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue3;

                                    float floatValue32 = intValue11 + 18;

                                    RenderUtilities.of(
                                            floatValue31,
                                            floatValue32,
                                            clickGuiModuleRow.of()
                                                    + clickGuiModuleRow.in()
                                                    + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                    - 4.0F,
                                            intValue11 + 19,
                                            intValue6);
                                    float floatValue33 = clickGuiModuleRow.of() + clickGuiModuleRow.in();

                                    float floatValue34 =
                                            floatValue33
                                                    + (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                    - 12.0F)
                                                            * (((Integer) integerValue.get()).intValue()
                                                                    - integerValue.be())
                                                            / (integerValue.and()
                                                                    - integerValue.be());
                                    float floatValue35 = 8.0F + floatValue34;
                                    float floatValue36 = intValue11 + 15;

                                    RenderUtilities.of(floatValue35, floatValue36, floatValue34 + 11.0F, intValue11 + 21, rgb);
                                    if (intValue
                                                    >= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + byteValue6
                                            && intValue
                                                    <= clickGuiModuleRow.of()
                                                            + clickGuiModuleRow.in()
                                                            + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                            && intValue2 >= intValue11 + 15
                                            && intValue2 <= intValue11 + 21
                                            && Mouse.isButtonDown(0)) {
                                        double doubleValue2 =
                                                MathHelper.func_76131_a(
                                                        (intValue
                                                                        - clickGuiModuleRow.of()
                                                                        - clickGuiModuleRow.in()
                                                                        - byteValue3)
                                                                / (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                                        - 12.0F),
                                                        0.0F,
                                                        1.0F);
                                        Integer intValue16 = (int)(integerValue.be() + (integerValue.and() - integerValue.be()) * doubleValue2);
                                        integerValue.set(intValue16);
                                    }

                                    GlStateManager.func_179117_G();
                                    FontCatalog.but.drawString(text5.toLowerCase(), clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue4, intValue11 + byteValue6, 16777215);
                                    intValue11 += 22;
                                } else {
                                    if (!(value instanceof FontValue)) {
                                        StringBuilder textBuilder3 = new StringBuilder().append(value.getName()).append("§f: §c");
                                        Object value4 = value.get();

                                        String text6 = textBuilder3.append(value4).toString();
                                        float stringWidth6 = FontCatalog.but.getStringWidth(text6);
                                        if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                < stringWidth6 + 8.0F) {
                                            clickGuiModuleRow.the(stringWidth6 + 8.0F);
                                        }

                                        float floatValue37 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6;
                                        float floatValue38 = intValue11 + byteValue8;
                                        float floatValue39 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();
                                        float floatValue40 = intValue11 + byteValue2;

                                        RenderUtilities.of(
                                                floatValue37,
                                                floatValue38,
                                                floatValue39,
                                                floatValue40,
                                                new Color((int) byteValue, (int) byteValue, (int) byteValue).getRGB());
                                        GlStateManager.func_179117_G();
                                        FontCatalog.but.drawString(text6, clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue4, intValue11 + byteValue6, 16777215);
                                        intValue11 += 12;
                                    } else {
                                        FontValue fontValue = (FontValue) value;
                                        IFontRenderer fontRenderer = (IFontRenderer) fontValue.get();
                                        float floatValue41 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6;
                                        float floatValue42 = intValue11 + byteValue8;
                                        float floatValue43 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();
                                        float floatValue44 = intValue11 + byteValue2;

                                        RenderUtilities.of(
                                                floatValue41,
                                                floatValue42,
                                                floatValue43,
                                                floatValue44,
                                                new Color((int) byteValue, (int) byteValue, (int) byteValue).getRGB());
                                        String text7 = "Font: " + FontCatalog.the((IFontRenderer) fontValue.get()).the();
                                        if (!the && FontCatalog.but == null) {
                                            throw new AssertionError();
                                        }

                                        IFontRenderer but4 = FontCatalog.but;
                                        String text8 = text7.toLowerCase();
                                        int intValue17 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue4;
                                        intValue4 = intValue11 + byteValue6;

                                        but4.drawString(text8, intValue17, intValue4, Color.WHITE.getRGB());
                                        int stringWidth7 = FontCatalog.but.getStringWidth(text7);

                                        if (clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                        - (stringWidth7 + byteValue3)
                                                < 0) {
                                            float floatValue45 = stringWidth7 + byteValue3;
                                            clickGuiModuleRow.the(floatValue45);
                                        }

                                        if (!((!Mouse.isButtonDown(0) || this.be)
                                                        && (!Mouse.isButtonDown(1) || this.and))
                                                && intValue
                                                        >= clickGuiModuleRow.of()
                                                                + clickGuiModuleRow.in()
                                                                + byteValue6
                                                && intValue
                                                        <= clickGuiModuleRow.of()
                                                                + clickGuiModuleRow.in()
                                                                + clickGuiModuleRow.recoveredMethod_0be22566a78e()
                                                && intValue2 >= intValue11 + byteValue6
                                                && intValue2 <= intValue11 + 12) {
                                            List valueList = FontCatalog.be();
                                            if (Mouse.isButtonDown(0)) {
                                                int intValue18 = 0;

                                                for (;
                                                        (intValue18 < valueList.size());
                                                        intValue18++) {
                                                    if ((IFontRenderer) valueList.get(intValue18)
                                                            == fontRenderer) {
                                                        intValue18 += 52;
                                                        int intValue19 = intValue18 - 51;
                                                        if (intValue19 >= valueList.size()) {
                                                            intValue19 = 0;
                                                        }

                                                        fontValue.set(valueList.get(intValue19));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                for (int intValue20 = valueList.size() - 1;
                                                        intValue20 >= 0;
                                                        intValue20 = --intValue20 + 0) {
                                                    if ((IFontRenderer) valueList.get(intValue20)
                                                            == fontRenderer) {
                                                        intValue20 += 50;
                                                        int intValue21 = intValue20 - 51;
                                                        if (intValue21 >= valueList.size()) {
                                                            intValue21 = 0;
                                                        }

                                                        if (intValue21 < 0) {
                                                            intValue21 = valueList.size() - 1;
                                                        }

                                                        fontValue.set(valueList.get(intValue21));
                                                        break;
                                                    }
                                                }
                                            }
                                        }

                                        intValue11 += 11;
                                    }
                                }
                            }
                        }
                    }
                }

                clickGuiModuleRow.that();

                this.be = Mouse.isButtonDown(0);

                this.and = Mouse.isButtonDown(1);
                if (clickGuiModuleRow.recoveredMethod_0be22566a78e() > 0.0F
                        && intValue11 > clickGuiModuleRow.a() + byteValue6) {
                    float floatValue46 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + byteValue6;
                    float floatValue47 = clickGuiModuleRow.a() + byteValue4;
                    float floatValue48 = clickGuiModuleRow.of() + clickGuiModuleRow.in() + clickGuiModuleRow.recoveredMethod_0be22566a78e();
                    float floatValue49 = intValue11 + byteValue8;

                    RenderUtilities.and(floatValue46, floatValue47, floatValue48, floatValue49, 1.0F, new Color((int) byteValue, (int) byteValue, (int) byteValue).getRGB(), 0);
                }
            }
        }
    }

    private BigDecimal the(float f) {
        return new BigDecimal(Float.toString(f)).setScale(2, RoundingMode.HALF_UP);
    }

    private Color the(Color color, int intValue) {
        int intValue2 = color.getRed() - intValue * 2;

        int intValue3 = color.getGreen() - intValue * 2;

        int intValue4 = color.getBlue() - intValue * 2;

        return new Color(Math.max(intValue2, 0), Math.max(intValue3, 0), Math.max(intValue4, 0), color.getAlpha());
    }

    static {
        Class<ModuleCategorySelector> type = ModuleCategorySelector.class;
        the = !type.desiredAssertionStatus();
    }
}
