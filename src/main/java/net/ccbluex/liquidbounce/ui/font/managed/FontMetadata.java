package net.ccbluex.liquidbounce.ui.font.managed;

import java.awt.Font;
import java.util.Objects;

public class FontMetadata {
    private final String the;
    private final int be;

    public FontMetadata(String text, int intValue) {
        this.the = text;
        this.be = intValue;
    }

    public FontMetadata(Font font) {
        this(font.getName(), font.getSize());
    }

    public String the() {
        return this.the;
    }

    public int be() {
        return this.be;
    }

    public boolean equals(Object value) {
        if (this == value) {
            return true;
        }
        if (value == null || this.getClass() != value.getClass()) {
            return false;
        }
        FontMetadata sometimes$the = (FontMetadata) value;

        if (this.be != sometimes$the.be) {
            return false;
        }

        return Objects.equals(this.the, sometimes$the.the);
    }

    public int hashCode() {
        int intValue;

        if (this.the != null) {
            intValue = this.the.hashCode();
        } else {
            intValue = 0;
        }
        int intValue2 = intValue;

        intValue2 = 31 * intValue2 + this.be;
        return intValue2;
    }
}
