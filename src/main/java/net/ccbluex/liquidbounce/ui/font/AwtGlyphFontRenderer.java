package net.ccbluex.liquidbounce.ui.font;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomFont;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@SideOnly(value = Side.CLIENT)
public final class AwtGlyphFontRenderer extends MinecraftInstance {
    private int be;
    private final GlyphBitmapBounds[] and;
    private final HashMap<String, CachedFont> of;
    private int a;
    private int in;
    private int to;
    @NotNull private final Font have;
    private static boolean it;
    @NotNull private static final ArrayList<AwtGlyphFontRenderer> I;
    private static int that;
    private static final int recoveredField_923ee38c2e1c;
    private static final int you;
    public static final AwtGlyphFontRendererCompanion the;

    private final void in() {
        long l = System.currentTimeMillis();

        Map map = this.of;

        Map map2 = map;
        Map map3 = new LinkedHashMap();

        Iterator iterator2 = map2.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry;

            if (l - ((CachedFont) (entry = (Map.Entry) iterator2.next()).getValue()).be() <= 30000L)
                continue;
            map3.put(entry.getKey(), entry.getValue());
        }
        map = map3;

        map2 = map;

        Iterator iterator3 = map2.entrySet().iterator();
        while (iterator3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) iterator3.next();

            GL11.glDeleteLists(((CachedFont) entry2.getValue()).the(), 1);

            ((CachedFont) entry2.getValue()).setDeleted(true);

            this.of.remove(entry2.getKey());
        }
        return;
    }

    public final int the() {
        return (this.be - 8) / 2;
    }

    public final void drawText(
            @NotNull String text, double doubleValue, double doubleValue2, int intValue) {
        Intrinsics.checkParameterIsNotNull(text, "");

        double doubleValue3 = 1 / 0.5D;
        GL11.glPushMatrix();
        GL11.glScaled(0.5D, 0.5D, 0.5D);
        GL11.glTranslated(doubleValue * 2.0F, doubleValue2 * 2.0D - 2.0D, 0.0);
        MinecraftInstance.classProvider.getGlStateManager().bindTexture(this.a);
        int intValue2 = intValue >> 16;

        float floatValue = intValue2 & 0xFF;

        float floatValue2 = floatValue / 255.0F;
        int intValue3;

        intValue2 = intValue >> 8;

        float floatValue3 = intValue2 & 0xFF;

        float floatValue4 = floatValue3 / 255.0F;

        float floatValue5 = intValue & 0xFF;

        float floatValue6 = floatValue5 / 255.0F;
        intValue2 = intValue >> 24;

        float floatValue7 = intValue2 & 0xFF;

        float floatValue8 = floatValue7 / 255.0F;
        GL11.glColor4f(floatValue2, floatValue4, floatValue6, floatValue8);
        double doubleValue4 = 0.0;
        CachedFont cachedFont = this.of.get(text);
        if (cachedFont != null) {
            GL11.glCallList(cachedFont.the());

            cachedFont.setLastUsage(System.currentTimeMillis());
            GL11.glPopMatrix();
        } else {
            int intValue4 = -1;
            if (it) {
                intValue4 = GL11.glGenLists(1);

                GL11.glNewList(intValue4, 4865);
            }

            GL11.glBegin(7);

            char[] characterArray = text.toCharArray();
            Intrinsics.checkExpressionValueIsNotNull(characterArray, "");

            int length = characterArray.length;

            for (int index = 0; index < length; index++) {
                char index2 = characterArray[index];
                if (index2 >= this.and.length) {
                    GL11.glEnd();
                    GL11.glScaled(doubleValue3, doubleValue3, doubleValue3);
                    MinecraftInstance.mc.getFontRendererObj().drawString(String.valueOf(index2), (float) doubleValue4 * (float) 0.5D + 1, 2.0F, intValue, false);
                    doubleValue4 += MinecraftInstance.mc.getFontRendererObj().getStringWidth(String.valueOf(index2)) * doubleValue3;
                    GL11.glScaled(0.5D, 0.5D, 0.5D);
                    MinecraftInstance.classProvider.getGlStateManager().bindTexture(this.a);
                    GL11.glColor4f(floatValue2, floatValue4, floatValue6, floatValue8);

                    GL11.glBegin(7);
                } else {
                    GlyphBitmapBounds former$the = this.and[index2];
                    if (this.and[index2] != null) {
                        this.the(former$the, (float) doubleValue4, 0.0F);
                        intValue3 = former$the.and();

                        Number number = (Number) CustomFont.and.get();
                        doubleValue4 += intValue3 - number.intValue();
                    }
                }
            }

            GL11.glEnd();
            if (it) {
                Map entries = this.of;
                long longValue = System.currentTimeMillis();

                entries.put(text, new CachedFont(intValue4, longValue, false, 4, null));
                GL11.glEndList();
            }

            GL11.glPopMatrix();
        }
    }

    private final void the(GlyphBitmapBounds former$the, float f, float floatValue) {
        float floatValue2 = former$the.and();

        float floatValue3 = former$the.of();

        float floatValue4 = former$the.the();

        float floatValue5 = former$the.be();

        float floatValue6 = floatValue4 / (float) this.in;

        float floatValue7 = floatValue5 / (float) this.to;

        float floatValue8 = floatValue2 / (float) this.in;

        float floatValue9 = floatValue3 / (float) this.to;
        GL11.glTexCoord2f(floatValue6, floatValue7);
        GL11.glVertex2f(f, floatValue);
        GL11.glTexCoord2f(floatValue6, floatValue7 + floatValue9);
        GL11.glVertex2f(f, floatValue + floatValue3);
        GL11.glTexCoord2f(floatValue6 + floatValue8, floatValue7 + floatValue9);
        GL11.glVertex2f(f + floatValue2, floatValue + floatValue3);
        GL11.glTexCoord2f(floatValue6 + floatValue8, floatValue7);
        GL11.glVertex2f(f + floatValue2, floatValue);
    }

    private final void the(final int n, final int intValue) {
        final BufferedImage[] images = new BufferedImage[intValue];
        int rowHeight = 0;
        int x = 0;
        int y = 0;
        int index = n;

        for (; (index < intValue); ++index) {
            final BufferedImage glyphImage = this.rasterizeGlyph((char) (index & 0xFFFF));
            final GlyphBitmapBounds glyph = new GlyphBitmapBounds(x, y, glyphImage.getWidth(), glyphImage.getHeight());
            if (glyph.of() > this.be) {
                this.be = glyph.of();
            }
            if (glyph.of() > rowHeight) {
                rowHeight = glyph.of();
            }
            this.and[index] = glyph;
            images[index] = glyphImage;
            x += glyph.and();
            if (x > 2048) {
                if (x > this.in) {
                    this.in = x;
                }
                x = 0;
                y += rowHeight;
                rowHeight = 0;
            }
        }
        this.to = y + rowHeight;
        final BufferedImage atlas = new BufferedImage(this.in, this.to, 2);
        final Graphics graphics = atlas.getGraphics();
        if (graphics == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.awt.Graphics2D");
        }
        final Graphics2D graphics2D = (Graphics2D) graphics;
        graphics2D.setFont(this.have);
        graphics2D.setColor(new Color(255, 255, 255, 0));
        graphics2D.fillRect(0, 0, this.in, this.to);
        graphics2D.setColor(Color.white);
        for (int i = n; i < intValue; ++i) {
            if (images[i] != null && this.and[i] != null) {
                final Image glyphImage = images[i];
                final GlyphBitmapBounds glyph = this.and[i];
                if (glyph == null) {
                    Intrinsics.throwNpe();
                }
                final int drawX = glyph.the();
                final GlyphBitmapBounds glyph2 = this.and[i];
                if (glyph2 == null) {
                    Intrinsics.throwNpe();
                }
                graphics2D.drawImage(glyphImage, drawX, glyph2.be(), null);
            }
        }
        this.a = TextureUtil.func_110989_a(TextureUtil.func_110996_a(), atlas, true, true);
    }

    private final BufferedImage rasterizeGlyph(char c) {
        BufferedImage bufferedImage;

        Graphics graphics = ((Image) new BufferedImage(1, 1, 2)).getGraphics();
        if (graphics == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.awt.Graphics2D");
        }
        Graphics2D graphics2D = (Graphics2D) graphics;
        Object value = RenderingHints.VALUE_TEXT_ANTIALIAS_ON;

        graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, value);

        Font font = this.have;

        ((Graphics) graphics2D).setFont(font);

        FontMetrics fontMetrics = ((Graphics) graphics2D).getFontMetrics();

        int intValue = fontMetrics.charWidth(c) + 8;
        if (intValue <= 0) {
            intValue = 7;
        }

        Intrinsics.checkExpressionValueIsNotNull(fontMetrics, "");

        int size = fontMetrics.getHeight() + 3;
        if (size <= 0) {
            size = this.have.getSize();
        }

        Graphics graphics2 = ((Image)(bufferedImage = new BufferedImage(intValue, size, 2))).getGraphics();
        if (graphics2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.awt.Graphics2D");
        }
        Graphics2D graphics2D5 = (Graphics2D) graphics2;
        Object value2 = RenderingHints.VALUE_TEXT_ANTIALIAS_ON;

        graphics2D5.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, value2);

        Font font3 = this.have;

        ((Graphics) graphics2D5).setFont(font3);
        Color color = Color.WHITE;

        ((Graphics) graphics2D5).setColor(color);

        int intValue2 = 1 + fontMetrics.getAscent();

        String text = String.valueOf(c);

        ((Graphics) graphics2D5).drawString(text, 3, intValue2);
        return bufferedImage;
    }

    public final int the(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        int intValue = 0;

        char[] characterArray = text.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(characterArray, "");

        int length = characterArray.length;

        for (int index = 0; index < length; index++) {
            char character = characterArray[index];
            int index2;
            if (character < this.and.length) {
                index2 = character;
            } else {
                index2 = 3;
            }

            GlyphBitmapBounds glyphBitmapBounds = this.and[index2];
            if (this.and[index2] != null) {
                index2 = glyphBitmapBounds.and();

                Number number = (Number) CustomFont.and.get();
                intValue += index2 - number.intValue();
            }
        }

        return intValue / 2;
    }

    @NotNull
    public final Font be() {
        return this.have;
    }

    public AwtGlyphFontRenderer(@NotNull Font font, int intValue, int intValue2) {
        Intrinsics.checkParameterIsNotNull(font, "");
        this.have = font;
        this.be = -1;
        this.and = new GlyphBitmapBounds[intValue2];
        this.of = new HashMap();
        this.the(intValue, intValue2);
        I.add(this);
    }

    public AwtGlyphFontRenderer(
            Font font,
            int intValue,
            int intValue2,
            int intValue3,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(font, (intValue3 & 2) != 0 ? 0 : intValue, (intValue3 & 4) != 0 ? 255 : intValue2);
    }

    static {
        you = 30000;
        recoveredField_923ee38c2e1c = 600;
        the = new AwtGlyphFontRendererCompanion(null);
        I = new ArrayList();
    }

    public static final boolean and() {
        return it;
    }

    public static final void the(boolean flag) {
        it = flag;
    }

    public static final ArrayList of() {
        return I;
    }

    public static final int a() {
        return that;
    }

    public static final void the(int intValue) {
        that = intValue;
    }

    public static final void the(AwtGlyphFontRenderer former2) {
        former2.in();
    }
}
