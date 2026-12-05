package net.ccbluex.liquidbounce.api.minecraft.util;

import org.jetbrains.annotations.NotNull;

public interface IIChatComponent {
    @NotNull
    public String getUnformattedText();

    @NotNull
    public IChatStyle getChatStyle();

    @NotNull
    public String getFormattedText();

    public void appendText(@NotNull String text);

    public void appendSibling(@NotNull IIChatComponent iiChatComponent);
}
