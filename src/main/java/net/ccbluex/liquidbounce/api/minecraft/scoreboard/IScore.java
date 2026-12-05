package net.ccbluex.liquidbounce.api.minecraft.scoreboard;

import org.jetbrains.annotations.NotNull;

public interface IScore {
    public int getScorePoints();

    @NotNull
    public String getPlayerName();
}
