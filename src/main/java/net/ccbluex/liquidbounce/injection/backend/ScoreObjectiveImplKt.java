package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreObjective;
import net.minecraft.scoreboard.ScoreObjective;
import org.jetbrains.annotations.NotNull;

public final class ScoreObjectiveImplKt {
    @NotNull
    public static final ScoreObjective unwrap(@NotNull IScoreObjective $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ScoreObjectiveImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IScoreObjective wrap(@NotNull ScoreObjective $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ScoreObjectiveImpl($this$wrap);
    }
}
