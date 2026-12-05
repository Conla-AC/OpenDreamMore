package net.ccbluex.liquidbounce.ui.font;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class GlyphBitmapBounds {
    private int the;
    private int be;
    private int and;
    private int of;

    public final int the() {
        return this.the;
    }

    public final void the(int intValue) {
        this.the = intValue;
    }

    public final int be() {
        return this.be;
    }

    public final void be(int intValue) {
        this.be = intValue;
    }

    public final int and() {
        return this.and;
    }

    public final void and(int intValue) {
        this.and = intValue;
    }

    public final int of() {
        return this.of;
    }

    public final void of(int intValue) {
        this.of = intValue;
    }

    public GlyphBitmapBounds(int intValue, int intValue2, int intValue3, int intValue4) {
        this.the = intValue;
        this.be = intValue2;
        this.and = intValue3;
        this.of = intValue4;
    }

    public final int a() {
        return this.the;
    }

    public final int in() {
        return this.be;
    }

    public final int to() {
        return this.and;
    }

    public final int have() {
        return this.of;
    }

    @NotNull
    public final GlyphBitmapBounds the(int intValue, int intValue2, int intValue3, int intValue4) {
        return new GlyphBitmapBounds(intValue, intValue2, intValue3, intValue4);
    }

    public static GlyphBitmapBounds the(
            GlyphBitmapBounds former$the,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            Object value) {
        if ((intValue5 & 1) != 0) {
            intValue = former$the.the;
        }
        if ((intValue5 & 2) != 0) {
            intValue2 = former$the.be;
        }
        if ((intValue5 & 4) != 0) {
            intValue3 = former$the.and;
        }
        if ((intValue5 & 8) != 0) {
            intValue4 = former$the.of;
        }

        return former$the.the(intValue, intValue2, intValue3, intValue4);
    }

    @NotNull
    public String toString() {
        return "CharLocation(x=" + this.the + ", y=" + this.be + ", width=" + this.and + ", height=" + this.of + ")";
    }

    public int hashCode() {
        return ((Integer.hashCode(this.the) * 31 + Integer.hashCode(this.be)) * 31 + Integer.hashCode(this.and)) * 31 + Integer.hashCode(this.of);
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof GlyphBitmapBounds)) return false;
            GlyphBitmapBounds former$the = (GlyphBitmapBounds) value;

            if (this.the != former$the.the) return false;

            if (this.be != former$the.be) return false;

            if (this.and != former$the.and) return false;

            if (this.of != former$the.of) return false;
        }

        return true;
    }
}
