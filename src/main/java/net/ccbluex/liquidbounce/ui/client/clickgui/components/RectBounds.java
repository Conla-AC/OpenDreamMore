package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import com.google.gson.annotations.Expose;

public class RectBounds {
    @Expose public float the;
    @Expose public float be;
    @Expose public float and;
    @Expose public float of;

    public RectBounds(float f, float floatValue, float floatValue2, float floatValue3) {
        this.the = f;
        this.be = floatValue;
        this.and = floatValue2;
        this.of = floatValue3;
    }

    public static RectBounds the() {
        return new RectBounds((-1.0F), (-1.0F), 0.0f, 0.0f);
    }

    public boolean the(int intValue, int intValue2) {
        if (!((float) intValue >= this.the)) return false;

        if (!((float) intValue <= this.the + this.and)) return false;

        if (!((float) intValue2 >= this.be)) return false;

        return (float) intValue2 <= this.be + this.of;
    }

    public boolean the(
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            int intValue6) {
        if (!((float) intValue >= this.the + (float) intValue3)) return false;

        if (!((float) intValue <= this.the + (float) intValue3 + (float) intValue5)) return false;

        if (!((float) intValue2 >= this.be + (float) intValue4)) return false;

        return (float) intValue2 <= this.be + (float) intValue4 + (float) intValue6;
    }

    public float[] be(int intValue, int intValue2) {
        return new float[] {(float) intValue - this.the, (float) intValue2 - this.be};
    }
}
