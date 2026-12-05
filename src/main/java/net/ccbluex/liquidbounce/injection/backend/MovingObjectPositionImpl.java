package net.ccbluex.liquidbounce.injection.backend;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovingObjectPositionImpl implements IMovingObjectPosition {
    @NotNull private final RayTraceResult wrapped;

    @Override
    @Nullable
    public IEntity getEntityHit() {
        IEntity iEntity;
        Entity entity = this.wrapped.field_72308_g;
        if (entity != null) {
            iEntity = new EntityImpl<Entity>(entity);
        } else {
            iEntity = null;
        }
        return iEntity;
    }

    @Override
    @Nullable
    public WBlockPos getBlockPos() {
        WBlockPos blockPos2;
        BlockPos blockPos = this.wrapped.func_178782_a();
        if (blockPos != null) {
            blockPos2 = new WBlockPos(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
        } else {
            blockPos2 = null;
        }
        return blockPos2;
    }

    @Override
    @Nullable
    public IEnumFacing getSideHit() {
        IEnumFacing iEnumFacing;
        EnumFacing enumFacing = this.wrapped.field_178784_b;
        if (enumFacing != null) {
            iEnumFacing = new EnumFacingImpl(enumFacing);
        } else {
            iEnumFacing = null;
        }
        return iEnumFacing;
    }

    @Override
    @NotNull
    public WVec3 getHitVec() {
        Vec3d vec3d = this.wrapped.field_72307_f;
        Intrinsics.checkExpressionValueIsNotNull(vec3d, "");

        return new WVec3(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    @Override
    @NotNull
    public IMovingObjectPosition.WMovingObjectType getTypeOfHit() {
        IMovingObjectPosition.WMovingObjectType wMovingObjectType;
        RayTraceResult.Type type2 = this.wrapped.field_72313_a;
        Intrinsics.checkExpressionValueIsNotNull((Object) type2, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$0[type2.ordinal()]) {
            case 1:
                {
                    wMovingObjectType = IMovingObjectPosition.WMovingObjectType.MISS;
                    break;
                }
            case 2:
                {
                    wMovingObjectType = IMovingObjectPosition.WMovingObjectType.BLOCK;
                    break;
                }
            case 3:
                {
                    wMovingObjectType = IMovingObjectPosition.WMovingObjectType.ENTITY;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wMovingObjectType;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof MovingObjectPositionImpl && Intrinsics.areEqual(((MovingObjectPositionImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final RayTraceResult getWrapped() {
        return this.wrapped;
    }

    public MovingObjectPositionImpl(@NotNull RayTraceResult wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
