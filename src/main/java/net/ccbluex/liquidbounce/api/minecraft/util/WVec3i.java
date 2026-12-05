package net.ccbluex.liquidbounce.api.minecraft.util;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

public class WVec3i {
    private final int x;
    private final int y;
    private final int z;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }

        if (Intrinsics.areEqual(this.getClass(), other != null ? other.getClass() : null) ^ true) {
            return false;
        }

        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.util.WVec3i");
        }
        WVec3i cfr_ignored_0 = (WVec3i) other;
        if (this.x != ((WVec3i) other).x) {
            return false;
        }
        if (this.y != ((WVec3i) other).y) {
            return false;
        }
        return this.z == ((WVec3i) other).z;
    }

    public int hashCode() {
        int result2 = this.x;
        result2 = 31 * result2 + this.y;
        result2 = 31 * result2 + this.z;
        return result2;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int getZ() {
        return this.z;
    }

    public WVec3i(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public WVec3i(double x, double y, double z) {
        this((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z));
    }
}
