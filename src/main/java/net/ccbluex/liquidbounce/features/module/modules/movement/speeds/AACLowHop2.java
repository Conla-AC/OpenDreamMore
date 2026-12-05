package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AACLowHop2 extends SpeedMode {
    private boolean the;

    @Override
    public void a() {
        this.the = true;
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
    }

    @Override
    public void in() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
    }

    @Override
    public void be() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);

        if (player.isInWater()) return;

        if (!MovementUtils.of()) {
            this.the = true;
            player.setMotionX(0.0);
            player.setMotionZ(0.0);
            return;
        }
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.09F);

        if (!player.getOnGround()) {
            return;
        }

        if (!this.the) {
            player.setMotionY(0.343D);
            MovementUtils.strafe(0.534F);
            return;
        }
        player.jump();

        this.the = false;
    }

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    public AACLowHop2() {
        super("AACLowHop2");
    }
}
