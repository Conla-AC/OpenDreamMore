package net.ccbluex.liquidbounce.injection.backend;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IChunk;
import net.ccbluex.liquidbounce.api.util.WrappedMutableList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ChunkImpl implements IChunk {
    @NotNull private final Chunk wrapped;

    @Override
    public int getX() {
        return this.wrapped.field_76635_g;
    }

    @Override
    public int getZ() {
        return this.wrapped.field_76647_h;
    }

    @Override
    public void getEntitiesWithinAABBForEntity(
            @NotNull IEntityPlayerSP iEntityPlayerSP,
            @NotNull IAxisAlignedBB iAxisAlignedBB,
            @NotNull List<IEntity> list,
            @Nullable Void void_) {
        Intrinsics.checkParameterIsNotNull(iEntityPlayerSP, "");
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");
        Intrinsics.checkParameterIsNotNull(list, "");
        Object value = iEntityPlayerSP;
        Chunk chunk = this.wrapped;

        Entity entity = (EntityPlayerSP) ((EntityPlayerSPImpl) value).getWrapped();
        value = iAxisAlignedBB;
        entity = entity;

        chunk.func_177414_a(
                entity,
                ((AxisAlignedBBImpl) value).getWrapped(),
                new WrappedMutableList(list, ChunkImpl$getEntitiesWithinAABBForEntity$1.INSTANCE, ChunkImpl$getEntitiesWithinAABBForEntity$2.INSTANCE),
                null);
    }

    @Override
    public int getHeightValue(int x, int z) {
        return this.wrapped.func_76611_b(x, z);
    }

    @NotNull
    @Override
    public IIBlockState getBlockState(@NotNull WBlockPos blockPos) {
        Intrinsics.checkParameterIsNotNull(blockPos, "");

        IBlockState blockState = this.wrapped.func_177435_g(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
        Intrinsics.checkExpressionValueIsNotNull(blockState, "");

        return new IBlockStateImpl(blockState);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ChunkImpl && Intrinsics.areEqual(((ChunkImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Chunk getWrapped() {
        return this.wrapped;
    }

    public ChunkImpl(@NotNull Chunk wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
