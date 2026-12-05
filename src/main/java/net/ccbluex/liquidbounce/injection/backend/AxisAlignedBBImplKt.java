package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.minecraft.util.math.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

public final class AxisAlignedBBImplKt {
    @NotNull
    public static final AxisAlignedBB unwrap(@NotNull IAxisAlignedBB $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((AxisAlignedBBImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IAxisAlignedBB wrap(@NotNull AxisAlignedBB $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new AxisAlignedBBImpl($this$wrap);
    }
}
