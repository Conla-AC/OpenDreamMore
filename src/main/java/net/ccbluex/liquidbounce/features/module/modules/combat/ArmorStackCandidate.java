package net.ccbluex.liquidbounce.features.module.modules.combat;

import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;

public class ArmorStackCandidate {
    private final IItemStack the;
    private final int be;

    public ArmorStackCandidate(IItemStack iItemStack, int intValue) {
        this.the = iItemStack;
        this.be = intValue;
    }

    public int the() {
        return this.the.getItem().asItemArmor().getArmorType();
    }

    public int be() {
        return this.be;
    }

    public IItemStack and() {
        return this.the;
    }
}
