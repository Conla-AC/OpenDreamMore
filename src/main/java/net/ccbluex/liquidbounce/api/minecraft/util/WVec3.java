package net.ccbluex.liquidbounce.api.minecraft.util;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WVec3 {
    private final double xCoord;
    private final double yCoord;
    private final double zCoord;

    @NotNull
    public final WVec3 addVector(double x, double y, double z) {
        return new WVec3(this.getXCoord() + x, this.getYCoord() + y, this.getZCoord() + z);
    }

    public final double distanceTo(@NotNull WVec3 vec) {
        Intrinsics.checkParameterIsNotNull(vec, "");
        double doubleValue = vec.xCoord - this.xCoord;
        double doubleValue2 = vec.yCoord - this.yCoord;
        double doubleValue3 = vec.zCoord - this.zCoord;

        return Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3);
    }

    public final double squareDistanceTo(@NotNull WVec3 vec) {
        Intrinsics.checkParameterIsNotNull(vec, "");
        double doubleValue = vec.getXCoord() - this.getXCoord();
        double doubleValue2 = vec.getYCoord() - this.getYCoord();
        double doubleValue3 = vec.getZCoord() - this.getZCoord();
        return doubleValue * doubleValue + doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3;
    }

    @NotNull
    public final WVec3 add(@NotNull WVec3 vec) {
        Intrinsics.checkParameterIsNotNull(vec, "");
        double x$iv = vec.getXCoord();
        double y$iv = vec.getYCoord();
        double z$iv = vec.getZCoord();

        return new WVec3(this.getXCoord() + x$iv, this.getYCoord() + y$iv, this.getZCoord() + z$iv);
    }

    @NotNull
    public final WVec3 rotatePitch(float pitch) {
        float f = (float) Math.cos(pitch);

        float floatValue = (float) Math.sin(pitch);
        double xCoord = this.xCoord;
        double doubleValue = this.yCoord * (double) f + this.zCoord * (double) floatValue;
        double doubleValue2 = this.zCoord * (double) f - this.yCoord * (double) floatValue;
        return new WVec3(xCoord, doubleValue, doubleValue2);
    }

    @NotNull
    public final WVec3 rotateYaw(float yaw) {
        float f = (float) Math.cos(yaw);

        float floatValue = (float) Math.sin(yaw);
        double doubleValue = this.xCoord * (double) f + this.zCoord * (double) floatValue;
        double yCoord = this.yCoord;
        double doubleValue2 = this.zCoord * (double) f - this.xCoord * (double) floatValue;
        return new WVec3(doubleValue, yCoord, doubleValue2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }

        if (Intrinsics.areEqual(this.getClass(), other != null ? other.getClass() : null) ^ true) {
            return false;
        }

        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.util.WVec3");
        }
        WVec3 cfr_ignored_0 = (WVec3) other;
        if (this.xCoord != ((WVec3) other).xCoord) {
            return false;
        }
        if (this.yCoord != ((WVec3) other).yCoord) {
            return false;
        }
        return this.zCoord == ((WVec3) other).zCoord;
    }

    public int hashCode() {
        int result2 = Double.hashCode(this.xCoord);
        result2 = 31 * result2 + Double.hashCode(this.yCoord);
        result2 = 31 * result2 + Double.hashCode(this.zCoord);
        return result2;
    }

    public final double getXCoord() {
        return this.xCoord;
    }

    public final double getYCoord() {
        return this.yCoord;
    }

    public final double getZCoord() {
        return this.zCoord;
    }

    public WVec3(double xCoord, double yCoord, double zCoord) {
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.zCoord = zCoord;
    }

    private static WVec3i requireBlockPos(WVec3i blockPos) {
        Intrinsics.checkParameterIsNotNull(blockPos, "");
        return blockPos;
    }

    public WVec3(@NotNull WVec3i blockPos) {
        this(requireBlockPos(blockPos).getX(), blockPos.getY(), blockPos.getZ());
    }
}
