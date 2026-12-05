package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AACHop3_5_0 extends SpeedMode implements Listenable {
    @Override
    public void be() {}

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @EventTarget
    public final void the(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (motionEvent.be() != EventState.POST) return;

        if (!MovementUtils.of()) {
            return;
        }

        if (player.isInWater()) {
            return;
        }

        if (player.isInLava()) {
            return;
        }

        player.setJumpMovementFactor(player.getJumpMovementFactor() + 0.00208F);

        if (!(player.getFallDistance() <= 1.0f)) {
            return;
        }

        if (!player.getOnGround()) {
            player.setMotionY(player.getMotionY() - 0.014700000174343586D);

            player.setMotionX(player.getMotionX() * 1.0013799667358398D);

            player.setMotionZ(player.getMotionZ() * 1.0013799667358398D);
            return;
        }
        player.jump();

        player.setMotionX(player.getMotionX() * 1.0118000507354736D);

        player.setMotionZ(player.getMotionZ() * 1.0118000507354736D);
    }

    @Override
    public void a() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!player.getOnGround()) {
            return;
        }
        player.setMotionZ(0.0);
        player.setMotionX(player.getMotionZ());
    }

    @Override
    public void in() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;
        player.setJumpMovementFactor(0.02F);
    }

    @Override
    public boolean handleEvents() {
        return ((SpeedMode) this).isActive();
    }

    public AACHop3_5_0() {
        super("AACHop3.5.0");
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Listenable listenable = this;

        he2.getEventManager().registerListener(listenable);
    }
}
