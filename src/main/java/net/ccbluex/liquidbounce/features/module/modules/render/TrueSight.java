package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "TrueSight",
        description = "Allows you to see invisible entities and barriers.",
        category = ModuleCategory.RENDER)
public final class TrueSight extends Module {
    @NotNull private final BoolValue barriersValue;
    @NotNull private final BoolValue entitiesValue;

    @NotNull
    public final BoolValue getBarriersValue() {
        return this.barriersValue;
    }

    @NotNull
    public final BoolValue getEntitiesValue() {
        return this.entitiesValue;
    }

    public TrueSight() {
        this.barriersValue = new BoolValue("Barriers", true);
        this.entitiesValue = new BoolValue("Entities", true);
    }
}
