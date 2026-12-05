package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AAC6BHop extends SpeedMode {
    private boolean the;

    @Override
    public void and() {
        IEntityPlayerSP player;

        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return;
        }
        player = player2;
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

            if (this.the) {
                player.setMotionY(0.4D);
                MovementUtils.strafe(0.15F);
                player.setOnGround(false);

                this.the = false;
                return;
            }
            player.setMotionY(0.41D);
            MovementUtils.strafe(0.47458485F);
        }

        if (player.getMotionY() < 0.0 && player.getMotionY() > -0.2D) {
            MinecraftInstance.mc.getTimer().setTimerSpeed((float) (1.2D + player.getMotionY()));
        }
        player.setSpeedInAir(0.022151F);
    }

    @Override
    public void be() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @Override
    public void a() {
        this.the = true;
    }

    @Override
    public void in() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;
        player.setSpeedInAir(0.02F);
    }

    public AAC6BHop() {
        super("AAC6BHop");
    }
}
