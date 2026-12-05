package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Chams",
        description = "Allows you to see targets through blocks.",
        category = ModuleCategory.RENDER)
public final class Chams extends Module {
    @NotNull private final BoolValue targetsValue;
    @NotNull private final BoolValue chestsValue;
    @NotNull private final BoolValue itemsValue;

    @NotNull
    public final BoolValue getTargetsValue() {
        return this.targetsValue;
    }

    @NotNull
    public final BoolValue getChestsValue() {
        return this.chestsValue;
    }

    @NotNull
    public final BoolValue getItemsValue() {
        return this.itemsValue;
    }

    public Chams() {
        this.targetsValue = new BoolValue("Targets", true);
        this.chestsValue = new BoolValue("Chests", true);
        this.itemsValue = new BoolValue("Items", true);
    }
}
