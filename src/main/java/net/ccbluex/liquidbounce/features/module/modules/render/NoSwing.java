package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "NoSwing",
        description = "Disabled swing effect when hitting an entity/mining a block.",
        category = ModuleCategory.RENDER)
public final class NoSwing extends Module {
    @NotNull private final BoolValue serverSideValue;

    @NotNull
    public final BoolValue getServerSideValue() {
        return this.serverSideValue;
    }

    public NoSwing() {
        this.serverSideValue = new BoolValue("ServerSide", true);
    }
}
