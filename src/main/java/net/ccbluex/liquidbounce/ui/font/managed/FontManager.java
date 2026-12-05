package net.ccbluex.liquidbounce.ui.font.managed;

@FunctionalInterface
public interface FontManager {
    public FontFamily the(FontResource fontResource);

    public default FontRenderer the(FontResource report2, int intValue) {
        return this.the(report2).the(intValue);
    }
}
