package net.ccbluex.liquidbounce.features.module.modules.hyt;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.PacketUtils;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketKeepAlive;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "HytDisabler", description = "修复版", category = ModuleCategory.HYT)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HytDisabler extends Module {
    private final ListValue modeValue;
    private final IntegerValue lagDelayValue;
    private final IntegerValue lagDurationValue;
    private final BoolValue fakeLagBlockValue;
    private final BoolValue fakeLagPositionValue;
    private final BoolValue fakeLagAttackValue;
    private final BoolValue fakeLagC03SpoofValue;
    private final BoolValue debugValue;
    private final ArrayList<CPacketKeepAlive> it;
    private final ArrayList<CPacketConfirmTransaction> I;
    private boolean isSent;
    private final Stopwatch recoveredField_354802dc7655;
    private final Stopwatch you;
    private final LinkedList<Packet<INetHandlerPlayServer>> packetBuffer;

    @Override
    public void onDisable() {
        String mode = (String) ((Value) this.modeValue).get();

        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            default:
                {
                    return;
                }
            case "fakelag":
                break;
        }

        Iterator iterator2 = this.packetBuffer.iterator();
        while (true) {
            Packet packet;
            if (!iterator2.hasNext()) {
                this.packetBuffer.clear();
                return;
            }
            Packet packet2 = packet = (Packet) iterator2.next();
            Intrinsics.checkExpressionValueIsNotNull(packet2, "");
            PacketUtils.be(packet2);
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");

        String mode = (String) ((Value) this.modeValue).get();

        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            default:
                {
                    return;
                }
            case "fakelag":
                break;
        }

        Stopwatch evidence2 = this.recoveredField_354802dc7655;

        long l = ((Number) ((Value) this.lagDelayValue).get()).intValue();
        if (!evidence2.the(l)) {
            this.you.the();
        }

        long longValue = ((Number) ((Value) this.lagDurationValue).get()).intValue();

        if (!this.you.the(longValue)) {
            return;
        }

        this.recoveredField_354802dc7655.the();

        this.you.the();

        Iterator iterator2 = this.packetBuffer.iterator();
        while (true) {
            Packet packet;
            if (!iterator2.hasNext()) {
                this.isSent = true;

                this.packetBuffer.clear();
                return;
            }
            Packet packet2 = packet = (Packet) iterator2.next();
            Intrinsics.checkExpressionValueIsNotNull(packet2, "");
            PacketUtils.be(packet2);
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        IPacket iPacket;

        int intValue;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        iPacket = packetEvent.getPacket();

        String mode = (String) ((Value) this.modeValue).get();

        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            default:
                {
                    return;
                }
            case "fakelag":
                {
                    long l = ((Number) ((Value) this.lagDelayValue).get()).intValue();

                    if (!this.recoveredField_354802dc7655.the(l)) {
                        return;
                    }

                    if (this.isSent
                            && ((Boolean)((Value) this.fakeLagC03SpoofValue).get()).booleanValue()) {
                        PacketUtils.be(new CPacketPlayer(true));

                        if (((Number) ((Value) this.lagDurationValue).get()).intValue() >= 300) {
                            PacketUtils.be(new CPacketPlayer(true));
                        }

                        this.isSent = false;
                    }
                    if (iPacket instanceof CPacketKeepAlive
                            || iPacket instanceof CPacketConfirmTransaction) {
                        ((CancellableEvent) packetEvent).be();

                        this.packetBuffer.add((Packet) ((Object) iPacket));
                    }

                    if (((Boolean) ((Value) this.fakeLagAttackValue).get()).booleanValue()
                            && (iPacket instanceof CPacketUseEntity
                                    || iPacket instanceof CPacketAnimation)) {
                        ((CancellableEvent) packetEvent).be();

                        this.packetBuffer.add((Packet) ((Object) iPacket));
                        if (iPacket instanceof CPacketAnimation) {
                            return;
                        }
                    }

                    if (((Boolean) ((Value) this.fakeLagBlockValue).get()).booleanValue()
                            && (iPacket instanceof CPacketPlayerDigging
                                    || iPacket instanceof CPacketPlayerTryUseItem
                                    || iPacket instanceof CPacketAnimation)) {
                        ((CancellableEvent) packetEvent).be();

                        this.packetBuffer.add((Packet) ((Object) iPacket));
                    }

                    if (!((Boolean) ((Value) this.fakeLagPositionValue).get()).booleanValue()) {
                        return;
                    }
                    if (!(iPacket instanceof CPacketPlayer
                            || iPacket instanceof CPacketPlayer.Position
                            || iPacket instanceof CPacketPlayer.Rotation
                            || iPacket instanceof CPacketPlayer.PositionRotation
                            || iPacket instanceof CPacketEntityAction)) {
                        return;
                    }

                    ((CancellableEvent) packetEvent).be();

                    this.packetBuffer.add((Packet) ((Object) iPacket));
                    return;
                }
            case "basic":
                {
                    return;
                }
            case "lesslag":
                break;
        }

        if (!((intValue = iPacket instanceof CPacketKeepAlive ? 1 : 0) == 0 && intValue == 0)
                && ((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
            ClientUtils.displayChatMessage("Reduce Ur Lag");
        }
        if (!(iPacket instanceof SPacketPlayerPosLook)) {
            return;
        }
        double d = ((SPacketPlayerPosLook) ((Object) iPacket)).func_148932_c();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        Double doubleValue = player != null ? Double.valueOf(player.getPosX()) : null;
        if (doubleValue == null) {
            Intrinsics.throwNpe();
        }

        double doubleValue2 = d - ((Number) doubleValue).doubleValue();
        double doubleValue3 = ((SPacketPlayerPosLook) ((Object) iPacket)).func_148928_d();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        Double doubleValue4 = player2 != null ? Double.valueOf(player2.getPosY()) : null;
        if (doubleValue4 == null) {
            Intrinsics.throwNpe();
        }

        double doubleValue5 = doubleValue3 - ((Number) doubleValue4).doubleValue();
        double doubleValue6 = ((SPacketPlayerPosLook) ((Object) iPacket)).func_148933_e();
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        Double doubleValue7 = player3 != null ? Double.valueOf(player3.getPosZ()) : null;
        if (doubleValue7 == null) {
            Intrinsics.throwNpe();
        }

        double doubleValue8 = doubleValue6 - ((Number) doubleValue7).doubleValue();

        if (!(Math.sqrt(doubleValue2 * doubleValue2 + doubleValue5 * doubleValue5 + doubleValue8 * doubleValue8)
                <= 8.0D)) {
            ClientUtils.displayChatMessage("Too Far Away");
            return;
        }

        ((CancellableEvent) packetEvent).be();
        PacketUtils.be(
                new CPacketPlayer.PositionRotation(
                        ((SPacketPlayerPosLook) ((Object) iPacket)).func_148932_c(),
                        ((SPacketPlayerPosLook) ((Object) iPacket)).func_148928_d(),
                        ((SPacketPlayerPosLook) ((Object) iPacket)).func_148933_e(),
                        ((SPacketPlayerPosLook) ((Object) iPacket)).func_148931_f(),
                        ((SPacketPlayerPosLook) ((Object) iPacket)).func_148930_g(),
                        true));
        ClientUtils.displayChatMessage("Flag Reduced");
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public HytDisabler() {
        String[] stringArray = new String[] {"LessLag", "Basic", "FakeLag"};

        this.modeValue = new ListValue("Mode", stringArray, "LessLag");
        this.lagDelayValue = new IntegerValue("LagDelay", 0, 0, 2000);
        this.lagDurationValue = new IntegerValue("LagDuration", 200, 100, 1000);
        this.fakeLagBlockValue = new BoolValue("FakeLagBlock", true);
        this.fakeLagPositionValue = new BoolValue("FakeLagPosition", true);
        this.fakeLagAttackValue = new BoolValue("FakeLagAttack", true);
        this.fakeLagC03SpoofValue = new BoolValue("FakeLagC03Spoof", false);
        this.debugValue = new BoolValue("Debug", false);
        HytDisabler hytDisabler = this;

        ArrayList arrayList = new ArrayList();
        this.it = arrayList;
        hytDisabler = this;

        arrayList = new ArrayList();
        this.I = arrayList;
        this.recoveredField_354802dc7655 = new Stopwatch();
        this.you = new Stopwatch();
        this.packetBuffer = new LinkedList();
    }
}
