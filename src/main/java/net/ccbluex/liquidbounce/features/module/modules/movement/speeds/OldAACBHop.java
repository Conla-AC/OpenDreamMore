package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class OldAACBHop extends SpeedMode {
    @Override
    public void be() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        if (MovementUtils.of()) {
            if (player.getOnGround()) {
                MovementUtils.strafe(0.56F);
                player.setMotionY(0.41999998688697815D);
            } else {
                MovementUtils.strafe(MovementUtils.the.getSpeed() * (player.getFallDistance() > 0.4F ? 1.0f : 1.01F));
            }
        } else {
            player.setMotionX(0.0);
            player.setMotionZ(0.0);
        }
    }

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    public OldAACBHop() {
        super("OldAACBHop");
    }
}
