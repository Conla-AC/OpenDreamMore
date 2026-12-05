package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import com.google.common.base.Predicate;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.render.ColorRenderMathUtils;
import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiPageButtonList;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ChatAllowedCharacters;

public class TextInputField extends Gui {
    private final int it;
    private final int I;
    private final FontRenderer that;
    public int the;
    public int be;
    public int and;
    public int of;
    public int a;
    public int in;
    public String to;
    public double have;
    private String recoveredField_c5778c18f7a7;
    private int you;
    private int he;
    private boolean with;
    private boolean on;
    private boolean recoveredField_48d0499d9834;
    private boolean say;
    private int recoveredField_f688bcd20421;
    private int they;
    private int at;
    private int but;
    private int we;
    private boolean his;
    private GuiPageButtonList.GuiResponder from;
    private Predicate<String> not;

    public TextInputField(
            String text,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            FontRenderer themselves2) {
        this.be = -1;
        this.and = -1;
        this.of = -1;
        this.recoveredField_c5778c18f7a7 = "";
        this.you = 32;
        this.with = true;
        this.on = true;
        this.say = true;
        this.but = 0xE0E0E0;
        this.we = 0x707070;
        this.his = true;
        this.not = text2 -> true;
        this.to = text;
        this.it = intValue;
        this.a = intValue2;
        this.in = intValue3;
        this.the = intValue4;
        this.I = intValue5;
        this.that = themselves2;

        this.have = (float) (this.a + this.the) / 2.0f;
    }

    public TextInputField(
            String text,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            FontRenderer themselves2,
            int intValue6) {
        this.be = -1;
        this.and = -1;
        this.of = -1;
        this.recoveredField_c5778c18f7a7 = "";
        this.you = 32;
        this.with = true;
        this.on = true;
        this.say = true;
        this.but = 0xE0E0E0;
        this.we = 0x707070;
        this.his = true;
        this.not = text2 -> true;
        this.to = text;
        this.it = intValue;
        this.a = intValue2;
        this.in = intValue3;
        this.the = intValue4;
        this.I = intValue5;
        this.that = themselves2;
        this.and = intValue6;

        this.have = (float) (this.a + this.the) / 2.0f;
    }

    public void the(GuiPageButtonList.GuiResponder guiResponder) {
        this.from = guiResponder;
    }

    public void the() {
        this.he = this.he + 1;
    }

    public String be() {
        return this.recoveredField_c5778c18f7a7;
    }

    public void the(String text) {
        if (!this.not.apply(text)) {
            return;
        }

        if (text.length() > this.you) {
            this.recoveredField_c5778c18f7a7 = text.substring(0, this.you);
        } else {
            this.recoveredField_c5778c18f7a7 = text;
        }

        this.have();
    }

    public String and() {
        int they;
        int they2;

        if (this.they < this.at) {
            they2 = this.they;
        } else {
            they2 = this.at;
        }
        int intValue = they2;

        if (this.they < this.at) {
            they = this.at;
        } else {
            they = this.they;
        }

        int intValue2 = they;

        return this.recoveredField_c5778c18f7a7.substring(intValue, intValue2);
    }

    public void the(Predicate predicate) {
        this.not = predicate;
    }

    public void be(String text) {
        int intValue;

        String text2 = "";
        String text3 = ChatAllowedCharacters.func_71565_a(text);

        int intValue2 = Math.min(this.they, this.at);

        int intValue3 = Math.max(this.they, this.at);

        int intValue4 = this.you - this.recoveredField_c5778c18f7a7.length() - (intValue2 - intValue3);

        if (this.recoveredField_c5778c18f7a7.length() > 0) {
            text2 = "" + text2 + this.recoveredField_c5778c18f7a7.substring(0, intValue2);
        }
        if (intValue4 < text3.length()) {
            text2 = "" + text2 + text3.substring(0, intValue4);
            intValue = intValue4;
        } else {
            text2 = "" + text2 + text3;
            intValue = text3.length();
        }

        if (this.recoveredField_c5778c18f7a7.length() > 0
                && intValue3 < this.recoveredField_c5778c18f7a7.length()) {
            text2 = "" + text2 + this.recoveredField_c5778c18f7a7.substring(intValue3);
        }

        if (!this.not.apply(text2)) {
            return;
        }

        this.recoveredField_c5778c18f7a7 = text2;

        this.of(intValue2 - this.at + intValue);

        if (this.from == null) return;

        this.from.func_175319_a(this.it, this.recoveredField_c5778c18f7a7);
    }

    public void the(int intValue) {
        if (this.recoveredField_c5778c18f7a7.length() == 0) {
            return;
        }

        if (this.at != this.they) {
            this.be("");
            return;
        }

        this.be(this.and(intValue) - this.they);
    }

    public void of() {
        this.the(this.recoveredField_c5778c18f7a7, false);
    }

    public void a() {
        this.the(this.recoveredField_c5778c18f7a7, true);
    }

    public void be(int intValue) {
        int they;
        int they2;

        if (this.recoveredField_c5778c18f7a7.length() == 0) return;

        if (this.at != this.they) {
            this.be("");
            return;
        }
        boolean flag = intValue < 0;
        if (!flag) {
            they2 = this.they;
        } else {
            they2 = this.they + intValue;
        }
        if (!flag) {
            they = this.they + intValue;
        } else {
            they = this.they;
        }
        int intValue2 = they;
        String text = "";
        if (they2 >= 0) {
            int intValue3 = they2;

            text = this.recoveredField_c5778c18f7a7.substring(0, intValue3);
        }

        if (intValue2 < this.recoveredField_c5778c18f7a7.length()) {
            text = "" + text + this.recoveredField_c5778c18f7a7.substring(intValue2);
        }

        if (!this.not.apply(text)) {
            return;
        }

        this.recoveredField_c5778c18f7a7 = text;
        if (flag) {
            this.of(intValue);
        }

        if (this.from == null) return;

        this.from.func_175319_a(this.it, this.recoveredField_c5778c18f7a7);
    }

    public int in() {
        return this.it;
    }

    public int and(int intValue) {
        return this.the(intValue, this.I());
    }

    public int the(int intValue, int intValue2) {
        return this.the(intValue, intValue2, true);
    }

    public int the(int intValue, int intValue2, boolean flag) {

        int intValue3 = intValue2;
        boolean flag2 = intValue < 0;
        int intValue4 = Math.abs(intValue);

        for (int intValue5 = 0; intValue5 < intValue4; intValue5++) {

            if (flag2) {
                for (; flag; intValue3--) {
                    if (intValue3 <= 0) {
                        break;
                    }

                    if (this.recoveredField_c5778c18f7a7.charAt(intValue3 - 1) != ' ') {
                        break;
                    }
                }

                for (; (intValue3 > 0); intValue3--) {
                    if (this.recoveredField_c5778c18f7a7.charAt(intValue3 - 1) == ' ') {
                        break;
                    }
                }
            } else {

                int intValue6 = this.recoveredField_c5778c18f7a7.length();
                byte byteValue = 32;

                intValue3 = this.recoveredField_c5778c18f7a7.indexOf(byteValue, intValue3);

                if (intValue3 == -1) {
                    intValue3 = intValue6;
                } else {
                    while (flag
                            && intValue3 < intValue6
                            && this.recoveredField_c5778c18f7a7.charAt(intValue3) == ' ') {
                        intValue3++;
                    }
                }
            }
        }

        return intValue3;
    }

    public void of(int intValue) {
        this.in(this.at + intValue);
    }

    public void to() {
        this.in(0);
    }

    public void have() {
        this.in(this.recoveredField_c5778c18f7a7.length());
    }

    public boolean the(char character, int intValue) {
        byte byteValue = -1;

        if (!this.recoveredField_48d0499d9834) {
            return false;
        }

        byte byteValue2 = (byte) (GuiScreen.func_175278_g(intValue) ? 1 : 0);

        if (byteValue2 == 0) {
            byteValue2 = (byte) (GuiScreen.func_175280_f(intValue) ? 1 : 0);

            if (byteValue2 != 0) {
                GuiScreen.func_146275_d(this.and());
                return true;
            }

            byteValue2 = (byte) (GuiScreen.func_175279_e(intValue) ? 1 : 0);
            if (byteValue2 == 0) {
                byteValue2 = (byte) (GuiScreen.func_175277_d(intValue) ? 1 : 0);

                if (byteValue2 == 0) {
                    switch (intValue) {
                        case 14:
                            int intValue2 = GuiScreen.func_146271_m() ? 1 : 0;
                            String text = "7";
                            byte byteValue3 = 29;
                            ;
                            if (intValue2 == 0) {
                                if (this.say) {
                                    this.be(byteValue);
                                }
                            } else {
                                if (this.say) {
                                    this.the(byteValue);
                                }
                            }

                            return true;
                        case 199:
                            boolean flag = GuiScreen.func_146272_n();
                            byte byteValue4 = 9;
                            int intValue3 = -733604494;
                            String text2 = "63";
                            ;
                            if (flag) {
                                byte byteValue5 = 0;
                                this.it(byteValue5);
                            } else {
                                this.to();
                            }

                            return true;
                        case 203:
                            byte byteValue6 = (byte) (GuiScreen.func_146272_n() ? 1 : 0);
                            short shortValue = 11;
                            ;;;
                            if (byteValue6 == 0) {
                                byteValue6 = (byte) (GuiScreen.func_146271_m() ? 1 : 0);

                                if (byteValue6 == 0) {
                                    this.of(byteValue);
                                } else {
                                    this.in(this.and(byteValue));
                                }
                            } else {
                                byteValue6 = (byte) (GuiScreen.func_146271_m() ? 1 : 0);

                                if (byteValue6 == 0) {
                                    this.it(this.you() - 1);

                                    return true;
                                }

                                int intValue4 = this.you();

                                this.it(this.the((int) byteValue, intValue4));
                            }

                            return true;
                        case 207:
                            boolean flag2 = GuiScreen.func_146272_n();
                            ;
                            if (!flag2) {
                                this.have();
                            } else {
                                this.it(this.recoveredField_c5778c18f7a7.length());
                            }

                            return true;
                        case 205:
                            byte byteValue7 = (byte) (GuiScreen.func_146272_n() ? 1 : 0);
                            String text3 = "48";
                            ;
                            if (byteValue7 == 0) {
                                byteValue7 = (byte) (GuiScreen.func_146271_m() ? 1 : 0);

                                if (byteValue7 == 0) {
                                    byte byteValue8 = 1;
                                    this.of(byteValue8);
                                } else {
                                    byte byteValue9 = 1;

                                    this.in(this.and(byteValue9));
                                }
                            } else {

                                if (!GuiScreen.func_146271_m()) {
                                    this.it(this.you() + 1);

                                } else {
                                    int intValue5 = this.you();
                                    byte byteValue10 = 1;

                                    this.it(this.the((int) byteValue10, intValue5));
                                }
                            }

                            return true;
                        case 211:
                            byteValue2 = (byte) (GuiScreen.func_146271_m() ? 1 : 0);
                            ;
                            if (byteValue2 == 0) {
                                if (this.say) {
                                    byte byteValue11 = 1;
                                    this.be(byteValue11);
                                }
                            } else {
                                if (this.say) {
                                    byte byteValue12 = 1;
                                    this.the(byteValue12);
                                }
                            }

                            return true;
                        default:
                            boolean flag3 = ChatAllowedCharacters.func_71566_a(character);
                            byte byteValue13 = 23;
                            ;
                            byteValue13 = 23;
                            ;;
                            short shortValue2 = 2936;
                            String text4 = "gj8";
                            byte byteValue14 = 30;
                            ;
                            if (!flag3) {
                                return false;
                            }

                            ;
                            if (this.say) {
                                this.be(Character.toString(character));
                            }

                            return true;
                    }
                }

                GuiScreen.func_146275_d(this.and());

                if (this.say) {
                    this.be("");
                }

                return true;
            }

            if (this.say) {
                this.be(GuiScreen.func_146277_j());
            }

            return true;
        }

        this.have();
        byte byteValue15 = 0;
        this.it(byteValue15);
        return true;
    }

    public void the(int intValue, int intValue2, int intValue3) {
        boolean flag;

        flag = intValue >= this.a && intValue < this.a + this.the && intValue2 >= this.in && intValue2 < this.in + this.I;
        if (!(!this.on && !this.on)) {
            this.be(flag);
        }

        if (this.recoveredField_48d0499d9834 && flag && intValue3 == 0) {
            int intValue4 = intValue - this.a;
            if (this.with) {
                intValue4 -= 4;
            }

            int recoveredField_f688bcd20421 = this.recoveredField_f688bcd20421;
            String recoveredField_c5778c18f7a7 = this.recoveredField_c5778c18f7a7;
            String charSequence = this.that.the(recoveredField_c5778c18f7a7.substring(recoveredField_f688bcd20421), this.he());

            this.in(this.that.the(charSequence, intValue4).length() + this.recoveredField_f688bcd20421);
        }
    }

    public void the(String text, boolean flag) {
        byte byteValue = 4;
        if (flag) {
            text = text.replaceAll(".", "*");
        }

        if (this.with()) {
            if (this.that()) {
                GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                Gui.func_73734_a(this.a, this.in + this.I, this.a + this.the, this.in + this.I + 1, this.be);
            }

            int intValue;
            int intValue2;
            int intValue3;
            String text2;
            boolean flag2;
            int intValue4;

            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            intValue = this.and;
            intValue2 = this.they - this.recoveredField_f688bcd20421;
            intValue3 = this.at - this.recoveredField_f688bcd20421;
            int recoveredField_f688bcd20421 = this.recoveredField_f688bcd20421;
            text2 = this.that.the(text.substring(recoveredField_f688bcd20421), this.he());
            flag2 = intValue2 >= 0 && intValue2 <= text2.length();
            if (this.recoveredField_48d0499d9834) {
                intValue4 = this.he / 6;
                if (intValue4 % 2 == 0 && flag2) {
                    intValue4 = 1;

                } else {
                    intValue4 = 0;
                }
            } else {
                intValue4 = 0;
            }

            boolean flag3;

            flag3 = intValue4 != 0;
            if (!this.with && !this.with) {
                intValue4 = this.a;
            } else {
                intValue4 = this.a + byteValue;
            }

            int intValue5;

            intValue5 = intValue4;
            if (!this.with && !this.with) {
                intValue4 = this.in;
            } else {

                intValue4 = this.in + (this.I - 8) / byteValue;
            }

            int intValue6 = intValue4;
            int intValue7 = intValue5;
            if (!this.recoveredField_48d0499d9834 && this.to != null && text.isEmpty()) {
                this.that.be(this.to, (float) this.have, intValue6, this.and);
            }

            if (intValue3 > text2.length()) {
                intValue3 = text2.length();
            }

            if (text2.length() > 0) {
                String text3;
                if (!flag2) {
                    text3 = text2;
                } else {
                    byte byteValue2 = 0;
                    text3 = text2.substring(byteValue2, intValue2);
                }

                String charSequence = text3;
                intValue7 = (int) this.that.the(charSequence, (float) intValue5, (float) intValue6, intValue);
            }

            boolean flag4 = this.they < text.length() || text.length() >= this.it();
            int intValue8 = intValue7;
            if (flag2) {
                if (flag4) {
                    intValue8 = intValue7 - 1;
                    intValue7--;
                }
            } else {
                intValue8 = intValue2 <= 0 ? intValue5 : intValue5 + this.the;
            }

            if (text2.length() > 0 && flag2 && intValue2 < text2.length()) {
                GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                FontRenderer that = this.that;
                String charSequence2 = text2.substring(intValue2);
                float floatValue = intValue7;

                intValue7 = (int) that.the(charSequence2, floatValue + 6.0F, (float) intValue6, intValue);
            }

            if (flag3) {
                GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                if (!flag4) {
                    float floatValue2 = intValue8;

                    this.that.the("|", floatValue2 + 4.0F, (float) intValue6, this.and);
                } else {
                    intValue4 = intValue8 + byteValue;

                    Gui.func_73734_a(intValue4, intValue6 - 1, intValue8 + 5, intValue6 + 1 + this.that.be(), this.of);
                }
            }

            if (intValue3 != intValue2) {
                byte byteValue3 = 0;
                int intValue9 = intValue5 + this.that.the(text2.substring(byteValue3, intValue3));
                this.the(intValue8, intValue6 - 1, intValue9 - 1, intValue6 + 1 + this.that.be());
            }

            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private void the(int intValue, int intValue2, int intValue3, int intValue4) {
        int intValue5;

        if (intValue < intValue3) {
            intValue5 = intValue;
            intValue = intValue3;
            intValue3 = intValue5;
        }
        if (intValue2 < intValue4) {
            intValue5 = intValue2;
            intValue2 = intValue4;
            intValue4 = intValue5;
        }

        if (intValue3 > this.a + this.the) {
            intValue3 = this.a + this.the;
        }

        if (intValue > this.a + this.the) {
            intValue = this.a + this.the;
        }
        Tessellator tessellator = Tessellator.func_178181_a();

        IWorldRenderer iWorldRenderer = LiquidBounce.INSTANCE.getWrapper().getClassProvider().getTessellatorInstance().getWorldRenderer();
        GlStateManager.func_179131_c(0.0f, 0.0f, 255.0F, 255.0F);
        GlStateManager.func_179090_x();
        GlStateManager.func_179115_u();
        GlStateManager.func_179116_f(5387);
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_COLOR));
        iWorldRenderer.pos(intValue, intValue4, 0.0).endVertex();
        iWorldRenderer.pos(intValue3, intValue4, 0.0).endVertex();
        iWorldRenderer.pos(intValue3, intValue2, 0.0).endVertex();
        iWorldRenderer.pos(intValue, intValue2, 0.0).endVertex();
        tessellator.func_78381_a();
        GlStateManager.func_179134_v();
        GlStateManager.func_179098_w();
    }

    public int it() {
        return this.you;
    }

    public void a(int intValue) {
        this.you = intValue;

        if (this.recoveredField_c5778c18f7a7.length() > intValue) {
            this.recoveredField_c5778c18f7a7 = this.recoveredField_c5778c18f7a7.substring(0, intValue);
        }
    }

    public int I() {
        return this.they;
    }

    public void in(int intValue) {
        this.they = intValue;

        int intValue2 = this.recoveredField_c5778c18f7a7.length();

        this.they = ColorRenderMathUtils.be(this.they, 0, intValue2);

        this.it(this.they);
    }

    public boolean that() {
        return this.with;
    }

    public void the(boolean flag) {
        this.with = flag;
    }

    public void to(int intValue) {
        this.but = intValue;
    }

    public void have(int intValue) {
        this.we = intValue;
    }

    public boolean recoveredMethod_cbe6454db5d4() {
        return this.recoveredField_48d0499d9834;
    }

    public void be(boolean flag) {
        while (flag) {
            if (this.recoveredField_48d0499d9834) break;

            this.he = 0;
        }

        this.recoveredField_48d0499d9834 = flag;
    }

    public void and(boolean flag) {
        this.say = flag;
    }

    public int you() {
        return this.at;
    }

    public int he() {
        int intValue;

        if (!this.that()) {
            intValue = this.the;
            return intValue;
        }

        intValue = this.the - 8;
        return intValue;
    }

    public void it(int intValue) {
        int intValue2 = this.recoveredField_c5778c18f7a7.length();
        if (intValue > intValue2) {
            intValue = intValue2;
        }
        if (intValue < 0) {
            intValue = 0;
        }

        this.at = intValue;

        if (this.that != null) {
            if (this.recoveredField_f688bcd20421 > intValue2) {
                this.recoveredField_f688bcd20421 = intValue2;
            }

            int intValue3 = this.he();

            int recoveredField_f688bcd20421 = this.recoveredField_f688bcd20421;
            String recoveredField_c5778c18f7a7 = this.recoveredField_c5778c18f7a7;

            int intValue4 = this.that.the(recoveredField_c5778c18f7a7.substring(recoveredField_f688bcd20421), intValue3).length() + this.recoveredField_f688bcd20421;

            if (intValue == this.recoveredField_f688bcd20421) {
                this.recoveredField_f688bcd20421 = this.recoveredField_f688bcd20421 - this.that.the(this.recoveredField_c5778c18f7a7, intValue3, true).length();
            }

            if (intValue > intValue4) {
                this.recoveredField_f688bcd20421 = this.recoveredField_f688bcd20421 + (intValue - intValue4);
            } else {
                if (intValue <= this.recoveredField_f688bcd20421) {
                    this.recoveredField_f688bcd20421 = this.recoveredField_f688bcd20421 - (this.recoveredField_f688bcd20421 - intValue);
                }
            }

            this.recoveredField_f688bcd20421 = ColorRenderMathUtils.be(this.recoveredField_f688bcd20421, 0, intValue2);
        }
    }

    public void of(boolean flag) {
        this.on = flag;
    }

    public boolean with() {
        return this.his;
    }

    public void a(boolean flag) {
        this.his = flag;
    }
}
