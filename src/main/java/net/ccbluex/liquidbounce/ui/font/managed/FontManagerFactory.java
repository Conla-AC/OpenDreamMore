package net.ccbluex.liquidbounce.ui.font.managed;

import net.ccbluex.liquidbounce.ui.client.clickgui.components.ConfigScriptBrowserPanel;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;

public class FontManagerFactory {
    private static FontManagerFactory INSTANCE;
    public FontManager FONT_MANAGER;
    private final ConfigScriptBrowserPanel and;

    public FontManagerFactory() {
        this.FONT_MANAGER = ResourceFontManager.the();
        this.and = new ConfigScriptBrowserPanel();
    }

    public static FontManagerFactory the() {
        try {
            if (FontManagerFactory.INSTANCE == null) {
                FontManagerFactory police2;
                FontManagerFactory.INSTANCE = police2 = new FontManagerFactory();
            }
            return FontManagerFactory.INSTANCE;
        } catch (Throwable throwable) {
            Throwable throwable2 = throwable;
            ClientUtils.getLogger().warn(throwable2);
            throw Throwables.rethrow(throwable2);
        }
    }

    public FontManager be() {
        return this.FONT_MANAGER;
    }

    public ConfigScriptBrowserPanel and() {
        return this.and;
    }
}
