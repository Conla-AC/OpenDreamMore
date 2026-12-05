package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

public final class AACGround2 extends SpeedMode {
    @Override
    public void be() {}

    @Override
    public void and() {
        if (!MovementUtils.of()) {
            return;
        }
        ITimer iTimer = MinecraftInstance.mc.getTimer();
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Speed> type = Speed.class;

        Speed speed = (Speed) he2.getModuleManager().requireModule(type);
        if (speed == null) {
            Intrinsics.throwNpe();
        }

        iTimer.setTimerSpeed(((Number) ((Value) speed.it()).get()).floatValue());
        MovementUtils.strafe(0.02F);
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @Override
    public void in() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
    }

    public AACGround2() {
        super("AACGround2");
    }
}
