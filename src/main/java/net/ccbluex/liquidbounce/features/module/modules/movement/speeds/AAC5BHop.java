package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AAC5BHop extends SpeedMode {
    private boolean the;

    @Override
    public void be() {}

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @Override
    public void of() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);

        if (player.isInWater()) {
            return;
        }

        if (!MovementUtils.of()) {
            this.the = true;
            player.setMotionX(0.0);
            player.setMotionZ(0.0);
            return;
        }

        if (player.getOnGround()) {
            if (!this.the) {
                player.setMotionY(0.41D);
                player.setOnGround(false);
                MovementUtils.strafe(0.374F);
                return;
            }
            player.jump();

            this.the = false;
            return;
        }

        if (player.getMotionY() < 0.0) {
            player.setSpeedInAir(0.0201F);
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.02F);
            return;
        }
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.01F);
    }

    public AAC5BHop() {
        super("AAC5BHop");
    }
}
