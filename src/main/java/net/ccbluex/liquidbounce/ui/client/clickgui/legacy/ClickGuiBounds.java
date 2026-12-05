package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

public class ClickGuiBounds {
    private float the;
    private float be;
    private float and;
    private float of;
    private boolean a;

    public ClickGuiBounds(float f, float floatValue) {
        this.the = f;
        this.be = floatValue;
    }

    public float the() {
        return this.the;
    }

    public void the(float f) {
        this.the = f;
    }

    public float be() {
        return this.be;
    }

    public void be(float f) {
        this.be = f;
    }

    public final void the(int intValue, int intValue2) {
        if (!this.a) {
            return;
        }

        this.the = (float) intValue - this.and;

        this.be = (float) intValue2 - this.of;
    }

    public final void be(int intValue, int intValue2) {
        if (!this.a) {
            return;
        }

        this.the = -((float) intValue - this.and);

        this.be = (float) intValue2 - this.of;
    }

    public final void the(int intValue, int intValue2, int intValue3, boolean flag) {

        while (intValue3 == 0) {
            if (!flag) {
                break;
            }

            this.a = true;

            float floatValue = (int) (intValue - this.the);
            this.and = floatValue;

            do {
                float floatValue2 = (int) (intValue2 - this.be);
                this.of = floatValue2;
            } while ((flag ? 1 : 0) < 0);

            return;
        }
    }

    public final void be(int intValue, int intValue2, int intValue3, boolean flag) {

        while (intValue3 == 0) {
            if (!flag) {
                break;
            }

            this.a = true;

            float floatValue = (int) (intValue + this.the);
            this.and = floatValue;

            do {
                float floatValue2 = (int) (intValue2 - this.be);
                this.of = floatValue2;
            } while ((flag ? 1 : 0) < 0);

            return;
        }
    }

    public final void the(int intValue) {
        if (intValue != 0) {
            return;
        }

        this.a = false;
    }
}
