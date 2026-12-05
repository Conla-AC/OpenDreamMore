package net.ccbluex.liquidbounce.features.module.modules.world;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "FastPlace",
        description = "Allows you to place blocks faster.",
        category = ModuleCategory.WORLD)
public final class FastPlace extends Module {
    @NotNull private final IntegerValue speedValue;

    @NotNull
    public final IntegerValue getSpeedValue() {
        return this.speedValue;
    }

    public FastPlace() {
        this.speedValue = new IntegerValue("Speed", 0, 0, 4);
    }
}
