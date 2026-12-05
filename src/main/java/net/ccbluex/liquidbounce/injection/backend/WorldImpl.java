package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreboard;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.world.IChunk;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.api.minecraft.world.border.IWorldBorder;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class WorldImpl<T extends World> implements IWorld {
    @NotNull private final T wrapped;

    @Override
    public boolean isRemote() {
        return ((World) this.wrapped).field_72995_K;
    }

    @Override
    @NotNull
    public IScoreboard getScoreboard() {
        Scoreboard scoreboard = ((World) this.wrapped).func_96441_U();
        Intrinsics.checkExpressionValueIsNotNull(scoreboard, "");

        return new ScoreboardImpl(scoreboard);
    }

    @Override
    @NotNull
    public IWorldBorder getWorldBorder() {
        WorldBorder worldBorder = ((World) this.wrapped).func_175723_af();
        Intrinsics.checkExpressionValueIsNotNull(worldBorder, "");

        return new WorldBorderImpl(worldBorder);
    }

    @Override
    @Nullable
    public IEntity getEntityByID(int id) {
        IEntity iEntity;
        Entity entity = ((World) this.wrapped).func_73045_a(id);
        if (entity != null) {
            iEntity = new EntityImpl<Entity>(entity);
        } else {
            iEntity = null;
        }
        return iEntity;
    }

    @Override
    @Nullable
    public IMovingObjectPosition rayTraceBlocks(@NotNull WVec3 start2, @NotNull WVec3 end) {
        IMovingObjectPosition iMovingObjectPosition;
        Intrinsics.checkParameterIsNotNull(start2, "");
        Intrinsics.checkParameterIsNotNull(end, "");

        T t = this.wrapped;

        Vec3d vec3d = new Vec3d(start2.getXCoord(), start2.getYCoord(), start2.getZCoord());

        Vec3d vec3d2 = new Vec3d(end.getXCoord(), end.getYCoord(), end.getZCoord());
        RayTraceResult rayTraceResult = ((World) t).func_72933_a(vec3d, vec3d2);
        if (rayTraceResult != null) {
            iMovingObjectPosition = new MovingObjectPositionImpl(rayTraceResult);
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    @Nullable
    public IMovingObjectPosition rayTraceBlocks(
            @NotNull WVec3 start2, @NotNull WVec3 end, boolean stopOnLiquid) {
        IMovingObjectPosition iMovingObjectPosition;
        Intrinsics.checkParameterIsNotNull(start2, "");
        Intrinsics.checkParameterIsNotNull(end, "");

        T t = this.wrapped;

        Vec3d vec3d = new Vec3d(start2.getXCoord(), start2.getYCoord(), start2.getZCoord());

        Vec3d vec3d2 = new Vec3d(end.getXCoord(), end.getYCoord(), end.getZCoord());
        RayTraceResult rayTraceResult = ((World) t).func_72901_a(vec3d, vec3d2, stopOnLiquid);
        if (rayTraceResult != null) {
            iMovingObjectPosition = new MovingObjectPositionImpl(rayTraceResult);
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    @Nullable
    public IMovingObjectPosition rayTraceBlocks(
            @NotNull WVec3 start2,
            @NotNull WVec3 end,
            boolean stopOnLiquid,
            boolean ignoreBlockWithoutBoundingBox,
            boolean returnLastUncollidableBlock) {
        IMovingObjectPosition iMovingObjectPosition;
        Intrinsics.checkParameterIsNotNull(start2, "");
        Intrinsics.checkParameterIsNotNull(end, "");

        T t = this.wrapped;

        Vec3d vec3d = new Vec3d(start2.getXCoord(), start2.getYCoord(), start2.getZCoord());

        Vec3d vec3d2 = new Vec3d(end.getXCoord(), end.getYCoord(), end.getZCoord());
        RayTraceResult rayTraceResult = ((World) t).func_147447_a(vec3d, vec3d2, stopOnLiquid, ignoreBlockWithoutBoundingBox, returnLastUncollidableBlock);
        if (rayTraceResult != null) {
            iMovingObjectPosition = new MovingObjectPositionImpl(rayTraceResult);
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    @NotNull
    public Collection<IEntity> getEntitiesInAABBexcluding(
            @Nullable IEntity iEntity,
            @NotNull IAxisAlignedBB iAxisAlignedBB,
            @NotNull Function1<? super IEntity, Boolean> function1) {
        Entity entity;
        Entity entity2;

        T t;
        Object value;
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");
        Intrinsics.checkParameterIsNotNull(function1, "");
        T t2 = this.wrapped;

        if (iEntity != null) {
            value = iEntity;
            t = t2;

            Object value2 = value;
            if (value2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.EntityImpl<*>");
            }
            entity2 = (Entity) ((EntityImpl) value2).getWrapped();
            t2 = t;
            entity = entity2;
        } else {
            entity = null;
        }
        value = iAxisAlignedBB;
        entity2 = entity;
        t = t2;

        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl) value).getWrapped();
        Function1 function12 = WorldImpl$getEntitiesInAABBexcluding$3.INSTANCE;
        Function1 function13 = WorldImpl$getEntitiesInAABBexcluding$2.INSTANCE;
        Collection collection = ((World) t).func_175674_a(entity2, axisAlignedBB, new WorldImpl$getEntitiesInAABBexcluding$1(function1));
        return new WrappedCollection(collection, function13, function12);
    }

    @NotNull
    @Override
    public IIBlockState getBlockState(@NotNull WBlockPos blockPos) {
        Intrinsics.checkParameterIsNotNull(blockPos, "");
        World world = this.wrapped;

        IBlockState blockState = world.func_180495_p(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
        Intrinsics.checkExpressionValueIsNotNull(blockState, "");

        return new IBlockStateImpl(blockState);
    }

    @Override
    @NotNull
    public Collection<IEntity> getEntitiesWithinAABBExcludingEntity(
            @Nullable IEntity iEntity, @NotNull IAxisAlignedBB iAxisAlignedBB) {
        Entity entity;
        Entity entity2;

        T t;
        Object value;
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");
        T t2 = this.wrapped;

        if (iEntity != null) {
            value = iEntity;
            t = t2;

            Object value2 = value;
            if (value2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.EntityImpl<*>");
            }
            entity2 = (Entity) ((EntityImpl) value2).getWrapped();
            t2 = t;
            entity = entity2;
        } else {
            entity = null;
        }
        value = iAxisAlignedBB;
        entity2 = entity;
        t = t2;

        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl) value).getWrapped();
        Function1 function1 = WorldImpl$getEntitiesWithinAABBExcludingEntity$2.INSTANCE;
        Function1 function12 = WorldImpl$getEntitiesWithinAABBExcludingEntity$1.INSTANCE;
        Collection collection = ((World) t).func_72839_b(entity2, axisAlignedBB);
        return new WrappedCollection(collection, function12, function1);
    }

    @Override
    @NotNull
    public Collection<IAxisAlignedBB> getCollidingBoundingBoxes(
            @NotNull IEntity iEntity, @NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");
        Object value = iEntity;
        T t = this.wrapped;

        Object t2 = ((EntityImpl) value).getWrapped();
        value = iAxisAlignedBB;

        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl) value).getWrapped();
        Function1 function1 = WorldImpl$getCollidingBoundingBoxes$2.INSTANCE;
        Function1 function12 = WorldImpl$getCollidingBoundingBoxes$1.INSTANCE;
        Collection collection = ((World) t).func_184144_a((Entity) t2, axisAlignedBB);
        return new WrappedCollection(collection, function12, function1);
    }

    @Override
    public boolean checkBlockCollision(@NotNull IAxisAlignedBB aabb) {
        Intrinsics.checkParameterIsNotNull(aabb, "");
        World world = this.wrapped;

        return world.func_72829_c(((AxisAlignedBBImpl) aabb).getWrapped());
    }

    @Override
    @NotNull
    public Collection<IAxisAlignedBB> getCollisionBoxes(@NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");

        Entity entity = null;
        T t = this.wrapped;

        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl) iAxisAlignedBB).getWrapped();
        Function1 function1 = WorldImpl$getCollisionBoxes$2.INSTANCE;
        Function1 function12 = WorldImpl$getCollisionBoxes$1.INSTANCE;
        Collection collection = ((World) t).func_184144_a(entity, axisAlignedBB);
        return new WrappedCollection(collection, function12, function1);
    }

    @Override
    @NotNull
    public IChunk getChunkFromChunkCoords(int x, int z) {
        Chunk chunk = ((World) this.wrapped).func_72964_e(x, z);
        Intrinsics.checkExpressionValueIsNotNull(chunk, "");

        return new ChunkImpl(chunk);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof WorldImpl && Intrinsics.areEqual(((WorldImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final T getWrapped() {
        return this.wrapped;
    }

    public WorldImpl(@NotNull T wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
