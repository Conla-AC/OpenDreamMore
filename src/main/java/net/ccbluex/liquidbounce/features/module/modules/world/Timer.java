package net.ccbluex.liquidbounce.features.module.modules.world;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Timer",
        description = "Changes the speed of the entire game.",
        category = ModuleCategory.WORLD)
public final class Timer extends Module {
    private final FloatValue speedValue;
    private final BoolValue onMoveValue;

    @Override
    public void onDisable() {
        if (MinecraftInstance.mc.getThePlayer() != null) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
            return;
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        if (!MovementUtils.of() && ((Boolean) ((Value) this.onMoveValue).get()).booleanValue()) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
            return;
        }

        Number number = (Number) ((Value) this.speedValue).get();
        MinecraftInstance.mc.getTimer().setTimerSpeed(number.floatValue());
    }

    @EventTarget
    public final void onWorld(@NotNull WorldEvent worldEvent) {
        Intrinsics.checkParameterIsNotNull(worldEvent, "");

        if (worldEvent.getWorldClient() != null) {
            return;
        }

        ((Module) this).setState(false);
    }

    public Timer() {
        this.speedValue = new FloatValue("Speed", 2.0f, 0.1F, 10.0F);
        this.onMoveValue = new BoolValue("OnMove", true);
    }
}
