package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AACYPort2 extends SpeedMode {
    @Override
    public void be() {
        if (!MovementUtils.of()) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        player.setCameraPitch(0.0f);
        if (!player.getOnGround()) {
            player.setMotionY(-0.21D);
            return;
        }
        player.jump();
        player.setMotionY(0.3851D);

        player.setMotionX(player.getMotionX() * 1.01D);

        player.setMotionZ(player.getMotionZ() * 1.01D);
    }

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    public AACYPort2() {
        super("AACYPort2");
    }
}
