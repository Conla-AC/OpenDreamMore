package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreObjective;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreboard;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ScoreObjectiveImpl implements IScoreObjective {
    @NotNull private final ScoreObjective wrapped;

    @Override
    @NotNull
    public String getDisplayName() {
        String text = this.wrapped.func_96678_d();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    @NotNull
    public IScoreboard getScoreboard() {
        Scoreboard scoreboard = this.wrapped.func_96682_a();
        Intrinsics.checkExpressionValueIsNotNull(scoreboard, "");

        return new ScoreboardImpl(scoreboard);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ScoreObjectiveImpl && Intrinsics.areEqual(((ScoreObjectiveImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final ScoreObjective getWrapped() {
        return this.wrapped;
    }

    public ScoreObjectiveImpl(@NotNull ScoreObjective wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
