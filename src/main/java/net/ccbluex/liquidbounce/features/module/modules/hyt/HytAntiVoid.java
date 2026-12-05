package net.ccbluex.liquidbounce.features.module.modules.hyt;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Fly;
import net.ccbluex.liquidbounce.features.module.modules.world.Scaffold;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "HytAntiVoid",
        description = "./TianGong but for fdpcn betstantivoid",
        category = ModuleCategory.HYT)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HytAntiVoid extends Module {
    private final IntegerValue pullbackTime;
    private final BoolValue autoScaffoldValue;
    private final BoolValue debugValue;
    @NotNull private Stopwatch of;
    @NotNull private double[] lastGroundPos;
    @NotNull private ArrayList<IPacket> packets;

    @NotNull
    public final Stopwatch the() {
        return this.of;
    }

    public final void the(@NotNull Stopwatch evidence2) {
        Intrinsics.checkParameterIsNotNull(evidence2, "");

        this.of = evidence2;
    }

    @NotNull
    public final double[] getLastGroundPos() {
        return this.lastGroundPos;
    }

    public final void setLastGroundPos(@NotNull double[] dArray) {
        Intrinsics.checkParameterIsNotNull(dArray, "");

        this.lastGroundPos = dArray;
    }

    @NotNull
    public final ArrayList getPackets() {
        return this.packets;
    }

    public final void setPackets(@NotNull ArrayList arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "");

        this.packets = arrayList;
    }

    @EventTarget
    public boolean isInVoid() {
        int intValue = 0;

        for (; (intValue <= 128); intValue++) {
            MovementUtils movementUtils = MovementUtils.the;
            double d = intValue;
            if (movementUtils.isOnGround(d)) {
                return false;
            }
        }
        return true;
    }

    @EventTarget
    public final void the(@NotNull PacketEvent packetEvent) {

        Object packet;

        Module module5;
        Module module6;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        packet = packetEvent.getPacket();
        Object t = ((PacketImpl) packet).getWrapped();
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Fly> type = Fly.class;
        Module module7 = he2.getModuleManager().getModule(type);
        if (module7 == null) {
            Intrinsics.throwNpe();
        }
        if ((module6 = module7).getState()) {
            return;
        }
        LiquidBounce he3 = LiquidBounce.INSTANCE;
        Class<Scaffold> type2 = Scaffold.class;
        Module module8 = he3.getModuleManager().getModule(type2);
        if (module8 == null) {
            Intrinsics.throwNpe();
        }
        if ((module5 = module8).getState()) {
            return;
        }
        if (!this.packets.isEmpty()) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            if (player.getTicksExisted() < 100) {
                this.packets.clear();
            }
        }
        if (!(t instanceof CPacketPlayer)) {
            return;
        }
        if (this.isInVoid()) {
            ((CancellableEvent) packetEvent).be();
            this.packets.add(packetEvent.getPacket());
            long l = ((Number) ((Value) this.pullbackTime).get()).intValue();
            if (!this.of.the(l)) {
                return;
            }
            ((CancellableEvent) packetEvent).be();
            return;
        }

        double[] dArray = this.lastGroundPos;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        dArray[0] = player2.getPosX();

        double[] dArray2 = this.lastGroundPos;
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        dArray2[1] = player3.getPosY();

        double[] dArray3 = this.lastGroundPos;
        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
        if (player4 == null) {
            Intrinsics.throwNpe();
        }
        dArray3[2] = player4.getPosZ();

        if (!this.packets.isEmpty()) {
            if (((Boolean) ((Value) this.autoScaffoldValue).get()).booleanValue()) {
                LiquidBounce he4 = LiquidBounce.INSTANCE;
                Class<Scaffold> type3 = Scaffold.class;

                Module module9 = he4.getModuleManager().getModule(type3);
                if (module9 == null) {
                    Intrinsics.throwNpe();
                }

                module9.setState(true);
            }

            Iterator iterator2 = this.packets.iterator();
            Intrinsics.checkExpressionValueIsNotNull(iterator2, "");

            this.debug("[HytAntiVoid] Release Packets - " + this.packets.size());
            while (iterator2.hasNext()) {
                Object e = iterator2.next();
                if (e == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketPlayer");
                }
                CPacketPlayer cPacketPlayer = (CPacketPlayer) e;
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(false));
            }

            this.packets.clear();
        }

        this.of.the();
    }

    @EventTarget
    public final void be(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        PacketImpl packetImpl = (PacketImpl) packetEvent.getPacket();
        if (!(packetImpl.getWrapped() instanceof SPacketPlayerPosLook)) {
            return;
        }

        if (this.packets.size() <= 1) return;
        this.debug("[HytAntiVoid] Pullbacks Detected, clear packets list!");

        this.packets.clear();
    }

    private final void debug(String text) {
        if (!((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
            return;
        }
        ClientUtils.displayChatMessage(text);
    }

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(((Number) ((Value) this.pullbackTime).get()).intValue());
    }

    public HytAntiVoid() {
        this.pullbackTime = new IntegerValue("PullbackTime", 850, 800, 1800);
        this.autoScaffoldValue = new BoolValue("AutoScaffold", false);
        this.debugValue = new BoolValue("Debug", false);
        this.of = new Stopwatch();
        this.lastGroundPos = new double[3];
        this.packets = new ArrayList();
    }
}
