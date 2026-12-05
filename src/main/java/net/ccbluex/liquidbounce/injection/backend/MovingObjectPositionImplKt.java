package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.minecraft.util.math.RayTraceResult;
import org.jetbrains.annotations.NotNull;

public final class MovingObjectPositionImplKt {
    @NotNull
    public static final RayTraceResult unwrap(@NotNull IMovingObjectPosition $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((MovingObjectPositionImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IMovingObjectPosition wrap(@NotNull RayTraceResult $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new MovingObjectPositionImpl($this$wrap);
    }
}
