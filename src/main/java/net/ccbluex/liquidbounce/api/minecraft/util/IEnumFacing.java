package net.ccbluex.liquidbounce.api.minecraft.util;

import org.jetbrains.annotations.NotNull;

public interface IEnumFacing {
    public boolean isNorth();

    public boolean isSouth();

    public boolean isEast();

    public boolean isWest();

    public boolean isUp();

    public boolean isDown();

    @NotNull
    public IEnumFacing getOpposite();

    @NotNull
    public WVec3i getDirectionVec();

    public int getAxisOrdinal();
}
