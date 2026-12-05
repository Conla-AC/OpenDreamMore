package net.ccbluex.liquidbounce.ui.font.managed;

public interface FontRenderer {
    public float the(
            CharSequence text, float floatValue, float floatValue2, int intValue, boolean flag);

    public float the(
            CharSequence text, double doubleValue, double doubleValue2, int intValue, boolean flag);

    public String the(CharSequence text, int intValue, boolean flag);

    public int the(CharSequence text);

    public float the(char character);

    public String the();

    public int be();

    public boolean and();

    public boolean of();

    public default float the(CharSequence charSequence, float f, float floatValue, int intValue) {
        return this.the(charSequence, f, floatValue, intValue, false);
    }

    public default float the(
            CharSequence charSequence, int intValue, int intValue2, int intValue3) {
        return this.the(charSequence, intValue, intValue2, intValue3, false);
    }

    public default String the(CharSequence charSequence, int intValue) {
        return this.the(charSequence, intValue, false);
    }

    public default float be(
            CharSequence charSequence, float f, float floatValue, int intValue, boolean flag) {
        return this.the(charSequence, f - (float) this.the(charSequence) / 2.0f, floatValue, intValue, flag);
    }

    public default float the(float f) {
        return f / 2.0f - (float) this.be() / 2.0f;
    }

    public default float be(CharSequence charSequence, float f, float floatValue, int intValue) {
        return this.be(charSequence, f, floatValue, intValue, false);
    }
}
