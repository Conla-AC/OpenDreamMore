package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Fly;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "Criticals",
        description = "Automatically deals critical hits.",
        category = ModuleCategory.COMBAT)
public final class Criticals extends Module {
    @NotNull private final ListValue modeValue;
    @NotNull private final IntegerValue delayValue;
    private final BoolValue sendC06Value;
    private final IntegerValue hurtTimeValue;
    private int a;
    private int in;
    @NotNull private final Stopwatch to;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    @NotNull
    public final IntegerValue getDelayValue() {
        return this.delayValue;
    }

    public final int and() {
        return this.a;
    }

    public final void the(int intValue) {
        this.a = intValue;
    }

    public final int of() {
        return this.in;
    }

    public final void be(int intValue) {
        this.in = intValue;
    }

    @NotNull
    public final Stopwatch a() {
        return this.to;
    }

    private final void sendCriticalPacket(
            double d, double doubleValue, double doubleValue2, boolean flag) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue3 = player.getPosX() + d;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue4 = player2.getPosY() + doubleValue;
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue5 = player3.getPosZ() + doubleValue2;

        if (!((Boolean) ((Value) this.sendC06Value).get()).booleanValue()) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(doubleValue3, doubleValue4, doubleValue5, flag));
            return;
        }
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
        if (player4 == null) {
            Intrinsics.throwNpe();
        }
        float f = player4.getRotationYaw();
        IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
        if (player5 == null) {
            Intrinsics.throwNpe();
        }
        iINetHandlerPlayClient.addToSendQueue(
                MinecraftInstance.classProvider.createCPacketPlayerPosLook(doubleValue3, doubleValue4, doubleValue5, f, player5.getRotationPitch(), flag));
    }

    static void the(
            Criticals criticals,
            double d,
            double doubleValue,
            double doubleValue2,
            boolean flag,
            int intValue,
            Object value) {
        if ((intValue & 1) != 0) {
            d = 0.0;
        }
        if ((intValue & 2) != 0) {
            doubleValue = 0.0;
        }
        if ((intValue & 4) != 0) {
            doubleValue2 = 0.0;
        }
        criticals.sendCriticalPacket(d, doubleValue, doubleValue2, flag);
    }

    @Override
    public void onEnable() {
        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "NoGround", true)) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        player.jump();
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        byte byteValue = 5;

        byte byteValue2 = 3;

        byte index = 2;
        int hurtTime;

        Intrinsics.checkParameterIsNotNull(attackEvent, "");
        if (MinecraftInstance.classProvider.isEntityLivingBase(attackEvent.getTargetEntity())) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player != null) {
                IEntity entity = attackEvent.getTargetEntity();
                if (entity == null) {
                    Intrinsics.throwNpe();
                }

                IEntityLivingBase entity2 = entity.asEntityLivingBase();
                if (player.getOnGround()
                        && !player.isOnLadder()
                        && !player.isInWeb()
                        && !player.isInWater()
                        && !player.isInLava()
                        && player.getRidingEntity() == null) {
                    hurtTime = entity2.getHurtTime();

                    if (hurtTime <= ((Number) this.hurtTimeValue.get()).intValue()) {
                        int intValue = LiquidBounce.INSTANCE.getModuleManager().getModule(Fly.class).getState() ? 1 : 0;
                        if (intValue != 0) {
                            return;
                        }

                        Stopwatch stopwatch = this.to;

                        long longValue = ((Number) this.delayValue.get()).intValue();

                        if (stopwatch.the(longValue)) {
                            double posX = player.getPosX();
                            double posY = player.getPosY();
                            double posZ = player.getPosZ();

                            String mode = (String) this.modeValue.get();
                            int intValue2;
                            if (mode == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }

                            String text = mode.toLowerCase();
                            Intrinsics.checkExpressionValueIsNotNull(text, "");
                            mode = text;
                            intValue = mode.hashCode();

                            switch (intValue) {
                                case 357158274:
                                    if (mode.equals("lowjump")) {
                                        player.setMotionY(Double.longBitsToDouble(4599841552492294673L - (4443714244608L >>> 2700)));
                                    }
                                    break;
                                case 495801958:
                                    if (mode.equals("hytvulcan")) {
                                        IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                                        IClassProvider classProvider = MinecraftInstance.classProvider;
                                        long longValue2 = -1784120941;

                                        netHandler.addToSendQueue(
                                                classProvider.createCPacketPlayerPosition(
                                                        posX,
                                                        posY
                                                                + Double.longBitsToDouble((longValue2 << 18048 ^ -4557855344256976115L) + (-1132764768L >>> 26496)),
                                                        posZ,
                                                        false));

                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble(-255409930442769624L >>> 10754),
                                                                        posZ,
                                                                        false));

                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble(4544218712210234787L << 9920 ^ 59633758L),
                                                                        posZ,
                                                                        false));
                                    }
                                    break;
                                case 3663:
                                    if (mode.equals("sb")) {
                                        this.a = this.in;

                                        this.in = this.a + 1;
                                        intValue2 = this.in;

                                        this.in = this.in + 1;
                                        if (this.in >= byteValue) {
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.0114514D, posZ, false));
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.001919D, posZ, false));
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.0, posZ, false));
                                            byte byteValue3 = 0;
                                            this.in = byteValue3;
                                        }
                                    }
                                    break;
                                case 103497:
                                    if (mode.equals("hop")) {
                                        player.setMotionY(0.1D);

                                        player.setFallDistance(0.1F);
                                        player.setOnGround(false);
                                    }
                                    break;
                                case 3322030:
                                    if (mode.equals("lite")) {
                                        the(this, 0.0, 0.015626D, 0.0, false, byteValue, null);

                                        the(this, 0.0, Double.longBitsToDouble(-525273429303716080L >>> 18050), 0.0, false, byteValue, null);
                                    }
                                    break;
                                case 3273774:
                                    if (mode.equals("jump")) {
                                        player.setMotionY(Double.longBitsToDouble(4601237667291888353L << 16000));
                                    }
                                    break;
                                case 3094776:
                                    if (mode.equals("duel")) {
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble(-31520463207665180L >>> 18178),
                                                                        posZ,
                                                                        false));

                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble(-1059274999L ^ -4580883241367252653L >>> 10496),
                                                                        posZ,
                                                                        false));

                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble(9125720968920381398L >>> 13505),
                                                                        posZ,
                                                                        false));
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.001314D, posZ, false));
                                        player.onCriticalHit(entity2);
                                    }
                                    break;
                                case 13677117:
                                    if (mode.equals("hyttest2")) {
                                        this.a = this.in;

                                        this.in = this.a + 1;

                                        if (this.in >= 12) {
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.01011D, posZ, false));
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 1.0E-10D, posZ, false));

                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                            posX,
                                                                            posY
                                                                                    + Double.longBitsToDouble(4587386757431770643L - (113489057939456L >>> 18705)),
                                                                            posZ,
                                                                            false));
                                            player.onCriticalHit(entity2);
                                            byte byteValue4 = 0;
                                            this.in = byteValue4;
                                        }
                                    }
                                    break;
                                case 110568525:
                                    if (mode.equals("tphop")) {
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble(1897901351L ^ 4581421828646484316L),
                                                                        posZ,
                                                                        false));
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.01D, posZ, false));
                                        player.setPosition(posX, posY + 0.01D, posZ);
                                    }
                                    break;
                                case 216546856:
                                    if (mode.equals("newpacket")) {
                                        the(this, 0.0, 0.05250000001304D, 0.0, true, byteValue, null);
                                        the(this, 0.0, 0.00150000001304D, 0.0, false, byteValue, null);
                                        the(this, 0.0, 0.01400000001304D, 0.0, false, byteValue, null);
                                        the(this, 0.0, 0.00150000001304D, 0.0, false, byteValue, null);
                                    }
                                    break;
                                case 1357692152:
                                    if (mode.equals("vulcanfake")) {
                                        double motionZ;
                                        double motionX;
                                        if (MovementUtils.of()) {
                                            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                                            if (player2 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            motionX = player2.getMotionX();
                                            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                                            if (player3 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            motionZ = player3.getMotionZ();
                                        } else {
                                            motionX = 0.0;
                                            motionZ = 0.0;
                                        }

                                        this.sendCriticalPacket(motionX / byteValue2, Double.longBitsToDouble(4596373781412315287L << 6464), motionZ / byteValue2, false);

                                        this.sendCriticalPacket(motionX / 1.5D, Double.longBitsToDouble(4593426627424199861L << 29632), motionZ / 1.5D, false);
                                    }
                                    break;
                                case 1385914517:
                                    if (!mode.equals("hyttest")) {
                                        if (mode.equals("hyttest")) {
                                            this.a = this.in;

                                            this.in = this.a + 1;
                                            if (this.in >= 6) {
                                                IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();
                                                IClassProvider classProvider2 = MinecraftInstance.classProvider;
                                                long longValue3 = -725227495;

                                                netHandler2.addToSendQueue(
                                                        classProvider2.createCPacketPlayerPosition(
                                                                posX,
                                                                posY
                                                                        + Double.longBitsToDouble((longValue3 ^ -4576981638099088032L) - (-1502273634L >>> 2369 << 28161)),
                                                                posZ,
                                                                false));
                                                IINetHandlerPlayClient netHandler3 = MinecraftInstance.mc.getNetHandler();

                                                long longValue4 = 259750975;

                                                netHandler3.addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble((1200896180L ^ longValue4 << 1088) + 4457293555863943472L),
                                                                        posZ,
                                                                        false));

                                                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                                MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                                posX,
                                                                                posY
                                                                                        + Double.longBitsToDouble(1587559059L + 4591952326239095190L + -2102493290L),
                                                                                posZ,
                                                                                false));
                                                player.onCriticalHit(entity2);
                                                byte byteValue5 = 0;
                                                this.in = byteValue5;
                                            }
                                        }
                                    } else {
                                        IINetHandlerPlayClient netHandler4 = MinecraftInstance.mc.getNetHandler();
                                        IClassProvider classProvider3 = MinecraftInstance.classProvider;
                                        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                                        if (player4 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posX2 = player4.getPosX();
                                        IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                                        if (player5 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posY2 = player5.getPosY() + 1.100134977413E-5D;
                                        IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                                        if (player6 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        netHandler4.addToSendQueue(classProvider3.createCPacketPlayerPosition(posX2, posY2, player6.getPosZ(), false));
                                        IINetHandlerPlayClient netHandler5 = MinecraftInstance.mc.getNetHandler();
                                        IClassProvider classProvider4 = MinecraftInstance.classProvider;
                                        IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                                        if (player7 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posX3 = player7.getPosX();
                                        IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                                        if (player8 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posY3 = player8.getPosY() + 1.3487744E-10D;
                                        IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                                        if (player9 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        netHandler5.addToSendQueue(classProvider4.createCPacketPlayerPosition(posX3, posY3, player9.getPosZ(), false));
                                        IINetHandlerPlayClient netHandler6 = MinecraftInstance.mc.getNetHandler();
                                        IClassProvider classProvider5 = MinecraftInstance.classProvider;
                                        IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                                        if (player10 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posX4 = player10.getPosX();
                                        IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                                        if (player11 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double doubleValue = player11.getPosY() + Double.longBitsToDouble((9056710482075497296L >>> 27521) + -232897492L);
                                        IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
                                        if (player12 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        netHandler6.addToSendQueue(classProvider5.createCPacketPlayerPosition(posX4, doubleValue, player12.getPosZ(), false));
                                        IINetHandlerPlayClient netHandler7 = MinecraftInstance.mc.getNetHandler();
                                        IClassProvider classProvider6 = MinecraftInstance.classProvider;
                                        IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
                                        if (player13 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posX5 = player13.getPosX();
                                        IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
                                        if (player14 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        double posY4 = player14.getPosY() + 1.578887744E-8D;
                                        IEntityPlayerSP player15 = MinecraftInstance.mc.getThePlayer();
                                        if (player15 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        netHandler7.addToSendQueue(classProvider6.createCPacketPlayerPosition(posX5, posY4, player15.getPosZ(), false));
                                    }
                                    break;
                                case -1777040898:
                                    if (mode.equals("huayuting")) {
                                        intValue2 = this.in;

                                        this.in = this.in + 1;
                                        double[] doubleValueArray = new double[byteValue2];
                                        doubleValueArray[0] = 0.12D;

                                        doubleValueArray[1] = Double.longBitsToDouble(9164573040119826612L >>> 15489);

                                        long longValue5 = -1799306879;

                                        doubleValueArray[index] = Double.longBitsToDouble(2949869105L + (longValue5 >>> 24448) ^ 4599075940619197569L);

                                        if (this.in > index) {
                                            player.setSprinting(false);
                                            player.setServerSprintState(false);

                                            for (double doubleValue2 : doubleValueArray) {
                                                the(this, 0.0, doubleValue2, 0.0, false, byteValue, null);
                                                byte byteValue6 = 0;
                                                this.in = byteValue6;
                                            }
                                        } else {
                                            if (this.in == 0) {
                                                player.setSprinting(true);
                                                player.setServerSprintState(true);
                                            }
                                        }
                                    }
                                    break;
                                case -1686319782:
                                    boolean flag = mode.equals("starpacket");
                                    if (flag) {
                                        the(this, 0.0, 6.6666E-6D, 0.0, false, byteValue, null);
                                        long longValue6 = 1970839956;

                                        the(this, 0.0, Double.longBitsToDouble((longValue6 ^ 4515470119569427315L) << 3136), 0.0, false, byteValue, null);

                                        the(this, 0.0, Double.longBitsToDouble(15845752928L >>> 20292 ^ 4518014596423034820L), 0.0, false, byteValue, null);

                                        the(this, 0.0, 0.0, 0.0, false, 7, null);
                                    }
                                    break;
                                case -2011701869:
                                    if (mode.equals("spartan")) {
                                        double motionZ2;
                                        double motionX2;
                                        if (!MovementUtils.of()) {
                                            motionX2 = 0.0;
                                            motionZ2 = 0.0;
                                        } else {
                                            IEntityPlayerSP player16 = MinecraftInstance.mc.getThePlayer();
                                            if (player16 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            motionX2 = player16.getMotionX();
                                            IEntityPlayerSP player17 = MinecraftInstance.mc.getThePlayer();
                                            if (player17 == null) {
                                                Intrinsics.throwNpe();
                                            }

                                            motionZ2 = player17.getMotionZ();
                                        }

                                        this.sendCriticalPacket(
                                                motionX2 / byteValue2,
                                                Double.longBitsToDouble(4596373779527770038L + (15076361992L >>> 19843)),
                                                motionZ2 / byteValue2,
                                                false);

                                        this.sendCriticalPacket(motionX2 / 1.5D, Double.longBitsToDouble((-1770873618L >>> 19648) + 4593426629195073479L), motionZ2 / 1.5D, false);
                                    }
                                    break;
                                case -1236346990:
                                    if (mode.equals("aac4hyt")) {
                                        intValue2 = this.in;

                                        this.in = this.in + 1;
                                        if (this.in > byteValue) {
                                            the(this, 0.0, 0.0114514D, 0.0, false, byteValue, null);
                                            the(this, 0.0, 0.0019D, 0.0, false, byteValue, null);

                                            the(this, 0.0, Double.longBitsToDouble(-892812941L + 4517329194000919578L << 20288), 0.0, false, byteValue, null);
                                            byte byteValue7 = 0;
                                            this.in = byteValue7;
                                        }
                                    }
                                    break;
                                case -995865464:
                                    if (mode.equals("packet")) {
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.0625D, posZ, true));
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY, posZ, false));
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 1.1E-5D, posZ, false));
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY, posZ, false));
                                        player.onCriticalHit(entity2);
                                    }
                                    break;
                                case -891664989:
                                    if (mode.equals("ncppacket")) {
                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble(4592590756007337001L << 7490 >>> 20546),
                                                                        posZ,
                                                                        false));

                                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                        posX,
                                                                        posY
                                                                                + Double.longBitsToDouble(4592590853854343945L << 22720),
                                                                        posZ,
                                                                        false));
                                        IINetHandlerPlayClient netHandler8 = MinecraftInstance.mc.getNetHandler();

                                        long longValue7 = -370666761420248884L >>> 16257;

                                        netHandler8.addToSendQueue(
                                                MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + Double.longBitsToDouble(longValue7 >>> 3649), posZ, false));
                                        player.onCriticalHit(entity2);
                                    }
                                    break;
                                case -816216256:
                                    if (mode.equals("visual")) {
                                        player.onCriticalHit(entity2);
                                    }
                                    break;
                                case -805359837:
                                    if (mode.equals("vulcan")) {
                                        intValue2 = this.in;

                                        this.in = this.in + 1;

                                        if (this.in > 6) {
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.2D, posZ, false));

                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                            posX,
                                                                            posY
                                                                                    + Double.longBitsToDouble((189253857L << 30656 ^ 9186853248041277291L) >>> 15809),
                                                                            posZ,
                                                                            false));
                                            byte byteValue8 = 0;
                                            this.in = byteValue8;
                                        }
                                    }
                                    break;
                                case -330391888:
                                    if (mode.equals("hytspartan")) {
                                        this.a = this.in;

                                        this.in = this.a + 1;

                                        if (this.in > 6) {
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                                            posX,
                                                                            posY
                                                                                    + Double.longBitsToDouble(9153836458608175350L << 6465 >>> 28738),
                                                                            posZ,
                                                                            false));
                                            IINetHandlerPlayClient netHandler9 = MinecraftInstance.mc.getNetHandler();
                                            IClassProvider classProvider7 = MinecraftInstance.classProvider;

                                            long longValue8 = 112904545;

                                            netHandler9.addToSendQueue(
                                                    classProvider7.createCPacketPlayerPosition(
                                                            posX,
                                                            posY
                                                                    + Double.longBitsToDouble(4457293557789488289L - ((longValue8 << 23936) + 589000069L)),
                                                            posZ,
                                                            false));
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(posX, posY + 0.114514D, posZ, false));
                                            byte byteValue9 = 0;
                                            this.in = byteValue9;
                                        }
                                    }
                            }

                            this.to.the();
                            return;
                        }
                    }
                }
            }
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isCPacketPlayer(iPacket)) {
            return;
        }

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "NoGround", true)) {
            return;
        }
        iPacket.asCPacketPlayer().setOnGround(false);
    }

    @Override
    @Nullable
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public Criticals() {
        String[] stringArray =
                new String[] {
                    "HuaYuTing",
                    "sb",
                    "NewPacket",
                    "Duel",
                    "HytTest",
                    "HytTest2",
                    "HytSpartan",
                    "AAC4Hyt",
                    "Lite",
                    "HytTest",
                    "HytVulcan",
                    "Vulcan",
                    "vulcanfake",
                    "Spartan",
                    "StarPacket",
                    "Packet",
                    "NcpPacket",
                    "NoGround",
                    "Hop",
                    "TPHop",
                    "Jump",
                    "LowJump",
                    "Visual"
                };

        this.modeValue = new ListValue("Mode", stringArray, "Packet");
        this.delayValue = new IntegerValue("Delay", 0, 0, 500);
        this.sendC06Value = new BoolValue("SendC06", false);
        this.hurtTimeValue = new IntegerValue("HurtTime", 10, 0, 10);
        this.to = new Stopwatch();
    }
}
