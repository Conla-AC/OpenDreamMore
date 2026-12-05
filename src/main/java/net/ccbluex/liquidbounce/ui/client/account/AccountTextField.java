package net.ccbluex.liquidbounce.ui.client.account;

import java.awt.Color;
import java.util.Arrays;
import java.util.List;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MutableIntTriple;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;

@EnableDisableMarker(the = "enable")
@ProtectionMarkerOf
public class AccountTextField extends MinecraftInstance {
    private final String the;
    private int be;
    private int and;
    private final int of;
    private final int a;
    private boolean in;
    private String to;
    private final MutableIntTriple have;
    private final int it;
    private boolean I;
    private final boolean that;

    public AccountTextField(
            String text,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            boolean flag) {
        this.to = "";
        this.the = text;
        this.be = intValue;
        this.and = intValue2;
        this.of = intValue3;
        this.a = intValue4;
        this.have = new MutableIntTriple();
        this.it = intValue5;
        this.that = flag;
        this.I = flag;
    }

    public AccountTextField(
            String text, int intValue, int intValue2, int intValue3, int intValue4, int intValue5) {
        this(text, intValue, intValue2, intValue3, intValue4, intValue5, false);
    }

    public void the() {
        short shortValue = 168;
        byte byteValue = 3;
        byte byteValue2 = 2;

        if (!this.I && this.that) {
            float floatValue = this.be + this.of - 19;
            float floatValue2 = this.and + 1;
            float floatValue3 = this.be + this.of - 1;
            float floatValue4 = this.and + 19;

            RenderUtilities.the(floatValue, floatValue2, floatValue3, floatValue4, 3.0F, new Color(15, 15, 15, 179).getRGB());
        }

        if (this.that && this.in) {
            int intValue = this.be + this.of - 19;
            int intValue2 = this.and + 1;

            StringBuilder textBuilder = new StringBuilder();

            textBuilder = textBuilder.append("More".toLowerCase());

            StringBuilder textBuilder2 = textBuilder;
            RenderUtilities.drawTexture(intValue, intValue2, 18, 18, new ResourceLocation(textBuilder2.append("/image/display.png").toString()));
        }

        float floatValue5 = this.be;
        float floatValue6 = this.and;
        float floatValue7 = this.be + this.of;
        float floatValue8 = this.and + this.a;

        RenderUtilities.the(floatValue5, floatValue6, floatValue7, floatValue8, 3.0F, new Color(shortValue, shortValue, shortValue, 128).getRGB());

        if (this.have.be() > this.have.the()) {
            int intValue3 = this.be;
            IFontRenderer fontRendererObj = MinecraftInstance.mc.getFontRendererObj();
            String text;
            if (!this.I) {
                text = this.to;
            } else {
                text = new String(new char[this.to.length()]).replace("\u0000", "*");
            }

            int intValue4 = this.have.the();
            byte byteValue3 = 0;

            int intValue5 = intValue3 + fontRendererObj.getStringWidth(text.substring(byteValue3, intValue4)) + byteValue2;
            int intValue6 = this.and + byteValue;
            IFontRenderer fontRendererObj2 = MinecraftInstance.mc.getFontRendererObj();
            String text2;
            if (!this.I) {
                text2 = this.to;
            } else {
                text2 = new String(new char[this.to.length()]).replace("\u0000", "*");
            }

            int intValue7 = fontRendererObj2.getStringWidth(text2.substring(this.have.the(), this.have.be())) + this.be;
            IFontRenderer fontRendererObj3 = MinecraftInstance.mc.getFontRendererObj();
            String text3;
            if (!this.I) {
                text3 = this.to;
            } else {
                text3 = new String(new char[this.to.length()]).replace("\u0000", "*");
            }

            int intValue8 = this.have.the();
            byte byteValue4 = 0;

            Gui.func_73734_a(
                    intValue5,
                    intValue6,
                    intValue7
                            + fontRendererObj3.getStringWidth(text3.substring(byteValue4, intValue8))
                            + byteValue2,
                    this.and + this.a - byteValue,
                    new Color(0, 196, 255, 192).getRGB());
        } else {
            if (System.currentTimeMillis()
                                    / ((10770371575808L >>> 19726) + -2174083925L + 1516713113L)
                                    % (1L << 7425)
                            == 0L
                    && this.in) {
                if (this.have.and() < this.to.length()) {
                    int intValue9 = this.be;
                    IFontRenderer fontRendererObj4 = MinecraftInstance.mc.getFontRendererObj();
                    String text4;
                    if (!this.I) {
                        text4 = this.to;
                    } else {
                        text4 = new String(new char[this.to.length()]).replace("\u0000", "*");
                    }

                    int intValue10 = this.have.the();
                    byte byteValue5 = 0;

                    int intValue11 = intValue9 + fontRendererObj4.getStringWidth(text4.substring(byteValue5, intValue10)) + byteValue2;
                    int intValue12 = this.and + byteValue;
                    int intValue13 = this.be;
                    IFontRenderer fontRendererObj5 = MinecraftInstance.mc.getFontRendererObj();
                    String text5;
                    if (!this.I) {
                        text5 = this.to;
                    } else {
                        text5 = new String(new char[this.to.length()]).replace("\u0000", "*");
                    }

                    int intValue14 = this.have.the();
                    byte byteValue6 = 0;

                    Gui.func_73734_a(
                            intValue11,
                            intValue12,
                            intValue13
                                    + fontRendererObj5.getStringWidth(text5.substring(byteValue6, intValue14))
                                    + 1,
                            this.and + this.a - byteValue,
                            new Color(0, 0, 0, 192).getRGB());
                } else {
                    int intValue15 = this.be;
                    IFontRenderer fontRendererObj6 = MinecraftInstance.mc.getFontRendererObj();
                    String text6;
                    if (!this.I) {
                        text6 = this.to;
                    } else {
                        text6 = new String(new char[this.to.length()]).replace("\u0000", "*");
                    }

                    int intValue16 = this.have.the();
                    byte byteValue7 = 0;

                    int intValue17 = intValue15 + fontRendererObj6.getStringWidth(text6.substring(byteValue7, intValue16)) + byteValue2;
                    int intValue18 = this.and + this.a - 6;
                    int intValue19 = this.be;
                    IFontRenderer fontRendererObj7 = MinecraftInstance.mc.getFontRendererObj();
                    String text7;
                    if (!this.I) {
                        text7 = this.to;
                    } else {
                        text7 = new String(new char[this.to.length()]).replace("\u0000", "*");
                    }

                    int intValue20 = this.have.the();
                    byte byteValue8 = 0;

                    Gui.func_73734_a(
                            intValue17,
                            intValue18,
                            intValue19
                                    + fontRendererObj7.getStringWidth(text7.substring(byteValue8, intValue20))
                                    + 7,
                            this.and + this.a - 5,
                            new Color(0, 0, 0, 192).getRGB());
                }
            }
        }

        if (this.in && this.to.equals("")) {
            return;
        }

        IFontRenderer fontRendererObj8;
        fontRendererObj8 = MinecraftInstance.mc.getFontRendererObj();
        String text8 = this.to;
        String text9;

        if (!text8.isEmpty()) {
            if (!this.I && !this.I) {
                text9 = this.to;

            } else {
                text9 = new String(new char[this.to.length()]).replace("\u0000", "*");
            }
        } else {

            text9 = this.the;
        }

        floatValue7 = this.be + byteValue2;
        floatValue8 = this.and + this.a / 2.0F - MinecraftInstance.mc.getFontRendererObj().getFontHeight() / 2.0F;

        fontRendererObj8.drawStringWithShadow(text9, floatValue7, floatValue8, new Color(shortValue, shortValue, shortValue, 255).getRGB());
    }

    public void the(int intValue, int intValue2) {
        this.in = intValue >= this.be && intValue <= this.be + this.of && intValue2 >= this.and && intValue2 <= this.and + this.a;

        if (this.that) {
            int intValue3 = this.be + this.of;

            intValue3 -= 19;

            if (intValue >= intValue3) {
                intValue3 = this.be + this.of - 1;

                if (intValue <= intValue3) {
                    intValue3 = this.and + 1;

                    if (intValue2 >= intValue3) {
                        intValue3 = this.and + 19;

                        if (intValue2 <= intValue3) {
                            this.I = false;
                        }
                    }
                }
            }
        }
    }

    public void the(int intValue, int intValue2, int intValue3) {
        this.I = this.that;
    }

    public void the(char character, int intValue) {
        byte index = 2;

        if (this.in && this.in) {
            if (!GuiScreen.func_146271_m()
                    && !GuiScreen.func_146272_n()
                    && !GuiScreen.func_175283_s()) {
                String text;

                Integer[] intValueArray = new Integer[39];

                intValueArray[0] = 14;

                intValueArray[1] = 15;
                intValueArray[index] = 56;

                intValueArray[3] = 58;

                intValueArray[4] = 54;

                intValueArray[5] = 52;

                intValueArray[6] = 219;
                intValueArray[7] = 29;

                intValueArray[8] = 28;

                intValueArray[9] = 1;

                intValueArray[10] = 221;

                intValueArray[11] = 157;

                intValueArray[12] = 184;

                intValueArray[13] = 210;

                intValueArray[14] = 199;

                intValueArray[15] = 201;

                intValueArray[16] = 211;

                intValueArray[17] = 207;

                intValueArray[18] = 209;
                intValueArray[19] = 183;

                intValueArray[20] = 70;
                int intValue2;

                intValueArray[21] = 197;

                intValueArray[22] = 69;

                intValueArray[23] = 59;

                intValueArray[24] = 60;

                intValueArray[25] = 61;

                intValueArray[26] = 62;

                intValueArray[27] = 63;

                intValueArray[28] = 64;

                intValueArray[29] = 65;

                intValueArray[30] = 66;

                intValueArray[31] = 67;

                intValueArray[32] = 68;

                intValueArray[33] = 87;

                intValueArray[34] = 88;

                intValueArray[35] = 203;

                intValueArray[36] = 200;

                intValueArray[37] = 205;

                intValueArray[38] = 208;
                List valueList = Arrays.asList(intValueArray);
                if (!valueList.contains(intValue)) {
                    if (this.to.length() < this.it) {
                        int intValue3 = this.have.be() - this.have.the();
                        StringBuilder textBuilder = new StringBuilder(this.to);
                        if (intValue3 <= 0) {
                            textBuilder.insert(this.have.the(), character);
                        } else {
                            int intValue4 = this.have.the();

                            intValue2 = this.have.be();

                            textBuilder.replace(intValue4, intValue2, String.valueOf(character));
                        }

                        MutableIntTriple have;

                        (have = this.have).the(have.the() + 1);
                        MutableIntTriple have2;

                        (have2 = this.have).be(have2.the());
                        MutableIntTriple have3;

                        (have3 = this.have).and(have3.be());

                        this.to = textBuilder.toString();
                    }
                } else {
                    if (intValue == 14) {
                        if (this.have.be() - this.have.the() > 0) {
                            StringBuilder textBuilder2 = new StringBuilder(this.to);

                            textBuilder2.delete(this.have.the(), this.have.be());
                            MutableIntTriple have4;

                            (have4 = this.have).be(have4.the());

                            this.to = textBuilder2.toString();
                        } else {
                            if (this.have.the() > 0) {
                                MutableIntTriple have5;

                                (have5 = this.have).the(have5.the() - 1);
                                MutableIntTriple have6;

                                (have6 = this.have).be(have6.be() - 1);
                                text = this.to;

                                int intValue5 = this.have.the();
                                byte byteValue = 0;

                                this.to = text.substring(byteValue, intValue5);
                            }
                        }
                    }
                }
            } else {
                if (GuiScreen.func_146271_m()
                        && !GuiScreen.func_146272_n()
                        && !GuiScreen.func_175283_s()) {
                    if (!(intValue != 203 && intValue != 200)) {
                        byte byteValue2 = 0;

                        this.have.the(byteValue2);
                        byte byteValue3 = 0;

                        this.have.be(byteValue3);
                    }

                    int intValue6;

                    if (intValue == 205 || intValue == 208) {
                        int intValue7 = this.to.length();

                        this.have.the(intValue7);

                        this.have.be(intValue7);
                    }

                    if (GuiScreen.func_175278_g(intValue)) {
                        byte byteValue4 = 0;

                        this.have.the(byteValue4);

                        this.have.be(this.to.length());
                    }

                    if (GuiScreen.func_175280_f(intValue)) {
                        int intValue8 = this.have.be() - this.have.the();
                        if (intValue8 > 0) {
                            GuiScreen.func_146275_d(this.to.substring(this.have.the(), intValue8));
                        }
                    }

                    String text2;
                    if (GuiScreen.func_175279_e(intValue)
                            && !(text2 = GuiScreen.func_146277_j()).equals("")) {
                        StringBuilder textBuilder3 = new StringBuilder(this.to);

                        if (this.have.be() - this.have.the() > 0) {
                            intValue6 = this.have.the();

                            textBuilder3.delete(intValue6, this.have.be() - 1);
                        }

                        textBuilder3.insert(this.have.the(), text2);
                        MutableIntTriple have7;

                        (have7 = this.have).the(have7.the() + text2.length());
                        MutableIntTriple have8;

                        (have8 = this.have).be(have8.the());

                        this.to = textBuilder3.toString();
                    }

                    if (GuiScreen.func_175277_d(intValue)) {
                        int intValue9 = this.have.be() - this.have.the();
                        if (intValue9 > 0) {
                            GuiScreen.func_146275_d(this.to.substring(this.have.the(), intValue9));
                            StringBuilder textBuilder4 = new StringBuilder(this.to);

                            intValue6 = this.have.the();

                            textBuilder4.delete(intValue6, this.have.be() - 1);
                            MutableIntTriple have9;

                            (have9 = this.have).be(have9.be());

                            this.to = textBuilder4.toString();
                        }
                    }
                }

                if (GuiScreen.func_146272_n()) {
                    int intValue10 = GuiScreen.func_146271_m() ? 1 : 0;
                    if (intValue10 != 0) {
                        return;
                    }

                    if (!GuiScreen.func_175283_s() && intValue == 203) {
                        intValue10 = this.have.and();

                        if (intValue10 != this.have.be()) {
                            if (this.have.be() > 0) {
                                MutableIntTriple have10;

                                (have10 = this.have).be(have10.be() - 1);
                            }

                            MutableIntTriple have11;

                            (have11 = this.have).and(have11.the());
                        } else {
                            intValue10 = this.have.the();
                            if (intValue10 > 0) {
                                MutableIntTriple have12;

                                (have12 = this.have).the(have12.the() - 1);
                            }

                            MutableIntTriple have13;

                            (have13 = this.have).and(have13.be());
                        }
                    }
                }
            }
        }
    }

    public String be() {
        return this.to;
    }

    public int and() {
        return this.be;
    }

    public int of() {
        return this.and;
    }

    public int a() {
        return this.of;
    }

    public int in() {
        return this.a;
    }

    public void the(int intValue) {
        this.be = intValue;
    }

    public void be(int intValue) {
        this.and = intValue;
    }

    public void be(int intValue, int intValue2) {
        this.be = intValue;

        this.and = intValue2;
    }
}
