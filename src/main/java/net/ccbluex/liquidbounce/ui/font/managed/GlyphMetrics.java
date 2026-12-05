package net.ccbluex.liquidbounce.ui.font.managed;

import net.ccbluex.liquidbounce.internal.throwable.FontRendererThrowableCapture;

class GlyphMetrics {
    private int advance;
    private int height;
    private int atlasX;
    private int atlasY;

    private GlyphMetrics() {}

    GlyphMetrics(FontRendererThrowableCapture effort$1) {
        this();
    }

    static int the(GlyphMetrics effort$the, int intValue) {
        effort$the.advance = intValue;
        return intValue;
    }

    static int be(GlyphMetrics effort$the, int intValue) {
        effort$the.height = intValue;
        return intValue;
    }

    static int the(GlyphMetrics effort$the) {
        return effort$the.advance;
    }

    static int be(GlyphMetrics effort$the) {
        return effort$the.height;
    }

    static int and(GlyphMetrics effort$the, int intValue) {
        effort$the.atlasX = intValue;
        return intValue;
    }

    static int of(GlyphMetrics effort$the, int intValue) {
        effort$the.atlasY = intValue;
        return intValue;
    }

    static int and(GlyphMetrics effort$the) {
        return effort$the.atlasX;
    }

    static int of(GlyphMetrics effort$the) {
        return effort$the.atlasY;
    }
}
