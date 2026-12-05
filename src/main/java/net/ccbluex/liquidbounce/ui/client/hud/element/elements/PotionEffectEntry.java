package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.ui.animation.FloatPairInterpolator;

public class PotionEffectEntry {
    public final IPotion the;
    public int be;
    public float and;
    public final FloatPairInterpolator of;
    public final int a;

    public PotionEffectEntry(IPotion iPotion, FloatPairInterpolator action2, int intValue) {
        this.be = 0;
        this.and = 0.0f;
        this.the = iPotion;
        this.of = action2;
        this.a = intValue;
    }

    public float the() {
        return this.and;
    }

    public IPotion be() {
        return this.the;
    }

    public int and() {
        return this.be;
    }
}
