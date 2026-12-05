package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.ArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction.WAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntityVelocity;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.net.ConfirmTransactionSenderPrimary;
import net.ccbluex.liquidbounce.utils.net.ConfirmTransactionSenderSecondary;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.server.SPacketConfirmTransaction;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "Velocity", description = "Make u ban.", category = ModuleCategory.COMBAT)
public final class Velocity extends Module {
    private final FloatValue horizontalValue;
    private final FloatValue verticalValue;
    @NotNull private ListValue modeValue;
    private final FloatValue newAAC4XZReducerValue;
    private final IntegerValue velocityTickValue;
    private final FloatValue reverseStrengthValue;
    private final FloatValue smoothReverseStrengthValue;
    private final FloatValue hytPacketASetValue;
    private final FloatValue hytPacketBSetValue;
    private final FloatValue aACPushXZReducerValue;
    private final BoolValue aACPushYReducerValue;
    @Nullable private IBlock block;
    private final BoolValue noFireValue;
    private final BoolValue hytOnlyGroundValue;
    private final FloatValue xValue;
    private final FloatValue zValue;
    private final FloatValue customXValue;
    private final BoolValue canCustomYValue;
    private final FloatValue customYValue;
    private final FloatValue customZValue;
    private final BoolValue customC06FakeLagValue;
    private int but;
    private int we;
    private int his;
    private int from;
    private double not;
    private double n;
    private double t;
    private final ArrayList<CPacketConfirmTransaction> transactions;
    private boolean she;
    private boolean or;
    private Stopwatch as;
    private boolean what;
    private boolean go;
    private int their;
    private boolean can;
    private boolean who;
    private boolean get;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    public final void setModeValue(@NotNull ListValue listValue) {
        Intrinsics.checkParameterIsNotNull(listValue, "");

        this.modeValue = listValue;
    }

    @Nullable
    public final IBlock getBlock() {
        return this.block;
    }

    public final void setBlock(@Nullable IBlock iBlock) {
        this.block = iBlock;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    @Override
    public void onDisable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;
        player.setSpeedInAir(0.02F);
    }

    @EventTarget
    public final void onJump(@NotNull JumpEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null || player.isInWater() || player.isInLava() || player.isInWeb()) {
            return;
        }

        String mode = (String) this.modeValue.get();
        if (mode == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCaseMode = mode.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCaseMode, "");

        if (lowerCaseMode.equals("aac4")) {
            if (player.getHurtTime() > 0) {
                event.be();
            }
        } else if (lowerCaseMode.equals("aacpush")) {
            this.who = true;
            if (!player.isCollidedVertically()) {
                event.be();
            }
        } else if (lowerCaseMode.equals("aaczero") && player.getHurtTime() > 0) {
            event.be();
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        byte byteValue = 5;
        byte byteValue2 = 4;

        byte byteValue3 = 2;

        byte byteValue4 = -1;
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            int intValue = player.isInWater() ? 1 : 0;
            if (intValue != 0) {
                return;
            }

            if (!player.isInLava() && !player.isInWeb()) {
                if ((Boolean) this.noFireValue.get()) {
                    IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }

                    if (player2.isBurning()) {
                        return;
                    }
                }

                String mode = (String) this.modeValue.get();
                int his;
                if (mode == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }

                String text = mode.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text, "");
                mode = text;
                mode.hashCode();
                switch (mode) {
                    case "aaczero":
                        {
                            if (player.getHurtTime() > 0) {
                                if (!this.what) {
                                    return;
                                }

                                if (player.getOnGround()) {
                                    return;
                                }

                                if (player.getFallDistance() > 2.0F) {
                                    return;
                                }

                                player.setMotionY(player.getMotionY() - 1.0);
                                player.setAirBorne(true);
                                player.setOnGround(true);
                            } else {
                                this.what = false;
                            }

                            return;
                        }
                    case "aacpush":
                        {
                            if (this.who) {
                                if (player.getOnGround()) {
                                    this.who = false;
                                }
                            } else {
                                if (player.getHurtTime() > 0
                                        && player.getMotionX() != 0.0
                                        && player.getMotionZ() != 0) {
                                    player.setOnGround(true);
                                }

                                if (player.getHurtResistantTime() > 0
                                        && (Boolean) this.aACPushYReducerValue.get()) {
                                    Module speedModule = LiquidBounce.INSTANCE.getModuleManager().getModule(Speed.class);
                                    if (speedModule == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (!speedModule.getState()) {
                                        player.setMotionY(player.getMotionY() - 0.014999993D);
                                    }
                                }
                            }

                            intValue = player.getHurtResistantTime();

                            if (intValue >= 19) {
                                float floatValue = ((Number) this.aACPushXZReducerValue.get()).floatValue();
                                player.setMotionX(player.getMotionX() / floatValue);
                                player.setMotionZ(player.getMotionZ() / floatValue);
                            }

                            return;
                        }
                    case "grimac":
                        {
                            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                            if (player3 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (player3.getOnGround()) {
                                his = this.from;

                                this.from = this.from + 1;
                            }

                            if (this.we > 0 && (this.from >= 0 || this.from >= this.we)) {
                                byte byteValue5 = 0;
                                this.from = byteValue5;
                                if (this.his > 0) {
                                    his = this.his;

                                    this.his = this.his + byteValue4;
                                }
                            }

                            return;
                        }
                    case "glitch":
                        {
                            player.setNoClip(this.what);
                            if (player.getHurtTime() == 7) {
                                player.setMotionY(0.4D);
                            }

                            this.what = false;

                            return;
                        }
                    case "custom":
                        {
                            if (player.getHurtTime() > 0 && !player.isDead()) {
                                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                                if (player4 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (!player4.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
                                    IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                                    if (player5 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (!player5.isInWater()) {
                                        player.setMotionX(player.getMotionX() * ((Number) this.customXValue.get()).doubleValue());

                                        player.setMotionZ(player.getMotionZ() * ((Number) this.customZValue.get()).doubleValue());

                                        if ((Boolean) this.canCustomYValue.get()) {
                                            player.setMotionY(player.getMotionY() / ((Number) this.customYValue.get()).doubleValue());
                                        }

                                        if ((Boolean) this.customC06FakeLagValue.get()) {
                                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                            MinecraftInstance.classProvider.createCPacketPlayerPosLook(
                                                                            player.getPosX(),
                                                                            player.getPosY(),
                                                                            player.getPosZ(),
                                                                            player.getRotationYaw(),
                                                                            player.getRotationPitch(),
                                                                            player.getOnGround()));
                                        }
                                    }
                                }
                            }
                            return;
                        }
                    case "hytmotionb":
                        {
                            intValue = player.getHurtTime();
                            if (intValue <= 0) {
                                return;
                            }

                            if (!player.isDead()
                                    && !player.getOnGround()
                                    && !player.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
                                player.setMotionX(player.getMotionX() * 0.451145F);
                                player.setMotionZ(player.getMotionZ() * 0.451145F);
                            }

                            return;
                        }
                    case "newhytmotion":
                        {
                            if (player.getHurtTime() > 0
                                    && !player.isDead()
                                    && !player.getOnGround()) {
                                if (player.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
                                    player.setMotionX(player.getMotionX() * 0.65025D);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(9208064301721343492L >>> 20033));
                                    double motionY = player.getMotionY();
                                    long longValue = 156816453;

                                    if (motionY
                                                    != Double.longBitsToDouble((longValue << 24066 ^ 4601237667934382960L) + -1122959235L)
                                            && !(player.getMotionY()
                                                    > Double.longBitsToDouble(4601237668683126265L - (347809478L << 13570)))) {
                                        return;
                                    }

                                    player.setMotionY(player.getMotionY() * Double.longBitsToDouble((1281559839L << 29632) + 4600877378040138875L));
                                } else {
                                    player.setMotionX(player.getMotionX() * 0.47188D);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(4602172254286560279L << 16832));

                                    if (player.getMotionY()
                                                    != Double.longBitsToDouble(-41793404541998204L >>> 32385 >>> 6785)
                                            && !(player.getMotionY()
                                                    > Double.longBitsToDouble(-41793404541998204L >>> 15618 << 12800))) {
                                        return;
                                    }

                                    player.setMotionY(player.getMotionY() * Double.longBitsToDouble(2300438689660849357L << 18369));
                                }
                            }
                            return;
                        }
                    case "aac5reduce":
                        {
                            if (player.getHurtTime() > 1 && this.what) {
                                player.setMotionX(player.getMotionX() * 0.81D);

                                player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(1048316397L + (9210942099786600446L >>> 29761)));
                            }

                            if (this.what
                                    && (player.getHurtTime() < byteValue || player.getOnGround())
                                    && this.as.the(120L)) {
                                this.what = false;
                            }

                            return;
                        }
                    case "liquidwing":
                        {
                            Module killAuraModule = LiquidBounce.INSTANCE.getModuleManager().getModule(KillAura.class);
                            if (killAuraModule == null) {
                                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
                            }

                            if (((KillAura) killAuraModule).getTarget() != null) {
                                IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                                if (player6 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (player6.getHurtTime() > 0) {
                                    IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                                    if (player7 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (player7.getOnGround()) {
                                        IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                                        if (player8 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player8.jump();
                                        return;
                                    }
                                }
                            }

                            if (player.getHurtTime() > 0) {
                                IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                                if (player9 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (player9.getOnGround()) {
                                    double motionX = player.getMotionX();

                                    long longValue2 = -1588200635;

                                    player.setMotionX(motionX + Double.longBitsToDouble(-4721223824356002489L + (-675053244L ^ longValue2 << 5376)));

                                    player.setMotionY(player.getMotionY() + Double.longBitsToDouble(-4721223822366429368L >>> 32448));
                                    player.setMotionZ(player.getMotionZ() + -1.0E-7D);
                                    player.setAirBorne(true);
                                }
                            }

                            return;
                        }
                    case "huayutingjump":
                        {
                            IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                            if (player10 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (player10.getHurtTime() > 0 && this.or) {
                                IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                                if (player11 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (!player11.getOnGround()) {
                                    IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
                                    if (player12 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (player12.getHurtTime() <= 9) {
                                        IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
                                        if (player13 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player13.setMotionX(player13.getMotionX() * Double.longBitsToDouble(4603580819204881975L << 11776 << 18624));
                                        IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
                                        if (player14 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player14.setMotionZ(player14.getMotionZ() * Double.longBitsToDouble(4603580819204881975L << 30016));
                                    }
                                } else {
                                    IEntityPlayerSP player15 = MinecraftInstance.mc.getThePlayer();
                                    if (player15 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    intValue = player15.getHurtTime();

                                    if (intValue <= 6) {
                                        IEntityPlayerSP player16 = MinecraftInstance.mc.getThePlayer();
                                        if (player16 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player16.setMotionX(player16.getMotionX() * 0.600151164D);
                                        IEntityPlayerSP player17 = MinecraftInstance.mc.getThePlayer();
                                        if (player17 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player17.setMotionZ(player17.getMotionZ() * Double.longBitsToDouble((-32420464487054068L >>> 27842) + -1643235232L));
                                    }

                                    IEntityPlayerSP player18 = MinecraftInstance.mc.getThePlayer();
                                    if (player18 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (player18.getHurtTime() <= byteValue2) {
                                        IEntityPlayerSP player19 = MinecraftInstance.mc.getThePlayer();
                                        if (player19 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player19.setMotionX(player19.getMotionX() * 0.700151164D);
                                        IEntityPlayerSP player20 = MinecraftInstance.mc.getThePlayer();
                                        if (player20 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player20.setMotionZ(player20.getMotionZ() * Double.longBitsToDouble(9208963241175726508L >>> 16257));
                                    }
                                }

                                IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                                IClassProvider classProvider = MinecraftInstance.classProvider;
                                IEntityPlayerSP player21 = MinecraftInstance.mc.getThePlayer();
                                if (player21 == null) {
                                    Intrinsics.throwNpe();
                                }

                                netHandler.addToSendQueue(classProvider.createCPacketEntityAction(player21, WAction.START_SNEAKING));

                                this.or = false;
                            }

                            return;
                        }
                    case "smoothreverse":
                        {
                            if (!this.what) {
                                break;
                            }

                            if (!this.what) {
                                break;
                            }

                            if (player.getHurtTime() > 0) {
                                this.can = true;
                            }
                            if (player.getOnGround()) {
                                if (this.as.the(80L)) {
                                    this.what = false;

                                    this.can = false;
                                }
                            } else {
                                if (this.can) {
                                    player.setSpeedInAir(((Number) this.smoothReverseStrengthValue.get()).floatValue());
                                }
                            }
                            return;
                        }
                    case "hytpacket":
                        {
                            if (!(Boolean) this.hytOnlyGroundValue.get()) {
                                intValue = player.getHurtTime();
                                if (intValue > 0
                                        && !player.isDead()
                                        && player.getHurtTime() <= byteValue) {
                                    player.setMotionX(player.getMotionX() * 0.5D);
                                    player.setMotionZ(player.getMotionZ() * 0.5D);

                                    player.setMotionY(player.getMotionY() / 1.781145F);
                                }
                            } else {
                                if (player.getHurtTime() > 0
                                        && !player.isDead()
                                        && player.getHurtTime() <= byteValue
                                        && player.getOnGround()) {
                                    player.setMotionX(player.getMotionX() * 0.5D);
                                    player.setMotionZ(player.getMotionZ() * 0.5D);

                                    player.setMotionY(player.getMotionY() / 1.781145F);
                                }
                            }

                            return;
                        }
                    case "hytmotion":
                        {
                            if (!(Boolean) this.hytOnlyGroundValue.get()) {
                                if (player.getHurtTime() > 0
                                        && !player.isDead()
                                        && player.getHurtTime() <= byteValue) {
                                    player.setMotionX(player.getMotionX() * 0.4D);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(4600877381176439667L - (949627367936L >>> 7881)));

                                    player.setMotionY(player.getMotionY() * 0.381145F);

                                    player.setMotionY(player.getMotionY() / 1.781145F);
                                }
                            } else {
                                intValue = player.getHurtTime();
                                if (intValue > 0
                                        && !player.isDead()
                                        && player.getHurtTime() <= byteValue
                                        && player.getOnGround()) {
                                    player.setMotionX(player.getMotionX() * Double.longBitsToDouble((372825993L << 6208 ^ 4600877379263687372L) + 427615317L));
                                    player.setMotionZ(player.getMotionZ() * 0.4D);

                                    player.setMotionY(player.getMotionY() * 0.381145F);

                                    player.setMotionY(player.getMotionY() / 1.781145F);
                                }
                            }

                            return;
                        }
                    case "feile":
                        {
                            if (player.getOnGround()) {
                                this.go = true;
                                player.setMotionY(1.5D);

                                player.setMotionZ(Double.longBitsToDouble(262128960L ^ 4608083138884466291L << 30144));
                                player.setMotionX(1.5D);
                                if (player.getOnGround() && this.their > byteValue3) {
                                    this.what = false;
                                }
                            }
                            return;
                        }
                    case "aac":
                        {
                            if (this.what) {
                                long longValue3 = 20;

                                long longValue4 = longValue3 << 31041 << 10817;

                                if (this.as.the(longValue4)) {
                                    player.setMotionX(player.getMotionX() * ((Number) this.horizontalValue.get()).doubleValue());

                                    player.setMotionZ(player.getMotionZ() * ((Number) this.horizontalValue.get()).doubleValue());

                                    this.what = false;
                                }
                            }
                            return;
                        }
                    case "TEST":
                        {
                            if (player.getHurtTime() > 0
                                    && !player.isDead()
                                    && !player.getOnGround()
                                    && !player.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
                                player.setMotionX(player.getMotionX() * 0.451145F);

                                player.setMotionZ(player.getMotionZ() * 0.451145F);
                            }
                            return;
                        }
                    case "tomk":
                        {
                            if (player.getHurtTime() > 0) {
                                player.setMotionX(player.getMotionX() + -1.0E-7D);
                                player.setMotionY(player.getMotionY() + -1.0E-7D);
                                player.setMotionZ(player.getMotionZ() + -1.0E-7D);
                                player.setAirBorne(true);
                            }
                            return;
                        }
                    case "noxz":
                        {
                            if ((Boolean) this.hytOnlyGroundValue.get()) {
                                if (player.getHurtTime() > 0
                                        && !player.isDead()
                                        && player.getHurtTime() <= byteValue
                                        && player.getOnGround()) {
                                    player.setMotionX(player.getMotionX() * 0.4D);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(-4600877380858905309L << 31168 ^ -1822432071L));
                                    player.setMotionY(player.getMotionY() * 0.01D);

                                    player.setMotionY(player.getMotionY() / 1.4F);
                                }
                            } else {
                                if (player.getHurtTime() > 0
                                        && !player.isDead()
                                        && player.getHurtTime() <= byteValue) {
                                    player.setMotionX(player.getMotionX() * 0.4D);

                                    player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(2300438689660849357L << 10752 << 16065));

                                    player.setMotionY(player.getMotionY() * 0.04D);

                                    player.setMotionY(player.getMotionY() / 1.4F);
                                }
                            }

                            return;
                        }
                    case "jump":
                        {
                            if (player.getHurtTime() > 0 && player.getOnGround()) {
                                player.setMotionY(Double.longBitsToDouble(4601237667291888353L << 26816));

                                float floatValue2 = player.getRotationYaw() * 0.017453292F;
                                double doubleValue = player.getMotionX();

                                float floatValue3 = (float) Math.sin(floatValue2);
                                player.setMotionX(doubleValue - floatValue3 * 0.2D);
                                doubleValue = player.getMotionZ();

                                floatValue3 = (float) Math.cos(floatValue2);
                                double doubleValue2 = floatValue3;

                                player.setMotionZ(doubleValue + doubleValue2 * Double.longBitsToDouble(2298186889847164109L << 9408 << 12483 >>> 18114));
                            }
                            return;
                        }
                    case "newaac4":
                        {
                            if (player.getHurtTime() > 0 && !player.getOnGround()) {
                                float floatValue4 = ((Number) this.newAAC4XZReducerValue.get()).floatValue();
                                player.setMotionX(player.getMotionX() * floatValue4);
                                player.setMotionZ(player.getMotionZ() * floatValue4);
                            }
                            return;
                        }
                    case "liquidwing2":
                        {
                            Module killAuraModule2 = LiquidBounce.INSTANCE.getModuleManager().getModule(KillAura.class);
                            if (killAuraModule2 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
                            }

                            if (((KillAura) killAuraModule2).getTarget() != null) {
                                IEntityPlayerSP player22 = MinecraftInstance.mc.getThePlayer();
                                if (player22 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (player22.getHurtTime() > 0) {
                                    IEntityPlayerSP player23 = MinecraftInstance.mc.getThePlayer();
                                    if (player23 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (player23.getOnGround()) {
                                        IEntityPlayerSP player24 = MinecraftInstance.mc.getThePlayer();
                                        if (player24 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        player24.jump();
                                        return;
                                    }
                                }
                            }

                            if (player.getHurtTime() > 0) {
                                player.setMotionX(player.getMotionX() + Double.longBitsToDouble(-4721223822366429368L >>> 6144));
                                player.setMotionY(player.getMotionY() + -1.0E-7D);

                                player.setMotionZ(player.getMotionZ() + Double.longBitsToDouble(-4721223821353391384L - (253259496L << 21762)));
                                player.setAirBorne(true);
                            }

                            return;
                        }
                    case "hytbest":
                        {
                            if (player.getHurtTime() > 0 && !player.getOnGround()) {
                                player.setMotionX(player.getMotionX() / 1);
                                player.setMotionZ(player.getMotionZ() / 1);
                            }
                            return;
                        }
                    case "hyttick":
                        {
                            intValue = this.their;

                            if (intValue > ((Number) this.velocityTickValue.get()).intValue()) {
                                if (player.getMotionY() > 0) {
                                    player.setMotionY(0.0);
                                }

                                player.setMotionX(0.0);
                                player.setMotionZ(0.0);
                                player.setJumpMovementFactor(-1.0E-5F);

                                this.what = false;
                            }

                            if (!player.getOnGround()) {
                                return;
                            }

                            if (this.their > 1) {
                                this.what = false;
                            }

                            return;
                        }
                    case "reverse":
                        {
                            if (!this.what) {
                                return;
                            }

                            if (player.getOnGround()) {
                                if (this.as.the(80L)) {
                                    this.what = false;
                                }
                            } else {
                                MovementUtils.strafe(MovementUtils.the.getSpeed() * ((Number) this.reverseStrengthValue.get()).floatValue());
                            }

                            return;
                        }
                    default:
                        {
                            return;
                        }
                }

                player.setSpeedInAir(0.02F);
            }
        }
    }

    @Override
    public void onEnable() {
        this.his = 0;
    }

    @EventTarget
    public final void onBlockBB(@NotNull BlockBBEvent blockBBEvent) {
        Intrinsics.checkParameterIsNotNull(blockBBEvent, "");

        this.block = blockBBEvent.getBlock();
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        byte byteValue = 5;

        byte byteValue2 = 4;

        int hurtTime;

        byte byteValue3 = -1;

        IEntityPlayerSP player;
        IPacket packet;

        IEntityPlayerSP player2;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            return;
        }
        player = player3;
        packet = packetEvent.getPacket();
        String mode = (String) this.modeValue.get();
        if (mode == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text = mode.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        mode = text;
        hurtTime = mode.hashCode();
        switch (hurtTime) {
            case 152122073:
                {
                    if (!mode.equals("tomkhaohao")) {
                        break;
                    }

                    if (!MinecraftInstance.classProvider.isSPacketEntityVelocity(packetEvent.getPacket())) {
                        break;
                    }

                    packetEvent.getPacket().asSPacketEntityVelocity();
                    IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                    if (player4 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (player4.getHurtTime() > 0) {
                        packetEvent.be();
                        IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                        if (player5 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (player5.getHurtTime() > byteValue2) {
                            IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                            if (player6 == null) {
                                Intrinsics.throwNpe();
                            }

                            hurtTime = player6.getHurtTime();

                            if (hurtTime <= 9) {
                                this.transactions.forEach(ConfirmTransactionSenderPrimary.the);

                                player.setSpeedInAir(0.01F);
                                player.setMotionX(player.getMotionX() * 0.5D);
                                player.setMotionZ(player.getMotionZ() * 0.5D);
                            }
                        }
                        this.what = true;
                        break;
                    }

                    if (!this.what) {
                        break;
                    }

                    if (packetEvent.getPacket() instanceof CPacketConfirmTransaction) {
                        packetEvent.be();
                        if (packet == null) {
                            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketConfirmTransaction");
                        }

                        this.transactions.add((CPacketConfirmTransaction) packet);
                    }
                    IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                    if (player7 == null) {
                        Intrinsics.throwNpe();
                    }
                    player7.setMotionX(0.0);
                    player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }
                    player2.setMotionZ(0.0);
                    IEntityPlayerSP player21 = MinecraftInstance.mc.getThePlayer();
                    if (player21 == null) {
                        Intrinsics.throwNpe();
                    }
                    player21.setSpeedInAir(0.02F);
                    this.what = false;

                    break;
                }
            case -1142014535:
                {
                    if (!mode.equals("tomk4v4")) {
                        break;
                    }

                    if (MinecraftInstance.mc.getThePlayer() == null) {
                        break;
                    }

                    int hurtTime2 = MinecraftInstance.classProvider.isSPacketEntityVelocity(packetEvent.getPacket()) ? 1 : 0;
                    if (hurtTime2 != 0) {
                        ISPacketEntityVelocity isPacketEntityVelocity = packetEvent.getPacket().asSPacketEntityVelocity();
                        IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                        if (player10 == null) {
                            Intrinsics.throwNpe();
                        }

                        if (player10.getHurtTime() > 0) {
                            IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                            if (player11 == null) {
                                Intrinsics.throwNpe();
                            }

                            this.not = player11.getMotionX();
                            IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
                            if (player12 == null) {
                                Intrinsics.throwNpe();
                            }

                            this.n = player12.getMotionY();
                            IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
                            if (player13 == null) {
                                Intrinsics.throwNpe();
                            }

                            this.t = player13.getMotionZ();
                            packetEvent.be();
                            IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
                            if (player14 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (player14.getHurtTime() > byteValue2) {
                                IEntityPlayerSP player15 = MinecraftInstance.mc.getThePlayer();
                                if (player15 == null) {
                                    Intrinsics.throwNpe();
                                }

                                hurtTime2 = player15.getHurtTime();

                                if (hurtTime2 <= 9) {
                                    this.transactions.forEach(ConfirmTransactionSenderSecondary.the);
                                    IEntityPlayerSP player16 = MinecraftInstance.mc.getThePlayer();
                                    if (player16 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    player16.setSpeedInAir(0.018F);
                                    isPacketEntityVelocity.setMotionX(1);
                                    isPacketEntityVelocity.setMotionZ(1);
                                }
                            }

                            this.she = true;
                        }
                    } else if (this.she) {
                        if (packetEvent.getPacket() instanceof CPacketConfirmTransaction) {
                            ArrayList transactions = this.transactions;
                            IPacket packet2 = packetEvent.getPacket();
                            if (packet2 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketConfirmTransaction");
                            }

                            transactions.add((CPacketConfirmTransaction) packet2);
                            packetEvent.be();
                        }

                        IEntityPlayerSP player17 = MinecraftInstance.mc.getThePlayer();
                        if (player17 == null) {
                            Intrinsics.throwNpe();
                        }

                        player17.setMotionX(0.0);
                        IEntityPlayerSP player18 = MinecraftInstance.mc.getThePlayer();
                        if (player18 == null) {
                            Intrinsics.throwNpe();
                        }

                        player18.setMotionZ(0.0);
                        IEntityPlayerSP player19 = MinecraftInstance.mc.getThePlayer();
                        if (player19 == null) {
                            Intrinsics.throwNpe();
                        }

                        player19.setSpeedInAir(0.02F);

                        this.she = false;
                    }
                    IEntityPlayerSP player20 = MinecraftInstance.mc.getThePlayer();
                    if (player20 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (player20.isDead()) {
                        this.she = false;

                        this.not = 0.0;

                        this.n = 0.0;

                        this.t = 0.0;
                    }
                    break;
                }
            case -1237647439:
                {
                    if (mode.equals("grimac")) {
                        IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                        if (player8 != null) {
                            IPacket packet3 = packetEvent.getPacket();
                            IPacket packet4 = packetEvent.getPacket();
                            int his;
                            Packet wrapped = ((PacketImpl) packet4).getWrapped();
                            IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                            if (player9 == null) {
                                Intrinsics.throwNpe();
                            }
                            if (!player9.getOnGround()) {
                                break;
                            }

                            if (!MinecraftInstance.classProvider.isSPacketEntityVelocity(packet3)) {
                                break;
                            }

                            ISPacketEntityVelocity isPacketEntityVelocity2 = packet3.asSPacketEntityVelocity();
                            IWorldClient world = MinecraftInstance.mc.getTheWorld();
                            if (world != null) {
                                IEntity entity = world.getEntityByID(isPacketEntityVelocity2.getEntityID());
                                if (entity != null) {
                                    if (!Intrinsics.areEqual(entity, player8)) {
                                        return;
                                    }
                                    packetEvent.be();
                                    this.his = this.but;
                                    if (!(wrapped instanceof SPacketConfirmTransaction)) {
                                        break;
                                    } else {
                                        if (this.his > 0 || this.his > 0) {
                                            packetEvent.be();
                                            his = this.his;

                                            this.his = this.his + byteValue3;
                                        }
                                        break;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }

                        return;
                    }

                    break;
                }
            default:
                {
                    break;
                }
        }

        if (MinecraftInstance.classProvider.isSPacketEntityVelocity(packet)) {
            ISPacketEntityVelocity isPacketEntityVelocity3 = packet.asSPacketEntityVelocity();

            if ((Boolean) this.noFireValue.get()) {
                IEntityPlayerSP player22 = MinecraftInstance.mc.getThePlayer();
                if (player22 == null) {
                    Intrinsics.throwNpe();
                }

                if (player22.isBurning()) {
                    return;
                }
            }

            IWorldClient world2 = MinecraftInstance.mc.getTheWorld();
            if (world2 == null) {
                return;
            }

            IEntity entity2 = world2.getEntityByID(isPacketEntityVelocity3.getEntityID());
            if (entity2 == null) {
                return;
            }

            if (!Intrinsics.areEqual(entity2, player)) {
                return;
            }

            this.as.the();

            String mode2 = (String) this.modeValue.get();

            if (mode2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text2 = mode2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text2, "");
            mode2 = text2;
            hurtTime = mode2.hashCode();

            switch (hurtTime) {
                case -767500465:
                    {
                        if (mode2.equals("hytnewtest") && player.getOnGround()) {
                            this.what = true;

                            float floatValue = player.getRotationYaw() * 0.017453292F;
                            isPacketEntityVelocity3.setMotionX((int)(isPacketEntityVelocity3.getMotionX() * 0.75D));
                            isPacketEntityVelocity3.setMotionZ((int)(isPacketEntityVelocity3.getMotionZ() * 0.75D));
                            double doubleValue = player.getMotionX();

                            float floatValue2 = (float) Math.sin(floatValue);
                            player.setMotionX(doubleValue - floatValue2 * 0.2D);
                            doubleValue = player.getMotionZ();

                            floatValue2 = (float) Math.cos(floatValue);
                            player.setMotionZ(doubleValue + floatValue2 * 0.2D);
                        }
                        return;
                    }
                case -902286926:
                    if (mode2.equals("simple")) {
                        float floatValue3 = ((Number) this.horizontalValue.get()).floatValue();

                        float floatValue4 = ((Number) this.verticalValue.get()).floatValue();
                        if (floatValue3 == 0.0F && floatValue4 == 0.0F) {
                            packetEvent.be();
                        }

                        isPacketEntityVelocity3.setMotionX((int)(isPacketEntityVelocity3.getMotionX() * floatValue3));
                        isPacketEntityVelocity3.setMotionY((int)(isPacketEntityVelocity3.getMotionY() * floatValue4));
                        isPacketEntityVelocity3.setMotionZ((int)(isPacketEntityVelocity3.getMotionZ() * floatValue3));
                    }
                    return;
                case -66562627:
                    {
                        if (mode2.equals("hytcancel")) {
                            packetEvent.be();
                        }
                        return;
                    }
                case -1657634710:
                    {
                        if (mode2.equals("hytpacketfix")) {
                            if (player.getHurtTime() > 0 && !player.isDead()) {
                                IEntityPlayerSP player23 = MinecraftInstance.mc.getThePlayer();
                                if (player23 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (!player23.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
                                    IEntityPlayerSP player24 = MinecraftInstance.mc.getThePlayer();
                                    if (player24 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (!player24.isInWater()) {
                                        player.setMotionX(player.getMotionX() * Double.longBitsToDouble(-1125944016L ^ -4600877380410872662L >>> 27712));

                                        player.setMotionZ(player.getMotionZ() * Double.longBitsToDouble(-43234556422756760L >>> 10114));

                                        player.setMotionY(player.getMotionY() / 1.45F);
                                    }
                                }
                            }

                            if (player.getHurtTime() < 1) {
                                isPacketEntityVelocity3.setMotionY(0);
                            }

                            if (player.getHurtTime() < byteValue) {
                                isPacketEntityVelocity3.setMotionX(0);
                                isPacketEntityVelocity3.setMotionZ(0);
                            }
                        }
                        return;
                    }
                case -1810282708:
                    {
                        if (mode2.equals("huayutingjump")) {
                            PacketImpl packetImpl = (PacketImpl) packet;
                            if (packetImpl.getWrapped() instanceof SPacketEntityVelocity) {
                                this.or = true;
                                IEntityPlayerSP player25 = MinecraftInstance.mc.getThePlayer();
                                if (player25 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (player25.getHurtTime() != 0) {
                                    packetEvent.be();
                                    packet.asSPacketEntityVelocity().setMotionX(0);
                                    packet.asSPacketEntityVelocity().setMotionY(0);
                                    packet.asSPacketEntityVelocity().setMotionZ(0);
                                }
                            }
                        }
                        return;
                    }
                case -1970553484:
                    {
                        if (!mode2.equals("smoothreverse")) {
                            return;
                        }
                        break;
                    }
                case -1234264725:
                    if (!mode2.equals("aaczero")) {
                        return;
                    }
                    break;
                case -1243181771:
                    {
                        if (mode2.equals("glitch")) {
                            if (!player.getOnGround()) {
                                return;
                            }

                            this.what = true;
                            packetEvent.be();
                        }
                        return;
                    }
                case -1513652168:
                    {
                        if (!mode2.equals("aac5reduce")) {
                            return;
                        }
                        break;
                    }
                case 1385914517:
                    {
                        if (mode2.equals("hyttest") && player.getOnGround()) {
                            this.get = false;
                            isPacketEntityVelocity3.setMotionX(0);
                            isPacketEntityVelocity3.setMotionY(0);

                            isPacketEntityVelocity3.setMotionZ((int) Double.longBitsToDouble(-4605246879477174795L ^ -289463577L << 448));
                            player.setMotionX(player.getMotionX() / 1.75D);
                            player.setMotionZ(player.getMotionZ() / 1.75D);
                        }
                        return;
                    }
                case 1385917856:
                    {
                        if (mode2.equals("hyttick")) {
                            this.what = true;

                            packetEvent.be();
                        }
                        return;
                    }
                case 1099846370:
                    {
                        if (!mode2.equals("reverse")) {
                            return;
                        }
                        break;
                    }
                case 233102203:
                    {
                        if (mode2.equals("vanilla")) {
                            packetEvent.be();
                        }
                        return;
                    }
                case 96323:
                    if (!mode2.equals("aac")) {
                        return;
                    }
                    break;
                case 2986065:
                    {
                        if (!mode2.equals("aac4")) {
                            return;
                        }
                        break;
                    }
                case 874251766:
                    if (mode2.equals("hytpacketa")) {
                        float motionX = isPacketEntityVelocity3.getMotionX();

                        isPacketEntityVelocity3.setMotionX((int)(motionX * ((Number) this.hytPacketASetValue.get()).floatValue() / 1.5D));

                        isPacketEntityVelocity3.setMotionY((int) Double.longBitsToDouble((9208960516077842036L >>> 9473) - -984674092L));
                        float motionZ = isPacketEntityVelocity3.getMotionZ();

                        isPacketEntityVelocity3.setMotionZ((int)(motionZ * ((Number) this.hytPacketASetValue.get()).floatValue() / 1.5D));
                        packetEvent.be();
                    }
                    return;
                case 874251767:
                    {
                        if (mode2.equals("hytpacketb")) {
                            float motionX2 = isPacketEntityVelocity3.getMotionX();

                            isPacketEntityVelocity3.setMotionX((int)(motionX2 * ((Number) this.hytPacketBSetValue.get()).floatValue() / 2.5D));
                            float motionY = isPacketEntityVelocity3.getMotionY();

                            isPacketEntityVelocity3.setMotionY((int)(motionY * ((Number) this.hytPacketBSetValue.get()).floatValue() / 2.5D));
                            float motionZ2 = isPacketEntityVelocity3.getMotionZ();

                            isPacketEntityVelocity3.setMotionZ((int)(motionZ2 * ((Number) this.hytPacketBSetValue.get()).floatValue() / 2.5D));
                        }
                    }
                default:
                    return;
            }

            this.what = true;
        }

        return;
    }

    public Velocity() {
        this.horizontalValue = new FloatValue("Horizontal", 0.0f, 0.0f, 1.0f);
        this.verticalValue = new FloatValue("Vertical", 0.0f, 0.0f, 1.0f);
        String[] strings =
                new String[] {
                    "LiQuidWIng",
                    "LiQuidWIng2",
                    "TEST",
                    "HytBest",
                    "HuaYuTingJump",
                    "Custom",
                    "AAC4",
                    "Simple",
                    "SimpleFix",
                    "AAC",
                    "AACPush",
                    "AACZero",
                    "Reverse",
                    "SmoothReverse",
                    "Jump",
                    "AAC5Reduce",
                    "HytPacketA",
                    "Glitch",
                    "HytCancel",
                    "HytTick",
                    "Vanilla",
                    "HytTest",
                    "HytNewTest",
                    "HytPacket",
                    "NewAAC4",
                    "Hyt",
                    "FeiLe",
                    "HytMotion",
                    "NewHytMotion",
                    "HytPacketB",
                    "HytMotionB",
                    "HytPacketFix",
                    "NoXZ",
                    "Tomk",
                    "GrimAC"
                };

        this.modeValue = new ListValue("Mode", strings, "LiQuidWIng");

        this.newAAC4XZReducerValue = new FloatValue("NewAAC4XZReducer", 0.45F, 0.0F, 1.0F);

        this.velocityTickValue = new IntegerValue("VelocityTick", 1, 0, 10);

        this.reverseStrengthValue = new FloatValue("ReverseStrength", 1.0F, 0.1F, 1.0F);

        this.smoothReverseStrengthValue = new FloatValue("SmoothReverseStrength", 0.05F, 0.02F, 0.1F);

        this.hytPacketASetValue = new FloatValue("HytPacketASet", 0.35F, 0.1F, 1.0F);

        this.hytPacketBSetValue = new FloatValue("HytPacketBSet", 0.5F, 1.0F, 1.0F);

        this.aACPushXZReducerValue = new FloatValue("AACPushXZReducer", 2.0F, 1.0F, 3.0F);
        this.aACPushYReducerValue = new BoolValue("AACPushYReducer", true);
        this.noFireValue = new BoolValue("noFire", false);
        this.hytOnlyGroundValue = new BoolValue("HytOnlyGround", true);
        this.xValue = new FloatValue("X", 0.45F, 0.0F, 1.0F);
        this.zValue = new FloatValue("Z", 0.65F, 0.0F, 1.0F);
        this.customXValue = new FloatValue("CustomX", 0.0F, 0.0F, 1.0F);
        this.canCustomYValue = new BoolValue("CanCustomY", false);
        this.customYValue = new FloatValue("CustomY", 1.0F, 1.0F, 2.0F);
        this.customZValue = new FloatValue("CustomZ", 0.0F, 0.0F, 1.0F);
        this.customC06FakeLagValue = new BoolValue("CustomC06FakeLag", false);

        this.but = 6;
        this.we = 8;

        this.transactions = new ArrayList();
        this.as = new Stopwatch();
    }
}
