package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AntiBlind",
        description = "Cancels blindness effects.",
        category = ModuleCategory.RENDER)
public final class AntiBlind extends Module {
    @NotNull private final BoolValue confusionValue;
    @NotNull private final BoolValue pumpkinValue;
    @NotNull private final BoolValue fireValue;

    @NotNull
    public final BoolValue getConfusionValue() {
        return this.confusionValue;
    }

    @NotNull
    public final BoolValue getPumpkinValue() {
        return this.pumpkinValue;
    }

    @NotNull
    public final BoolValue getFireValue() {
        return this.fireValue;
    }

    public AntiBlind() {
        this.confusionValue = new BoolValue("Confusion", true);
        this.pumpkinValue = new BoolValue("Pumpkin", true);
        this.fireValue = new BoolValue("Fire", false);
    }
}
