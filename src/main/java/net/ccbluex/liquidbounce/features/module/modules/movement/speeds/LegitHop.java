package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

public class LegitHop extends SpeedMode {
    public LegitHop() {
        super("LegitHop");
    }

    @Override
    public void be() {}

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        if (!MinecraftInstance.minecraft.field_71439_g.field_70122_E) {
            return;
        }
        MinecraftInstance.minecraft.field_71439_g.func_70664_aZ();
    }
}
