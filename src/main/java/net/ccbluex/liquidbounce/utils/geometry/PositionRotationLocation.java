package net.ccbluex.liquidbounce.utils.geometry;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.Rotation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PositionRotationLocation {
    @NotNull private final Vector3D the;
    @NotNull private final Rotation be;

    @NotNull
    public final Vector3D the() {
        return this.the;
    }

    @NotNull
    public final Rotation be() {
        return this.be;
    }

    public PositionRotationLocation(@NotNull Vector3D easy2, @NotNull Rotation rotation) {
        Intrinsics.checkParameterIsNotNull(easy2, "");
        Intrinsics.checkParameterIsNotNull(rotation, "");
        this.the = easy2;
        this.be = rotation;
    }

    @NotNull
    public final Vector3D and() {
        return this.the;
    }

    @NotNull
    public final Rotation of() {
        return this.be;
    }

    @NotNull
    public final PositionRotationLocation the(@NotNull Vector3D easy2, @NotNull Rotation rotation) {
        Intrinsics.checkParameterIsNotNull(easy2, "");
        Intrinsics.checkParameterIsNotNull(rotation, "");
        return new PositionRotationLocation(easy2, rotation);
    }

    public static PositionRotationLocation the(
            PositionRotationLocation less2,
            Vector3D easy2,
            Rotation rotation,
            int intValue,
            Object value) {
        if ((intValue & 1) != 0) {
            easy2 = less2.the;
        }
        if ((intValue & 2) != 0) {
            rotation = less2.be;
        }

        return less2.the(easy2, rotation);
    }

    @NotNull
    public String toString() {
        return "Location(position=" + this.the + ", rotation=" + this.be + ")";
    }

    public int hashCode() {
        Vector3D easy2 = this.the;

        Rotation rotation = this.be;
        return (easy2 != null ? easy2.hashCode() : 0) * 31 + (rotation != null ? ((Object) rotation).hashCode() : 0);
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof PositionRotationLocation)) return false;
            PositionRotationLocation less2 = (PositionRotationLocation) value;

            if (!Intrinsics.areEqual(this.the, less2.the)) return false;

            if (!Intrinsics.areEqual(this.be, less2.be)) return false;
        }

        return true;
    }
}
