package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AAC2BHop extends SpeedMode {
    @Override
    public void be() {

        IEntityPlayerSP player;

        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        player = player2;
        if (player.isInWater()) {
            return;
        }
        if (MovementUtils.of()) {
            if (player.getOnGround()) {
                player.jump();
                IEntityPlayerSP player3 = player;
                player3.setMotionX(player3.getMotionX() * 1.02D);
                IEntityPlayerSP player4 = player;
                player4.setMotionZ(player4.getMotionZ() * 1.02D);

                return;
            }
            double d = player.getMotionY() - -0.2D;
            double doubleValue = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            if (!(doubleValue > 0) && doubleValue <= 0) return;
            player.setJumpMovementFactor(0.08F);
            IEntityPlayerSP player5 = player;
            player5.setMotionY(player5.getMotionY() + 0.01431D);
            player.setJumpMovementFactor(0.07F);
            return;
        }

        player.setMotionX(0.0);
        player.setMotionZ(0.0);
    }

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    public AAC2BHop() {
        super("AAC2BHop");
    }
}
