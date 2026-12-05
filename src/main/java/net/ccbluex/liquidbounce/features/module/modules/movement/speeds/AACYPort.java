package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AACYPort extends SpeedMode {
    @Override
    public void be() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!MovementUtils.of()) {
            return;
        }

        if (player.isSneaking()) {
            return;
        }
        player.setCameraPitch(0.0f);

        if (!player.getOnGround()) {
            player.setMotionY(-0.19D);
            return;
        }
        player.setMotionY(0.3425D);

        player.setMotionX(player.getMotionX() * 1.5893D);

        player.setMotionZ(player.getMotionZ() * 1.5893D);
    }

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    public AACYPort() {
        super("AACYPort");
    }
}
