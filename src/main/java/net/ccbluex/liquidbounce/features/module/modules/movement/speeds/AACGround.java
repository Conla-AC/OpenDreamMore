package net.ccbluex.liquidbounce.features.module.modules.movement.speeds;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

public final class AACGround extends SpeedMode {
    @Override
    public void and() {
        if (!MovementUtils.of()) {
            return;
        }
        ITimer iTimer = MinecraftInstance.mc.getTimer();
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Speed> type = Speed.class;

        Speed speed = (Speed) he2.getModuleManager().requireModule(type);
        if (speed == null) {
            Intrinsics.throwNpe();
        }

        iTimer.setTimerSpeed(((Number) ((Value) speed.it()).get()).floatValue());
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        double d = player.getPosX();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        double posY = player2.getPosY();
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, posY, player3.getPosZ(), true));
    }

    @Override
    public void be() {}

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
    }

    @Override
    public void in() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
    }

    public AACGround() {
        super("AACGround");
    }
}
