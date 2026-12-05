package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreObjective;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreboard;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ScoreboardImpl implements IScoreboard {
    @NotNull private final Scoreboard wrapped;

    @Override
    @Nullable
    public ITeam getPlayersTeam(@Nullable String name) {
        ITeam iTeam;
        ScorePlayerTeam scorePlayerTeam = this.wrapped.func_96509_i(name);
        if (scorePlayerTeam != null) {
            Team $this$wrap$iv = scorePlayerTeam;

            iTeam = new TeamImpl($this$wrap$iv);
        } else {
            iTeam = null;
        }
        return iTeam;
    }

    @Override
    @Nullable
    public IScoreObjective getObjectiveInDisplaySlot(int index) {
        IScoreObjective iScoreObjective;
        ScoreObjective scoreObjective = this.wrapped.func_96539_a(index);
        if (scoreObjective != null) {
            iScoreObjective = new ScoreObjectiveImpl(scoreObjective);
        } else {
            iScoreObjective = null;
        }
        return iScoreObjective;
    }

    @Override
    @NotNull
    public Collection<IScore> getSortedScores(@NotNull IScoreObjective iScoreObjective) {
        Intrinsics.checkParameterIsNotNull(iScoreObjective, "");

        Scoreboard scoreboard = this.wrapped;

        ScoreObjective scoreObjective = ((ScoreObjectiveImpl) iScoreObjective).getWrapped();
        Function1 function1 = ScoreboardImpl$getSortedScores$2.INSTANCE;
        Function1 function12 = ScoreboardImpl$getSortedScores$1.INSTANCE;
        Collection<Score> collection = scoreboard.func_96534_i(scoreObjective);
        return new WrappedCollection(collection, function12, function1);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ScoreboardImpl && Intrinsics.areEqual(((ScoreboardImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Scoreboard getWrapped() {
        return this.wrapped;
    }

    public ScoreboardImpl(@NotNull Scoreboard wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
