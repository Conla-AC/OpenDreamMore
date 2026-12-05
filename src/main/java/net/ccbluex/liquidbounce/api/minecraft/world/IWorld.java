package net.ccbluex.liquidbounce.api.minecraft.world;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreboard;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.world.border.IWorldBorder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IWorld {
    public boolean isRemote();

    @NotNull
    public IScoreboard getScoreboard();

    @NotNull
    public IWorldBorder getWorldBorder();

    @Nullable
    public IEntity getEntityByID(int intValue);

    @Nullable
    public IMovingObjectPosition rayTraceBlocks(@NotNull WVec3 wVec3, @NotNull WVec3 wVec32);

    @Nullable
    public IMovingObjectPosition rayTraceBlocks(
            @NotNull WVec3 wVec3, @NotNull WVec3 wVec32, boolean flag);

    @Nullable
    public IMovingObjectPosition rayTraceBlocks(
            @NotNull WVec3 wVec3,
            @NotNull WVec3 wVec32,
            boolean flag,
            boolean flag2,
            boolean flag3);

    @NotNull
    public Collection<IEntity> getEntitiesInAABBexcluding(
            @Nullable IEntity entity,
            @NotNull IAxisAlignedBB axisAlignedBB,
            @NotNull Function1<? super IEntity, Boolean> function1);

    @NotNull
    public IIBlockState getBlockState(@NotNull WBlockPos wBlockPos);

    @NotNull
    public Collection<IEntity> getEntitiesWithinAABBExcludingEntity(
            @Nullable IEntity entity, @NotNull IAxisAlignedBB axisAlignedBB);

    @NotNull
    public Collection<IAxisAlignedBB> getCollidingBoundingBoxes(
            @NotNull IEntity entity, @NotNull IAxisAlignedBB axisAlignedBB);

    public boolean checkBlockCollision(@NotNull IAxisAlignedBB axisAlignedBB);

    @NotNull
    public Collection<IAxisAlignedBB> getCollisionBoxes(@NotNull IAxisAlignedBB axisAlignedBB);

    @NotNull
    public IChunk getChunkFromChunkCoords(int intValue, int intValue2);
}
