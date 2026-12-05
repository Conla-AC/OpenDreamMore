package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.minecraft.scoreboard.Team;
import org.jetbrains.annotations.NotNull;

public final class TeamImplKt {
    @NotNull
    public static final Team unwrap(@NotNull ITeam $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((TeamImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ITeam wrap(@NotNull Team $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new TeamImpl($this$wrap);
    }
}
