package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "SafeWalk",
        description = "Prevents you from falling down as if you were sneaking.",
        category = ModuleCategory.MOVEMENT)
public final class SafeWalk extends Module {
    private final BoolValue airSafeValue;

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");

        if (!((Boolean) ((Value) this.airSafeValue).get()).booleanValue()) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            if (!player.getOnGround()) {
                return;
            }
        }

        moveEvent.setSafeWalk(true);
    }

    public SafeWalk() {
        this.airSafeValue = new BoolValue("AirSafe", false);
    }
}
