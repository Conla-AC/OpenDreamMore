package net.ccbluex.liquidbounce.features.module.modules.hyt;

import java.util.LinkedList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.INetHandlerPlayClientImpl;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.PacketUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.server.SPacketConfirmTransaction;
import net.minecraft.network.play.server.SPacketEntity;
import net.minecraft.network.play.server.SPacketEntity.S15PacketEntityRelMove;
import net.minecraft.network.play.server.SPacketEntity.S16PacketEntityLook;
import net.minecraft.network.play.server.SPacketEntity.S17PacketEntityLookMove;
import net.minecraft.network.play.server.SPacketEntityAttach;
import net.minecraft.network.play.server.SPacketEntityTeleport;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "HytVelocity", description = "5k1d.", category = ModuleCategory.HYT)
public final class HytVelocity extends Module {
    private final ListValue modeValue;
    private final IntegerValue grimACAirTicksValue;
    private final IntegerValue grimACGroundTicksValue;
    private final BoolValue canConfirmTransactionAddListValue;
    private final IntegerValue confirmTransactionListAddTickValue;
    private final BoolValue canConfirmTransactionListAddSendPacketValue;
    private final BoolValue cancelS12Value;
    private final BoolValue cancelServerTransactionPacketValue;
    private final BoolValue cancelServerMovePacketValue;
    private final BoolValue cancelClientPacketValue;
    private final BoolValue movingCancelS32Value;
    private final IntegerValue s32CancelTicksValue;
    private final BoolValue safeModeValue;
    private final BoolValue onlyGroundValue;
    private final BoolValue onlyMoveValue;
    private final BoolValue noFireValue;
    private final BoolValue noMoveValue;
    private final ListValue autoDisableValue;
    private final IntegerValue autoDisableSilentTicksValue;
    private final BoolValue noTnTVelocityValue;
    private final ListValue sendPacketModeValue;
    private final BoolValue debugValue;
    private int we;
    private int his;
    private final LinkedList<Packet<INetHandlerPlayClient>> from;
    private final LinkedList<Packet<INetHandlerPlayClient>> not;
    private final LinkedList<Packet<INetHandlerPlayServer>> n;
    private int t;
    private int by;
    private int she;
    private int or;

    @Override
    public void onEnable() {
        this.from.clear();

        this.not.clear();

        this.his = 0;

        this.t = 0;

        this.or = 0;
    }

    @Override
    public void onDisable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            player.setSpeedInAir(0.02F);
        }

        byte byteValue = 0;
        this.we = byteValue;

        while (this.from.size() > 0) {
            if (!this.sendPacketModeValue.equals("Reverse", true)) {
                Packet packet = this.from.pop();

                INetHandlerPlayClient wrapped = ((INetHandlerPlayClientImpl) MinecraftInstance.mc.getNetHandler()).getWrapped();
                packet.func_148833_a(wrapped);
            } else {
                Packet packet2 = this.from.poll();

                INetHandlerPlayClient wrapped2 = ((INetHandlerPlayClientImpl) MinecraftInstance.mc.getNetHandler()).getWrapped();
                packet2.func_148833_a(wrapped2);
            }
        }

        while (this.not.size() > 0) {
            if (!this.sendPacketModeValue.equals("Reverse", true)) {
                Packet packet3 = this.not.pop();

                INetHandlerPlayClient wrapped3 = ((INetHandlerPlayClientImpl) MinecraftInstance.mc.getNetHandler()).getWrapped();
                packet3.func_148833_a(wrapped3);
            } else {
                Packet packet4 = this.not.poll();

                INetHandlerPlayClient wrapped4 = ((INetHandlerPlayClientImpl) MinecraftInstance.mc.getNetHandler()).getWrapped();
                packet4.func_148833_a(wrapped4);
            }
        }

        while (this.n.size() > 0) {
            Packet packet5 = !this.sendPacketModeValue.equals("Reverse", true) ? this.n.pop() : this.n.poll();
            Intrinsics.checkExpressionValueIsNotNull(packet5, "");
            PacketUtils.be(packet5);
        }

        byte byteValue2 = 0;
        this.t = byteValue2;
        this.from.clear();
        this.not.clear();
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        INetHandlerPlayClient iNetHandlerPlayClient;
        int his;
        int intValue;
        intValue = -1;
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        if (MinecraftInstance.mc.getTheWorld() == null) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.isInWater()) {
            return;
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        if (player2.isInLava()) {
            return;
        }
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        if (player3.isInWeb()) {
            return;
        }
        if (((Boolean) ((Value) this.onlyGroundValue).get()).booleanValue()) {
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            if (!player4.getOnGround()) {
                return;
            }
        }
        if (((Boolean) ((Value) this.onlyMoveValue).get()).booleanValue() && !MovementUtils.of()) {
            return;
        }
        his = this.or;
        this.or = his + 1;
        if (!(this.she <= 0 || this.or < 0 && this.or < this.she)) {

            this.or = 0;

            if (this.his > 0) {
                his = this.his;

                this.his = his + intValue;
            }
        }
        if (((this.modeValue.equals("GrimAC-Full", true)))) {
            if (this.t > 0) {
                his = this.t;

                this.t = his + intValue;
            }
            if (!((!(this.from.isEmpty())) && (this.his == 0))) {
                int intValue2 = this.t;
                if ((intValue2 > 0)) {

                    while (this.from.size() > 0) {
                        ListValue listValue = this.sendPacketModeValue;

                        Packet packetFrom;
                        if (!listValue.equals("Reverse", true)) {
                            packetFrom = (Packet) this.from.pop();
                        } else {
                            packetFrom = (Packet) this.from.poll();
                        }

                        iNetHandlerPlayClient = ((INetHandlerPlayClientImpl) MinecraftInstance.mc.getNetHandler()).getWrapped();
                        packetFrom.func_148833_a((INetHandler) iNetHandlerPlayClient);
                    }
                }
            } else {

                while (this.from.size() > 0) {
                    ListValue listValue = this.sendPacketModeValue;

                    Packet packetFrom;
                    if (!listValue.equals("Reverse", true)) {
                        packetFrom = (Packet) this.from.pop();
                    } else {
                        packetFrom = (Packet) this.from.poll();
                    }

                    iNetHandlerPlayClient = ((INetHandlerPlayClientImpl) MinecraftInstance.mc.getNetHandler()).getWrapped();
                    packetFrom.func_148833_a((INetHandler) iNetHandlerPlayClient);
                }
            }
        }
        if (this.modeValue.equals("GrimAC-Cancel", true)
                && ((Boolean)((Value) this.canConfirmTransactionListAddSendPacketValue).get()).booleanValue()
                && !this.not.isEmpty()
                && this.his == 0) {
            while (this.not.size() > 0) {
                ListValue listValue2 = this.sendPacketModeValue;

                Packet packetNot;
                if (!listValue2.equals("Reverse", true)) {
                    packetNot = (Packet) this.not.pop();
                } else {
                    packetNot = (Packet) this.not.poll();
                }

                iNetHandlerPlayClient = ((INetHandlerPlayClientImpl) MinecraftInstance.mc.getNetHandler()).getWrapped();
                packetNot.func_148833_a((INetHandler) iNetHandlerPlayClient);
            }
        }
        if (this.modeValue.equals("GrimAC-Motion", true)) {
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }
            if (player5.getOnGround()) {
                IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                if (player6 == null) {
                    Intrinsics.throwNpe();
                }
                if (player6.getHurtTime() > 0) {
                    IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                    if (player7 == null) {
                        Intrinsics.throwNpe();
                    }
                    player7.setMotionX(player7.getMotionX() + -1.0E-7D);
                    IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                    if (player8 == null) {
                        Intrinsics.throwNpe();
                    }
                    player8.setMotionY(player8.getMotionY() + -1.0E-7D);
                    IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                    if (player9 == null) {
                        Intrinsics.throwNpe();
                    }
                    player9.setMotionZ(player9.getMotionZ() + -1.0E-7D);
                    IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                    if (player10 == null) {
                        Intrinsics.throwNpe();
                    }
                    player10.setAirBorne(true);
                }
            }
        }
        if (!this.modeValue.equals("GrimAC-Custom", true)) {
            return;
        }
        if (this.t > 0) {
            if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                ClientUtils.displayChatMessage("Off " + this.t);
            }

            his = this.t;

            this.t = his + intValue;
        }
        MinecraftInstance.mc.getNetHandler();
        if (!((!((!(this.not.isEmpty())) && (this.his == 0))) && (this.t <= 0))) {
            while (true) {
                Packet packet3;
                if ((this.not.size() <= 0)) {
                    if (this.n.isEmpty()) {
                        return;
                    }
                    if (this.his != 0) {
                        return;
                    }
                    while (true) {
                        Packet packet4;

                        if (this.n.size() <= 0) {
                            return;
                        }

                        if (!this.sendPacketModeValue.equals("Reverse", true)) {
                            packet4 = (Packet) this.n.pop();
                        } else {
                            packet4 = (Packet) this.n.poll();
                        }
                        if (packet4 == null) {
                            continue;
                        }

                        PacketUtils.be(packet4);

                        if (!((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                            continue;
                        }
                        ClientUtils.displayChatMessage("CPacket");
                    }
                } else {
                    if (!(this.sendPacketModeValue.equals("Reverse", true))) {
                        packet3 = (Packet) this.not.pop();
                        if ((packet3 != null)) {

                            Minecraft minecraft3 = MinecraftInstance.mc2;
                            Intrinsics.checkExpressionValueIsNotNull(minecraft3, "");
                            packet3.func_148833_a((INetHandler) minecraft3.func_147114_u());
                        }
                    } else {
                        Packet packet2 = (Packet) this.not.poll();
                        if (packet2 != null) {
                            Minecraft minecraft2 = MinecraftInstance.mc2;
                            Intrinsics.checkExpressionValueIsNotNull(minecraft2, "");
                            packet2.func_148833_a((INetHandler) minecraft2.func_147114_u());
                        }
                    }
                    if (!(((Boolean) ((Value) this.debugValue).get()).booleanValue())) {
                        continue;
                    } else {
                        ClientUtils.displayChatMessage("SPacket");
                    }
                }
            }
        } else {
            if (this.n.isEmpty()) {
                return;
            }
            if (this.his != 0) {
                return;
            }
            while (true) {
                Packet packet4;

                if (this.n.size() <= 0) {
                    return;
                }

                if (!this.sendPacketModeValue.equals("Reverse", true)) {
                    packet4 = (Packet) this.n.pop();
                } else {
                    packet4 = (Packet) this.n.poll();
                }
                if (packet4 == null) {
                    continue;
                }

                PacketUtils.be(packet4);

                if (!((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                    continue;
                }
                ClientUtils.displayChatMessage("CPacket");
            }
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        String simpleName;

        byte byteValue = 5;

        byte byteValue2 = -1;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        if (MinecraftInstance.mc.getThePlayer() != null
                && MinecraftInstance.mc.getTheWorld() != null) {
            IPacket packet = packetEvent.getPacket();
            int his;

            Packet wrapped = ((PacketImpl) packet).getWrapped();
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            if (this.modeValue.equals("GrimAC-Custom", true)
                    && wrapped instanceof SPacketPlayerPosLook) {
                if (!this.autoDisableValue.equals("Silent", true)) {
                    this.toggle();
                } else {
                    this.t = ((Number) this.autoDisableSilentTicksValue.get()).intValue();
                }
            }

            if ((Boolean) this.onlyGroundValue.get()) {
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }

                if (!player2.getOnGround()) {
                    return;
                }
            }

            if (!(Boolean) this.onlyMoveValue.get() || MovementUtils.of()) {
                if (!(!this.modeValue.equals("GrimAC-Full", true)
                                && !this.modeValue.equals("GrimAC-Custom", true))
                        && this.t != 0) {
                    return;
                }

                if (wrapped instanceof SPacketExplosion
                        && (Boolean) this.noTnTVelocityValue.get()) {
                    packetEvent.be();
                }

                if (wrapped instanceof SPacketEntityVelocity) {
                    if (MinecraftInstance.mc.getThePlayer() == null) {
                        return;
                    }

                    IWorldClient world = MinecraftInstance.mc.getTheWorld();
                    if (world == null) {
                        Intrinsics.throwNpe();
                    }

                    IEntity entity = world.getEntityByID(((SPacketEntityVelocity) wrapped).func_149412_c());
                    if (entity == null) {
                        return;
                    }

                    if (!Intrinsics.areEqual(entity, MinecraftInstance.mc.getThePlayer())) {
                        return;
                    }

                    if ((Boolean) this.safeModeValue.get() && this.his != 0) {
                        return;
                    }

                    if ((Boolean) this.debugValue.get()) {
                        ClientUtils.displayChatMessage("§dVelocity §r>> " + ((SPacketEntityVelocity) wrapped).field_149416_c);
                    }

                    if ((Boolean) this.noFireValue.get()) {
                        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                        if (player3 == null) {
                            Intrinsics.throwNpe();
                        }

                        if (player3.isBurning()) {
                            return;
                        }
                    }

                    String mode = (String) this.modeValue.get();
                    int intValue;
                    if (mode == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    simpleName = mode.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(simpleName, "");
                    String text = simpleName;
                    int intValue2 = text.hashCode();

                    switch (intValue2) {
                        case 1921018667:
                            if (text.equals("grimac-full")) {
                                packetEvent.be();
                                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                                if (player4 == null) {
                                    Intrinsics.throwNpe();
                                }

                                byte byteValue3;
                                if (!player4.getOnGround()) {
                                    byteValue3 = 6;
                                } else {
                                    byteValue3 = 12;
                                }

                                this.his = byteValue3;
                            }
                            break;
                        case -841301994:
                            if (text.equals("grimac-cancel")) {
                                packetEvent.be();
                                IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                                if (player5 == null) {
                                    Intrinsics.throwNpe();
                                }

                                int intValue3;
                                if (!player5.getOnGround()) {
                                    intValue3 = ((Number) this.grimACAirTicksValue.get()).intValue();
                                } else {
                                    intValue3 = ((Number) this.grimACGroundTicksValue.get()).intValue();
                                }

                                this.by = intValue3;

                                this.his = this.by;
                            }
                            break;
                        case -822665971:
                            boolean flag = text.equals("grimac-custom");
                            if (flag) {
                                if (!(Boolean) this.noMoveValue.get()) {
                                    if ((Boolean) this.cancelS12Value.get()) {
                                        if ((Boolean) this.debugValue.get()) {
                                            ClientUtils.displayChatMessage("S12 Cancelled");
                                        }

                                        packetEvent.be();
                                    }
                                } else {
                                    if ((Boolean) this.cancelS12Value.get()) {
                                        if (!MovementUtils.of()) {
                                            if (!player.getOnGround()) {
                                                if ((Boolean) this.debugValue.get()) {
                                                    ClientUtils.displayChatMessage("S12 Cancelled");
                                                }

                                                packetEvent.be();
                                            } else {
                                                if ((Boolean) this.debugValue.get()) {
                                                    ClientUtils.displayChatMessage("S12 Changed");
                                                }

                                                ((SPacketEntityVelocity) wrapped).field_149415_b = 0;
                                                ((SPacketEntityVelocity) wrapped).field_149416_c = 0;
                                                ((SPacketEntityVelocity) wrapped).field_149414_d = 0;
                                            }
                                        } else {
                                            if ((Boolean) this.debugValue.get()) {
                                                ClientUtils.displayChatMessage("S12 Cancelled");
                                            }

                                            packetEvent.be();
                                        }
                                    }
                                }

                                int intValue4;
                                if (!player.getOnGround()) {
                                    intValue4 = ((Number) this.grimACAirTicksValue.get()).intValue();
                                } else {
                                    intValue4 = ((Number) this.grimACGroundTicksValue.get()).intValue();
                                }

                                this.his = intValue4;
                            }
                            break;
                        case -582246638:
                            boolean flag2 = text.equals("grimac-basic");
                            if (flag2) {
                                packetEvent.be();

                                intValue = ((Number) this.grimACAirTicksValue.get()).intValue();

                                this.his = Math.max(intValue, ((Number) this.grimACGroundTicksValue.get()).intValue());
                            }
                    }
                }

                if (wrapped instanceof SPacketConfirmTransaction) {
                    if (this.modeValue.equals("GrimAC-Cancel", true)) {
                        if ((Boolean) this.canConfirmTransactionAddListValue.get()
                                && this.his
                                        <= ((Number) this.confirmTransactionListAddTickValue.get()).intValue()) {
                            this.not.add(wrapped);
                        }

                        packetEvent.be();
                        his = this.his;

                        this.his = this.his + byteValue2;
                    }

                    if (this.modeValue.equals("GrimAC-Basic", true) && this.his > 0) {
                        packetEvent.be();
                        his = this.his;

                        this.his = this.his + byteValue2;
                    }
                }

                if (this.modeValue.equals("GrimAC-Full", true)) {
                    if (wrapped instanceof SPacketPlayerPosLook) {
                        byte byteValue4 = 30;
                        this.t = byteValue4;
                    }

                    if (!(wrapped instanceof SPacketConfirmTransaction)) {
                        Class type = wrapped.getClass();
                        simpleName = type.getSimpleName();
                        Intrinsics.checkExpressionValueIsNotNull(simpleName, "");

                        if (StringsKt__StringsJVMKt.startsWith(simpleName, "S", true)
                                && !(this.his <= 0 && this.his <= 0)) {
                            IWorldClient world2 = MinecraftInstance.mc.getTheWorld();
                            if (world2 == null) {
                                return;
                            }
                            IEntity entity2 = world2.getEntityByID(new SPacketEntityVelocity().func_149412_c());
                            if (entity2 == null) {
                                return;
                            }
                            if (Intrinsics.areEqual(entity2, MinecraftInstance.mc.getThePlayer())) {
                                return;
                            }
                            packetEvent.be();
                            if (wrapped == null) {
                                throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.Packet<net.minecraft.network.play.INetHandlerPlayClient>");
                            }
                            this.from.add(wrapped);
                            his = this.his;
                            this.his = this.his + byteValue2;
                        }
                    }

                    if (this.his > 0) {
                        if (!(wrapped instanceof S17PacketEntityLookMove)
                                && !(wrapped instanceof S16PacketEntityLook)
                                && !(wrapped instanceof S15PacketEntityRelMove)
                                && !(wrapped instanceof SPacketEntityAttach)
                                && !(wrapped instanceof SPacketEntityTeleport)
                                && !(wrapped instanceof SPacketEntity)) {
                            if (wrapped instanceof SPacketEntityVelocity) {
                                IWorldClient world3 = MinecraftInstance.mc.getTheWorld();
                                if (world3 == null) {
                                    return;
                                }
                                IEntity entity3 = world3.getEntityByID(new SPacketEntityVelocity().func_149412_c());
                                if (entity3 == null) {
                                    return;
                                }
                                if (!Intrinsics.areEqual(entity3, MinecraftInstance.mc.getThePlayer())) {
                                    packetEvent.be();
                                    this.from.add(wrapped);
                                }
                            }
                        } else {
                            packetEvent.be();
                            this.from.add(wrapped);
                        }
                    }

                    if (wrapped instanceof SPacketConfirmTransaction && this.his > 0) {
                        packetEvent.be();
                        if (this.his <= byteValue) {
                            this.from.add(wrapped);
                        }

                        his = this.his;

                        this.his = this.his + byteValue2;
                    }
                }

                if (this.modeValue.equals("GrimAC-Custom", true)) {
                    if ((Boolean) this.cancelServerTransactionPacketValue.get()) {
                        if (!(wrapped instanceof SPacketConfirmTransaction)) {
                            Class type2 = wrapped.getClass();
                            simpleName = type2.getSimpleName();
                            Intrinsics.checkExpressionValueIsNotNull(simpleName, "");
                            if (StringsKt__StringsJVMKt.startsWith(simpleName, "S", true)
                                    && this.his > 0) {
                                if (wrapped instanceof SPacketEntityVelocity) {
                                    IWorldClient world4 = MinecraftInstance.mc.getTheWorld();
                                    if (world4 == null) {
                                        return;
                                    }

                                    IEntity entity4 = world4.getEntityByID(((SPacketEntityVelocity) wrapped).func_149412_c());
                                    if (entity4 == null) {
                                        return;
                                    }

                                    if (Intrinsics.areEqual(entity4, player)) {
                                        return;
                                    }
                                }

                                packetEvent.be();
                                if (wrapped == null) {
                                    throw new TypeCastException(
                                            "null cannot be cast to non-null type net.minecraft.network.Packet<net.minecraft.network.play.INetHandlerPlayClient>");
                                }

                                this.not.add(wrapped);
                                his = this.his;

                                this.his = this.his + byteValue2;
                            }
                        }

                        if ((wrapped instanceof SPacketConfirmTransaction
                                        || wrapped instanceof SPacketConfirmTransaction)
                                && this.his > 0) {
                            packetEvent.be();

                            if ((Boolean) this.debugValue.get()) {
                                ClientUtils.displayChatMessage("S32 Cancelled " + this.his);
                            }
                        }
                    }

                    if ((Boolean) this.cancelServerMovePacketValue.get()) {

                        if (this.his > 0) {
                            if (!(wrapped instanceof S17PacketEntityLookMove)
                                    && !(wrapped instanceof S16PacketEntityLook)
                                    && !(wrapped instanceof S15PacketEntityRelMove)
                                    && (!(wrapped instanceof SPacketEntityAttach)
                                            || !(wrapped instanceof SPacketEntityAttach))
                                    && !(wrapped instanceof SPacketEntityTeleport)
                                    && !(wrapped instanceof SPacketEntity)) {
                                if (wrapped instanceof SPacketEntityVelocity) {
                                    IWorldClient world5 = MinecraftInstance.mc.getTheWorld();
                                    if (world5 == null) {
                                        return;
                                    }
                                    IEntity entity5 = world5.getEntityByID(new SPacketEntityVelocity().func_149412_c());
                                    if (entity5 == null) {
                                        return;
                                    }
                                    if (!Intrinsics.areEqual(entity5, player)) {
                                        packetEvent.be();
                                        this.not.add(wrapped);
                                    }
                                }
                            } else {
                                packetEvent.be();
                                this.not.add(wrapped);
                            }
                        }

                        if (wrapped instanceof SPacketConfirmTransaction && this.his > 0) {
                            packetEvent.be();

                            if ((Boolean) this.movingCancelS32Value.get()
                                    && this.his
                                            <= ((Number) this.s32CancelTicksValue.get()).intValue()) {
                                this.not.add(wrapped);

                                if ((Boolean) this.debugValue.get()) {
                                    ClientUtils.displayChatMessage("S32 Cancelled");
                                }
                            }

                            his = this.his;

                            this.his = this.his + byteValue2;

                            if ((Boolean) this.debugValue.get()) {
                                ClientUtils.displayChatMessage("S32 Cancelled " + this.his);
                            }
                        }
                    }

                    if ((Boolean) this.cancelClientPacketValue.get()) {

                        if (!(wrapped instanceof CPacketConfirmTransaction)) {
                            Class type3 = wrapped.getClass();
                            simpleName = type3.getSimpleName();
                            Intrinsics.checkExpressionValueIsNotNull(simpleName, "");
                            if (StringsKt__StringsJVMKt.startsWith(simpleName, "C", true)
                                    && this.his > 0) {
                                packetEvent.be();
                                his = this.his;

                                this.his = this.his + byteValue2;
                                if (wrapped == null) {
                                    throw new TypeCastException(
                                            "null cannot be cast to non-null type net.minecraft.network.Packet<net.minecraft.network.play.INetHandlerPlayServer>");
                                }

                                this.n.add(wrapped);
                            }
                        }

                        if (wrapped instanceof SPacketConfirmTransaction && this.his > 0) {
                            packetEvent.be();

                            if ((Boolean) this.debugValue.get()) {
                                ClientUtils.displayChatMessage("S32 Cancelled " + this.his);
                            }
                        }
                    }
                }
            }
        }
    }

    @EventTarget
    public final void onWorld(@NotNull WorldEvent worldEvent) {
        Intrinsics.checkParameterIsNotNull(worldEvent, "");

        this.from.clear();

        this.not.clear();
    }

    @Override
    @NotNull
    public String getTag() {
        return "GrimAC";
    }

    public HytVelocity() {
        String[] stringArray = new String[] { "GrimAC-Motion", "GrimAC-Full", "GrimAC-Cancel", "GrimAC-Custom", "GrimAC-Basic" };

        this.modeValue = new ListValue("Mode", stringArray, "GrimAC-Motion");
        this.grimACAirTicksValue = new IntegerValue("GrimACAirTicks", 6, 0, 100);
        this.grimACGroundTicksValue = new IntegerValue("GrimACGroundTicks", 6, 0, 100);
        this.canConfirmTransactionAddListValue = new BoolValue("CanConfirmTransactionAddList", false);
        this.confirmTransactionListAddTickValue = new IntegerValue("ConfirmTransactionListAddTick", 6, 0, 50);
        this.canConfirmTransactionListAddSendPacketValue = new BoolValue("CanConfirmTransactionListAddSendPacket", false);
        this.cancelS12Value = new BoolValue("CancelS12", true);
        this.cancelServerTransactionPacketValue = new BoolValue("CancelServerTransactionPacket", false);
        this.cancelServerMovePacketValue = new BoolValue("CancelServerMovePacket", false);
        this.cancelClientPacketValue = new BoolValue("CancelClientPacket", false);
        this.movingCancelS32Value = new BoolValue("MovingCancelS32", false);
        this.s32CancelTicksValue = new IntegerValue("S32CancelTicks", 4, 0, 100);
        this.safeModeValue = new BoolValue("SafeMode", false);
        this.onlyGroundValue = new BoolValue("OnlyGround", false);
        this.onlyMoveValue = new BoolValue("OnlyMove", false);
        this.noFireValue = new BoolValue("noFire", false);
        this.noMoveValue = new BoolValue("NoMove", true);
        this.autoDisableValue = new ListValue("AutoDisable", new String[] {"Normal", "Silent"}, "Silent");
        this.autoDisableSilentTicksValue = new IntegerValue("AutoDisableSilentTicks", 4, 0, 100);
        this.noTnTVelocityValue = new BoolValue("NoTnTVelocity", false);
        this.sendPacketModeValue = new ListValue("SendPacketMode", new String[] {"Basic", "Reverse"}, "Reverse");
        this.debugValue = new BoolValue("Debug", false);
        this.from = new LinkedList();
        this.not = new LinkedList();
        this.n = new LinkedList();
        this.by = 6;
        this.she = 8;
    }
}
