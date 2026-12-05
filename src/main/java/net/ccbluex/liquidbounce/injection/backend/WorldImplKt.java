package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

public final class WorldImplKt {
    @NotNull
    public static final World unwrap(@NotNull IWorld $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((WorldImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IWorld wrap(@NotNull World $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new WorldImpl<World>($this$wrap);
    }
}
