package net.ccbluex.liquidbounce.api.minecraft.scoreboard;

import net.ccbluex.liquidbounce.api.minecraft.util.WEnumChatFormatting;
import org.jetbrains.annotations.NotNull;

public interface ITeam {
    @NotNull
    public WEnumChatFormatting getChatFormat();

    @NotNull
    public String formatString(@NotNull String text);

    public boolean isSameTeam(@NotNull ITeam team);
}
