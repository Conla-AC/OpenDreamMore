package net.ccbluex.liquidbounce.ui.font;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.injection.backend.ClassProviderImpl;
import net.ccbluex.liquidbounce.utils.render.ArgbUtils;
import net.ccbluex.liquidbounce.utils.render.GlStateUtils;
import net.ccbluex.liquidbounce.utils.text.StringSanitizer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;

public final class AtlasFontRenderer {
    private static final Map<Integer, Font> and;
    private static final int[] of;
    private static final int a;
    public static boolean the;
    private final AtlasGlyph[] in;
    private final Font to;
    private final Font have;
    private final int it;
    private final int I;
    private final boolean that;
    public int be;

    public AtlasFontRenderer(Font font, boolean flag) {
        this.in = new AtlasGlyph[65536];
        this.to = font;

        this.be = font.getSize();

        this.it = font.getSize() + 4;

        this.I = font.getSize() / 2;
        this.that = flag;
        this.have = this.a();
    }

    private static void the(Graphics2D graphics2D, boolean flag) {
        Object value = RenderingHints.VALUE_ANTIALIAS_OFF;

        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, value);
        if (!flag) {
            Object value2 = RenderingHints.VALUE_TEXT_ANTIALIAS_OFF;

            graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, value2);
        } else {
            Object value3 = RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB;

            graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, value3);
        }
        Object value4 = RenderingHints.VALUE_FRACTIONALMETRICS_ON;

        graphics2D.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, value4);
    }

    private static void the(
            double d, double doubleValue, double doubleValue2, double doubleValue3) {
        double doubleValue4;
        if (d < doubleValue2) {
            doubleValue4 = d;
            d = doubleValue2;
            doubleValue2 = doubleValue4;
        }
        if (doubleValue < doubleValue3) {
            doubleValue4 = doubleValue;
            doubleValue = doubleValue3;
            doubleValue3 = doubleValue4;
        }
        Tessellator tessellator = Tessellator.func_178181_a();
        IWorldRenderer iWorldRenderer = ClassProviderImpl.INSTANCE.getTessellatorInstance().getWorldRenderer();
        if (GL11.glIsEnabled(3553)) {
            GlStateManager.func_179090_x();
        }
        iWorldRenderer.begin(7, ClassProviderImpl.INSTANCE.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
        iWorldRenderer.pos(d, doubleValue3, 0.0).endVertex();
        iWorldRenderer.pos(doubleValue2, doubleValue3, 0.0).endVertex();
        iWorldRenderer.pos(doubleValue2, doubleValue, 0.0).endVertex();
        iWorldRenderer.pos(d, doubleValue, 0.0).endVertex();
        tessellator.func_78381_a();
        if (GL11.glIsEnabled(3553)) {
            return;
        }
        GlStateManager.func_179098_w();
    }

    public float the(AtlasFontRenderer strong2, String text) {
        return strong2.the(text);
    }

    public Font the() {
        return this.to;
    }

    public float the(String text, AtlasFontRenderer strong2) {
        return strong2.the(text);
    }

    public AtlasFontRenderer be() {
        return this;
    }

    public void the(
            AtlasFontRenderer strong2, String text, float f, float floatValue, int intValue) {
        strong2.of(text, f, floatValue, intValue);
    }

    public void the(
            AtlasFontRenderer strong2, String text, int intValue, int intValue2, int intValue3) {
        strong2.the(text, intValue, intValue2, intValue3);
    }

    public void the(
            String text, float f, float floatValue, int intValue, AtlasFontRenderer strong2) {
        strong2.of(text, f, floatValue, intValue);
    }

    public void the(String text, float f, float floatValue, int intValue) {
        this.of(text, f, floatValue, intValue);
    }

    public void be(String text, float f, float floatValue, int intValue) {
        this.of(text, f, floatValue, intValue);
    }

    public void be(
            AtlasFontRenderer strong2, String text, float f, float floatValue, int intValue) {
        strong2.of(text, f, floatValue, intValue);
    }

    public void be(
            AtlasFontRenderer strong2, String text, int intValue, int intValue2, int intValue3) {
        strong2.the(text, intValue, intValue2, intValue3);
    }

    public void be(
            String text, float f, float floatValue, int intValue, AtlasFontRenderer strong2) {
        strong2.of(text, f, floatValue, intValue);
    }

    public void the(
            AtlasFontRenderer atlasFontRenderer,
            String text,
            float floatValue,
            float floatValue2,
            int intValue,
            boolean flag) {

        if (!flag) {
            atlasFontRenderer.of(text, floatValue, floatValue2, intValue);

            return;
        }

        atlasFontRenderer.and(text, floatValue, floatValue2, intValue);
    }

    public void and(
            AtlasFontRenderer strong2, String text, int intValue, int intValue2, int intValue3) {
        strong2.the(text, intValue, intValue2, intValue3);
    }

    public void and(
            String text, float f, float floatValue, int intValue, AtlasFontRenderer strong2) {
        strong2.of(text, f, floatValue, intValue);
    }

    private Font a() {
        Font font = and.get(this.be);
        if (font == null) {
            font = new Font("SansSerif", 0, this.be);

            and.put(this.be, font);
        }
        return font;
    }

    public int the(String text) {
        String text2;

        if (text == null || (text2 = text).isEmpty()) {
            return 0;
        }
        int intValue = 0;
        int intValue2 = 0;
        while (true) {
            if (intValue2 >= text.length()) {
                return intValue + 2;
            }
            AtlasGlyph strong$the = this.the(text.charAt(intValue2));
            intValue += strong$the.and;
            intValue2++;
        }
    }

    public int and() {
        return this.be;
    }

    public int of() {
        return this.I;
    }

    public void the(String text, double d, double doubleValue, int intValue) {
        this.be(text, d - (double) this.the(text) / 2.0D, doubleValue, intValue);
    }

    public int and(String text, float f, float floatValue, int intValue) {
        double d = floatValue;
        double doubleValue = f;

        return this.be(text, doubleValue, d, intValue);
    }

    public int be(String text, double d, double doubleValue, int intValue) {
        int intValue2 = a;
        double doubleValue2 = doubleValue + 0.5D;

        this.be(text, d + 0.5D, doubleValue2, intValue2, true);

        return this.be(text, d, doubleValue, intValue, false);
    }

    public void and(String text, double d, double doubleValue, int intValue) {
        int intValue2 = a;
        double doubleValue2 = doubleValue + 0.5D;

        this.a(text, d + 0.5D, doubleValue2, intValue2);

        this.a(text, d, doubleValue, intValue);
    }

    public void of(String text, double d, double doubleValue, int intValue) {
        this.in(text, d - (double) this.the(text) / 2.0D, doubleValue, intValue);
    }

    public void the(String text, double d, double doubleValue, int intValue, boolean flag) {
        this.be(text, d - (double) this.the(text) / 2.0D, doubleValue, intValue, flag);
    }

    public void the(String text, float f, float floatValue, int intValue, boolean flag) {
        double d = floatValue;

        this.be(text, (double) f - (double) this.the(text) / 2.0D, d, intValue, flag);
    }

    public void a(String text, double d, double doubleValue, int intValue) {
        String text2;
        if (text != null && !(text2 = text).isEmpty()) {
            AtlasGlyph strong$the;
            this.in();
            GlStateUtils.and(intValue);
            d = (d - 2.0D) * 2.0D;
            doubleValue = (doubleValue - 1.0) * 2.0D;
            for (int i = 0; i < text.length(); d += (double) strong$the.be, ++i) {
                AtlasGlyph strong$the2 = this.the(text.charAt(i));

                strong$the2.the(d, doubleValue, false);
                strong$the = strong$the2;
            }
            this.to();
        }
    }

    public void in(String text, double d, double doubleValue, int intValue) {
        this.be(text, d, doubleValue, intValue, false);
    }

    public int the(String text, int intValue, int intValue2, int intValue3) {
        return this.the(text, intValue, intValue2, intValue3, false);
    }

    public void of(String text, float f, float floatValue, int intValue) {
        this.be(text, f, floatValue, intValue, false);
    }

    public int the(String text, int intValue, int intValue2, int intValue3, boolean flag) {
        double d = intValue2;
        double doubleValue = intValue;

        return this.be(text, doubleValue, d, intValue3, flag);
    }

    public int be(String text, float f, float floatValue, int intValue, boolean flag) {
        double d = floatValue;
        double doubleValue = f;

        return this.be(text, doubleValue, d, intValue, flag);
    }

    public int be(
            String text, double doubleValue, double doubleValue2, int intValue, boolean flag) {
        GlStateManager.func_179117_G();
        if (text != null && !text.isEmpty()) {
            if (this.to.getSize() == 18) {
                byte byteValue = 18;
                this.be = byteValue;
            }

            String text2 = StringSanitizer.be(text);
            this.in();
            GlStateUtils.and(intValue);
            double doubleValue3 = (doubleValue - 2.0D) * 2.0D;
            double doubleValue4 = (doubleValue2 - 1.0) * 2.0D;
            boolean flag2 = false;
            boolean flag3 = false;
            boolean flag4 = false;
            boolean flag5 = false;

            for (int intValue2 = 0; intValue2 < text2.length(); intValue2++) {
                char character = text2.charAt(intValue2);

                if (character == 167) {
                    if (++intValue2 >= text2.length()) {
                        AtlasGlyph strong$the = this.the('§');
                        this.the(strong$the, doubleValue3, doubleValue4, flag2, flag4, flag5, flag3);
                        doubleValue3 += strong$the.be;
                    }

                    if (!flag) {
                        if (intValue2 < text2.length()) {
                            int index = "0123456789abcdefklmnor".indexOf(text2.charAt(intValue2));
                            switch (index) {
                                case 18:
                                    flag4 = true;
                                    continue;
                                case 19:
                                    flag5 = true;
                                    continue;
                                case 17:
                                    flag2 = true;
                                    continue;
                                case 20:
                                    flag3 = true;
                                    continue;
                                case 21:
                                    break;
                                default:
                                    String text3 = "4c";
                                    int intValue3 = 29;
                                    byte byteValue2 = 4;
                                    intValue3 = 1089903646;
                                    ;;
                                    if (index < 16) {

                                        if (index == -1) {
                                            index = 15;
                                        }

                                        int intValue4 = of[index];
                                        GlStateUtils.be(ArgbUtils.and(intValue4), ArgbUtils.of(intValue4), ArgbUtils.a(intValue4), ArgbUtils.in(intValue));
                                    }
                                    continue;
                            }
                        }

                        flag2 = false;
                        flag3 = false;
                        flag5 = false;
                        flag4 = false;
                        GlStateUtils.and(intValue);
                    }
                } else {
                    AtlasGlyph strong$the2 = this.the(character);
                    this.the(strong$the2, doubleValue3, doubleValue4, flag2, flag4, flag5, flag3);
                    doubleValue3 += strong$the2.be;
                }
            }

            this.to();
            return this.the(text2);
        }

        return 0;
    }

    private void the(
            AtlasGlyph strong$the,
            double d,
            double doubleValue,
            boolean flag,
            boolean flag2,
            boolean flag3,
            boolean flag4) {
        if (flag) {
            strong$the.the(d + 1.0, doubleValue, flag4);
        }

        strong$the.the(d, doubleValue, flag4);
        if (flag2) {
            double doubleValue2 = doubleValue + (double) this.be / 2.0D;

            AtlasFontRenderer.the(d, doubleValue2 - 1.0, d + (double) strong$the.be, doubleValue2 + 1.0);
        }
        if (!flag3) {
            return;
        }

        AtlasFontRenderer.the(d, doubleValue + (double) this.be - 1.0, d + (double) strong$the.be, doubleValue + (double) this.be + 1.0);
    }

    private void in() {
        GlStateUtils.and();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        if (!GL11.glIsEnabled(3553)) {
            GlStateManager.func_179098_w();
        }
        GlStateManager.func_179139_a(0.5D, 0.5D, 0.5D);
    }

    private void to() {
        GlStateManager.func_179084_k();
        GlStateUtils.of();
        GlStateUtils.a();
    }

    public String the(String text, int intValue, boolean flag) {
        StringBuilder textBuilder = new StringBuilder();
        int intValue2 = 0;
        int intValue3 = !flag ? 0 : text.length() - 1;
        int intValue4 = flag ? -1 : 1;
        boolean flag2 = false;
        boolean flag3 = false;
        int intValue5 = intValue3;

        while (intValue5 >= 0) {
            if (intValue5 >= text.length() || intValue2 >= intValue) {
                break;
            }

            char character;

            int intValue6;
            character = text.charAt(intValue5);
            intValue6 = this.the(String.valueOf(character));
            if (((flag2))) {
                flag2 = false;
                if ((character == 'l')) {

                    flag3 = true;

                } else {
                    if ((character == 'L')) {

                        flag3 = true;

                    } else {

                        if (!((character != 'r') && (character != 'R'))) {
                            flag3 = false;
                        }
                    }
                }
            } else {

                if ((intValue6 < 0)) {
                    flag2 = true;
                } else {
                    intValue2 += intValue6;
                    if (flag3) {
                        intValue2++;
                    }
                }
            }

            if (intValue2 > intValue) {
                break;
            }
            if (!flag) {
                textBuilder.append(character);
            } else {
                byte byteValue = 0;
                textBuilder.insert(byteValue, character);
            }

            intValue5 += intValue4;
        }

        return textBuilder.toString();
    }

    private AtlasGlyph the(char c) {
        AtlasGlyph strong$the = this.in[c];
        if (strong$the == null) {
            this.in[c] = strong$the = this.be(c);
        }
        return strong$the;
    }

    private AtlasGlyph be(char c) {
        BufferedImage bufferedImage;

        String text = String.valueOf(c);

        Graphics2D graphics2D = (bufferedImage = new BufferedImage(this.it, this.it, 2)).createGraphics();
        int intValue = 0;

        if (!this.to.canDisplay(c)) {
            AtlasFontRenderer.the(graphics2D, the);

            Font font2 = this.have;

            ((Graphics) graphics2D).setFont(font2);
            intValue = 1;
        } else {
            AtlasFontRenderer.the(graphics2D, this.that);

            Font font3 = this.to;

            ((Graphics) graphics2D).setFont(font3);
        }

        FontMetrics fontMetrics = ((Graphics) graphics2D).getFontMetrics();
        Color color = Color.WHITE;

        ((Graphics) graphics2D).setColor(color);

        int intValue2 = this.be - 1 + intValue;

        ((Graphics) graphics2D).drawString(text, 0, intValue2);

        ((Graphics) graphics2D).dispose();

        Rectangle rectangle = fontMetrics.getStringBounds(text, graphics2D).getBounds();
        return new AtlasGlyph(this, new DynamicTexture(bufferedImage), rectangle.width);
    }

    static int the(AtlasFontRenderer strong2) {
        return strong2.it;
    }

    static {
        and = new HashMap<Integer, Font>();
        of = new int[32];
        a = ArgbUtils.the(0, 0, 0, 50);
        the = true;
        int index = 0;
        for (; (index < of.length); index++) {
            int intValue = (index >> 3 & 1) * 85;
            int intValue2 = (index >> 2 & 1) * 170 + intValue;
            int intValue3 = (index >> 1 & 1) * 170 + intValue;
            int intValue4 = (index & 1) * 170 + intValue;
            if (index == 6) {
                intValue2 += 85;
            }
            if (index >= 16) {
                intValue2 /= 4;
                intValue3 /= 4;
                intValue4 /= 4;
            }
            AtlasFontRenderer.of[index] = (intValue2 & 0xFF) << 16 | (intValue3 & 0xFF) << 8 | intValue4 & 0xFF;
        }
    }
}
