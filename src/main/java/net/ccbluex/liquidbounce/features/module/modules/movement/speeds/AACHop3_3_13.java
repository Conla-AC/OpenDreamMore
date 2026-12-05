package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.Event;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import org.jetbrains.annotations.NotNull;

public final class AACHop3_3_13 extends SpeedMode {
    @Override
    public void be() {}

    @Override
    public void and() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!MovementUtils.of()) return;
        if (player.isInWater()) return;
        if (player.isInLava()) {
            return;
        }
        if (player.isOnLadder()) return;
        if (player.isRiding()) {
            return;
        }
        if (player.getHurtTime() > 0) {
            return;
        }
        if (player.getOnGround() && player.isCollidedVertically()) {
            float f = player.getRotationYaw() * 0.017453292F;

            double d = player.getMotionX();
            IEntityPlayerSP player2 = player;

            float floatValue = (float) Math.sin(f);
            player2.setMotionX(d - (double) (floatValue * 0.202F));

            d = player.getMotionZ();
            player2 = player;

            floatValue = (float) Math.cos(f);
            player2.setMotionZ(d + (double) (floatValue * 0.202F));
            player.setMotionY(0.405D);
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Event event2 = new JumpEvent(0.405F);

            he2.getEventManager().callEvent(event2);
            MovementUtils.the(0.0f, 1, null);
            return;
        }
        if (!(player.getFallDistance() < 0.31F)) {
            player.setJumpMovementFactor(0.02F);
            return;
        }
        if (MinecraftInstance.classProvider.isBlockCarpet(BlockUtils.getBlock(player.getPosition()))) return;

        player.setJumpMovementFactor(player.getMoveStrafing() != 0.0f ? 0.021F : 0.027F);

        player.setMotionX(player.getMotionX() * 1.001D);

        player.setMotionZ(player.getMotionZ() * 1.001D);
        if (player.isCollidedHorizontally()) {
            return;
        }

        player.setMotionY(player.getMotionY() - 0.01499999314546585D);
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @Override
    public void in() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        player.setJumpMovementFactor(0.02F);
    }

    public AACHop3_3_13() {
        super("AACHop3.3.13");
    }
}
