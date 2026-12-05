package net.ccbluex.liquidbounce.ui.font.managed;

import java.awt.Font;

final class CachedFontFamily implements FontFamily {
    private final FontResource FONT_RESOURCE;
    private final Font BASE_FONT;

    private CachedFontFamily(FontResource report2, Font font) {
        this.FONT_RESOURCE = report2;
        this.BASE_FONT = font;
    }

    static FontFamily the(FontResource report2, Font font) {
        return new CachedFontFamily(report2, font);
    }

    @Override
    public FontRenderer the(int intValue) {
        float f = intValue;

        return GameFontRenderer.the(this.BASE_FONT.deriveFont(0, f));
    }

    @Override
    public FontResource the() {
        return this.FONT_RESOURCE;
    }
}
