package net.ccbluex.liquidbounce.api.minecraft.scoreboard;

import org.jetbrains.annotations.NotNull;

public interface IScoreObjective {
    @NotNull
    public String getDisplayName();

    @NotNull
    public IScoreboard getScoreboard();
}
