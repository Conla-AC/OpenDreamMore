package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreboard;
import net.minecraft.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

public final class ScoreboardImplKt {
    @NotNull
    public static final Scoreboard unwrap(@NotNull IScoreboard $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ScoreboardImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IScoreboard wrap(@NotNull Scoreboard $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ScoreboardImpl($this$wrap);
    }
}
