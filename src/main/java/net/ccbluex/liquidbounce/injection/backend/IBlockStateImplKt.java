package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.minecraft.block.state.IBlockState;
import org.jetbrains.annotations.NotNull;

public final class IBlockStateImplKt {
    @NotNull
    public static final IBlockState unwrap(@NotNull IIBlockState $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((IBlockStateImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IIBlockState wrap(@NotNull IBlockState $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new IBlockStateImpl($this$wrap);
    }
}
