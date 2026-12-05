package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.border.IWorldBorder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.border.WorldBorder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WorldBorderImpl implements IWorldBorder {
    @NotNull private final WorldBorder wrapped;

    @Override
    public boolean contains(@NotNull WBlockPos blockPos) {
        Intrinsics.checkParameterIsNotNull(blockPos, "");

        return this.wrapped.func_177746_a(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof WorldBorderImpl && Intrinsics.areEqual(((WorldBorderImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final WorldBorder getWrapped() {
        return this.wrapped;
    }

    public WorldBorderImpl(@NotNull WorldBorder wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
