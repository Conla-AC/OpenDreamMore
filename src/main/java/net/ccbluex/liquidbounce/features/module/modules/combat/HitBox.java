package net.ccbluex.liquidbounce.features.module.modules.combat;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.FloatValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "HitBox",
        description = "Makes hitboxes of targets bigger.",
        category = ModuleCategory.COMBAT)
public final class HitBox extends Module {
    @NotNull private final FloatValue sizeValue;

    @NotNull
    public final FloatValue getSizeValue() {
        return this.sizeValue;
    }

    public HitBox() {
        this.sizeValue = new FloatValue("Size", 0.4F, 0.0f, 1.0f);
    }
}
