package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IBlockStateImpl implements IIBlockState {
    @NotNull private final IBlockState wrapped;

    @Override
    @NotNull
    public IBlock getBlock() {
        Block block = this.wrapped.func_177230_c();
        Intrinsics.checkExpressionValueIsNotNull(block, "");
        return new BlockImpl(block);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof IBlockStateImpl && Intrinsics.areEqual(((IBlockStateImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final IBlockState getWrapped() {
        return this.wrapped;
    }

    public IBlockStateImpl(@NotNull IBlockState wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
