package net.ccbluex.liquidbounce.api.minecraft.client.gui;

import net.ccbluex.liquidbounce.ui.font.LegacyFontRenderer;
import org.jetbrains.annotations.NotNull;

public interface IFontRenderer {
    public int getFontHeight();

    public int getCharWidth(char character);

    public int getStringWidth(@NotNull String text);

    public int drawString(@NotNull String text, int intValue, int intValue2, int intValue3);

    public int drawString(
            @NotNull String text, float floatValue, float floatValue2, int intValue, boolean flag);

    public int drawCenteredString(
            @NotNull String text, float floatValue, float floatValue2, int intValue);

    public int drawCenteredString(
            @NotNull String text, float floatValue, float floatValue2, int intValue, boolean flag);

    public int drawCenteredStringWithShadow(
            @NotNull String text, float floatValue, float floatValue2, int intValue);

    public int drawStringWithShadow(
            @NotNull String text, int intValue, int intValue2, int intValue3);

    public int drawStringWithShadow(
            @NotNull String text, float floatValue, float floatValue2, int intValue);

    public boolean isGameFontRenderer();

    @NotNull
    public LegacyFontRenderer getGameFontRenderer();

    public int drawString(@NotNull String text, float floatValue, float floatValue2, int intValue);

    public static final class DefaultImpls {
        public static int getCharWidth(IFontRenderer $this, char character) {
            return $this.getStringWidth(String.valueOf(character));
        }
    }
}
