package net.ccbluex.liquidbounce.features.module.modules.player;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "Reach", description = "Increases your reach.", category = ModuleCategory.PLAYER)
public final class Reach extends Module {
    @NotNull private final FloatValue combatReachValue;
    @NotNull private final FloatValue buildReachValue;

    @NotNull
    public final FloatValue getCombatReachValue() {
        return this.combatReachValue;
    }

    @NotNull
    public final FloatValue getBuildReachValue() {
        return this.buildReachValue;
    }

    public final float getMaxRange() {
        float f;

        float floatValue = ((Number) ((Value) this.combatReachValue).get()).floatValue();

        float floatValue2 = ((Number) ((Value) this.buildReachValue).get()).floatValue();
        if (floatValue > floatValue2) {
            f = floatValue;
            return f;
        }
        f = floatValue2;
        return f;
    }

    public Reach() {
        this.combatReachValue = new FloatValue("CombatReach", 3.5F, 3.0F, 7.0F);
        this.buildReachValue = new FloatValue("BuildReach", 5.0F, 4.5F, 7.0F);
    }
}
