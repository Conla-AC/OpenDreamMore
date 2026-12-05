package net.ccbluex.liquidbounce.api.minecraft.util;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IMovingObjectPosition {
    @Nullable
    public IEntity getEntityHit();

    @Nullable
    public WBlockPos getBlockPos();

    @Nullable
    public IEnumFacing getSideHit();

    @NotNull
    public WVec3 getHitVec();

    @NotNull
    public WMovingObjectType getTypeOfHit();

    public enum WMovingObjectType {
        MISS,
        ENTITY,
        BLOCK
    }
}
