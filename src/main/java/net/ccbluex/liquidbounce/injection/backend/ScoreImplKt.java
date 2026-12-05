package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import net.minecraft.scoreboard.Score;
import org.jetbrains.annotations.NotNull;

public final class ScoreImplKt {
    @NotNull
    public static final Score unwrap(@NotNull IScore $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ScoreImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IScore wrap(@NotNull Score $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ScoreImpl($this$wrap);
    }
}
