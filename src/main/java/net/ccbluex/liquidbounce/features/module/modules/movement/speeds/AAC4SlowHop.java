package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AAC4SlowHop extends SpeedMode {
    @Override
    public void in() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        player.setSpeedInAir(0.02F);
    }

    @Override
    public void of() {}

    @Override
    public void be() {}

    @Override
    public void and() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.isInWater()) {
            return;
        }

        if (MovementUtils.of()) {
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }

            if (player2.getOnGround()) {
                MinecraftInstance.mc.getGameSettings().getKeyBindJump().setPressed(false);
                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                if (player3 == null) {
                    Intrinsics.throwNpe();
                }
                player3.jump();
            }
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }

            if (!player4.getOnGround()) {
                IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                if (player5 == null) {
                    Intrinsics.throwNpe();
                }

                if ((double) player5.getFallDistance() <= 0.1D) {
                    IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                    if (player6 == null) {
                        Intrinsics.throwNpe();
                    }
                    player6.setSpeedInAir(0.02F);
                    MinecraftInstance.mc.getTimer().setTimerSpeed(1.4F);
                }
            }
            IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
            if (player7 == null) {
                Intrinsics.throwNpe();
            }

            if ((double) player7.getFallDistance() > 0.1D) {
                IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                if (player8 == null) {
                    Intrinsics.throwNpe();
                }

                if ((double) player8.getFallDistance() < 1.3D) {
                    IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                    if (player9 == null) {
                        Intrinsics.throwNpe();
                    }
                    player9.setSpeedInAir(0.0205F);
                    MinecraftInstance.mc.getTimer().setTimerSpeed(0.65F);
                }
            }
            IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
            if (player10 == null) {
                Intrinsics.throwNpe();
            }

            if ((double) player10.getFallDistance() >= 1.3D) {
                MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                if (player11 == null) {
                    Intrinsics.throwNpe();
                }
                player11.setSpeedInAir(0.02F);
            }
        } else {
            IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
            if (player12 == null) {
                Intrinsics.throwNpe();
            }
            player12.setMotionX(0.0);
            IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
            if (player13 == null) {
                Intrinsics.throwNpe();
            }
            player13.setMotionZ(0.0);
        }
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @Override
    public void a() {}

    public AAC4SlowHop() {
        super("AAC4SlowHop");
    }
}
