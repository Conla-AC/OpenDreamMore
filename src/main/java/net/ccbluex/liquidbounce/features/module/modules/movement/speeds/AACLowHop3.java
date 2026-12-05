package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class AACLowHop3 extends SpeedMode {
    private boolean the;
    private boolean be;

    @Override
    public void a() {
        this.the = true;
    }

    @Override
    public void be() {
        IEntityPlayerSP player;

        int intValue;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return;
        }
        player = player2;
        if (!MovementUtils.of()) {
            player.setMotionZ(0.0);
            player.setMotionX(0.0);

        } else {
            if (player.getHurtTime() <= 0) {
                if (player.getOnGround()) {
                    this.be = false;

                    if (!this.the) {
                        this.the = true;
                    }
                    player.jump();
                    player.setMotionY(0.41D);
                } else {
                    if (this.be) {
                        return;
                    }
                    if (player.isCollidedHorizontally()) {
                        return;
                    }

                    this.the = false;
                    IEntityPlayerSP player3 = player;
                    player3.setMotionY(player3.getMotionY() - 0.0149D);
                }
                if (!((intValue = player.isCollidedHorizontally() ? 1 : 0) != 0 && intValue != 0)) {
                    MovementUtils.forward(!this.the ? 0.001799D : 0.0016D);
                }
            } else {
                this.the = true;
                this.be = true;
            }
        }

        double d = MovementUtils.the.getSpeed();
        double doubleValue = MovementUtils.have();
        IEntityPlayerSP player4 = player;

        double doubleValue2 = Math.sin(doubleValue);
        player4.setMotionX(-(doubleValue2 * d));
        doubleValue = MovementUtils.have();
        player4 = player;

        doubleValue2 = Math.cos(doubleValue);
        player4.setMotionZ(doubleValue2 * d);
    }

    @Override
    public void and() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    public AACLowHop3() {
        super("AACLowHop3");
    }
}
