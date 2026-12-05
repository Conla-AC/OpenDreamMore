package net.ccbluex.liquidbounce.utils;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.block.PlaceInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlaceRotation {
    @NotNull private final PlaceInfo placeInfo;
    @NotNull private final Rotation rotation;

    @NotNull
    public final PlaceInfo the() {
        return this.placeInfo;
    }

    @NotNull
    public final Rotation be() {
        return this.rotation;
    }

    public PlaceRotation(@NotNull PlaceInfo placeInfo, @NotNull Rotation rotation) {
        Intrinsics.checkParameterIsNotNull(placeInfo, "");
        Intrinsics.checkParameterIsNotNull(rotation, "");
        this.placeInfo = placeInfo;
        this.rotation = rotation;
    }

    @NotNull
    public final PlaceInfo and() {
        return this.placeInfo;
    }

    @NotNull
    public final Rotation of() {
        return this.rotation;
    }

    @NotNull
    public final PlaceRotation copy(@NotNull PlaceInfo placeInfo, @NotNull Rotation rotation) {
        Intrinsics.checkParameterIsNotNull(placeInfo, "");
        Intrinsics.checkParameterIsNotNull(rotation, "");
        return new PlaceRotation(placeInfo, rotation);
    }

    public static PlaceRotation the(
            PlaceRotation placeRotation,
            PlaceInfo placeInfo,
            Rotation rotation,
            int intValue,
            Object value) {

        int intValue2;
        if ((intValue & 1) != 0) {
            placeInfo = placeRotation.placeInfo;
        }
        if (!((intValue2 = intValue & 2) == 0 && intValue2 == 0)) {

            rotation = placeRotation.rotation;
        }

        return placeRotation.copy(placeInfo, rotation);
    }

    @NotNull
    public String toString() {
        return "PlaceRotation(placeInfo=" + this.placeInfo + ", rotation=" + this.rotation + ")";
    }

    public int hashCode() {
        PlaceInfo placeInfo = this.placeInfo;

        Rotation rotation = this.rotation;
        return (placeInfo != null ? placeInfo.hashCode() : 0) * 31 + (rotation != null ? ((Object) rotation).hashCode() : 0);
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof PlaceRotation)) return false;
            PlaceRotation placeRotation = (PlaceRotation) value;

            if (!Intrinsics.areEqual(this.placeInfo, placeRotation.placeInfo)) return false;

            if (!Intrinsics.areEqual(this.rotation, placeRotation.rotation)) return false;
        }

        return true;
    }
}
