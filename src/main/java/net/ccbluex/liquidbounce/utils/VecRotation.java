package net.ccbluex.liquidbounce.utils;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VecRotation {
    @NotNull private final WVec3 vec;
    @NotNull private final Rotation rotation;

    @NotNull
    public final WVec3 the() {
        return this.vec;
    }

    @NotNull
    public final Rotation be() {
        return this.rotation;
    }

    public VecRotation(@NotNull WVec3 wVec3, @NotNull Rotation rotation) {
        Intrinsics.checkParameterIsNotNull(wVec3, "");
        Intrinsics.checkParameterIsNotNull(rotation, "");
        this.vec = wVec3;
        this.rotation = rotation;
    }

    @NotNull
    public final WVec3 and() {
        return this.vec;
    }

    @NotNull
    public final Rotation of() {
        return this.rotation;
    }

    @NotNull
    public final VecRotation copy(@NotNull WVec3 wVec3, @NotNull Rotation rotation) {
        Intrinsics.checkParameterIsNotNull(wVec3, "");
        Intrinsics.checkParameterIsNotNull(rotation, "");
        return new VecRotation(wVec3, rotation);
    }

    public static VecRotation the(
            VecRotation vecRotation, WVec3 wVec3, Rotation rotation, int intValue, Object value) {
        if ((intValue & 1) != 0) {
            wVec3 = vecRotation.vec;
        }
        if ((intValue & 2) != 0) {
            rotation = vecRotation.rotation;
        }

        return vecRotation.copy(wVec3, rotation);
    }

    @NotNull
    public String toString() {
        return "VecRotation(vec=" + this.vec + ", rotation=" + this.rotation + ")";
    }

    public int hashCode() {
        WVec3 wVec3 = this.vec;

        Rotation rotation = this.rotation;
        return (wVec3 != null ? ((Object) wVec3).hashCode() : 0) * 31 + (rotation != null ? ((Object) rotation).hashCode() : 0);
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof VecRotation)) return false;
            VecRotation vecRotation = (VecRotation) value;

            if (!Intrinsics.areEqual(this.vec, vecRotation.vec)) return false;

            if (!Intrinsics.areEqual(this.rotation, vecRotation.rotation)) return false;
        }

        return true;
    }
}
