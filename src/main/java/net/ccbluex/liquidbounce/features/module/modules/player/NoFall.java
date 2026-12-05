package net.ccbluex.liquidbounce.features.module.modules.player;

import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.render.FreeCam;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.block.BlockLiquidFunctionReference01;
import net.ccbluex.liquidbounce.utils.block.BlockLiquidFunctionReference02;
import net.ccbluex.liquidbounce.utils.block.BlockLiquidFunctionReference03;
import net.ccbluex.liquidbounce.utils.block.BlockLiquidFunctionReference04;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.combat.ProjectileBlockHit;
import net.ccbluex.liquidbounce.utils.combat.ProjectileTrajectorySimulator;
import net.ccbluex.liquidbounce.utils.time.ProgressCounter;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "NoFall",
        description = "Prevents you from taking fall damage.",
        category = ModuleCategory.PLAYER)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class NoFall extends Module {
    @JvmField @NotNull public final ListValue modeValue;
    private final FloatValue minFallDistance;
    private final ProgressCounter and;
    private final ProgressCounter of;
    private int a;
    private boolean in;
    private VecRotation currentMlgRotation;
    private int have;
    private WBlockPos currentMlgBlock;
    private boolean I;
    private boolean that;
    private final LinkedBlockingQueue<IPacket> packets;

    @Override
    public void onEnable() {
        if (StringsKt__StringsJVMKt.equals((String) ((Value) this.modeValue).get(), "AAC4", true)) {
            this.I = false;

            this.that = false;
        }
    }

    @EventTarget(ignoreCondition = true)
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        byte byteValue = 5;
        String text;

        byte byteValue2 = 2;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.getOnGround()) {
            this.in = false;
        }

        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        if (player2.getMotionY() > 0) {
            this.in = true;
        }

        if (this.getState()
                && !LiquidBounce.INSTANCE.getModuleManager().requireModule(FreeCam.class).getState()) {
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }

            if (!BlockUtils.the(player3.getEntityBoundingBox(), new BlockLiquidFunctionReference01(MinecraftInstance.classProvider))) {
                IClassProvider classProvider = MinecraftInstance.classProvider;
                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                if (player4 == null) {
                    Intrinsics.throwNpe();
                }

                double maxX = player4.getEntityBoundingBox().getMaxX();
                IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                if (player5 == null) {
                    Intrinsics.throwNpe();
                }

                double maxY = player5.getEntityBoundingBox().getMaxY();
                IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                if (player6 == null) {
                    Intrinsics.throwNpe();
                }

                double maxZ = player6.getEntityBoundingBox().getMaxZ();
                IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                if (player7 == null) {
                    Intrinsics.throwNpe();
                }

                double minX = player7.getEntityBoundingBox().getMinX();
                IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                if (player8 == null) {
                    Intrinsics.throwNpe();
                }

                double minY = player8.getEntityBoundingBox().getMinY() - 0.01D;
                IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                if (player9 == null) {
                    Intrinsics.throwNpe();
                }

                if (!BlockUtils.the(
                        classProvider.createAxisAlignedBB(maxX, maxY, maxZ, minX, minY, player9.getEntityBoundingBox().getMinZ()),
                        new BlockLiquidFunctionReference03(MinecraftInstance.classProvider))) {
                    String mode = (String) this.modeValue.get();

                    if (mode == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    text = mode.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text, "");
                    mode = text;
                    int intValue = mode.hashCode();

                    switch (intValue) {
                        case 96323:
                            boolean flag = mode.equals("aac");
                            byte byteValue3 = 0;
                            if (flag) {

                                IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                                if (player10 == null) {
                                    Intrinsics.throwNpe();
                                }

                                float fallDistance;

                                if (((fallDistance = player10.getFallDistance() - 2.0F) == 0.0F
                                                ? 0
                                                : (fallDistance < 0.0F ? -1 : 1))
                                        <= 0) {

                                    if (this.a == byteValue2) {
                                        IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                                        if (player11 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        float floatValue;

                                        if (((floatValue = player11.getFallDistance() - byteValue2)
                                                                == 0.0F
                                                        ? 0
                                                        : (floatValue < 0.0F ? -1 : 1))
                                                < 0) {
                                            IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
                                            if (player12 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            player12.setMotionY(Double.longBitsToDouble(1711100170L + (286991886147241097L << 28164)));

                                            byte byteValue4 = 3;
                                            this.a = byteValue4;
                                            return;
                                        }
                                    }
                                } else {
                                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                                    this.a = byteValue2;
                                }

                                switch (this.a) {
                                    case 4:
                                        IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
                                        if (player13 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player13.setMotionY(0.1D);
                                        this.a = byteValue;
                                        boolean flag2 = false;
                                        break;
                                    case 5:
                                        IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
                                        if (player14 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player14.setMotionY(0.1D);
                                        byte byteValue5 = 1;
                                        this.a = byteValue5;
                                    default:
                                        boolean flag3 = false;
                                        break;
                                    case 3:
                                        IEntityPlayerSP player15 = MinecraftInstance.mc.getThePlayer();
                                        if (player15 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        long longValue = -638014655L;
                                        long longValue2 = 9183740361409944754L;
                                        String text2 = "-3ngfdpc";
                                        byte byteValue6 = 27;
                                        player15.setMotionY(Double.longBitsToDouble(longValue + (longValue2 >>> 18753)));
                                        String text3 = "1r5v";
                                        byte byteValue7 = 33;
                                        byte byteValue8 = 16;
                                        String text4 = "9f7";
                                        byte byteValue9 = 26;
                                        byte byteValue10 = 4;
                                        this.a = byteValue10;
                                        boolean flag4 = false;
                                }
                            }
                            break;
                        case 3313751:
                            boolean flag5 = mode.equals("laac");
                            byte byteValue11 = 0;
                            if (flag5 && !this.in) {
                                IEntityPlayerSP player16 = MinecraftInstance.mc.getThePlayer();
                                if (player16 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (player16.getOnGround()) {
                                    IEntityPlayerSP player17 = MinecraftInstance.mc.getThePlayer();
                                    if (player17 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (!player17.isOnLadder()) {
                                        IEntityPlayerSP player18 = MinecraftInstance.mc.getThePlayer();
                                        if (player18 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        if (!player18.isInWater()) {
                                            IEntityPlayerSP player19 = MinecraftInstance.mc.getThePlayer();
                                            if (player19 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            if (!player19.isInWeb()) {
                                                IEntityPlayerSP player20 = MinecraftInstance.mc.getThePlayer();
                                                if (player20 == null) {
                                                    Intrinsics.throwNpe();
                                                }

                                                player20.setMotionY(-6);
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        case 1492139161:
                            boolean flag6 = mode.equals("aac3.3.11");
                            byte byteValue12 = 0;
                            if (flag6) {

                                IEntityPlayerSP player21 = MinecraftInstance.mc.getThePlayer();
                                if (player21 == null) {
                                    Intrinsics.throwNpe();
                                }

                                float floatValue2;

                                if (((floatValue2 = player21.getFallDistance() - byteValue2) == 0.0F
                                                ? 0
                                                : (floatValue2 < 0.0F ? -1 : 1))
                                        > 0) {
                                    IEntityPlayerSP player22 = MinecraftInstance.mc.getThePlayer();
                                    if (player22 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    player22.setMotionZ(0.0);
                                    IEntityPlayerSP player23 = MinecraftInstance.mc.getThePlayer();
                                    if (player23 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    IEntityPlayerSP player24 = MinecraftInstance.mc.getThePlayer();
                                    if (player24 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    player23.setMotionX(player24.getMotionZ());
                                    IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                                    IClassProvider classProvider2 = MinecraftInstance.classProvider;
                                    player5 = MinecraftInstance.mc.getThePlayer();
                                    if (player5 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double posX = player5.getPosX();
                                    player6 = MinecraftInstance.mc.getThePlayer();
                                    if (player6 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double posY = player6.getPosY() - 0.001D;
                                    player7 = MinecraftInstance.mc.getThePlayer();
                                    if (player7 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double posZ = player7.getPosZ();
                                    player8 = MinecraftInstance.mc.getThePlayer();
                                    if (player8 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    netHandler.addToSendQueue(classProvider2.createCPacketPlayerPosition(posX, posY, posZ, player8.getOnGround()));
                                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                                }
                            }
                            break;
                        case 1492139165:
                            boolean flag7 = mode.equals("aac3.3.15");
                            byte byteValue13 = 0;
                            if (flag7) {

                                IEntityPlayerSP player25 = MinecraftInstance.mc.getThePlayer();
                                if (player25 == null) {
                                    Intrinsics.throwNpe();
                                }

                                float floatValue3;

                                if (((floatValue3 = player25.getFallDistance() - byteValue2) == 0.0F
                                                ? 0
                                                : (floatValue3 < 0.0F ? -1 : 1))
                                        > 0) {
                                    if (!MinecraftInstance.mc.isIntegratedServerRunning()) {
                                        IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();
                                        IClassProvider classProvider3 = MinecraftInstance.classProvider;
                                        player5 = MinecraftInstance.mc.getThePlayer();
                                        if (player5 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posX2 = player5.getPosX();

                                        double naN = DoubleCompanionObject.INSTANCE.getNaN();
                                        player7 = MinecraftInstance.mc.getThePlayer();
                                        if (player7 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        netHandler2.addToSendQueue(classProvider3.createCPacketPlayerPosition(posX2, naN, player7.getPosZ(), false));
                                    }

                                    IEntityPlayerSP player26 = MinecraftInstance.mc.getThePlayer();
                                    if (player26 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    player26.setFallDistance(-9999);
                                }
                            }
                            break;
                        case -2011701869:
                            boolean flag8 = mode.equals("spartan");
                            boolean flag9 = false;
                            if (flag8) {
                                this.and.the();
                                IEntityPlayerSP player27 = MinecraftInstance.mc.getThePlayer();
                                if (player27 == null) {
                                    Intrinsics.throwNpe();
                                }

                                double fallDistance2;

                                if (((fallDistance2 = player27.getFallDistance() - 1.5D) == 0.0
                                                ? 0
                                                : (fallDistance2 < 0.0 ? -1 : 1))
                                        > 0) {
                                    byte byteValue14 = 10;

                                    if (this.and.the(byteValue14)) {
                                        IINetHandlerPlayClient netHandler3 = MinecraftInstance.mc.getNetHandler();
                                        IClassProvider classProvider4 = MinecraftInstance.classProvider;
                                        player5 = MinecraftInstance.mc.getThePlayer();
                                        if (player5 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posX3 = player5.getPosX();
                                        player6 = MinecraftInstance.mc.getThePlayer();
                                        if (player6 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posY2 = player6.getPosY() + 10;
                                        player7 = MinecraftInstance.mc.getThePlayer();
                                        if (player7 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        netHandler3.addToSendQueue(classProvider4.createCPacketPlayerPosition(posX3, posY2, player7.getPosZ(), true));
                                        IINetHandlerPlayClient netHandler4 = MinecraftInstance.mc.getNetHandler();
                                        IClassProvider classProvider5 = MinecraftInstance.classProvider;
                                        player5 = MinecraftInstance.mc.getThePlayer();
                                        if (player5 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posX4 = player5.getPosX();
                                        player6 = MinecraftInstance.mc.getThePlayer();
                                        if (player6 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posY3 = player6.getPosY() - 10;
                                        player7 = MinecraftInstance.mc.getThePlayer();
                                        if (player7 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        netHandler4.addToSendQueue(classProvider5.createCPacketPlayerPosition(posX4, posY3, player7.getPosZ(), true));

                                        this.and.be();
                                    }
                                }
                            }
                            break;
                        case -995865464:
                            boolean flag10 = mode.equals("packet");
                            boolean flag11 = false;
                            if (flag10) {
                                IEntityPlayerSP player28 = MinecraftInstance.mc.getThePlayer();
                                if (player28 == null) {
                                    Intrinsics.throwNpe();
                                }

                                float fallDistance3;

                                if (((fallDistance3 = player28.getFallDistance() - 2.0F) == 0.0F
                                                ? 0
                                                : (fallDistance3 < 0.0F ? -1 : 1))
                                        > 0) {
                                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                                }
                            }
                            break;
                        case -1031473397:
                            boolean flag12 = mode.equals("cubecraft");
                            byte byteValue15 = 0;
                            if (flag12) {

                                IEntityPlayerSP player29 = MinecraftInstance.mc.getThePlayer();
                                if (player29 == null) {
                                    Intrinsics.throwNpe();
                                }

                                float fallDistance4;

                                if (((fallDistance4 = player29.getFallDistance() - 2.0F) == 0.0F
                                                ? 0
                                                : (fallDistance4 < 0.0F ? -1 : 1))
                                        > 0) {
                                    IEntityPlayerSP player30 = MinecraftInstance.mc.getThePlayer();
                                    if (player30 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    player30.setOnGround(false);
                                    IEntityPlayerSP player31 = MinecraftInstance.mc.getThePlayer();
                                    if (player31 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    player31.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                                }
                            }
                    }

                    return;
                }
            }

            return;
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.isInWater()) return;

        IPacket iPacket = packetEvent.getPacket();

        String mode = (String) ((Value) this.modeValue).get();
        if (StringsKt__StringsJVMKt.equals(mode, "AAC4", true)
                && MinecraftInstance.classProvider.isCPacketPlayer(iPacket)
                && this.I) {
            ((CancellableEvent) packetEvent).be();

            if (this.that) {
                iPacket.asCPacketPlayer().setOnGround(true);

                this.that = false;
            }

            this.packets.add(iPacket);
        }
        if (!MinecraftInstance.classProvider.isCPacketPlayer(iPacket)) return;
        ICPacketPlayer iCPacketPlayer = iPacket.asCPacketPlayer();
        if (StringsKt__StringsJVMKt.equals(mode, "SpoofGround", true)) {
            iCPacketPlayer.setOnGround(true);
        }
        if (StringsKt__StringsJVMKt.equals(mode, "NoGround", true)) {
            iCPacketPlayer.setOnGround(false);
        }
        if (!StringsKt__StringsJVMKt.equals(mode, "Hypixel", true)) {
            return;
        }
        if (MinecraftInstance.mc.getThePlayer() == null) return;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        if (!((double) player2.getFallDistance() > 1.5D)) {
            return;
        }
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        iCPacketPlayer.setOnGround(player3.getTicksExisted() % 2 == 0);
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (BlockUtils.the(player.getEntityBoundingBox(), new BlockLiquidFunctionReference04(MinecraftInstance.classProvider))) {
            return;
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        double d = player2.getEntityBoundingBox().getMaxX();
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        double maxY = player3.getEntityBoundingBox().getMaxY();
        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
        if (player4 == null) {
            Intrinsics.throwNpe();
        }
        double maxZ = player4.getEntityBoundingBox().getMaxZ();
        IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
        if (player5 == null) {
            Intrinsics.throwNpe();
        }
        double minX = player5.getEntityBoundingBox().getMinX();
        IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
        if (player6 == null) {
            Intrinsics.throwNpe();
        }
        double minY = player6.getEntityBoundingBox().getMinY() - 0.01D;
        IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
        if (player7 == null) {
            Intrinsics.throwNpe();
        }

        if (BlockUtils.the(
                MinecraftInstance.classProvider.createAxisAlignedBB(d, maxY, maxZ, minX, minY, player7.getEntityBoundingBox().getMinZ()),
                new BlockLiquidFunctionReference02(MinecraftInstance.classProvider))) {
            return;
        }

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "laac", true)) {
            return;
        }

        if (this.in) {
            return;
        }
        IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
        if (player8 == null) {
            Intrinsics.throwNpe();
        }

        if (player8.getOnGround()) {
            return;
        }
        IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
        if (player9 == null) {
            Intrinsics.throwNpe();
        }

        if (player9.isOnLadder()) {
            return;
        }
        IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
        if (player10 == null) {
            Intrinsics.throwNpe();
        }

        if (player10.isInWater()) {
            return;
        }
        IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
        if (player11 == null) {
            Intrinsics.throwNpe();
        }

        if (player11.isInWeb()) {
            return;
        }
        IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
        if (player12 == null) {
            Intrinsics.throwNpe();
        }

        if (!(player12.getMotionY() < 0.0)) {
            return;
        }

        moveEvent.the(0.0);

        moveEvent.and(0.0);
    }

    @EventTarget
    private final void onMotionUpdate(MotionEvent motionEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.isInWater()) {
            return;
        }
        if (StringsKt__StringsJVMKt.equals((String) ((Value) this.modeValue).get(), "AAC4", true)
                && motionEvent.be() == EventState.PRE) {
            if (this.and()) {
                IEntityPlayerSP currentPlayer = MinecraftInstance.mc.getThePlayer();
                if (currentPlayer == null) {
                    Intrinsics.throwNpe();
                }
                if (currentPlayer.getOnGround() && this.I) {
                    this.I = false;
                    if (this.packets.size() <= 0) {
                        return;
                    }
                    flushPendingPackets();
                    return;
                }
                IEntityPlayerSP fallingPlayer = MinecraftInstance.mc.getThePlayer();
                if (fallingPlayer == null) {
                    Intrinsics.throwNpe();
                }
                if (fallingPlayer.getFallDistance() > 3.0F && this.I) {
                    this.that = true;
                    IEntityPlayerSP resetPlayer = MinecraftInstance.mc.getThePlayer();
                    if (resetPlayer == null) {
                        Intrinsics.throwNpe();
                    }
                    resetPlayer.setFallDistance(0.0F);
                }
                if (this.inAir(4.0D, 1.0)) {
                    return;
                }
                if (!this.I) {
                    this.I = true;
                }
            } else {
                if (!this.I) {
                    return;
                }
                this.I = false;
                if (this.packets.size() <= 0) {
                    return;
                }
                flushPendingPackets();
                return;
            }
        }
        if (!StringsKt__StringsJVMKt.equals((String) ((Value) this.modeValue).get(), "MLG", true)) {
            return;
        }
        if (motionEvent.be() == EventState.PRE) {
            prepareMlgPlacement();
        } else {
            finishMlgPlacement();
        }
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public final boolean the() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.getPosY() < 0.0) {
            return false;
        }
        int intValue = 0;
        while (true) {
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            if (intValue >= (int) player2.getPosY() + 2) {
                return false;
            }
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            IAxisAlignedBB iAxisAlignedBB = player3.getEntityBoundingBox().offset(0.0, -intValue, 0.0);
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            if (!iWorldClient.getCollidingBoundingBoxes(player4, iAxisAlignedBB).isEmpty()) {
                return true;
            }
            intValue += 2;
        }
    }

    public final int be() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (!player.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.JUMP))) {
            return 0;
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        IPotionEffect iPotionEffect = player2.getActivePotionEffect(MinecraftInstance.classProvider.getPotionEnum(PotionType.JUMP));
        if (iPotionEffect == null) {
            Intrinsics.throwNpe();
        }

        return iPotionEffect.getAmplifier() + 1;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public final boolean and() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.getPosY() < 0.0) {
            return false;
        }
        int intValue = 0;
        while (true) {
            double doubleValue = intValue;
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            if (!(doubleValue < player2.getPosY() + 2.0D)) {
                return false;
            }
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            double posX = player3.getPosX();
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            double d = player4.getPosY();
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }
            double posZ = player5.getPosZ();
            IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
            if (player6 == null) {
                Intrinsics.throwNpe();
            }
            double posX2 = player6.getPosX();
            double doubleValue2 = intValue;
            IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
            if (player7 == null) {
                Intrinsics.throwNpe();
            }
            IAxisAlignedBB iAxisAlignedBB = MinecraftInstance.classProvider.createAxisAlignedBB(posX, d, posZ, posX2, doubleValue2, player7.getPosZ());
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
            if (player8 == null) {
                Intrinsics.throwNpe();
            }
            if (!iWorldClient.getCollidingBoundingBoxes(player8, iAxisAlignedBB).isEmpty()) {
                return true;
            }
            intValue += 2;
        }
    }

    public final boolean inAir(double doubleValue, double doubleValue2) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.getPosY() < 0) {
            return false;
        }

        int intValue = 0;

        while (intValue < doubleValue) {
            IClassProvider classProvider = MinecraftInstance.classProvider;
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }

            double posX = player2.getPosX();
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }

            double posY = player3.getPosY();
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }

            double posZ = player4.getPosZ();
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }

            double posX2 = player5.getPosX();
            IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
            if (player6 == null) {
                Intrinsics.throwNpe();
            }

            double doubleValue3 = player6.getPosY() - intValue;
            IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
            if (player7 == null) {
                Intrinsics.throwNpe();
            }

            IAxisAlignedBB axisAlignedBB = classProvider.createAxisAlignedBB(posX, posY, posZ, posX2, doubleValue3, player7.getPosZ());
            IWorldClient world = MinecraftInstance.mc.getTheWorld();
            if (world == null) {
                Intrinsics.throwNpe();
            }

            player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }

            if (!world.getCollidingBoundingBoxes(player2, axisAlignedBB).isEmpty()) {
                return true;
            }

            intValue += (int) doubleValue2;
        }

        return false;
    }

    @EventTarget(ignoreCondition = true)
    public final void onJump(@Nullable JumpEvent jumpEvent) {
        this.in = true;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public NoFall() {
        String[] stringArray = new String[] { "AAC4", "SpoofGround", "NoGround", "Packet", "MLG", "AAC", "LAAC", "AAC3.3.11", "AAC3.3.15", "Spartan", "CubeCraft", "Hypixel" };

        this.modeValue = new ListValue("Mode", stringArray, "SpoofGround");
        this.minFallDistance = new FloatValue("MinMLGHeight", 5.0F, 2.0f, 50.0F);
        this.and = new ProgressCounter();
        this.of = new ProgressCounter();
        this.packets = new LinkedBlockingQueue();
    }

    private void flushPendingPackets() {
        Iterator iterator = this.packets.iterator();
        while (iterator.hasNext()) {
            IPacket packet = (IPacket) iterator.next();
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            IINetHandlerPlayClient queue = player.getSendQueue();
            Intrinsics.checkExpressionValueIsNotNull(packet, "");
            queue.addToSendQueue(packet);
        }
        this.packets.clear();
    }

    private void prepareMlgPlacement() {
        int intValue = -1;
        int intValue2 = 44;
        int intValue3 = -1;
        ProjectileBlockHit hit$the;
        Object value;
        boolean flag;
        double d;
        double doubleValue;
        WVec3 wVec3;

        VecRotation vecRotation = null;
        this.currentMlgRotation = vecRotation;
        this.of.the();
        if (!this.of.the(10)) return;
        IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
        if (player6 == null) {
            Intrinsics.throwNpe();
        }
        Number number = (Number) ((Value) this.minFallDistance).get();
        if (!(player6.getFallDistance() > number.floatValue())) {
            return;
        }
        IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
        if (player7 == null) {
            Intrinsics.throwNpe();
        }
        double posX = player7.getPosX();
        IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
        if (player8 == null) {
            Intrinsics.throwNpe();
        }
        double posY = player8.getPosY();
        IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
        if (player9 == null) {
            Intrinsics.throwNpe();
        }
        double posZ = player9.getPosZ();
        IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
        if (player10 == null) {
            Intrinsics.throwNpe();
        }
        double motionX = player10.getMotionX();
        IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
        if (player11 == null) {
            Intrinsics.throwNpe();
        }
        double motionY = player11.getMotionY();
        IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
        if (player12 == null) {
            Intrinsics.throwNpe();
        }
        double motionZ = player12.getMotionZ();
        IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
        if (player13 == null) {
            Intrinsics.throwNpe();
        }
        float f = player13.getRotationYaw();
        IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
        if (player14 == null) {
            Intrinsics.throwNpe();
        }
        float moveStrafing = player14.getMoveStrafing();
        IEntityPlayerSP player15 = MinecraftInstance.mc.getThePlayer();
        if (player15 == null) {
            Intrinsics.throwNpe();
        }
        value = new ProjectileTrajectorySimulator(posX, posY, posZ, motionX, motionY, motionZ, f, moveStrafing, player15.getMoveForward());
        double blockReachDistance = (double) MinecraftInstance.mc.getPlayerController().getBlockReachDistance() + 1.5D;
        IEntityPlayerSP player16 = MinecraftInstance.mc.getThePlayer();
        if (player16 == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue2 = 1.0 / player16.getMotionY() * -blockReachDistance;
        Object wVec322 = value;
        int intValue5 = (int) Math.ceil(doubleValue2);
        ProjectileBlockHit hit$the2 = ((ProjectileTrajectorySimulator) wVec322).the(intValue5);
        if (hit$the2 == null) return;
        hit$the = hit$the2;
        IEntityPlayerSP player17 = MinecraftInstance.mc.getThePlayer();
        if (player17 == null) {
            Intrinsics.throwNpe();
        }
        double posX2 = player17.getPosX();
        IEntityPlayerSP player18 = MinecraftInstance.mc.getThePlayer();
        if (player18 == null) {
            Intrinsics.throwNpe();
        }
        double posY2 = player18.getPosY();
        IEntityPlayerSP player19 = MinecraftInstance.mc.getThePlayer();
        if (player19 == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue3 = posY2 + (double) player19.getEyeHeight();
        IEntityPlayerSP player20 = MinecraftInstance.mc.getThePlayer();
        if (player20 == null) {
            Intrinsics.throwNpe();
        }
        WVec3 wVec32 = new WVec3(posX2, doubleValue3, player20.getPosZ());
        WBlockPos blockPos = hit$the.the();
        Intrinsics.checkExpressionValueIsNotNull(blockPos, "");
        WVec3 wVec33 = new WVec3(blockPos);
        wVec322 = wVec32;
        WVec3 wVec37 = wVec3 = new WVec3(wVec33.getXCoord() + 0.5D, wVec33.getYCoord() + 0.5D, wVec33.getZCoord() + 0.5D);
        Object value2 = wVec322;
        double blockReachDistance2 = MinecraftInstance.mc.getPlayerController().getBlockReachDistance();
        flag = ((WVec3) value2).distanceTo(wVec37) < blockReachDistance2 + Math.sqrt(0.75D);
        IEntityPlayerSP player21 = MinecraftInstance.mc.getThePlayer();
        if (player21 == null) {
            Intrinsics.throwNpe();
        }
        double motionY2 = player21.getMotionY();
        double y = ((WVec3i) hit$the.the()).getY() + 1;
        IEntityPlayerSP player22 = MinecraftInstance.mc.getThePlayer();
        if (player22 == null) {
            Intrinsics.throwNpe();
        }
        if (!(!((doubleValue =
                                (d = motionY2 - (y - player22.getPosY())) == 0.0
                                        ? 0
                                        : (d < 0.0 ? -1 : 1))
                        < 0)
                && doubleValue >= 0)) {
            flag = true;
        }
        if (!flag) {
            return;
        }

        for (int i = 36; i <= intValue2; i++) {
            IItem iItem;
            IItemStack iItemStack;
            IEntityPlayerSP player28 = MinecraftInstance.mc.getThePlayer();
            if (player28 == null) {
                Intrinsics.throwNpe();
            }
            if ((iItemStack = player28.getInventoryContainer().getSlot(i).getStack()) != null
                    && (Intrinsics.areEqual(iItemStack.getItem(), MinecraftInstance.classProvider.getItemEnum(ItemType.WATER_BUCKET))
                            || MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem())
                                    && Intrinsics.areEqual(
                                            (iItem = iItemStack.getItem()) != null
                                                            && (iItem = iItem.asItemBlock()) != null
                                                    ? ((IItemBlock) iItem).getBlock()
                                                    : null,
                                            MinecraftInstance.classProvider.getBlockEnum(BlockType.WEB)))) {
                intValue = i - 36;
                IEntityPlayerSP player29 = MinecraftInstance.mc.getThePlayer();
                if (player29 == null) {
                    Intrinsics.throwNpe();
                }
                if (player29.getInventory().getCurrentItem() == intValue) break;
            }
        }
        if (intValue == intValue3) {
            return;
        }

        this.have = intValue;

        this.currentMlgBlock = hit$the.the();
        IEntityPlayerSP player30 = MinecraftInstance.mc.getThePlayer();
        if (player30 == null) {
            Intrinsics.throwNpe();
        }
        if (player30.getInventory().getCurrentItem() != intValue) {
            IEntityPlayerSP player31 = MinecraftInstance.mc.getThePlayer();
            if (player31 == null) {
                Intrinsics.throwNpe();
            }
            player31.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue));
        }

        this.currentMlgRotation = RotationUtils.the(hit$the.the());

        VecRotation vecRotation2 = this.currentMlgRotation;
        if (vecRotation2 == null) {
            Intrinsics.throwNpe();
        }

        Rotation rotation = vecRotation2.be();
        IEntityPlayerSP player32 = MinecraftInstance.mc.getThePlayer();
        if (player32 == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayer iEntityPlayer4 = player32;

        rotation.toPlayer(iEntityPlayer4);
        return;
    }

    private void finishMlgPlacement() {
        Object value;
        IEntityPlayerSP player;
        IPlayerControllerMP iPlayerControllerMP;

        if (this.currentMlgRotation == null) return;
        IEntityPlayerSP player23 = MinecraftInstance.mc.getThePlayer();
        if (player23 == null) {
            Intrinsics.throwNpe();
        }
        Object value3 = value = player23.getInventory().getStackInSlot(this.have + 36);
        if (value3 == null) {
            Intrinsics.throwNpe();
        }
        if (!MinecraftInstance.classProvider.isItemBucket(((IItemStack) value3).getItem())) {

            MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.UP).getDirectionVec();
            iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
            player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            IEntityPlayer iEntityPlayer3 = player;
            IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient3 == null) {
                Intrinsics.throwNpe();
            }
            if (iPlayerControllerMP.sendUseItem(iEntityPlayer3, iWorldClient3, (IItemStack) value)) {
                this.of.be();
            }

        } else {

            IPlayerControllerMP iPlayerControllerMP2 = MinecraftInstance.mc.getPlayerController();
            IEntityPlayerSP player24 = MinecraftInstance.mc.getThePlayer();
            if (player24 == null) {
                Intrinsics.throwNpe();
            }
            IEntityPlayer iEntityPlayer2 = player24;
            IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient2 == null) {
                Intrinsics.throwNpe();
            }
            iPlayerControllerMP2.sendUseItem(iEntityPlayer2, iWorldClient2, (IItemStack) value);
        }

        IEntityPlayerSP player25 = MinecraftInstance.mc.getThePlayer();
        if (player25 == null) {
            Intrinsics.throwNpe();
        }

        if (player25.getInventory().getCurrentItem() == this.have) return;
        IEntityPlayerSP player26 = MinecraftInstance.mc.getThePlayer();
        if (player26 == null) {
            Intrinsics.throwNpe();
        }
        IINetHandlerPlayClient iINetHandlerPlayClient2 = player26.getSendQueue();
        IEntityPlayerSP player27 = MinecraftInstance.mc.getThePlayer();
        if (player27 == null) {
            Intrinsics.throwNpe();
        }
        iINetHandlerPlayClient2.addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(player27.getInventory().getCurrentItem()));
        return;
    }
}
