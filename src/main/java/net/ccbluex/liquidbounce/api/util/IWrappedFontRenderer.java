package net.ccbluex.liquidbounce.api.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IWrappedFontRenderer {
    public int drawString(@Nullable String text, float floatValue, float floatValue2, int intValue);

    public int drawStringWithShadow(
            @Nullable String text, float floatValue, float floatValue2, int intValue);

    public int drawCenteredString(
            @NotNull String text, float floatValue, float floatValue2, int intValue, boolean flag);

    public int drawCenteredString(
            @NotNull String text, float floatValue, float floatValue2, int intValue);

    public int drawString(
            @Nullable String text, float floatValue, float floatValue2, int intValue, boolean flag);

    public int drawCenteredStringWithShadow(
            @NotNull String text, float floatValue, float floatValue2, int intValue);

    public int getColorCode(char character);

    public int getStringWidth(@Nullable String text);

    public int getCharWidth(char character);
}
