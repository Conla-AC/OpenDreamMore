package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.world.border.IWorldBorder;
import net.minecraft.world.border.WorldBorder;
import org.jetbrains.annotations.NotNull;

public final class WorldBorderImplKt {
    @NotNull
    public static final WorldBorder unwrap(@NotNull IWorldBorder $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((WorldBorderImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IWorldBorder wrap(@NotNull WorldBorder $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new WorldBorderImpl($this$wrap);
    }
}
