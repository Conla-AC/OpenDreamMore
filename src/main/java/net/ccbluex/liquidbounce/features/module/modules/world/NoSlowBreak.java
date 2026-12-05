package net.ccbluex.liquidbounce.features.module.modules.world;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "NoSlowBreak",
        description = "Automatically adjusts breaking speed when using modules that influence it.",
        category = ModuleCategory.WORLD)
public final class NoSlowBreak extends Module {
    @NotNull private final BoolValue airValue;
    @NotNull private final BoolValue waterValue;

    @NotNull
    public final BoolValue getAirValue() {
        return this.airValue;
    }

    @NotNull
    public final BoolValue getWaterValue() {
        return this.waterValue;
    }

    public NoSlowBreak() {
        this.airValue = new BoolValue("Air", true);
        this.waterValue = new BoolValue("Water", false);
    }
}
