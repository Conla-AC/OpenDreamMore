package net.ccbluex.liquidbounce.ui.client.hud.element;

import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Border {
    private final float the;
    private final float be;
    private final float and;
    private final float of;

    public final void draw() {
        RenderUtilities.and(this.the, this.be, this.and, this.of, 3.0F, Integer.MIN_VALUE, 0);
    }

    public final float be() {
        return this.the;
    }

    public final float and() {
        return this.be;
    }

    public final float of() {
        return this.and;
    }

    public final float a() {
        return this.of;
    }

    public Border(float f, float floatValue, float floatValue2, float floatValue3) {
        this.the = f;
        this.be = floatValue;
        this.and = floatValue2;
        this.of = floatValue3;
    }

    public final float in() {
        return this.the;
    }

    public final float to() {
        return this.be;
    }

    public final float have() {
        return this.and;
    }

    public final float it() {
        return this.of;
    }

    @NotNull
    public final Border copy(float f, float floatValue, float floatValue2, float floatValue3) {
        return new Border(f, floatValue, floatValue2, floatValue3);
    }

    public static Border the(
            Border border,
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            int intValue,
            Object value) {
        if ((intValue & 1) != 0) {
            f = border.the;
        }
        if ((intValue & 2) != 0) {
            floatValue = border.be;
        }
        if ((intValue & 4) != 0) {
            floatValue2 = border.and;
        }
        if ((intValue & 8) != 0) {
            floatValue3 = border.of;
        }

        return border.copy(f, floatValue, floatValue2, floatValue3);
    }

    @NotNull
    public String toString() {
        return "Border(x=" + this.the + ", y=" + this.be + ", x2=" + this.and + ", y2=" + this.of + ")";
    }

    public int hashCode() {
        return ((Float.hashCode(this.the) * 31 + Float.hashCode(this.be)) * 31 + Float.hashCode(this.and)) * 31 + Float.hashCode(this.of);
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof Border)) return false;
            Border border = (Border) value;

            if (Float.compare(this.the, border.the) != 0) return false;

            if (Float.compare(this.be, border.be) != 0) return false;

            if (Float.compare(this.and, border.and) != 0) return false;

            if (Float.compare(this.of, border.of) != 0) return false;
        }

        return true;
    }
}
