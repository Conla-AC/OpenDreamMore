package net.ccbluex.liquidbounce.features.module.modules.world;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "FastBreak",
        description = "Allows you to break blocks faster.",
        category = ModuleCategory.WORLD)
public final class FastBreak extends Module {
    private final FloatValue breakDamage;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        MinecraftInstance.mc.getPlayerController().setBlockHitDelay(0);

        Number number = (Number) ((Value) this.breakDamage).get();
        if (MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP()
                > number.floatValue()) {
            MinecraftInstance.mc.getPlayerController().setCurBlockDamageMP(1.0f);
        }
        Fucker fucker = Fucker.the;

        Number number2 = (Number) ((Value) this.breakDamage).get();
        if (fucker.getCurrentDamage() > number2.floatValue()) {
            Fucker.the.setCurrentDamage(1.0f);
        }
        NukerCompanion least$the = Nuker.the;

        Number number3 = (Number) ((Value) this.breakDamage).get();
        if (least$the.the() > number3.floatValue()) {
            Nuker.the.the(1.0f);
        }
    }

    public FastBreak() {
        this.breakDamage = new FloatValue("BreakDamage", 0.8F, 0.1F, 1.0f);
    }
}
