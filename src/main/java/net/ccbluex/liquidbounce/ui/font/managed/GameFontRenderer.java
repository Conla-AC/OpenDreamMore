package net.ccbluex.liquidbounce.ui.font.managed;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;

final class GameFontRenderer implements FontRenderer {
    private static final int[] the;
    private static final String be;
    private static final char and;
    private static final short of;
    private static final float a;
    private static final float in;
    private final GlyphMetrics[] to;
    private final GlyphMetrics[] have;
    private final GlyphMetrics[] it;
    private final GlyphMetrics[] I;
    private final Font that;
    private final boolean recoveredField_508ce83bc2be;
    private final boolean you;
    private DynamicTexture he;
    private DynamicTexture with;
    private DynamicTexture on;
    private DynamicTexture recoveredField_011fa7f971d2;
    private int say;

    private GameFontRenderer(Font font, boolean flag, boolean flag2) {
        this.to = new GlyphMetrics[256];
        this.have = new GlyphMetrics[256];
        this.it = new GlyphMetrics[256];
        this.I = new GlyphMetrics[256];
        this.say = -1;
        this.that = font;
        this.recoveredField_508ce83bc2be = flag;
        this.you = flag2;
        this.in();
    }

    static FontRenderer the(Font font, boolean flag, boolean flag2) {
        return new GameFontRenderer(font, flag, flag2);
    }

    public static FontRenderer the(Font font) {
        return GameFontRenderer.the(font, true, true);
    }

    private DynamicTexture the(
            Font font, boolean flag, boolean flag2, GlyphMetrics[] effort$theArray) {
        return new DynamicTexture(this.be(font, flag, flag2, effort$theArray));
    }

    private BufferedImage be(
            Font font, boolean flag, boolean flag2, GlyphMetrics[] glyphMetricsArray) {
        String text;

        int intValue;

        short shortValue = 512;
        BufferedImage bufferedImage = new BufferedImage(shortValue, shortValue, 2);
        Graphics2D graphics = (Graphics2D) bufferedImage.getGraphics();
        graphics.setFont(font);

        graphics.setColor(new Color(255, 255, 255, 0));
        byte byteValue = 0;
        byte byteValue2 = 0;
        graphics.fillRect(byteValue2, byteValue, shortValue, shortValue);

        graphics.setColor(Color.WHITE);
        Object value = RenderingHints.VALUE_TEXT_ANTIALIAS_ON;

        graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, value);
        Object value2 = RenderingHints.VALUE_ANTIALIAS_ON;

        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, value2);
        Object value3 = RenderingHints.VALUE_RENDER_QUALITY;

        graphics.setRenderingHint(RenderingHints.KEY_RENDERING, value3);
        if (!this.you) {
            Object value4 = RenderingHints.VALUE_FRACTIONALMETRICS_OFF;

            graphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, value4);
        } else {
            Object value5 = RenderingHints.VALUE_FRACTIONALMETRICS_ON;

            graphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, value5);
        }

        FontMetrics fontMetrics = graphics.getFontMetrics();
        int intValue2 = 0;
        int intValue3 = 0;
        int intValue4 = 1;

        for (int index = 0; index < glyphMetricsArray.length; index++) {
            GlyphMetrics effort$the;

            int intValue5;

            intValue5 = index & 65535;
            effort$the = new GlyphMetrics(null);

            Rectangle2D stringBounds = fontMetrics.getStringBounds(String.valueOf((char) intValue5), graphics);

            GlyphMetrics.the(effort$the, stringBounds.getBounds().width + 8);

            GlyphMetrics.be(effort$the, stringBounds.getBounds().height);

            while (true) {
                if (intValue3 + GlyphMetrics.the(effort$the) >= shortValue) {
                    intValue3 = 0;

                    intValue4 += intValue2;

                    intValue2 = 0;
                }

                if (GlyphMetrics.be(effort$the) > intValue2) {
                    intValue2 = GlyphMetrics.be(effort$the);
                }

                GlyphMetrics.and(effort$the, intValue3);
                GlyphMetrics.of(effort$the, intValue4);
                break;
            }

            if (GlyphMetrics.be(effort$the) > this.say) {
                this.say = GlyphMetrics.be(effort$the);
            }

            glyphMetricsArray[index] = effort$the;
            text = String.valueOf((char) intValue5);
            intValue = intValue3 + 2;

            graphics.drawString(text, intValue, intValue4 + fontMetrics.getAscent());

            intValue3 += GlyphMetrics.the(effort$the);
        }

        return bufferedImage;
    }

    private void in() {
        this.he = this.the(this.that, this.recoveredField_508ce83bc2be, this.you, this.to);

        this.with = this.the(this.that.deriveFont(1), this.recoveredField_508ce83bc2be, this.you, this.have);

        this.on = this.the(this.that.deriveFont(2), this.recoveredField_508ce83bc2be, this.you, this.it);

        this.recoveredField_011fa7f971d2 = this.the(this.that.deriveFont(3), this.recoveredField_508ce83bc2be, this.you, this.I);
    }

    @Override
    public float the(
            CharSequence charSequence, double d, double doubleValue, int intValue, boolean flag) {
        if (!flag) {
            return this.be(charSequence, d, doubleValue, intValue, false);
        }

        return Math.max(this.be(charSequence, d + 0.5D, doubleValue + 0.5D, intValue, true), this.be(charSequence, d, doubleValue, intValue, false));
    }

    @Override
    public float the(
            CharSequence charSequence, float f, float floatValue, int intValue, boolean flag) {
        if (!flag) {
            return this.be(charSequence, (double) f, (double) floatValue, intValue, false);
        }

        return Math.max(
                this.be(charSequence, (double) f + 0.5D, (double) floatValue + 0.5D, intValue, true),
                this.be(charSequence, (double) f, (double) floatValue, intValue, false));
    }

    private float be(
            CharSequence charSequence, double d, double doubleValue, int intValue, boolean flag) {
        d -= 1.0;
        if (charSequence == null) {
            return 0.0f;
        }
        if (intValue == 0x20FFFFFF) {
            intValue = 0xFFFFFF;
        }
        if ((intValue & 0xFC000000) == 0) {
            intValue |= 0xFF000000;
        }
        if (flag) {
            intValue = (intValue & 0xFCFCFC) >> 2 | intValue & 0xFF000000;
        }

        GlyphMetrics[] effort$theArray = this.to;
        float floatValue = (float) (intValue >> 24 & 255) / 255.0F;

        d *= 2.0D;
        doubleValue = (doubleValue - 3.0D) * 2.0D;
        GL11.glPushMatrix();
        GlStateManager.func_179139_a(0.5D, 0.5D, 0.5D);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GL11.glColor4f((float)(intValue >> 16 & 255) / 255.0F, (float)(intValue >> 8 & 255) / 255.0F, (float)(intValue & 255) / 255.0F, floatValue);
        GlStateManager.func_179131_c((float)(intValue >> 16 & 255) / 255.0F, (float)(intValue >> 8 & 255) / 255.0F, (float)(intValue & 255) / 255.0F, floatValue);
        GlStateManager.func_179098_w();

        GlStateManager.func_179144_i(this.he.func_110552_b());

        GL11.glBindTexture(3553, this.he.func_110552_b());
        GL11.glTexParameterf(3553, 10240, 9729.0F);
        boolean flag2 = false;
        boolean flag3 = false;
        boolean flag4 = false;
        boolean flag5 = false;
        int intValue2 = 0;
        int intValue3 = charSequence.length();
        while (true) {
            if (intValue2 >= intValue3) {
                GL11.glTexParameterf(3553, 10240, 9728.0F);
                GL11.glHint(3155, 4352);
                GL11.glPopMatrix();
                return (float) d / 2.0f;
            }
            char c = charSequence.charAt(intValue2);
            if (c == '§' && intValue2 + 1 < intValue3) {
                int index = "0123456789abcdefklmnor".indexOf(charSequence.charAt(intValue2 + 1));
                if (index < 16) {
                    flag5 = false;
                    flag4 = false;
                    flag2 = false;
                    flag3 = false;

                    GlStateManager.func_179144_i(this.he.func_110552_b());

                    effort$theArray = this.to;
                    if (index < 0) {
                        index = 15;
                    }
                    if (flag) {
                        index += 16;
                    }
                    int intValue4 = the[index];
                    GlStateManager.func_179131_c((float)(intValue4 >> 16 & 255) / 255.0F, (float)(intValue4 >> 8 & 255) / 255.0F, (float)(intValue4 & 255) / 255.0F, 255.0F);
                } else if (index == 17) {
                    flag5 = true;
                    if (!flag4) {
                        GlStateManager.func_179144_i(this.with.func_110552_b());

                        effort$theArray = this.have;
                    } else {
                        GlStateManager.func_179144_i(this.recoveredField_011fa7f971d2.func_110552_b());

                        effort$theArray = this.I;
                    }
                } else if (index == 18) {
                    flag3 = true;
                } else if (index == 19) {
                    flag2 = true;
                } else if (index == 20) {
                    flag4 = true;
                    if (!flag5) {
                        GlStateManager.func_179144_i(this.on.func_110552_b());

                        effort$theArray = this.it;
                    } else {
                        GlStateManager.func_179144_i(this.recoveredField_011fa7f971d2.func_110552_b());

                        effort$theArray = this.I;
                    }
                } else if (index == 21) {
                    flag5 = false;
                    flag4 = false;
                    flag2 = false;
                    flag3 = false;
                    GlStateManager.func_179131_c((float)(intValue >> 16 & 255) / 255.0F, (float)(intValue >> 8 & 255) / 255.0F, (float)(intValue & 255) / 255.0F, 255.0F);

                    GlStateManager.func_179144_i(this.he.func_110552_b());

                    effort$theArray = this.to;
                }
                ++intValue2;
            } else if (c < effort$theArray.length) {
                GL11.glBegin(4);
                GameFontRenderer.the(effort$theArray, c, (float) d, (float) doubleValue);
                GL11.glEnd();
                if (flag3) {
                    GameFontRenderer.the(
                            d,
                            doubleValue
                                    + (double) ((float) GlyphMetrics.be(effort$theArray[c]) / 2.0f),
                            d + (double) GlyphMetrics.the(effort$theArray[c]) - 8.0D,
                            doubleValue
                                    + (double) ((float) GlyphMetrics.be(effort$theArray[c]) / 2.0f),
                            1.0f);
                }
                if (flag2) {
                    GameFontRenderer.the(
                            d,
                            doubleValue + (double) GlyphMetrics.be(effort$theArray[c]) - 2.0D,
                            d + (double) GlyphMetrics.the(effort$theArray[c]) - 8.0D,
                            doubleValue + (double) GlyphMetrics.be(effort$theArray[c]) - 2.0D,
                            1.0f);
                }
                d += (double) (GlyphMetrics.the(effort$theArray[c]) - (c == ' ' ? 8 : 9));
            }
            ++intValue2;
        }
    }

    @Override
    public String the(CharSequence text, int intValue, boolean flag) {
        StringBuilder result = new StringBuilder();
        float width = 0.0F;
        int index = flag ? text.length() - 1 : 0;
        int direction = flag ? -1 : 1;
        boolean formattingCode = false;
        boolean bold = false;
        while (index >= 0 && index < text.length() && width < intValue) {
            char character = text.charAt(index);
            float characterWidth = this.the(String.valueOf(character));
            if (formattingCode) {
                formattingCode = false;
                if (character == 'l' || character == 'L') {
                    bold = true;
                } else if (character == 'r' || character == 'R') {
                    bold = false;
                }
            } else if (characterWidth < 0) {
                formattingCode = true;
            } else {
                width += characterWidth;
                if (bold) {
                    width++;
                }
            }
            if (!(width - intValue <= 0)) {
                break;
            }
            if (flag) {
                result.insert(0, character);
            } else {
                result.append(character);
            }
            index += direction;
        }
        return result.toString();
    }

    @Override
    public int the(CharSequence text) {
        if (text == null) {
            return 0;
        }

        int intValue = 0;
        GlyphMetrics[] have = this.to;
        boolean flag = false;
        boolean flag2 = false;
        int intValue2 = 0;

        for (int intValue3 = text.length(); intValue2 < intValue3; intValue2++) {
            char index = text.charAt(intValue2);

            if (index == 167 && intValue2 + 1 < intValue3) {
                int intValue4 = "0123456789abcdefklmnor".indexOf(text.charAt(intValue2 + 1));

                if (intValue4 < 16) {
                    flag = false;
                    flag2 = false;
                } else {
                    if (intValue4 == 17) {
                        flag = true;

                        if (!flag2) {
                            have = this.have;
                        } else {
                            have = this.I;
                        }
                    } else {
                        if (intValue4 == 20) {
                            flag2 = true;

                            if (flag) {
                                have = this.I;
                            } else {
                                have = this.it;
                            }
                        } else {
                            if (intValue4 == 21) {
                                flag = false;
                                flag2 = false;
                                have = this.to;
                            }
                        }
                    }
                }

                intValue2++;
            } else if (index < have.length) {
                int intValue5 = GlyphMetrics.the(have[index]);

                byte byteValue;
                if (index == ' ') {

                    byteValue = 8;
                } else {
                    byteValue = 9;
                }

                intValue += intValue5 - byteValue;
            }
        }

        return intValue / 2;
    }

    @Override
    public float the(char c) {
        return (GlyphMetrics.the(this.to[c]) - 8) / 2;
    }

    public GlyphMetrics[] a() {
        return this.to;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    private static int[] to() {
        int[] nArray = new int[32];
        for (int index = 0; index < nArray.length; ++index) {
            int intValue = (index >> 3 & 1) * 85;
            int intValue2 = (index >> 2 & 1) * 170 + intValue;
            int intValue3 = (index >> 1 & 1) * 170 + intValue;
            int intValue4 = (index & 1) * 170 + intValue;
            if (index == 6) {
                intValue2 += 85;
            }
            if (index >= 16) {
                intValue2 >>= 2;
                intValue3 >>= 2;
                intValue4 >>= 2;
            }
            nArray[index] = (intValue2 & 0xFF) << 16 | (intValue3 & 0xFF) << 8 | intValue4 & 0xFF;
        }
        return nArray;
    }

    private static void the(GlyphMetrics[] effort$theArray, char c, float f, float floatValue) {
        GameFontRenderer.the(
                f,
                floatValue,
                GlyphMetrics.the(effort$theArray[c]),
                GlyphMetrics.be(effort$theArray[c]),
                GlyphMetrics.and(effort$theArray[c]),
                GlyphMetrics.of(effort$theArray[c]),
                GlyphMetrics.the(effort$theArray[c]),
                GlyphMetrics.be(effort$theArray[c]));
    }

    private static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            float floatValue5,
            float floatValue6,
            float floatValue7) {
        float floatValue8 = floatValue4 / 512.0F;
        float floatValue9 = floatValue5 / 512.0F;
        float floatValue10 = floatValue6 / 512.0F;
        float floatValue11 = floatValue7 / 512.0F;
        GL11.glTexCoord2f(floatValue8 + floatValue10, floatValue9);
        GL11.glVertex2d(f + floatValue2, floatValue);
        GL11.glTexCoord2f(floatValue8, floatValue9);
        GL11.glVertex2d(f, floatValue);
        GL11.glTexCoord2f(floatValue8, floatValue9 + floatValue11);
        GL11.glVertex2d(f, floatValue + floatValue3);
        GL11.glTexCoord2f(floatValue8, floatValue9 + floatValue11);
        GL11.glVertex2d(f, floatValue + floatValue3);
        GL11.glTexCoord2f(floatValue8 + floatValue10, floatValue9 + floatValue11);
        GL11.glVertex2d(f + floatValue2, floatValue + floatValue3);
        GL11.glTexCoord2f(floatValue8 + floatValue10, floatValue9);
        GL11.glVertex2d(f + floatValue2, floatValue);
    }

    private static void the(
            double d, double doubleValue, double doubleValue2, double doubleValue3, float f) {
        GL11.glDisable(3553);
        GL11.glLineWidth(f);
        GL11.glBegin(1);
        GL11.glVertex2d(d, doubleValue);
        GL11.glVertex2d(doubleValue2, doubleValue3);
        GL11.glEnd();
        GL11.glEnable(3553);
    }

    @Override
    public String the() {
        return this.that.getFamily();
    }

    @Override
    public int be() {
        return (this.say - 8) / 2;
    }

    @Override
    public boolean and() {
        return this.recoveredField_508ce83bc2be;
    }

    @Override
    public boolean of() {
        return this.you;
    }

    static {
        be = "0123456789abcdefklmnor";
        in = 0.0f;
        a = 512.0F;
        of = (short) 256;
        and = (char) 167;
        the = GameFontRenderer.to();
    }
}
