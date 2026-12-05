package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AAC4BHop extends SpeedMode {
    private boolean the;

    @Override
    public void in() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        player.setSpeedInAir(0.02F);
    }

    @Override
    public void of() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!MovementUtils.of()) {
            player.setMotionX(0.0);
            player.setMotionZ(0.0);

            this.the = true;
            return;
        }

        if (!this.the) {
            if (player.getOnGround()) {
                player.setOnGround(false);
                MovementUtils.strafe(0.375F);
                player.jump();
                player.setMotionY(0.41D);
                return;
            }
        } else {
            if (!player.getOnGround()) {
                return;
            }
            player.jump();
            player.setOnGround(false);

            this.the = false;
            return;
        }
        player.setSpeedInAir(0.0211F);
    }

    @Override
    public void be() {}

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @Override
    public void a() {
        this.the = true;
    }

    public AAC4BHop() {
        super("AAC4BHop");
    }
}
