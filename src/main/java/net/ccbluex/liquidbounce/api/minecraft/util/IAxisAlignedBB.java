package net.ccbluex.liquidbounce.api.minecraft.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IAxisAlignedBB {
    @NotNull
    public IAxisAlignedBB addCoord(double doubleValue, double doubleValue2, double doubleValue3);

    @NotNull
    public IAxisAlignedBB expand(double doubleValue, double doubleValue2, double doubleValue3);

    @Nullable
    public IMovingObjectPosition calculateIntercept(@NotNull WVec3 wVec3, @NotNull WVec3 wVec32);

    public boolean isVecInside(@NotNull WVec3 wVec3);

    @NotNull
    public IAxisAlignedBB offset(double doubleValue, double doubleValue2, double doubleValue3);

    public boolean intersectsWith(@NotNull IAxisAlignedBB axisAlignedBB);

    public double getMinX();

    public double getMinY();

    public double getMinZ();

    public double getMaxX();

    public double getMaxY();

    public double getMaxZ();
}
