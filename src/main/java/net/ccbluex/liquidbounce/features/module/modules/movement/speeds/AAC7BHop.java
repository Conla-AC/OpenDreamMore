package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AAC7BHop extends SpeedMode {
    @Override
    public void and() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!MovementUtils.of()) {
            return;
        }
        if (player.getRidingEntity() != null) return;
        if (player.getHurtTime() > 0) return;
        if (!player.getOnGround()) {
            double d = (double) MovementUtils.the.getSpeed() * 1.0072D;
            double doubleValue = Math.toRadians(player.getRotationYaw());
            IEntityPlayerSP player2 = player;

            double doubleValue2 = Math.sin(doubleValue);
            player2.setMotionX(-doubleValue2 * d);
            player2 = player;

            doubleValue2 = Math.cos(doubleValue);
            player2.setMotionZ(doubleValue2 * d);
            return;
        }
        player.jump();
        player.setMotionY(0.405D);

        player.setMotionX(player.getMotionX() * 1.004D);

        player.setMotionZ(player.getMotionZ() * 1.004D);
    }

    @Override
    public void be() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    public AAC7BHop() {
        super("AAC7BHop");
    }
}
