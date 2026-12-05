package net.ccbluex.liquidbounce.ui.font.managed;

public final class ResourceFontManager implements FontManager {
    private static final String RESOURCE_PREFIX;
    private final FontFamilyCache FAMILY_CACHE;

    private ResourceFontManager() {
        this.FAMILY_CACHE = new FontFamilyCache(null);
    }

    public static FontManager the() {
        return new ResourceFontManager();
    }

    @Override
    public FontFamily the(FontResource report2) {
        return FontFamilyCache.the(this.FAMILY_CACHE, report2);
    }

    static {
        RESOURCE_PREFIX = "more/font/";
    }
}
