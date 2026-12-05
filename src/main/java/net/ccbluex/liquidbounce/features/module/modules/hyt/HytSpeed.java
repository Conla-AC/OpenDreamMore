package net.ccbluex.liquidbounce.features.module.modules.hyt;

import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "HytSpeed", description = "AsOne & 司马人", category = ModuleCategory.HYT)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HytSpeed extends Module {
    private final FloatValue speedValue;
    private final FloatValue motionYValue;
    private boolean doAsFly;
    private int of;
    private int a;
    @NotNull private final LinkedBlockingQueue<IPacket> packets;

    public final boolean getDoAsFly() {
        return this.doAsFly;
    }

    public final void setDoAsFly(boolean flag) {
        this.doAsFly = flag;
    }

    public final int be() {
        return this.of;
    }

    public final void the(int intValue) {
        this.of = intValue;
    }

    public final int and() {
        return this.a;
    }

    public final void be(int intValue) {
        this.a = intValue;
    }

    @NotNull
    public final LinkedBlockingQueue getPackets() {
        return this.packets;
    }

    public final void a() {
        if (MovementUtils.of()) {
            MovementUtils.strafe(((Number) ((Value) this.speedValue).get()).floatValue());
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            player.setMotionY(((Number) ((Value) this.motionYValue).get()).floatValue());
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            double d = (double) (player2.getRotationYaw() / 180.0F) * 3.141592653589793D;
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            if (player3.getMotionY() < 0.0) {
                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                if (player4 == null) {
                    Intrinsics.throwNpe();
                }
                player4.setMotionY(-0.05D);
            }
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }
            IEntityPlayerSP player6 = player5;

            double doubleValue = Math.sin(d);

            Number number3 = (Number) ((Value) this.speedValue).get();
            player6.setMotionX(-doubleValue * number3.doubleValue());
            IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
            if (player7 == null) {
                Intrinsics.throwNpe();
            }
            player6 = player7;

            doubleValue = Math.cos(d);

            player6.setMotionZ(doubleValue * ((Number)((Value) this.speedValue).get()).doubleValue());
        }
    }

    @Override
    public void onEnable() {
        this.a = 0;
    }

    @Override
    public void onDisable() {

        this.doAsFly = false;

        int intValue = this.packets.size();
        if (intValue <= 0) return;

        for (IPacket iPacket : this.packets) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            IINetHandlerPlayClient iINetHandlerPlayClient = player.getSendQueue();

            Intrinsics.checkExpressionValueIsNotNull(iPacket, "");
            iINetHandlerPlayClient.addToSendQueue(iPacket);

            this.packets.remove(iPacket);
        }
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        if (MovementUtils.of()) {
            this.a = this.a + 1;
        } else {
            this.a = 0;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.getOnGround() && this.a > 1) {
            this.doAsFly = true;

            this.of = 0;

            this.a();
        }

        if (this.of < 1) return;

        this.doAsFly = false;

        int intValue = this.packets.size();
        if (intValue <= 0) return;

        Iterator iterator2 = this.packets.iterator();
        while (iterator2.hasNext()) {
            IPacket iPacket = (IPacket) iterator2.next();
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            IINetHandlerPlayClient iINetHandlerPlayClient = player2.getSendQueue();

            Intrinsics.checkExpressionValueIsNotNull(iPacket, "");
            iINetHandlerPlayClient.addToSendQueue(iPacket);

            this.packets.remove(iPacket);
        }
        return;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        if (!this.doAsFly) {
            return;
        }

        IPacket iPacket = packetEvent.getPacket();
        if (!(MinecraftInstance.classProvider.isCPacketPlayerPosition(iPacket)
                || MinecraftInstance.classProvider.isCPacketPlayerPosLook(iPacket)
                || MinecraftInstance.classProvider.isCPacketPlayer(iPacket))) {
            return;
        }

        ((CancellableEvent) packetEvent).be();

        this.packets.add(iPacket);

        this.of = this.of + 1;
    }

    public HytSpeed() {
        this.speedValue = new FloatValue("Speed", 0.5F, 0.15F, 8.0F);
        this.motionYValue = new FloatValue("MotionY", 0.42F, 0.1F, 2.0f);
        this.packets = new LinkedBlockingQueue();
    }
}
