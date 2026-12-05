package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.StatType;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition.WMovingObjectType;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.render.BlockOverlay;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.PlaceRotation;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.block.PlaceInfo;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.time.ProgressCounter;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(
        name = "Tower",
        description = "Automatically builds a tower beneath you.",
        category = ModuleCategory.WORLD,
        keyBind = 24)
public final class Tower extends Module {
    private final ListValue modeValue;
    private final BoolValue autoBlockValue;
    private final BoolValue stayAutoBlockValue;
    private final BoolValue swingValue;
    private final BoolValue stopWhenBlockAboveValue;
    private final BoolValue rotationsValue;
    private final BoolValue keepRotationValue;
    private final BoolValue onJumpValue;
    private final ListValue placeTimingValue;
    private final FloatValue timerValue;
    private final FloatValue jumpMotionValue;
    private final IntegerValue jumpDelayValue;
    private final FloatValue constantMotionValue;
    private final FloatValue constantMotionJumpGroundValue;
    private final FloatValue teleportHeightValue;
    private final IntegerValue teleportDelayValue;
    private final BoolValue teleportGroundValue;
    private final BoolValue teleportNoMotionValue;
    private final BoolValue counterValue;
    private PlaceInfo placeInfo;
    private Rotation lockRotation;
    private final ProgressCounter but;
    private double jumpGround;
    private int slot;

    @Override
    public void onDisable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        Rotation rotation = null;

        this.lockRotation = rotation;

        if (this.slot != player.getInventory().getCurrentItem()) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(player.getInventory().getCurrentItem()));
        }
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");

        if (!(Boolean) this.onJumpValue.get()
                || MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player != null) {
                if ((Boolean) this.rotationsValue.get()
                        && (Boolean) this.keepRotationValue.get()
                        && this.lockRotation != null) {
                    RotationUtils.and(this.lockRotation);
                }

                MinecraftInstance.mc.getTimer().setTimerSpeed(((Number) this.timerValue.get()).floatValue());
                EventState eventState = motionEvent.be();

                if (StringsKt__StringsJVMKt.equals((String) this.placeTimingValue.get(), eventState.the(), true)) {
                    this.and();
                }

                if (eventState == EventState.PRE) {
                    boolean flag;

                    this.placeInfo = (PlaceInfo) null;
                    this.but.the();
                    if (!(Boolean) this.autoBlockValue.get()) {
                        if (player.getHeldItem() != null) {
                            IClassProvider classProvider = MinecraftInstance.classProvider;
                            IItemStack itemStack = player.getHeldItem();
                            if (itemStack == null) {
                                Intrinsics.throwNpe();
                            }
                            if (classProvider.isItemBlock(itemStack.getItem())) {
                                flag = true;

                            } else {
                                flag = false;
                            }
                        } else {
                            flag = false;
                        }
                    } else {
                        if (InventoryUtils.be() == -1) {
                            if (player.getHeldItem() != null) {
                                IClassProvider classProvider2 = MinecraftInstance.classProvider;
                                IItemStack itemStack2 = player.getHeldItem();
                                if (itemStack2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (classProvider2.isItemBlock(itemStack2.getItem())) {

                                    flag = true;

                                } else {
                                    flag = false;
                                }
                            } else {
                                flag = false;
                            }
                        } else {
                            flag = true;
                        }
                    }

                    if (flag) {
                        boolean stopWhenBlockAbove = (Boolean) this.stopWhenBlockAboveValue.get();
                        if (!(stopWhenBlockAbove
                                && !MinecraftInstance.classProvider.isBlockAir(BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY() + 2, player.getPosZ()))))) {
                            this.be();
                        }

                        WBlockPos blockPos = new WBlockPos(player.getPosX(), player.getPosY() - 1.0, player.getPosZ());
                        IClassProvider classProvider3 = MinecraftInstance.classProvider;
                        IWorldClient world = MinecraftInstance.mc.getTheWorld();
                        if (world == null) {
                            Intrinsics.throwNpe();
                        }

                        if (classProvider3.isBlockAir(world.getBlockState(blockPos).getBlock())
                                && this.search(blockPos)) {

                            if (!(Boolean) this.rotationsValue.get()) {
                                return;
                            }

                            VecRotation vecRotation = RotationUtils.the(blockPos);
                            if (vecRotation != null) {
                                RotationUtils.and(vecRotation.be());
                                PlaceInfo placeInfo = this.placeInfo;
                                if (this.placeInfo == null) {
                                    Intrinsics.throwNpe();
                                }

                                placeInfo.setVec3(vecRotation.the());
                            }
                        }
                    }
                }
            }
        }
    }

    private final void the() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        player.setAirBorne(true);
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        player2.triggerAchievement(MinecraftInstance.classProvider.getStatEnum(StatType.JUMP_STAT));
    }

    private final void be() {
        int intValue;

        byte byteValue = 2;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            String mode = (String) this.modeValue.get();

            if (mode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text = mode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            mode = text;
            intValue = mode.hashCode();

            switch (intValue) {
                case -1360201941:
                    int intValue2 = mode.equals("teleport") ? 1 : 0;
                    byte byteValue2 = 0;
                    if (intValue2 != 0) {

                        if ((Boolean) this.teleportNoMotionValue.get()) {
                            player.setMotionY(0.0);
                        }

                        if (!player.getOnGround() && (Boolean) this.teleportGroundValue.get()) {
                            return;
                        }

                        if (this.but.the(((Number) this.teleportDelayValue.get()).intValue())) {
                            this.the();

                            player.setPositionAndUpdate(player.getPosX(), player.getPosY() + ((Number) this.teleportHeightValue.get()).doubleValue(), player.getPosZ());

                            this.but.be();
                        }
                    }
                    break;
                case -1068318794:
                    int intValue3 = mode.equals("motion") ? 1 : 0;
                    byte byteValue3 = 0;
                    if (intValue3 != 0) {

                        intValue3 = player.getOnGround() ? 1 : 0;

                        if (intValue3 == 0) {

                            if (player.getMotionY() - 0.1D < 0) {
                                player.setMotionY(Double.longBitsToDouble(-4624296097384025293L << 24640));
                            }
                        } else {
                            this.the();
                            player.setMotionY(0.42D);
                        }
                    }
                    break;
                case -995865464:
                    boolean flag = mode.equals("packet");
                    byte byteValue4 = 0;
                    if (flag) {

                        if (!player.getOnGround()) {
                            return;
                        }

                        if (this.but.the(byteValue)) {
                            this.the();
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(player.getPosX(), player.getPosY() + 0.42D, player.getPosZ(), false));

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                            MinecraftInstance.classProvider.createCPacketPlayerPosition(
                                                            player.getPosX(),
                                                            player.getPosY()
                                                                    + Double.longBitsToDouble(9209915281168192766L >>> 9473),
                                                            player.getPosZ(),
                                                            false));
                            player.setPosition(player.getPosX(), player.getPosY() + 1.0, player.getPosZ());

                            this.but.be();
                        }
                    }
                    break;
                case -157173582:
                    int intValue4 = mode.equals("motiontp") ? 1 : 0;
                    byte byteValue5 = 0;
                    if (intValue4 != 0) {
                        intValue4 = player.getOnGround() ? 1 : 0;

                        if (intValue4 != 0) {
                            this.the();
                            player.setMotionY(0.42D);
                        } else {

                            if (player.getMotionY() - 0.23D < 0) {
                                player.setPosition(player.getPosX(), MathKt__MathJVMKt.truncate(player.getPosY()), player.getPosZ());
                            }
                        }
                    }
                    break;
                case 325228192:
                    int intValue5 = mode.equals("aac3.3.9") ? 1 : 0;
                    byte byteValue6 = 0;
                    if (intValue5 != 0) {

                        intValue5 = player.getOnGround() ? 1 : 0;

                        if (intValue5 != 0) {
                            this.the();

                            player.setMotionY(Double.longBitsToDouble(-43227350663352968L >>> 16642));
                        }

                        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);

                        if (player.getMotionY() < 0) {

                            player.setMotionY(player.getMotionY() - Double.longBitsToDouble((-319960387986684034L >>> 7425) + -1030957295 >>> 4609));

                            MinecraftInstance.mc.getTimer().setTimerSpeed(1.6F);
                        }
                    }
                    break;
                case 325231070:
                    int ticksExisted = mode.equals("aac3.6.4") ? 1 : 0;
                    byte byteValue7 = 0;
                    if (ticksExisted != 0) {

                        ticksExisted = player.getTicksExisted() % 4;

                        if (ticksExisted == 1) {
                            player.setMotionY(Double.longBitsToDouble(2300614747980362226L << 30019 >>> 16194));

                            player.setPosition(player.getPosX() - Double.longBitsToDouble(9170409705236898776L >>> 21697), player.getPosY(), player.getPosZ());
                        } else {
                            ticksExisted = player.getTicksExisted();

                            ticksExisted %= 4;

                            if (ticksExisted == 0) {
                                player.setMotionY(-0.5D);

                                player.setPosition(player.getPosX() + Double.longBitsToDouble(2292602426309224694L << 6401), player.getPosY(), player.getPosZ());
                            }
                        }
                    }
                    break;
                case 3273774:
                    boolean flag2 = mode.equals("jump");
                    boolean flag3 = false;
                    if (flag2
                            && player.getOnGround()
                            && this.but.the(((Number) this.jumpDelayValue.get()).intValue())) {
                        this.the();

                        player.setMotionY(((Number) this.jumpMotionValue.get()).floatValue());

                        this.but.be();
                    }
                    break;
                case 792877146:
                    int intValue6 = mode.equals("constantmotion") ? 1 : 0;
                    byte byteValue8 = 0;
                    if (intValue6 != 0) {

                        if (player.getOnGround()) {
                            this.the();

                            this.jumpGround = player.getPosY();

                            player.setMotionY(((Number) this.constantMotionValue.get()).floatValue());
                        }

                        if (!(player.getPosY()
                                        - (this.jumpGround
                                                + ((Number) this.constantMotionJumpGroundValue.get()).doubleValue())
                                <= 0)) {
                            this.the();
                            player.setPosition(player.getPosX(), MathKt__MathJVMKt.truncate(player.getPosY()), player.getPosZ());

                            player.setMotionY(((Number) this.constantMotionValue.get()).floatValue());

                            this.jumpGround = player.getPosY();
                        }
                    }
            }
        }
    }

    private final void and() {
        IItemStack iItemStack;
        int intValue;
        IEntityPlayerSP player;

        if (this.placeInfo == null) {
            return;
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) return;
        player = player2;
        intValue = -1;
        iItemStack = player.getHeldItem();
        if (!(iItemStack != null
                && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem()))) {
            if (!((Boolean) ((Value) this.autoBlockValue).get()).booleanValue()) {
                return;
            }
            intValue = InventoryUtils.be();

            if (intValue == -1) {
                return;
            }
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - 36));
            iItemStack = player.getInventoryContainer().getSlot(intValue).getStack();
        }
        IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack2 = iItemStack;
        if (iItemStack2 == null) {
            Intrinsics.throwNpe();
        }

        PlaceInfo placeInfo = this.placeInfo;
        if (placeInfo == null) {
            Intrinsics.throwNpe();
        }

        WBlockPos blockPos = placeInfo.getBlockPos();

        PlaceInfo placeInfo3 = this.placeInfo;
        if (placeInfo3 == null) {
            Intrinsics.throwNpe();
        }

        IEnumFacing iEnumFacing = placeInfo3.getEnumFacing();

        PlaceInfo placeInfo5 = this.placeInfo;
        if (placeInfo5 == null) {
            Intrinsics.throwNpe();
        }

        if (iPlayerControllerMP.onPlayerRightClick(player, iWorldClient, iItemStack2, blockPos, iEnumFacing, placeInfo5.getVec3())) {
            if (!((Boolean) ((Value) this.swingValue).get()).booleanValue()) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
            } else {
                player.swingItem();
            }
        }
        PlaceInfo placeInfo7 = null;

        this.placeInfo = placeInfo7;

        if (((Boolean) ((Value) this.stayAutoBlockValue).get()).booleanValue()) {
            return;
        }

        if (intValue < 0) return;
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(player.getInventory().getCurrentItem()));
    }

    private final boolean search(WBlockPos wBlockPos) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return false;
        }

        IMaterial material = BlockUtils.getMaterial(wBlockPos);
        if (material != null ? !material.isReplaceable() : true) {
            return false;
        }

        WVec3 wVec3 = new WVec3(player.getPosX(), player.getEntityBoundingBox().getMinY() + player.getEyeHeight(), player.getPosZ());
        PlaceRotation placeRotation = (PlaceRotation) null;

        for (EnumFacingType enumFacingType : EnumFacingType.values()) {
            IEnumFacing enumFacing = MinecraftInstance.classProvider.getEnumFacing(enumFacingType);

            WBlockPos blockPos = WBlockPos.offset$default(wBlockPos, enumFacing, 0, 2, null);
            if (BlockUtils.a(blockPos)) {
                WVec3 wVec32 = new WVec3(enumFacing.getDirectionVec());

                double doubleValue = Double.longBitsToDouble(2295935090033478861L << 32001);

                while (doubleValue
                        < Double.longBitsToDouble(902564191L ^ -21617275244964280L >>> 12162)) {
                    double doubleValue2 = Double.longBitsToDouble((267627890L ^ 4591870181080128331L) - (18143439174500352L >>> 30360));

                    while (true) {
                        if (!(doubleValue2
                                < Double.longBitsToDouble(9212563395854559806L >>> 27777 ^ 3192274682300596224L >>> 5919))) {
                            long longValue = 9183740360133915444L >>> 29314;

                            doubleValue += Double.longBitsToDouble(longValue << 28289);
                            break;
                        }

                        long longValue2 = -925744511;

                        double doubleValue3 = Double.longBitsToDouble(4591870178669588700L - (1684510147L ^ longValue2 << 4864));

                        while (true) {
                            if (!(doubleValue3
                                    < Double.longBitsToDouble(4606281698874543309L << 13056))) {
                                long longValue3 = 9183740359964546650L >>> 27905;

                                doubleValue2 += Double.longBitsToDouble(longValue3 ^ -3364422636586139648L >>> 28452);
                                break;
                            }

                            WVec3 wVec33 = new WVec3(wBlockPos);

                            WVec3 wVec34 = new WVec3(wVec33.getXCoord() + doubleValue, wVec33.getYCoord() + doubleValue2, wVec33.getZCoord() + doubleValue3);

                            double doubleValue4 = wVec34.getXCoord() - wVec3.getXCoord();
                            double doubleValue5 = wVec34.getYCoord() - wVec3.getYCoord();
                            double doubleValue6 = wVec34.getZCoord() - wVec3.getZCoord();
                            double doubleValue7 = doubleValue4 * doubleValue4 + doubleValue5 * doubleValue5 + doubleValue6 * doubleValue6;
                            WVec3 wVec35 = new WVec3(wVec32.getXCoord() * 0.5D, wVec32.getYCoord() * 0.5D, wVec32.getZCoord() * 0.5D);

                            double xCoord = wVec35.getXCoord();
                            double yCoord = wVec35.getYCoord();
                            double zCoord = wVec35.getZCoord();

                            WVec3 wVec36 = new WVec3(wVec34.getXCoord() + xCoord, wVec34.getYCoord() + yCoord, wVec34.getZCoord() + zCoord);

                            double doubleValue8 = wVec36.getXCoord() - wVec3.getXCoord();
                            xCoord = wVec36.getYCoord() - wVec3.getYCoord();
                            yCoord = wVec36.getZCoord() - wVec3.getZCoord();
                            if (!(doubleValue8 * doubleValue8 + xCoord * xCoord + yCoord * yCoord
                                    > 18.0D)) {
                                xCoord = wVec32.getXCoord();
                                yCoord = wVec32.getYCoord();
                                zCoord = wVec32.getZCoord();

                                WVec3 wVec37 = new WVec3(wVec34.getXCoord() + xCoord, wVec34.getYCoord() + yCoord, wVec34.getZCoord() + zCoord);

                                doubleValue5 = wVec37.getXCoord() - wVec3.getXCoord();
                                doubleValue6 = wVec37.getYCoord() - wVec3.getYCoord();
                                double doubleValue9 = wVec37.getZCoord() - wVec3.getZCoord();

                                if (!(doubleValue7
                                        > doubleValue5 * doubleValue5
                                                + doubleValue6 * doubleValue6
                                                + doubleValue9 * doubleValue9)) {
                                    IWorldClient world = MinecraftInstance.mc.getTheWorld();
                                    if (world == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    if (world.rayTraceBlocks(wVec3, wVec36, false, true, false)
                                            == null) {
                                        double doubleValue10 = wVec36.getXCoord() - wVec3.getXCoord();
                                        double doubleValue11 = wVec36.getYCoord() - wVec3.getYCoord();
                                        xCoord = wVec36.getZCoord() - wVec3.getZCoord();
                                        zCoord = doubleValue10 * doubleValue10 + xCoord * xCoord;

                                        yCoord = Math.sqrt(zCoord);

                                        float floatValue = WMathHelper.wrapAngleTo180_float((float) Math.toDegrees(Math.atan2(xCoord, doubleValue10)) - 90.0F);

                                        float floatValue2 = WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(doubleValue11, yCoord))));
                                        Rotation rotation = new Rotation(floatValue, floatValue2);
                                        WVec3 wVec38 = RotationUtils.be(rotation);
                                        double doubleValue12 = wVec38.getXCoord() * 4;

                                        double doubleValue13 = wVec38.getYCoord() * 4;
                                        double doubleValue14 = wVec38.getZCoord() * 4;

                                        WVec3 wVec39 = new WVec3(wVec3.getXCoord() + doubleValue12, wVec3.getYCoord() + doubleValue13, wVec3.getZCoord() + doubleValue14);
                                        IWorldClient world2 = MinecraftInstance.mc.getTheWorld();
                                        if (world2 == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        IMovingObjectPosition movingObjectPosition = world2.rayTraceBlocks(wVec3, wVec39, false, false, true);
                                        if (movingObjectPosition == null) {
                                            Intrinsics.throwNpe();
                                        }

                                        if (movingObjectPosition.getTypeOfHit()
                                                        == WMovingObjectType.BLOCK
                                                && Intrinsics.areEqual(movingObjectPosition.getBlockPos(), blockPos)) {
                                            if (placeRotation == null
                                                    || RotationUtils.the(rotation)
                                                            < RotationUtils.the(placeRotation.be())) {
                                                placeRotation = new PlaceRotation(new PlaceInfo(blockPos, enumFacing.getOpposite(), wVec36), rotation);
                                            }

                                            long longValue4 = 975512721L ^ 2295935090740029532L;

                                            doubleValue3 += Double.longBitsToDouble(longValue4 << 14081);
                                            continue;
                                        }

                                        doubleValue3 += 0.1D;
                                        continue;
                                    }
                                }
                            }

                            doubleValue3 += 0.1D;
                        }
                    }
                }
            }
        }

        if (placeRotation == null) {
            return false;
        }

        if ((Boolean) this.rotationsValue.get()) {
            RotationUtils.the(placeRotation.be(), 0);

            this.lockRotation = placeRotation.be();
        }

        this.placeInfo = placeRotation.the();
        return true;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        IPacket iPacket;

        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        if (MinecraftInstance.mc.getThePlayer() != null) {
            iPacket = packetEvent.getPacket();

            if (!MinecraftInstance.classProvider.isCPacketHeldItemChange(iPacket)) {
                return;
            }

            this.slot = iPacket.asCPacketHeldItemChange().getSlotId();

            return;
        }
    }

    @EventTarget
    public final void onRender2D(@NotNull Render2DEvent render2DEvent) {
        BlockOverlay blockOverlay;
        BlockOverlay blockOverlay2;
        BoolValue boolValue;
        Boolean flag;

        Intrinsics.checkParameterIsNotNull(render2DEvent, "");

        if (!((Boolean) ((Value) this.counterValue).get()).booleanValue()) {
            return;
        }
        GL11.glPushMatrix();
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<BlockOverlay> type = BlockOverlay.class;

        Module module2 = he2.getModuleManager().requireModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.BlockOverlay");
        }
        BlockOverlay blockOverlay3 = (BlockOverlay) module2;

        if (((Module) blockOverlay3).getState()
                && (flag = (Boolean)((Value)(boolValue = (blockOverlay2 = blockOverlay3).getInfoValue())).get()).booleanValue()
                && (blockOverlay = blockOverlay3).getCurrentBlock() != null) {
            GL11.glTranslatef(0.0f, 15.0F, 0.0f);
        }

        String text = "Blocks: §7" + this.of();
        IMinecraft iMinecraft = MinecraftInstance.mc;
        Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "");
        IScaledResolution iScaledResolution = MinecraftInstance.classProvider.createScaledResolution(iMinecraft);
        float f = (float) (iScaledResolution.getScaledWidth() / 2) - (float) 2;
        float floatValue = (float) (iScaledResolution.getScaledHeight() / 2) + 5.0F;
        float floatValue2 = (float)(iScaledResolution.getScaledWidth() / 2 + FontCatalog.by.getStringWidth(text)) + (float) 2;
        float floatValue3 = (float) (iScaledResolution.getScaledHeight() / 2) + 16.0F;

        Color color = Color.BLACK;
        Intrinsics.checkExpressionValueIsNotNull(color, "");

        int rgb = color.getRGB();
        Color color3 = Color.BLACK;
        Intrinsics.checkExpressionValueIsNotNull(color3, "");

        RenderUtilities.and(f, floatValue, floatValue2, floatValue3, 3.0F, rgb, color3.getRGB());
        MinecraftInstance.classProvider.getGlStateManager().resetColor();
        float floatValue4 = (float) iScaledResolution.getScaledWidth() / (float) 2;
        float floatValue5 = (float) (iScaledResolution.getScaledHeight() / 2) + 7.0F;
        Color color5 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color5, "");

        FontCatalog.by.drawString(text, floatValue4, floatValue5, color5.getRGB());
        GL11.glPopMatrix();
    }

    @EventTarget
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        Intrinsics.checkParameterIsNotNull(jumpEvent, "");

        if (!((Boolean) ((Value) this.onJumpValue).get()).booleanValue()) {
            return;
        }

        ((CancellableEvent) jumpEvent).be();
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    private final int of() {
        int intValue = 0;
        int intValue2 = 36;

        for (; (intValue2 <= 44); ++intValue2) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            IItemStack iItemStack = player.getInventoryContainer().getSlot(intValue2).getStack();
            if (iItemStack != null
                    && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem())) {
                IItem iItem = iItemStack.getItem();
                if (iItem == null) {
                    Intrinsics.throwNpe();
                }
                IBlock block = iItem.asItemBlock().getBlock();
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }
                if (Intrinsics.areEqual(player2.getHeldItem(), iItemStack)
                        || !InventoryUtils.be.contains(block)) {
                    intValue += iItemStack.getStackSize();
                }
            }
        }
        return intValue;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public Tower() {
        String[] stringArray = new String[] { "Jump", "Motion", "ConstantMotion", "MotionTP", "Packet", "Teleport", "AAC3.3.9", "AAC3.6.4" };

        this.modeValue = new ListValue("Mode", stringArray, "Motion");
        this.autoBlockValue = new BoolValue("AutoBlock", true);
        this.stayAutoBlockValue = new BoolValue("StayAutoBlock", false);
        this.swingValue = new BoolValue("Swing", true);
        this.stopWhenBlockAboveValue = new BoolValue("StopWhenBlockAbove", false);
        this.rotationsValue = new BoolValue("Rotations", true);
        this.keepRotationValue = new BoolValue("KeepRotation", false);
        this.onJumpValue = new BoolValue("OnJump", false);
        this.placeTimingValue = new ListValue("PlaceTiming", new String[] {"Pre", "Post"}, "Post");
        this.timerValue = new FloatValue("Timer", 1.0f, 0.0f, 10.0F);
        this.jumpMotionValue = new FloatValue("JumpMotion", 0.42F, 0.3681289F, 0.79F);
        this.jumpDelayValue = new IntegerValue("JumpDelay", 0, 0, 20);
        this.constantMotionValue = new FloatValue("ConstantMotion", 0.42F, 0.1F, 1.0f);
        this.constantMotionJumpGroundValue = new FloatValue("ConstantMotionJumpGround", 0.79F, 0.76F, 1.0f);
        this.teleportHeightValue = new FloatValue("TeleportHeight", 1.15F, 0.1F, 5.0F);
        this.teleportDelayValue = new IntegerValue("TeleportDelay", 0, 0, 20);
        this.teleportGroundValue = new BoolValue("TeleportGround", true);
        this.teleportNoMotionValue = new BoolValue("TeleportNoMotion", false);
        this.counterValue = new BoolValue("Counter", true);
        this.but = new ProgressCounter();
    }
}
