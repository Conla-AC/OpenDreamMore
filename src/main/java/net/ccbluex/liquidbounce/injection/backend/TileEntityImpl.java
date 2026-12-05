package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TileEntityImpl implements ITileEntity {
    @NotNull private final TileEntity wrapped;

    @Override
    @NotNull
    public WBlockPos getPos() {
        BlockPos blockPos = this.wrapped.func_174877_v();
        Intrinsics.checkExpressionValueIsNotNull(blockPos, "");

        return new WBlockPos(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof TileEntityImpl && Intrinsics.areEqual(((TileEntityImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final TileEntity getWrapped() {
        return this.wrapped;
    }

    public TileEntityImpl(@NotNull TileEntity wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
