package net.ccbluex.liquidbounce.utils;

import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;

@ProtectionMarkerOf
public class MutableIntTriple {
    private int the;
    private int be;
    private int and;

    public MutableIntTriple() {
        this.the = 0;
        this.be = 0;
        this.and = 0;
    }

    public int the() {
        return this.the;
    }

    public void the(int intValue) {
        this.the = intValue;
    }

    public int be() {
        return this.be;
    }

    public void be(int intValue) {
        this.be = intValue;
    }

    public int and() {
        return this.and;
    }

    public void and(int intValue) {
        this.and = intValue;
    }
}
