package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.StepEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.internal.synthetic.EnumSwitchMappingsForFlyPhase;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.geometry.Vector3D;
import net.ccbluex.liquidbounce.utils.jvm.JvmCompare;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.time.ProgressCounter;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;

@ModuleInfo(
        name = "Fly",
        description = "Allows you to fly in survival mode.",
        category = ModuleCategory.MOVEMENT,
        keyBind = 33)
public final class Fly extends Module {
    @NotNull private final ListValue modeValue;
    private final FloatValue vanillaSpeedValue;
    private final BoolValue vanillaKickBypassValue;
    private final FloatValue nCPMotionValue;
    private final FloatValue aAC1910SpeedValue;
    private final BoolValue aAC305FastValue;
    private final FloatValue aAC3312MotionValue;
    private final FloatValue aAC3313MotionValue;
    private final BoolValue hypixelBoostValue;
    private final IntegerValue I;
    private final FloatValue hypixelBoostTimerValue;
    private final FloatValue mineplexSpeedValue;
    private final IntegerValue neruxVaceTicksValue;
    private final BoolValue markValue;
    private double with;
    private final Stopwatch on;
    private final Stopwatch recoveredField_6d6d1c18a1e1;
    private boolean say;
    private Vector3D recoveredField_4a8c6fa71e2b;
    private double they;
    private int at;
    private int but;
    private boolean we;
    private final Stopwatch his;
    private final ProgressCounter from;
    private long minesuchtTP;
    private final Stopwatch n;
    private boolean t;
    private final ProgressCounter by;
    private int she;
    private double or;
    private double as;
    private boolean what;
    private final ProgressCounter go;
    private final ProgressCounter their;
    private final ProgressCounter can;
    private float who;
    private float get;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    @Override
    public void onEnable() {
        final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
        if (thePlayer == null) {
            return;
        }

        this.on.the();
        this.say = true;
        final IEntityPlayerSP thePlayer2 = MinecraftInstance.mc.getThePlayer();
        if (thePlayer2 == null) {
            Intrinsics.throwNpe();
        }
        final double posX = thePlayer2.getPosX();
        final IEntityPlayerSP thePlayer3 = MinecraftInstance.mc.getThePlayer();
        if (thePlayer3 == null) {
            Intrinsics.throwNpe();
        }
        final double posY = thePlayer3.getPosY();
        final IEntityPlayerSP thePlayer4 = MinecraftInstance.mc.getThePlayer();
        if (thePlayer4 == null) {
            Intrinsics.throwNpe();
        }
        this.recoveredField_4a8c6fa71e2b = new Vector3D(posX, posY, thePlayer4.getPosZ());
        final double posX2 = thePlayer.getPosX();
        final double posY2 = thePlayer.getPosY();
        final double posZ = thePlayer.getPosZ();
        final String $this$equals = (String) this.modeValue.get();

        if ($this$equals == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final String lowerCase = $this$equals.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "");

        switch (lowerCase) {
            case "infinitycubecraft":
                {
                    ClientUtils.displayChatMessage("§8[§c§lCubeCraft-§a§lFly§8] §aPlace a block before landing.");
                    break;
                }
            case "boosthypixel":
                {
                    if (!thePlayer.getOnGround()) {
                        break;
                    }
                    for (int i = 0; i <= 9; i -= 49, i += 50) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(thePlayer.getPosX(), thePlayer.getPosY(), thePlayer.getPosZ(), true));
                    }
                    for (double longBitsToDouble = 3.0125D;
                            longBitsToDouble > 0;
                            longBitsToDouble -= 0.0624986421D) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                thePlayer.getPosX(),
                                                thePlayer.getPosY() + 0.0624986421D,
                                                thePlayer.getPosZ(),
                                                false));
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(thePlayer.getPosX(), thePlayer.getPosY() + 0.0625D, thePlayer.getPosZ(), false));
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                thePlayer.getPosX(),
                                                thePlayer.getPosY() + 0.0624986421D,
                                                thePlayer.getPosZ(),
                                                false));
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                thePlayer.getPosX(),
                                                thePlayer.getPosY() + 1.3579E-6D,
                                                thePlayer.getPosZ(),
                                                false));
                    }
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosition(thePlayer.getPosX(), thePlayer.getPosY(), thePlayer.getPosZ(), true));
                    thePlayer.jump();

                    thePlayer.setPosY(thePlayer.getPosY() + 0.42F);
                    this.she = 1;
                    this.or = 0.1D;
                    this.as = 0.0;
                    this.what = false;
                    break;
                }
            case "ncp":
                {
                    if (thePlayer.getOnGround()) {
                        for (int j = 0; j <= 64; ++j) {
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY2 + 0.049D, posZ, false));
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY2, posZ, false));
                        }
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY2 + 0.1D, posZ, true));

                        thePlayer.setMotionX(thePlayer.getMotionX() * 0.1D);

                        thePlayer.setMotionZ(thePlayer.getMotionZ() * 0.1D);
                        thePlayer.swingItem();
                        break;
                    }
                    break;
                }
            case "bugspartan":
                {
                    for (int k = 0; k <= 64; k += 45, k -= 44) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY2 + 0.049D, posZ, false));
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY2, posZ, false));
                    }
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY2 + 0.1D, posZ, true));

                    thePlayer.setMotionX(thePlayer.getMotionX() * 0.1D);

                    thePlayer.setMotionZ(thePlayer.getMotionZ() * 0.1D);
                    thePlayer.swingItem();
                    break;
                }
            case "infinityvcubecraft":
                {
                    ClientUtils.displayChatMessage("§8[§c§lCubeCraft-§a§lFly§8] §aPlace a block before landing.");
                    thePlayer.setPosition(thePlayer.getPosX(), thePlayer.getPosY() + 2, thePlayer.getPosZ());
                    break;
                }
            case "oldncp":
                {
                    if (thePlayer.getOnGround()) {
                        for (int l = 0; l <= 3; ++l) {
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY2 + 1.01D, posZ, false));
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY2, posZ, false));
                        }
                        thePlayer.jump();
                        thePlayer.swingItem();
                        break;
                    }
                    break;
                }
        }
        this.with = thePlayer.getPosY();
        this.they = -3.8D;
        this.say = false;
        if (StringsKt__StringsJVMKt.equals($this$equals, "freehypixel", true)) {
            this.can.be();
            thePlayer.setPositionAndUpdate(thePlayer.getPosX(), thePlayer.getPosY() + 0.42D, thePlayer.getPosZ());
            this.who = thePlayer.getRotationYaw();
            this.get = thePlayer.getRotationPitch();
        }
        super.onEnable();
    }

    @Override
    public void onDisable() {
        String mode;

        this.t = false;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        this.we = false;

        String text = mode = (String) ((Value) this.modeValue).get();

        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");

        if (!StringsKt__StringsJVMKt.startsWith(text2, "AAC", false)
                && !StringsKt__StringsJVMKt.equals(mode, "Hypixel", true)
                && !StringsKt__StringsJVMKt.equals(mode, "CubeCraft", true)) {
            player.setMotionX(0.0);
            player.setMotionY(0.0);
            player.setMotionZ(0.0);
        }

        if (StringsKt__StringsJVMKt.equals(mode, "GrimAC", true)) {
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }

            Vector3D easy2 = this.recoveredField_4a8c6fa71e2b;

            Vector3D easy3 = this.recoveredField_4a8c6fa71e2b;

            Vector3D easy4 = this.recoveredField_4a8c6fa71e2b;
            player2.setPosition(easy2.the, easy3.be, easy4.and);
        }
        player.getCapabilities().setFlying(false);
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        player.setSpeedInAir(0.02F);
    }

    @EventTarget
    public final void onUpdate(@Nullable final UpdateEvent updateEvent) {
        final float floatValue = ((Number) this.vanillaSpeedValue.get()).floatValue();
        final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
        if (thePlayer == null) {
            Intrinsics.throwNpe();
        }

        final String s = (String) this.modeValue.get();
        if (s == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final String lowerCase = s.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "");

        switch (lowerCase) {
            case "teleportrewinside":
                {
                    final WVec3 wVec3 = new WVec3(thePlayer.getPosX(), thePlayer.getPosY(), thePlayer.getPosZ());
                    final float floatValue2 = -thePlayer.getRotationYaw();
                    final float floatValue3 = -thePlayer.getRotationPitch();

                    final WVec3 wVec4 =
                            new WVec3(
                                    Math.sin(Math.toRadians(floatValue2))
                                                    * Math.cos(Math.toRadians(floatValue3))
                                                    * 9.9D
                                            + wVec3.getXCoord(),
                                    Math.sin(Math.toRadians(floatValue3)) * 9.9D
                                            + wVec3.getYCoord(),
                                    Math.cos(Math.toRadians(floatValue2))
                                                    * Math.cos(Math.toRadians(floatValue3))
                                                    * 9.9D
                                            + wVec3.getZCoord());
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosition(wVec4.getXCoord(), thePlayer.getPosY() + 2, wVec4.getZCoord(), true));
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosition(wVec3.getXCoord(), thePlayer.getPosY() + 2, wVec3.getZCoord(), true));
                    thePlayer.setMotionY(0.0);
                    break;
                }
            case "flag":
                {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosLook(
                                            thePlayer.getPosX() + thePlayer.getMotionX() * 999,
                                            thePlayer.getPosY()
                                                    + (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()
                                                            ? 1.5624D
                                                            : 1.0E-8D)
                                                    - (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()
                                                            ? 0.0624D
                                                            : 2.0E-8D),
                                            thePlayer.getPosZ() + thePlayer.getMotionZ() * 999,
                                            thePlayer.getRotationYaw(),
                                            thePlayer.getRotationPitch(),
                                            true));
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosLook(
                                            thePlayer.getPosX() + thePlayer.getMotionX() * 999,
                                            thePlayer.getPosY() - 6969,
                                            thePlayer.getPosZ() + thePlayer.getMotionZ() * 999,
                                            thePlayer.getRotationYaw(),
                                            thePlayer.getRotationPitch(),
                                            true));
                    thePlayer.setPosition(thePlayer.getPosX() + thePlayer.getMotionX() * 11, thePlayer.getPosY(), thePlayer.getPosZ() + thePlayer.getMotionZ() * 11);
                    thePlayer.setMotionY(0.0);
                    break;
                }
            case "spartan":
                {
                    thePlayer.setMotionY(0.0);
                    this.from.the();
                    if (!this.from.the(12)) {
                        break;
                    }
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosition(thePlayer.getPosX(), thePlayer.getPosY() + 8, thePlayer.getPosZ(), true));
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosition(thePlayer.getPosX(), thePlayer.getPosY() - 8, thePlayer.getPosZ(), true));
                    this.from.be();
                    break;
                }
            case "mineplex":
                {
                    if (thePlayer.getInventory().getCurrentItemInHand() == null) {
                        if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()
                                && this.n.the(100L)) {
                            thePlayer.setPosition(thePlayer.getPosX(), thePlayer.getPosY() + 0.6D, thePlayer.getPosZ());
                            this.n.the();
                        }
                        final IEntityPlayerSP thePlayer2 = MinecraftInstance.mc.getThePlayer();
                        if (thePlayer2 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (thePlayer2.isSneaking() && this.n.the(100L)) {
                            thePlayer.setPosition(thePlayer.getPosX(), thePlayer.getPosY() - 0.6D, thePlayer.getPosZ());
                            this.n.the();
                        }
                        final double posX = thePlayer.getPosX();
                        final IEntityPlayerSP thePlayer3 = MinecraftInstance.mc.getThePlayer();
                        if (thePlayer3 == null) {
                            Intrinsics.throwNpe();
                        }
                        final WBlockPos blockPos = new WBlockPos(posX, thePlayer3.getEntityBoundingBox().getMinY() - 1, thePlayer.getPosZ());
                        final WVec3 wVec5 = new WVec3(blockPos);
                        final WVec3 wVec6 = new WVec3(wVec5.getXCoord() + 0.4D, wVec5.getYCoord() + 0.4D, wVec5.getZCoord() + 0.4D);
                        final WVec3 wVec7 = new WVec3(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.UP).getDirectionVec());

                        final WVec3 wVec9 = new WVec3(wVec6.getXCoord() + wVec7.getXCoord(), wVec6.getYCoord() + wVec7.getYCoord(), wVec6.getZCoord() + wVec7.getZCoord());
                        final IPlayerControllerMP playerController = MinecraftInstance.mc.getPlayerController();

                        final IWorldClient theWorld = MinecraftInstance.mc.getTheWorld();
                        if (theWorld == null) {
                            Intrinsics.throwNpe();
                        }
                        final IItemStack currentItemInHand = thePlayer.getInventory().getCurrentItemInHand();
                        if (currentItemInHand == null) {
                            Intrinsics.throwNpe();
                        }
                        playerController.onPlayerRightClick(
                                thePlayer,
                                theWorld,
                                currentItemInHand,
                                blockPos,
                                MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.UP),
                                new WVec3(wVec9.getXCoord() * 0.4F, wVec9.getYCoord() * 0.4F, wVec9.getZCoord() * 0.4F));
                        MovementUtils.strafe(0.27F);
                        MinecraftInstance.mc.getTimer().setTimerSpeed(1 + ((Number) this.mineplexSpeedValue.get()).floatValue());
                        break;
                    }
                    MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                    this.setState(false);
                    ClientUtils.displayChatMessage("§8[§c§lMineplex-§a§lFly§8] §aSelect an empty slot to fly.");
                    break;
                }
            case "aac3.1.6-gomme":
                {
                    thePlayer.getCapabilities().setFlying(true);
                    if (this.at == 2) {
                        thePlayer.setMotionY(thePlayer.getMotionY() + 0.05D);
                    } else if (this.at > 2) {
                        thePlayer.setMotionY(thePlayer.getMotionY() - 0.05D);
                        this.at = 0;
                    }

                    ++this.at;
                    if (!this.we) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                thePlayer.getPosX(),
                                                thePlayer.getPosY(),
                                                thePlayer.getPosZ(),
                                                thePlayer.getOnGround()));
                    }
                    final double doubleValue = JvmCompare.dcmpg(thePlayer.getPosY(), 0.0);
                    if (doubleValue <= 0) {
                        this.we = true;
                        break;
                    }
                    break;
                }
            case "keepalive":
                {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketKeepAlive());
                    thePlayer.getCapabilities().setFlying(false);
                    thePlayer.setMotionY(0.0);
                    thePlayer.setMotionX(0.0);
                    thePlayer.setMotionZ(0.0);
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                        thePlayer.setMotionY(thePlayer.getMotionY() + floatValue);
                    }
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        thePlayer.setMotionY(thePlayer.getMotionY() - floatValue);
                    }
                    MovementUtils.strafe(floatValue);
                    break;
                }
            case "hawkeye":
                {
                    thePlayer.setMotionY((thePlayer.getMotionY() > -0.42D) ? (-0.42D) : 0.42D);
                    break;
                }
            case "aac3.3.12-glide":
                {
                    if (!thePlayer.getOnGround()) {
                        ++this.but;
                    }
                    if (this.but == 2) {
                        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                    }
                    if (this.but == 12) {
                        MinecraftInstance.mc.getTimer().setTimerSpeed(0.1F);
                    }
                    if (this.but < 12) {
                        break;
                    }
                    if (thePlayer.getOnGround()) {
                        break;
                    }
                    this.but = 0;
                    thePlayer.setMotionY(0.015D);
                    break;
                }
            case "minesucht":
                {
                    final double posX2 = thePlayer.getPosX();
                    final double posY = thePlayer.getPosY();
                    final double posZ = thePlayer.getPosZ();
                    if (!MinecraftInstance.mc.getGameSettings().getKeyBindForward().isKeyDown()) {
                        break;
                    }
                    if (System.currentTimeMillis() - this.minesuchtTP <= 99) {
                        thePlayer.getSendQueue().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(thePlayer.getPosX(), thePlayer.getPosY(), thePlayer.getPosZ(), false));
                        thePlayer.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY, posZ, true));
                        break;
                    }
                    final WVec3 positionEyes = thePlayer.getPositionEyes(0.0f);
                    final IEntityPlayerSP thePlayer4 = MinecraftInstance.mc.getThePlayer();
                    if (thePlayer4 == null) {
                        Intrinsics.throwNpe();
                    }
                    final WVec3 look = thePlayer4.getLook(0.0f);

                    final WVec3 wVec11 =
                            new WVec3(
                                    positionEyes.getXCoord() + look.getXCoord() * 7,
                                    positionEyes.getYCoord() + look.getYCoord() * 7,
                                    positionEyes.getZCoord() + look.getZCoord() * 7);
                    if (thePlayer.getFallDistance() > 0.8D) {
                        thePlayer.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY + 50, posZ, false));
                        final IEntityPlayerSP thePlayer5 = MinecraftInstance.mc.getThePlayer();
                        if (thePlayer5 == null) {
                            Intrinsics.throwNpe();
                        }
                        thePlayer5.fall(100.0F, 100.0F);
                        thePlayer.setFallDistance(0.0f);
                        thePlayer.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY + 20, posZ, true));
                    }
                    thePlayer.getSendQueue().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosition(wVec11.getXCoord(), thePlayer.getPosY() + 50, wVec11.getZCoord(), true));
                    thePlayer.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY, posZ, false));
                    thePlayer.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(wVec11.getXCoord(), posY, wVec11.getZCoord(), true));
                    thePlayer.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(posX2, posY, posZ, false));
                    this.minesuchtTP = System.currentTimeMillis();
                    break;
                }
            case "hac":
                {
                    thePlayer.setMotionX(thePlayer.getMotionX() * 0.8D);

                    thePlayer.setMotionZ(thePlayer.getMotionZ() * 0.8D);

                    final double doubleValue2 = JvmCompare.dcmpg(thePlayer.getMotionY(), -0.42D);
                    thePlayer.setMotionY((doubleValue2 <= 0) ? 0.42D : (-0.42D));
                    break;
                }
            case "hypixel":
                {
                    final int intValue = ((Number) this.I.get()).intValue();

                    if ((boolean) this.hypixelBoostValue.get() && !this.on.the(intValue)) {
                        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f + ((Number) this.hypixelBoostTimerValue.get()).floatValue() * (this.on.be(intValue) / (float) intValue));
                    }
                    this.by.the();
                    if (!this.by.the(2)) {
                        break;
                    }
                    thePlayer.setPosition(thePlayer.getPosX(), thePlayer.getPosY() + 1.0E-5D, thePlayer.getPosZ());
                    this.by.be();
                    break;
                }
            case "bugspartan":
                {
                    thePlayer.getCapabilities().setFlying(false);
                    thePlayer.setMotionY(0.0);
                    thePlayer.setMotionX(0.0);
                    thePlayer.setMotionZ(0.0);
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                        thePlayer.setMotionY(thePlayer.getMotionY() + floatValue);
                    }
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        thePlayer.setMotionY(thePlayer.getMotionY() - floatValue);
                    }
                    MovementUtils.strafe(floatValue);
                    break;
                }
            case "cubecraft":
                {
                    MinecraftInstance.mc.getTimer().setTimerSpeed(0.6F);
                    this.their.the();
                    break;
                }
            case "watchcat":
                {
                    MovementUtils.strafe(0.15F);
                    final IEntityPlayerSP thePlayer6 = MinecraftInstance.mc.getThePlayer();
                    if (thePlayer6 == null) {
                        Intrinsics.throwNpe();
                    }
                    thePlayer6.setSprinting(true);
                    if (thePlayer.getPosY() < this.with + 2) {
                        thePlayer.setMotionY(Math.random() * 0.48954512D);
                        break;
                    }
                    if (this.with > thePlayer.getPosY()) {
                        MovementUtils.strafe(0.0f);
                        break;
                    }
                    break;
                }
            case "ncp":
                {
                    thePlayer.setMotionY(-((Number) this.nCPMotionValue.get()).floatValue());
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        thePlayer.setMotionY(-0.5D);
                    }
                    MovementUtils.the(0.0f, 1, null);
                    break;
                }
            case "spartan2":
                {
                    MovementUtils.strafe(0.264F);
                    if (thePlayer.getTicksExisted() % 8 != 0) {
                        break;
                    }
                    thePlayer.getSendQueue().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosition(thePlayer.getPosX(), thePlayer.getPosY() + 10, thePlayer.getPosZ(), true));
                    break;
                }
            case "aac1.9.10":
                {
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                        this.they += 0.2D;
                    }
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        this.they -= 0.2D;
                    }
                    if (this.with + this.they > thePlayer.getPosY()) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                        thePlayer.setMotionY(0.8D);
                        MovementUtils.strafe(((Number) this.aAC1910SpeedValue.get()).floatValue());
                    }
                    MovementUtils.the(0.0f, 1, null);
                    break;
                }
            case "oldncp":
                {
                    if (this.with > thePlayer.getPosY()) {
                        thePlayer.setMotionY(-1.0E-33D);
                    }
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        thePlayer.setMotionY(-0.2D);
                    }
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()
                            && thePlayer.getPosY() < this.with - 0.1D) {
                        thePlayer.setMotionY(0.2D);
                    }
                    MovementUtils.the(0.0f, 1, null);
                    break;
                }
            case "vanilla":
                {
                    thePlayer.getCapabilities().setFlying(false);
                    thePlayer.setMotionY(0.0);
                    thePlayer.setMotionX(0.0);
                    thePlayer.setMotionZ(0.0);

                    if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                        thePlayer.setMotionY(thePlayer.getMotionY() + floatValue);
                    }
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        thePlayer.setMotionY(thePlayer.getMotionY() - floatValue);
                    }
                    MovementUtils.strafe(floatValue);
                    this.be();
                    break;
                }
            case "freehypixel":
                {
                    if (this.can.the(10)) {
                        thePlayer.getCapabilities().setFlying(true);
                        break;
                    }
                    thePlayer.setRotationYaw(this.who);
                    thePlayer.setRotationPitch(this.get);
                    thePlayer.setMotionY(0.0);
                    thePlayer.setMotionZ(thePlayer.getMotionY());
                    thePlayer.setMotionX(thePlayer.getMotionZ());
                    if (this.with
                            != new BigDecimal(thePlayer.getPosY()).setScale(3, RoundingMode.HALF_DOWN).doubleValue()) {
                        break;
                    }
                    this.can.the();
                    break;
                }
            case "minesecure":
                {
                    thePlayer.getCapabilities().setFlying(false);
                    if (!MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        thePlayer.setMotionY(-0.01D);
                    }
                    thePlayer.setMotionX(0.0);
                    thePlayer.setMotionZ(0.0);
                    MovementUtils.strafe(floatValue);
                    if (!this.his.the(150L)) {
                        break;
                    }
                    if (!MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                        break;
                    }
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerPosition(thePlayer.getPosX(), thePlayer.getPosY() + 5, thePlayer.getPosZ(), false));
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(0.5D, -1000.0D, 0.5D, false));
                    final double radians = Math.toRadians(thePlayer.getRotationYaw());
                    thePlayer.setPosition(thePlayer.getPosX() + -Math.sin(radians) * 0.4D, thePlayer.getPosY(), thePlayer.getPosZ() + Math.cos(radians) * 0.4D);
                    this.his.the();
                    break;
                }
            case "aac3.3.12":
                {
                    if (thePlayer.getPosY() < -70) {
                        thePlayer.setMotionY(((Number) this.aAC3312MotionValue.get()).floatValue());
                    }
                    MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                    if (!Keyboard.isKeyDown(29)) {
                        break;
                    }
                    MinecraftInstance.mc.getTimer().setTimerSpeed(0.2F);
                    MinecraftInstance.mc.setRightClickDelayTimer(0);
                    break;
                }
            case "aac3.3.13":
                {
                    if (thePlayer.isDead()) {
                        this.t = true;
                    }
                    if (this.t || thePlayer.getOnGround()) {
                        this.t = false;
                        thePlayer.setMotionY(((Number) this.aAC3313MotionValue.get()).floatValue());
                        thePlayer.setOnGround(false);
                    }
                    MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                    if (!Keyboard.isKeyDown(29)) {
                        break;
                    }
                    MinecraftInstance.mc.getTimer().setTimerSpeed(0.2F);
                    MinecraftInstance.mc.setRightClickDelayTimer(0);
                    break;
                }
            case "smoothvanilla":
                {
                    thePlayer.getCapabilities().setFlying(true);
                    this.be();
                    break;
                }
            case "neruxvace":
                {
                    if (!thePlayer.getOnGround()) {
                        ++this.but;
                    }
                    if (this.but < ((Number) this.neruxVaceTicksValue.get()).intValue()) {
                        break;
                    }
                    if (thePlayer.getOnGround()) {
                        break;
                    }
                    this.but = 0;
                    thePlayer.setMotionY(0.015D);
                    break;
                }
            case "jetpack":
                {
                    if (!MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                        break;
                    }

                    thePlayer.setMotionY(thePlayer.getMotionY() + 0.15D);

                    thePlayer.setMotionX(thePlayer.getMotionX() * 1.1D);

                    thePlayer.setMotionZ(thePlayer.getMotionZ() * 1.1D);
                    break;
                }
            case "aac3.0.5":
                {
                    if (this.at == 2) {
                        thePlayer.setMotionY(0.1D);
                    } else if (this.at > 2) {
                        this.at = 0;
                    }
                    if (this.aAC305FastValue.get()) {
                        if (thePlayer.getMovementInput().getMoveStrafe() != 0.0f) {
                            thePlayer.setJumpMovementFactor(0.0f);
                        } else {
                            thePlayer.setJumpMovementFactor(0.08F);
                        }
                    }

                    ++this.at;
                    break;
                }
        }
        final Unit instance = Unit.INSTANCE;
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "boosthypixel", true)) {
            return;
        }

        EventState eventState = motionEvent.be();
        switch (EnumSwitchMappingsForFlyPhase.the[((Enum) eventState).ordinal()]) {
            case 2:
                {
                    double d;
                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }
                    double posX = player.getPosX();
                    IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }
                    double doubleValue = posX - player2.getPrevPosX();
                    IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                    if (player3 == null) {
                        Intrinsics.throwNpe();
                    }
                    double posZ = player3.getPosZ();
                    IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                    if (player4 == null) {
                        Intrinsics.throwNpe();
                    }
                    double doubleValue2 = posZ - player4.getPrevPosZ();

                    this.as = d = Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
                    return;
                }
            default:
                {
                    return;
                }
            case 1:
        }

        this.by.the();

        if (this.by.the(2)) {
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }
            IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
            if (player6 == null) {
                Intrinsics.throwNpe();
            }
            double d = player6.getPosX();
            IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
            if (player7 == null) {
                Intrinsics.throwNpe();
            }
            double posY = player7.getPosY() + 1.0E-5D;
            IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
            if (player8 == null) {
                Intrinsics.throwNpe();
            }
            player5.setPosition(d, posY, player8.getPosZ());

            this.by.be();
        }

        if (this.what) {
            return;
        }
        IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
        if (player9 == null) {
            Intrinsics.throwNpe();
        }
        player9.setMotionY(0.0);
    }

    @EventTarget
    public final void onRender3D(@Nullable Render3DEvent render3DEvent) {
        String mode = (String) this.modeValue.get();

        if ((Boolean) this.markValue.get()
                && !StringsKt__StringsJVMKt.equals(mode, "Vanilla", true)
                && !StringsKt__StringsJVMKt.equals(mode, "SmoothVanilla", true)) {
            double with = this.with + 2.0D;
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            Color color;

            double doubleValue;

            if (((doubleValue = player.getEntityBoundingBox().getMaxY() - with) == 0.0
                            ? 0
                            : (doubleValue < 0.0 ? -1 : 1))
                    >= 0) {
                color = new Color(255, 0, 0, 90);
            } else {
                color = new Color(0, 255, 0, 90);
            }

            RenderUtilities.the(with, color, 1.0);

            if (mode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text = mode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");

            switch (text) {
                case "aac1.9.10":
                    {
                        RenderUtilities.the(this.with + this.they, new Color(0, 0, 255, 90), 1.0);
                    }
                    break;
                case "aac3.3.12":
                    {
                        RenderUtilities.the(-70.0D, new Color(0, 0, 255, 90), 1.0);
                    }
            }
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {

        PacketEvent packetEvent2;
        Object value;

        String mode;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        if (this.say) return;
        if (MinecraftInstance.classProvider.isCPacketPlayer(packetEvent.getPacket())) {
            value = packetEvent.getPacket().asCPacketPlayer();
            mode = (String) ((Value) this.modeValue).get();
            if (!(StringsKt__StringsJVMKt.equals(mode, "NCP", true)
                    || StringsKt__StringsJVMKt.equals(mode, "Rewinside", true))) {
                if (StringsKt__StringsJVMKt.equals(mode, "Mineplex", true)) {
                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }
                    if (player.getInventory().getCurrentItemInHand() == null) {
                        ((ICPacketPlayer) value).setOnGround(true);
                    }
                }
            } else {
                ((ICPacketPlayer) value).setOnGround(true);
            }
            if (StringsKt__StringsJVMKt.equals(mode, "Hypixel", true)
                    || StringsKt__StringsJVMKt.equals(mode, "BoostHypixel", true)) {
                ((ICPacketPlayer) value).setOnGround(false);
            }
        }

        if (MinecraftInstance.classProvider.isSPacketPlayerPosLook((packetEvent2 = packetEvent).getPacket())) {
            value = (String) ((Value) this.modeValue).get();
            if (StringsKt__StringsJVMKt.equals((String) value, "BoostHypixel", true)) {
                this.what = true;
                ClientUtils.displayChatMessage("§8[§c§lBoostHypixel-§a§lFly§8] §cSetback detected.");
            }
        }

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "GrimAC", true)) {
            return;
        }

        value = packetEvent.getPacket();

        Object value2 = value;
        if (value2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
        }
        PacketImpl packetImpl = (PacketImpl) value2;
        if (packetImpl.getWrapped() instanceof CPacketPlayerTryUseItemOnBlock) {
            return;
        }

        ((CancellableEvent) packetEvent).be();
        return;
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");

        String mode = (String) this.modeValue.get();

        if (mode == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text = mode.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        mode = text;

        switch (mode) {
            case "cubecraft":
                {
                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }

                    double doubleValue = Math.toRadians(player.getRotationYaw());

                    byte byteValue = 2;

                    if (!this.their.the(byteValue)) {
                        double doubleValue2 = Math.sin(doubleValue);
                        double doubleValue3 = -doubleValue2;

                        long longValue = -122949893;

                        moveEvent.the(doubleValue3 * Double.longBitsToDouble(9192747559265706543L - (longValue >>> 1408) >>> 20545));

                        doubleValue2 = Math.cos(doubleValue);

                        moveEvent.and(doubleValue2 * 0.2D);
                    } else {
                        double doubleValue4 = Math.sin(doubleValue);

                        moveEvent.the(-doubleValue4 * Double.longBitsToDouble(4612586738352862003L << 9280));

                        doubleValue4 = Math.cos(doubleValue);

                        moveEvent.and(doubleValue4 * 2.4D);

                        this.their.be();
                    }
                }
                break;
            case "freehypixel":
                {
                    byte byteValue2 = 10;

                    if (!this.can.the(byteValue2)) {
                        moveEvent.of();
                    }
                }
                break;
            case "boosthypixel":
                {
                    if (!MovementUtils.of()) {
                        moveEvent.the(0.0);

                        moveEvent.and(0.0);
                        return;
                    }

                    if (this.what) {
                        return;
                    }

                    double doubleValue5 = 1;
                    IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }

                    double doubleValue6;
                    if (!player2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
                        doubleValue6 = 0.0;
                    } else {
                        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                        if (player3 == null) {
                            Intrinsics.throwNpe();
                        }

                        IPotionEffect activePotionEffect = player3.getActivePotionEffect(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED));
                        if (activePotionEffect == null) {
                            Intrinsics.throwNpe();
                        }

                        doubleValue6 = 0.2D * (activePotionEffect.getAmplifier() + 1.0);
                    }

                    double doubleValue7 = doubleValue5 + doubleValue6;

                    double doubleValue8 = Double.longBitsToDouble(1822758370L ^ 4598895795944609645L << 20288) * doubleValue7;

                    switch (this.she) {
                        case 3:
                            double doubleValue9 = this.as;
                            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                            if (player4 == null) {
                                Intrinsics.throwNpe();
                            }

                            int ticksExisted = player4.getTicksExisted();
                            ;;
                            byte byteValue3 = 1;
                            String text2 = "4";
                            byte byteValue4 = 1;
                            String text3 = "47";
                            double doubleValue10;
                            if (ticksExisted % 2 != 0) {
                                doubleValue10 = Double.longBitsToDouble(-1521666302L ^ -4578244090266640497L);
                            } else {
                                doubleValue10 = Double.longBitsToDouble(9154182335059557404L >>> 9345);
                            }

                            double doubleValue11 = doubleValue9 - doubleValue10 * (this.as - doubleValue8);
                            this.or = doubleValue11;
                            byte byteValue5 = 4;
                            this.she = byteValue5;
                            break;
                        case 2:
                            double doubleValue12 = this.or * 2.16D;
                            this.or = doubleValue12;
                            char character = '쀀';
                            ;
                            byte byteValue6 = 3;
                            this.she = byteValue6;
                            break;
                        case 1:
                            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                            if (player5 == null) {
                                Intrinsics.throwNpe();
                            }

                            double doubleValue13 = (!player5.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED)) ? 2.034D : 1.56D) * doubleValue8;
                            this.or = doubleValue13;
                            String text4 = "87";
                            byte byteValue7 = 2;
                            this.she = byteValue7;
                            break;
                        default:
                            double doubleValue14 = this.as - this.as / 159.8D;
                            this.or = doubleValue14;
                    }

                    double doubleValue15 = this.or;

                    double doubleValue16 = Math.max(doubleValue15, Double.longBitsToDouble((-50440318572223968L >>> 29058) - -686418603L));
                    this.or = doubleValue16;
                    doubleValue15 = MovementUtils.have();

                    doubleValue16 = Math.sin(doubleValue15);

                    moveEvent.the(-doubleValue16 * this.or);

                    doubleValue16 = Math.cos(doubleValue15);

                    moveEvent.and(doubleValue16 * this.or);
                    IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                    if (player6 == null) {
                        Intrinsics.throwNpe();
                    }

                    player6.setMotionX(moveEvent.in());
                    IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                    if (player7 == null) {
                        Intrinsics.throwNpe();
                    }

                    player7.setMotionZ(moveEvent.have());
                }
        }
    }

    @EventTarget
    public final void onBB(@NotNull BlockBBEvent blockBBEvent) {
        Intrinsics.checkParameterIsNotNull(blockBBEvent, "");
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }

        String mode = (String) ((Value) this.modeValue).get();

        if (!MinecraftInstance.classProvider.isBlockAir(blockBBEvent.getBlock())) {
            return;
        }

        if (!StringsKt__StringsJVMKt.equals(mode, "Hypixel", true)
                && !StringsKt__StringsJVMKt.equals(mode, "BoostHypixel", true)
                && !StringsKt__StringsJVMKt.equals(mode, "Rewinside", true)) {
            if (!StringsKt__StringsJVMKt.equals(mode, "Mineplex", true)) {
                return;
            }
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            if (player.getInventory().getCurrentItemInHand() != null) return;
        }

        double d = blockBBEvent.be();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        if (!(d < player2.getPosY())) {
            return;
        }

        double doubleValue = blockBBEvent.the();

        double doubleValue2 = blockBBEvent.be();

        double doubleValue3 = blockBBEvent.and();

        double doubleValue4 = (double) blockBBEvent.the() + 1.0;
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }

        blockBBEvent.setBoundingBox(
                MinecraftInstance.classProvider.createAxisAlignedBB(doubleValue, doubleValue2, doubleValue3, doubleValue4, player3.getPosY(), (double) blockBBEvent.and() + 1.0));
    }

    @EventTarget
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        String mode;
        Intrinsics.checkParameterIsNotNull(jumpEvent, "");
        mode = (String) ((Value) this.modeValue).get();
        if (!StringsKt__StringsJVMKt.equals(mode, "Hypixel", true)
                && !StringsKt__StringsJVMKt.equals(mode, "BoostHypixel", true)
                && !StringsKt__StringsJVMKt.equals(mode, "Rewinside", true)) {
            if (!StringsKt__StringsJVMKt.equals(mode, "Mineplex", true)) {
                return;
            }
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            if (player.getInventory().getCurrentItemInHand() != null) {
                return;
            }
        }

        ((CancellableEvent) jumpEvent).be();
    }

    @EventTarget
    public final void onStep(@NotNull StepEvent stepEvent) {
        String mode;

        Intrinsics.checkParameterIsNotNull(stepEvent, "");

        mode = (String) ((Value) this.modeValue).get();

        if (!StringsKt__StringsJVMKt.equals(mode, "Hypixel", true)
                && !StringsKt__StringsJVMKt.equals(mode, "BoostHypixel", true)
                && !StringsKt__StringsJVMKt.equals(mode, "Rewinside", true)) {
            if (!StringsKt__StringsJVMKt.equals(mode, "Mineplex", true)) {
                return;
            }
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            if (player.getInventory().getCurrentItemInHand() != null) {
                return;
            }
        }

        stepEvent.setStepHeight(0.0f);
    }

    private final void be() {
        if ((Boolean) this.vanillaKickBypassValue.get()
                && this.recoveredField_6d6d1c18a1e1.the(-432345564227567616L >>> 10113 >>> 22325)) {
            double doubleValue = this.and();

            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            double posY = player.getPosY();

            while (true) {
                double doubleValue2;
                int intValue = (doubleValue2 = posY - doubleValue) == 0.0 ? 0 : (doubleValue2 < 0.0 ? -1 : 1);
                double doubleValue3;
                int intValue2 = (doubleValue3 = posY - doubleValue) == 0.0 ? 0 : (doubleValue3 < 0.0 ? -1 : 1);
                if (intValue <= 0 && intValue2 <= 0) {
                    break;
                }

                IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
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

                netHandler.addToSendQueue(classProvider.createCPacketPlayerPosition(posX, posY, player3.getPosZ(), true));
                if (posY - 8.0D < doubleValue) {
                    break;
                }

                posY -= 8.0D;
            }

            IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();
            IClassProvider classProvider2 = MinecraftInstance.classProvider;
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }

            double posX2 = player4.getPosX();
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }

            netHandler2.addToSendQueue(classProvider2.createCPacketPlayerPosition(posX2, doubleValue, player5.getPosZ(), true));
            double doubleValue4 = doubleValue;

            while (true) {
                IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                if (player6 == null) {
                    Intrinsics.throwNpe();
                }

                if (!(doubleValue4 < player6.getPosY())) {
                    break;
                }

                IINetHandlerPlayClient netHandler3 = MinecraftInstance.mc.getNetHandler();
                IClassProvider classProvider3 = MinecraftInstance.classProvider;
                IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                if (player7 == null) {
                    Intrinsics.throwNpe();
                }

                double posX3 = player7.getPosX();
                player5 = MinecraftInstance.mc.getThePlayer();
                if (player5 == null) {
                    Intrinsics.throwNpe();
                }

                netHandler3.addToSendQueue(classProvider3.createCPacketPlayerPosition(posX3, doubleValue4, player5.getPosZ(), true));
                double doubleValue5 = doubleValue4 + 8.0D;
                IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                if (player8 == null) {
                    Intrinsics.throwNpe();
                }

                if (doubleValue5 > player8.getPosY()) {
                    break;
                }

                doubleValue4 += 8.0D;
            }

            IINetHandlerPlayClient netHandler4 = MinecraftInstance.mc.getNetHandler();
            IClassProvider classProvider4 = MinecraftInstance.classProvider;
            IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
            if (player9 == null) {
                Intrinsics.throwNpe();
            }

            double posX4 = player9.getPosX();
            IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
            if (player10 == null) {
                Intrinsics.throwNpe();
            }

            double posY2 = player10.getPosY();
            player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }

            netHandler4.addToSendQueue(classProvider4.createCPacketPlayerPosition(posX4, posY2, player5.getPosZ(), true));

            this.recoveredField_6d6d1c18a1e1.the();
            return;
        }
    }

    private final double and() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        IAxisAlignedBB iAxisAlignedBB = player.getEntityBoundingBox();
        double d = 1.0;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        double posY = player2.getPosY();
        while (posY > 0.0) {
            IAxisAlignedBB iAxisAlignedBB2 =
                    MinecraftInstance.classProvider.createAxisAlignedBB(
                            iAxisAlignedBB.getMaxX(),
                            posY + d,
                            iAxisAlignedBB.getMaxZ(),
                            iAxisAlignedBB.getMinX(),
                            posY,
                            iAxisAlignedBB.getMinZ());
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            if (iWorldClient.checkBlockCollision(iAxisAlignedBB2)) {
                if (d <= 0.05D) {
                    return posY + d;
                }
                posY += d;
                d = 0.05D;
            }
            posY -= d;
        }
        return 0.0;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public Fly() {
        String[] stringArray =
                new String[] {
                    "Vanilla",
                    "SmoothVanilla",
                    "NCP",
                    "OldNCP",
                    "AAC1.9.10",
                    "AAC3.0.5",
                    "AAC3.1.6-Gomme",
                    "AAC3.3.12",
                    "AAC3.3.12-Glide",
                    "AAC3.3.13",
                    "CubeCraft",
                    "Hypixel",
                    "BoostHypixel",
                    "FreeHypixel",
                    "Rewinside",
                    "TeleportRewinside",
                    "Mineplex",
                    "NeruxVace",
                    "Minesucht",
                    "Spartan",
                    "Spartan2",
                    "BugSpartan",
                    "MineSecure",
                    "HawkEye",
                    "HAC",
                    "WatchCat",
                    "GrimAC",
                    "Jetpack",
                    "KeepAlive",
                    "Flag"
                };

        this.modeValue = new ListValue("Mode", stringArray, "Vanilla");
        this.vanillaSpeedValue = new FloatValue("VanillaSpeed", 2.0f, 0.0f, 5.0F);
        this.vanillaKickBypassValue = new BoolValue("VanillaKickBypass", false);
        this.nCPMotionValue = new FloatValue("NCPMotion", 0.0f, 0.0f, 1.0f);
        this.aAC1910SpeedValue = new FloatValue("AAC1.9.10-Speed", 0.3F, 0.0f, 1.0f);
        this.aAC305FastValue = new BoolValue("AAC3.0.5-Fast", true);
        this.aAC3312MotionValue = new FloatValue("AAC3.3.12-Motion", 10.0F, 0.1F, 10.0F);
        this.aAC3313MotionValue = new FloatValue("AAC3.3.13-Motion", 10.0F, 0.1F, 10.0F);
        this.hypixelBoostValue = new BoolValue("Hypixel-Boost", true);
        this.I = new IntegerValue("Hypixel-BoostDelay", 1200, 0, 2000);
        this.hypixelBoostTimerValue = new FloatValue("Hypixel-BoostTimer", 1.0f, 0.0f, 5.0F);
        this.mineplexSpeedValue = new FloatValue("MineplexSpeed", 1.0f, 0.5F, 10.0F);
        this.neruxVaceTicksValue = new IntegerValue("NeruxVace-Ticks", 6, 0, 20);
        this.markValue = new BoolValue("Mark", true);
        this.on = new Stopwatch();
        this.recoveredField_6d6d1c18a1e1 = new Stopwatch();
        this.recoveredField_4a8c6fa71e2b = new Vector3D(0.0, 0.0, 0.0);
        this.his = new Stopwatch();
        this.from = new ProgressCounter();
        this.n = new Stopwatch();
        this.by = new ProgressCounter();
        this.she = 1;
        this.go = new ProgressCounter();
        this.their = new ProgressCounter();
        this.can = new ProgressCounter();
    }
}
