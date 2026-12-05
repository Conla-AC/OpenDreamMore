package net.ccbluex.liquidbounce.utils.geometry;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;

public class Vector3D {
    public double the;
    public double be;
    public double and;

    public Vector3D(double d, double doubleValue, double doubleValue2) {
        if (d == Double.longBitsToDouble(Long.MIN_VALUE)) {
            d = 0.0;
        }
        if (doubleValue == Double.longBitsToDouble(Long.MIN_VALUE)) {
            doubleValue = 0.0;
        }
        if (doubleValue2 == Double.longBitsToDouble(Long.MIN_VALUE)) {
            doubleValue2 = 0.0;
        }
        this.the = d;
        this.be = doubleValue;
        this.and = doubleValue2;
    }

    public Vector3D(Vec3i vec3i) {
        this(vec3i.func_177958_n(), vec3i.func_177956_o(), vec3i.func_177952_p());
    }

    public Vector3D the(Vector3D easy2) {
        return new Vector3D(easy2.the - this.the, easy2.be - this.be, easy2.and - this.and);
    }

    public Vector3D the() {
        Vector3D easy2;

        double d = MathHelper.func_76133_a(this.the * this.the + this.be * this.be + this.and * this.and);
        if (d < 1.0E-4D) {
            easy2 = new Vector3D(0.0, 0.0, 0.0);
            return easy2;
        }

        easy2 = new Vector3D(this.the / d, this.be / d, this.and / d);
        return easy2;
    }

    public double be(Vector3D easy2) {
        return this.the * easy2.the + this.be * easy2.be + this.and * easy2.and;
    }

    public Vector3D and(Vector3D easy2) {
        return new Vector3D(this.be * easy2.and - this.and * easy2.be, this.and * easy2.the - this.the * easy2.and, this.the * easy2.be - this.be * easy2.the);
    }

    public Vector3D of(Vector3D easy2) {
        double d = easy2.and;
        double doubleValue = easy2.be;

        return this.the(easy2.the, doubleValue, d);
    }

    public Vector3D the(double d, double doubleValue, double doubleValue2) {
        double doubleValue3 = -doubleValue2;
        double doubleValue4 = -doubleValue;

        return this.be(-d, doubleValue4, doubleValue3);
    }

    public Vector3D a(Vector3D easy2) {
        double d = easy2.and;
        double doubleValue = easy2.be;

        return this.be(easy2.the, doubleValue, d);
    }

    public Vector3D be(double d, double doubleValue, double doubleValue2) {
        return new Vector3D(this.the + d, this.be + doubleValue, this.and + doubleValue2);
    }

    public double in(Vector3D easy2) {
        double d = easy2.the - this.the;

        double doubleValue = easy2.be - this.be;

        double doubleValue2 = easy2.and - this.and;
        return MathHelper.func_76133_a(d * d + doubleValue * doubleValue + doubleValue2 * doubleValue2);
    }

    public double to(Vector3D easy2) {
        double d = easy2.the - this.the;

        double doubleValue = easy2.be - this.be;

        double doubleValue2 = easy2.and - this.and;
        return d * d + doubleValue * doubleValue + doubleValue2 * doubleValue2;
    }

    public double be() {
        return MathHelper.func_76133_a(this.the * this.the + this.be * this.be + this.and * this.and);
    }

    public Vector3D the(Vector3D easy2, double d) {
        double doubleValue = easy2.the - this.the;

        double doubleValue2 = easy2.be - this.be;

        double doubleValue3 = easy2.and - this.and;
        if (doubleValue * doubleValue < 1.0000000116860974E-7D) return null;

        double doubleValue4 = (d - this.the) / doubleValue;
        if (!(doubleValue4 >= 0.0)) return null;
        if (!(doubleValue4 <= 1.0)) return null;

        return new Vector3D(this.the + doubleValue * doubleValue4, this.be + doubleValue2 * doubleValue4, this.and + doubleValue3 * doubleValue4);
    }

    public Vector3D be(Vector3D easy2, double d) {
        double doubleValue = easy2.the - this.the;

        double doubleValue2 = easy2.be - this.be;

        double doubleValue3 = easy2.and - this.and;
        if (doubleValue2 * doubleValue2 < 1.0000000116860974E-7D) return null;

        double doubleValue4 = (d - this.be) / doubleValue2;
        if (!(doubleValue4 >= 0.0)) return null;
        if (!(doubleValue4 <= 1.0)) return null;

        return new Vector3D(this.the + doubleValue * doubleValue4, this.be + doubleValue2 * doubleValue4, this.and + doubleValue3 * doubleValue4);
    }

    public Vector3D and(Vector3D easy2, double d) {
        double doubleValue = easy2.the - this.the;

        double doubleValue2 = easy2.be - this.be;

        double doubleValue3 = easy2.and - this.and;
        if (doubleValue3 * doubleValue3 < 1.0000000116860974E-7D) {
            return null;
        }

        double doubleValue4 = (d - this.and) / doubleValue3;
        if (!(doubleValue4 >= 0.0)) return null;
        if (!(doubleValue4 <= 1.0)) return null;

        return new Vector3D(this.the + doubleValue * doubleValue4, this.be + doubleValue2 * doubleValue4, this.and + doubleValue3 * doubleValue4);
    }

    public String toString() {
        return "(" + this.the + ", " + this.be + ", " + this.and + ")";
    }

    public Vector3D the(float f) {
        float floatValue = MathHelper.func_76134_b(f);
        float floatValue2 = MathHelper.func_76126_a(f);

        double d = this.the;

        double doubleValue = this.be * (double) floatValue + this.and * (double) floatValue2;

        double doubleValue2 = this.and * (double) floatValue - this.be * (double) floatValue2;
        return new Vector3D(d, doubleValue, doubleValue2);
    }

    public Vector3D be(float f) {
        float floatValue = MathHelper.func_76134_b(f);
        float floatValue2 = MathHelper.func_76126_a(f);

        double d = this.the * (double) floatValue + this.and * (double) floatValue2;

        double doubleValue = this.be;

        double doubleValue2 = this.and * (double) floatValue - this.the * (double) floatValue2;
        return new Vector3D(d, doubleValue, doubleValue2);
    }
}
