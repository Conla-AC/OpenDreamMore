package net.ccbluex.liquidbounce.utils.render;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MiniMapChunkLocation {
    private final int the;
    private final int be;

    public final int the() {
        return this.the;
    }

    public final int be() {
        return this.be;
    }

    public MiniMapChunkLocation(int intValue, int intValue2) {
        this.the = intValue;
        this.be = intValue2;
    }

    public final int and() {
        return this.the;
    }

    public final int of() {
        return this.be;
    }

    @NotNull
    public final MiniMapChunkLocation the(int intValue, int intValue2) {
        return new MiniMapChunkLocation(intValue, intValue2);
    }

    public static MiniMapChunkLocation the(
            MiniMapChunkLocation clear$the,
            int intValue,
            int intValue2,
            int intValue3,
            Object value) {
        if ((intValue3 & 1) != 0) {
            intValue = clear$the.the;
        }
        if ((intValue3 & 2) != 0) {
            intValue2 = clear$the.be;
        }

        return clear$the.the(intValue, intValue2);
    }

    @NotNull
    public String toString() {
        return "ChunkLocation(x=" + this.the + ", z=" + this.be + ")";
    }

    public int hashCode() {
        return Integer.hashCode(this.the) * 31 + Integer.hashCode(this.be);
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof MiniMapChunkLocation)) return false;
            MiniMapChunkLocation clear$the = (MiniMapChunkLocation) value;

            if (this.the != clear$the.the) return false;

            if (this.be != clear$the.be) return false;
        }

        return true;
    }
}
