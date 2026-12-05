package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AxisAlignedBBImpl implements IAxisAlignedBB {
    @NotNull private final AxisAlignedBB wrapped;

    @Override
    @NotNull
    public IAxisAlignedBB addCoord(double x, double y, double z) {
        AxisAlignedBB axisAlignedBB = this.wrapped.func_72321_a(x, y, z);
        Intrinsics.checkExpressionValueIsNotNull(axisAlignedBB, "");

        return new AxisAlignedBBImpl(axisAlignedBB);
    }

    @Override
    @NotNull
    public IAxisAlignedBB expand(double x, double y, double z) {
        AxisAlignedBB axisAlignedBB = this.wrapped.func_72314_b(x, y, z);
        Intrinsics.checkExpressionValueIsNotNull(axisAlignedBB, "");

        return new AxisAlignedBBImpl(axisAlignedBB);
    }

    @Override
    @Nullable
    public IMovingObjectPosition calculateIntercept(@NotNull WVec3 from, @NotNull WVec3 to2) {
        IMovingObjectPosition iMovingObjectPosition;
        Intrinsics.checkParameterIsNotNull(from, "");
        Intrinsics.checkParameterIsNotNull(to2, "");

        RayTraceResult rayTraceResult =
                this.wrapped.func_72327_a(new Vec3d(from.getXCoord(), from.getYCoord(), from.getZCoord()), new Vec3d(to2.getXCoord(), to2.getYCoord(), to2.getZCoord()));
        if (rayTraceResult != null) {
            iMovingObjectPosition = new MovingObjectPositionImpl(rayTraceResult);
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    public boolean isVecInside(@NotNull WVec3 vec) {
        Intrinsics.checkParameterIsNotNull(vec, "");

        return this.wrapped.func_72318_a(new Vec3d(vec.getXCoord(), vec.getYCoord(), vec.getZCoord()));
    }

    @Override
    @NotNull
    public IAxisAlignedBB offset(double sx, double sy, double sz) {
        AxisAlignedBB axisAlignedBB = this.wrapped.func_72317_d(sx, sy, sz);
        Intrinsics.checkExpressionValueIsNotNull(axisAlignedBB, "");

        return new AxisAlignedBBImpl(axisAlignedBB);
    }

    @Override
    public boolean intersectsWith(@NotNull IAxisAlignedBB boundingBox) {
        Intrinsics.checkParameterIsNotNull(boundingBox, "");

        return this.wrapped.func_72326_a(((AxisAlignedBBImpl) boundingBox).getWrapped());
    }

    @Override
    public double getMinX() {
        return this.wrapped.field_72340_a;
    }

    @Override
    public double getMinY() {
        return this.wrapped.field_72338_b;
    }

    @Override
    public double getMinZ() {
        return this.wrapped.field_72339_c;
    }

    @Override
    public double getMaxX() {
        return this.wrapped.field_72336_d;
    }

    @Override
    public double getMaxY() {
        return this.wrapped.field_72337_e;
    }

    @Override
    public double getMaxZ() {
        return this.wrapped.field_72334_f;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof AxisAlignedBBImpl && Intrinsics.areEqual(((AxisAlignedBBImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final AxisAlignedBB getWrapped() {
        return this.wrapped;
    }

    public AxisAlignedBBImpl(@NotNull AxisAlignedBB wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
