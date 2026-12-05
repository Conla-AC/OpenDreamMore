package net.ccbluex.liquidbounce.utils.combat;

import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;

public class ProjectileBlockHit {
    private final WBlockPos the;
    private final int be;

    public ProjectileBlockHit(WBlockPos wBlockPos, int intValue) {
        this.the = wBlockPos;
        this.be = intValue;
    }

    public WBlockPos the() {
        return this.the;
    }

    public int be() {
        return this.be;
    }
}
