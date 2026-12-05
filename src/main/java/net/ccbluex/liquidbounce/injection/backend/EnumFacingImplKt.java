package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

public final class EnumFacingImplKt {
    @NotNull
    public static final EnumFacing unwrap(@NotNull IEnumFacing $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((EnumFacingImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEnumFacing wrap(@NotNull EnumFacing $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new EnumFacingImpl($this$wrap);
    }
}
