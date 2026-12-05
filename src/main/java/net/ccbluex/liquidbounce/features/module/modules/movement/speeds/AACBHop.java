package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AACBHop extends SpeedMode {
    @Override
    public void be() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (player.isInWater()) return;
        if (!MovementUtils.of()) {
            player.setMotionX(0.0);
            player.setMotionZ(0.0);
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
            return;
        }
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.08F);
        if (player.getOnGround()) {
            player.setMotionY(0.399D);
            float f = player.getRotationYaw() * 0.017453292F;

            double d = player.getMotionX();
            IEntityPlayerSP player2 = player;

            float floatValue = (float) Math.sin(f);
            player2.setMotionX(d - (double) (floatValue * 0.2F));

            d = player.getMotionZ();
            player2 = player;

            floatValue = (float) Math.cos(f);
            player2.setMotionZ(d + (double) (floatValue * 0.2F));
            MinecraftInstance.mc.getTimer().setTimerSpeed(2.0f);
            return;
        }

        player.setMotionY(player.getMotionY() * 0.97D);

        player.setMotionX(player.getMotionX() * 1.008D);

        player.setMotionZ(player.getMotionZ() * 1.008D);
    }

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @Override
    public void in() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
    }

    public AACBHop() {
        super("AACBHop");
    }
}
