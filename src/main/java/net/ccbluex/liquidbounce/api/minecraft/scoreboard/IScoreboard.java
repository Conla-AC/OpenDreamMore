package net.ccbluex.liquidbounce.api.minecraft.scoreboard;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IScoreboard {
    @Nullable
    public ITeam getPlayersTeam(@Nullable String text);

    @Nullable
    public IScoreObjective getObjectiveInDisplaySlot(int intValue);

    @NotNull
    public Collection<IScore> getSortedScores(@NotNull IScoreObjective scoreObjective);
}
