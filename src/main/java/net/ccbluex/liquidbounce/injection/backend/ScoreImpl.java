package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import net.minecraft.scoreboard.Score;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ScoreImpl implements IScore {
    @NotNull private final Score wrapped;

    @Override
    public int getScorePoints() {
        return this.wrapped.func_96652_c();
    }

    @Override
    @NotNull
    public String getPlayerName() {
        String text = this.wrapped.func_96653_e();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ScoreImpl && Intrinsics.areEqual(((ScoreImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Score getWrapped() {
        return this.wrapped;
    }

    public ScoreImpl(@NotNull Score wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
