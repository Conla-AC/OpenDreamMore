package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

public final class AACPort extends SpeedMode {
    @Override
    public void be() {}

    @Override
    public void and() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!MovementUtils.of()) {
            return;
        }
        float f = player.getRotationYaw() * 0.017453292F;
        double d = 0.2D;
        while (true) {
            Speed speed;
            FloatValue floatValue;
            Number number;
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<Speed> type = Speed.class;

            speed = (Speed) he2.getModuleManager().requireModule(type);
            if (speed == null) {
                Intrinsics.throwNpe();
            }
            if (!(d
                    <= (number = (Number)((Value)(floatValue = speed.getAACPortLengthValue())).get()).doubleValue())) return;
            double doubleValue = player.getPosX();

            float floatValue2 = (float) Math.sin(f);
            double doubleValue2 = doubleValue - (double) floatValue2 * d;
            doubleValue = player.getPosZ();

            floatValue2 = (float) Math.cos(f);
            double doubleValue3 = doubleValue + (double) floatValue2 * d;
            if (player.getPosY() < (double) ((int) player.getPosY()) + 0.5D
                    && !MinecraftInstance.classProvider.isBlockAir(BlockUtils.getBlock(new WBlockPos(doubleValue2, player.getPosY(), doubleValue3)))) {
                return;
            }
            player.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(doubleValue2, player.getPosY(), doubleValue3, true));
            d += 0.2D;
        }
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    public AACPort() {
        super("AACPort");
    }
}
