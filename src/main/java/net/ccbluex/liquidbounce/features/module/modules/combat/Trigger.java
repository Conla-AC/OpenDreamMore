package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Trigger",
        description = "Automatically attacks the entity you are looking at.",
        category = ModuleCategory.COMBAT)
public final class Trigger extends Module {
    private final IntegerValue the;
    private final IntegerValue be;
    private long and;
    private long of;

    @EventTarget
    public final void onRender(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");
        IMovingObjectPosition iMovingObjectPosition = MinecraftInstance.mc.getObjectMouseOver();
        if (iMovingObjectPosition == null) return;

        if (System.currentTimeMillis() - this.of < this.and) {
            return;
        }
        if (!EntityTargetingUtils.the(iMovingObjectPosition.getEntityHit(), true)) {
            return;
        }
        MinecraftInstance.mc.getGameSettings().getKeyBindAttack().onTick(MinecraftInstance.mc.getGameSettings().getKeyBindAttack().getKeyCode());

        this.of = System.currentTimeMillis();

        Number number = (Number) ((Value) this.be).get();

        Number number2 = (Number) ((Value) this.the).get();

        this.and = DualClockTimer.be(number.intValue(), number2.intValue());
    }

    public Trigger() {
        this.the = new Trigger$MaxCPSValue(this, "MaxCPS", 8, 1, 20);
        this.be = new Trigger$MinCPSValue(this, "MinCPS", 5, 1, 20);

        Number number = (Number) ((Value) this.be).get();

        Number number2 = (Number) ((Value) this.the).get();
        this.and = DualClockTimer.be(number.intValue(), number2.intValue());
    }

    public static final IntegerValue the(Trigger trigger) {
        return trigger.be;
    }

    public static final long be(Trigger trigger) {
        return trigger.and;
    }

    public static final void the(Trigger trigger, long l) {
        trigger.and = l;
    }

    public static final IntegerValue and(Trigger trigger) {
        return trigger.the;
    }
}
