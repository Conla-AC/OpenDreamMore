package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction.WAction;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition.WMovingObjectType;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.event.TickEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.injection.backend.EnumFacingImplKt;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.PlaceRotation;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.block.PlaceInfo;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.opengl.GL11;

@ModuleInfo(
        name = "Scaffold",
        description = "修复版",
        category = ModuleCategory.WORLD,
        keyBind = 34,
        autoDisableMode = Module$AutoDisableMode.WORLDCHANGE)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public class Scaffold extends Module {
    public final ListValue the;
    private final IntegerValue be;
    private final IntegerValue and;
    private final BoolValue placeableDelayValue;
    private final ListValue autoBlockValue;
    private final ListValue sprintModeValue;
    private final ListValue placeConditionValue;
    private final BoolValue swingValue;
    private final BoolValue searchValue;
    private final BoolValue downValue;
    private final BoolValue pickerValue;
    private final ListValue placeTimingValue;
    private final ListValue eagleValue;
    private final IntegerValue blocksToEagleValue;
    private final FloatValue eagleEdgeDistanceValue;
    private final IntegerValue expandLengthValue;
    private final BoolValue rotationStrafeValue;
    private final ListValue rotationModeValue;
    private final BoolValue silentRotationValue;
    private final BoolValue keepRotationValue;
    private final IntegerValue keepRotationLengthValue;
    private final FloatValue but;
    private final FloatValue staticYawOffsetValue;
    private final FloatValue xzRangeValue;
    private final FloatValue yRangeValue;
    private final IntegerValue not;
    private final FloatValue n;
    private final FloatValue t;
    private final BoolValue zitterValue;
    private final ListValue zitterModeValue;
    private final FloatValue or;
    private final FloatValue as;
    private final FloatValue timerValue;
    private final FloatValue speedModifierValue;
    private final BoolValue their;
    private final FloatValue can;
    private long who;
    private float get;
    private final BoolValue sameYValue;
    private final BoolValue smartSpeedValue;
    private final BoolValue autoJumpValue;
    private final BoolValue safeWalkValue;
    private final BoolValue airSafeValue;
    private final BoolValue counterValue;
    private final BoolValue markValue;
    private final BoolValue autoTimerValue;
    private int will;
    private PlaceInfo up;
    private int one;
    private Rotation time;
    private Rotation there;
    private boolean year;
    private int so;
    private boolean think;
    private final Stopwatch when;
    private final Stopwatch which;
    private long them;
    private int some;
    private boolean me;
    private boolean people;

    public Scaffold() {
        String[] stringArray = new String[] {"Normal", "HuaYuTing", "Rewinside", "Expand"};

        this.the = new Scaffold$ModeValue(this, "Mode", stringArray, "Normal");
        this.be = new Scaffold$MaxDelayValue(this, "MaxDelay", 0, 0, 1000);
        this.and = new Scaffold$MinDelayValue(this, "MinDelay", 0, 0, 1000);
        this.placeableDelayValue = new BoolValue("PlaceableDelay", false);
        String[] stringArray2 = new String[] {"Off", "Spoof", "Pick", "Switch"};

        this.autoBlockValue = new ListValue("AutoBlock", stringArray2, "Spoof");
        String[] stringArray3 = new String[] {"Normal", "OnGround", "HuaYuTing", "OffGround", "Off"};

        this.sprintModeValue = new ListValue("Sprint-Mode", stringArray3, "Normal");
        String[] stringArray4 = new String[] {"Air", "FallDown", "NegativeMotion", "HuaYuTing", "Always"};

        this.placeConditionValue = new ListValue("Place-Condition", stringArray4, "Always");
        this.swingValue = new BoolValue("Swing", true);
        this.searchValue = new BoolValue("Search", true);
        this.downValue = new BoolValue("Down", true);
        this.pickerValue = new BoolValue("Picker", false);
        String[] stringArray5 = new String[] {"Pre", "Post"};

        this.placeTimingValue = new ListValue("PlaceTiming", stringArray5, "Post");
        String[] stringArray6 = new String[] {"Normal", "EdgeDistance", "Silent", "Off"};

        this.eagleValue = new ListValue("Eagle", stringArray6, "Off");
        this.blocksToEagleValue = new IntegerValue("BlocksToEagle", 0, 0, 10);
        this.eagleEdgeDistanceValue = new FloatValue("EagleEdgeDistance", 0.2F, 0.0f, 0.5F);
        this.expandLengthValue = new IntegerValue("ExpandLength", 5, 1, 6);
        this.rotationStrafeValue = new BoolValue("RotationStrafe", false);
        String[] stringArray7 = new String[] {"Basic", "Normal", "Static", "StaticPitch", "StaticYaw", "Off"};

        this.rotationModeValue = new ListValue("RotationMode", stringArray7, "Normal");
        this.silentRotationValue = new BoolValue("SilentRotation", true);
        this.keepRotationValue = new BoolValue("KeepRotation", false);
        this.keepRotationLengthValue = new IntegerValue("KeepRotationLength", 0, 0, 20);
        this.but = new FloatValue("StaticPitchOffset", 86.0F, 70.0F, 90.0F);
        this.staticYawOffsetValue = new FloatValue("StaticYawOffset", 0.0f, 0.0f, 90.0F);
        this.xzRangeValue = new FloatValue("xzRange", 0.8F, 0.1F, 1.0f);
        this.yRangeValue = new FloatValue("yRange", 0.8F, 0.1F, 1.0f);
        this.not = new Scaffold$SearchAccuracyValue(this, "SearchAccuracy", 8, 1, 24);
        this.n = new Scaffold$MaxTurnSpeedValue(this, "MaxTurnSpeed", 180.0F, 1.0f, 180.0F);
        this.t = new Scaffold$MinTurnSpeedValue(this, "MinTurnSpeed", 180.0F, 1.0f, 180.0F);
        this.zitterValue = new BoolValue("Zitter", false);
        String[] stringArray8 = new String[] {"Teleport", "Smooth"};

        this.zitterModeValue = new ListValue("ZitterMode", stringArray8, "Teleport");
        this.or = new FloatValue("ZitterSpeed", 0.13F, 0.1F, 0.3F);
        this.as = new FloatValue("ZitterStrength", 0.072F, 0.05F, 0.2F);
        this.timerValue = new FloatValue("Timer", 1.0f, 0.1F, 10.0F);
        this.speedModifierValue = new FloatValue("SpeedModifier", 1.0f, 0.0f, 2.0f);
        this.their = new Scaffold$SlowValue(this, "Slow", false);
        this.can = new FloatValue("SlowSpeed", 0.6F, 0.2F, 0.8F);
        this.who = 0L;
        this.get = 0.0f;
        this.sameYValue = new BoolValue("SameY", false);
        this.smartSpeedValue = new BoolValue("SmartSpeed", false);
        this.autoJumpValue = new BoolValue("AutoJump", false);
        this.safeWalkValue = new BoolValue("SafeWalk", true);
        this.airSafeValue = new BoolValue("AirSafe", false);
        this.counterValue = new BoolValue("Counter", true);
        this.markValue = new BoolValue("Mark", false);
        this.autoTimerValue = new BoolValue("AutoTimer", false);
        this.will = 0;
        this.year = false;
        this.when = new Stopwatch();
        this.which = new Stopwatch();
        this.some = 0;
        this.people = false;
    }

    public boolean the() {
        if (this.sprintModeValue.equals("Normal", true)) return true;

        if (this.sprintModeValue.equals("OffGround", true)
                && !MinecraftInstance.mc.getThePlayer().getOnGround()) return true;

        if (this.sprintModeValue.equals("OnGround", true)
                && MinecraftInstance.mc.getThePlayer().getOnGround()) return true;

        return this.sprintModeValue.equals("HuaYuTing", true) && MinecraftInstance.mc.getThePlayer().getTicksExisted() >= this.will;
    }

    public boolean be() {
        boolean flag;
        boolean flag2;

        boolean flag3;

        boolean flag4 = ((String) ((Value) this.placeConditionValue).get()).equalsIgnoreCase("air");

        flag3 = ((String) ((Value) this.placeConditionValue).get()).equalsIgnoreCase("falldown");

        flag2 = ((String)((Value) this.placeConditionValue).get()).equalsIgnoreCase("negativemotion");

        flag = ((String) ((Value) this.placeConditionValue).get()).equalsIgnoreCase("huayuting");

        boolean flag5 = ((String)((Value) this.placeConditionValue).get()).equalsIgnoreCase("always");
        Class<Tower> type = Tower.class;

        if (LiquidBounce.moduleManager.requireModule(type).getState()) return true;

        if (flag5) return true;

        if (flag4 && !MinecraftInstance.mc.getThePlayer().getOnGround()) return true;

        if (flag3 && MinecraftInstance.mc.getThePlayer().getFallDistance() > 0.0f) return true;

        if (flag2 && MinecraftInstance.mc.getThePlayer().getMotionY() < 0.0) return true;

        if (!flag) return false;

        return MinecraftInstance.mc.getThePlayer().getTicksExisted() >= this.will;
    }

    @Override
    public void onEnable() {
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }

        if (((Boolean) ((Value) this.autoTimerValue).get()).booleanValue()) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<Timer> type = Timer.class;

            ((Module) ((Timer) he2.getModuleManager().requireModule(type))).setState(true);
        }

        this.get = 0.0f;

        this.will = 0;

        this.one = (int) MinecraftInstance.mc.getThePlayer().getPosY();
    }

    @EventTarget
    public void onTick(TickEvent tickEvent) {
        Float f = (Float) ((Value) this.timerValue).get();
        MinecraftInstance.mc.getTimer().setTimerSpeed(((Number) f).floatValue());
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        int some;

        byte byteValue = 4;

        byte byteValue2 = 2;

        if (((String) this.the.get()).equalsIgnoreCase("HuaYuTing")) {
            if (MinecraftInstance.mc.getThePlayer().getOnGround()
                    && !MinecraftInstance.mc.getGameSettings().getKeyBindJump().getPressed()) {
                if (MovementUtils.of()) {
                    Object value = null;
                    this.time = (Rotation) value;
                    Object value2 = null;
                    this.there = (Rotation) value2;
                    RotationUtils.the();

                    this.year = false;

                    this.people = false;

                    this.will = MinecraftInstance.mc.getThePlayer().getTicksExisted() + byteValue2;
                    MinecraftInstance.mc.getThePlayer().setSprinting(true);
                    MinecraftInstance.mc.getGameSettings().getKeyBindJump().setPressed(true);
                }
            } else if (!MinecraftInstance.mc.getThePlayer().getOnGround()) {
                MinecraftInstance.mc.getGameSettings().getKeyBindJump().setPressed(false);
            }
        }

        if (this.have() == 0) {
            this.toggle();
        }

        boolean flag;

        this.and();
        boolean down = (Boolean) this.downValue.get();
        if (down
                && !(Boolean) this.sameYValue.get()
                && MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()
                && this.have() > 1) {
            flag = true;
        } else {
            flag = false;
        }

        this.people = flag;
        if (this.people) {
            MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(false);
        }

        if ((Boolean) this.their.get()) {
            MinecraftInstance.mc.getThePlayer().setMotionX(MinecraftInstance.mc.getThePlayer().getMotionX() * ((Float) this.can.get()).floatValue());

            MinecraftInstance.mc.getThePlayer().setMotionZ(MinecraftInstance.mc.getThePlayer().getMotionZ() * ((Float) this.can.get()).floatValue());
        }

        if (this.the()) {
            if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindSprint())) {
                MinecraftInstance.mc.getGameSettings().getKeyBindSprint().setPressed(false);
            }

            if (MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindSprint())) {
                MinecraftInstance.mc.getGameSettings().getKeyBindSprint().setPressed(true);
            }

            if (MinecraftInstance.mc.getGameSettings().getKeyBindSprint().isKeyDown()) {
                MinecraftInstance.mc.getThePlayer().setSprinting(true);
            }

            if (!MinecraftInstance.mc.getGameSettings().getKeyBindSprint().isKeyDown()) {
                MinecraftInstance.mc.getThePlayer().setSprinting(false);
            }
        }

        if (MinecraftInstance.mc.getThePlayer().getOnGround()) {
            if (((String) this.the.get()).equalsIgnoreCase("Rewinside")) {

                MovementUtils.strafe(0.2F);
                MinecraftInstance.mc.getThePlayer().setMotionY(0.0);
            }

            if ((Boolean) this.zitterValue.get()
                    && ((String) this.zitterModeValue.get()).equalsIgnoreCase("smooth")) {
                if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindRight())) {
                    MinecraftInstance.mc.getGameSettings().getKeyBindRight().setPressed(false);
                }

                if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindLeft())) {
                    MinecraftInstance.mc.getGameSettings().getKeyBindLeft().setPressed(false);
                }

                long longValue = 25;

                long longValue2 = longValue << 28672 << 28226;

                if (this.which.the(longValue2)) {
                    boolean flag2;

                    if (this.think && this.think) {
                        flag2 = false;
                    } else {
                        flag2 = true;
                    }

                    this.think = flag2;

                    this.which.the();
                }

                if (this.think) {
                    MinecraftInstance.mc.getGameSettings().getKeyBindRight().setPressed(true);
                    MinecraftInstance.mc.getGameSettings().getKeyBindLeft().setPressed(false);
                } else {
                    MinecraftInstance.mc.getGameSettings().getKeyBindRight().setPressed(false);
                    MinecraftInstance.mc.getGameSettings().getKeyBindLeft().setPressed(true);
                }
            }

            if (!((String) this.eagleValue.get()).equalsIgnoreCase("Off") && !this.people) {
                double doubleValue = 0.5D;

                if (((String) this.eagleValue.get()).equalsIgnoreCase("EdgeDistance")
                        && !this.people) {
                    int intValue = 0;

                    while (intValue < byteValue) {
                        switch (intValue) {
                            case 0:
                                WBlockPos blockPos =
                                        new WBlockPos(
                                                MinecraftInstance.mc.getThePlayer().getPosX() - 1.0,
                                                MinecraftInstance.mc.getThePlayer().getPosY()
                                                        - (MinecraftInstance.mc.getThePlayer().getPosY()
                                                                        == (int)
                                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                + 0.5D
                                                                ? 0.0
                                                                : 1.0),
                                                MinecraftInstance.mc.getThePlayer().getPosZ());
                                PlaceInfo placeInfo = PlaceInfo.the(blockPos);
                                if (BlockUtils.and(blockPos) && placeInfo != null) {
                                    double doubleValue2 = MinecraftInstance.mc.getThePlayer().getPosX() - blockPos.getX();
                                    double doubleValue3 = doubleValue2 - 0.5D;
                                    if (doubleValue3 < 0.0) {
                                        doubleValue3 *= (-1.0D);
                                    }

                                    doubleValue2 = doubleValue3 - 0.5D;
                                    if (doubleValue2 < doubleValue) {
                                        doubleValue = doubleValue2;
                                    }
                                }
                            case 1:
                                WBlockPos blockPos2 =
                                        new WBlockPos(
                                                MinecraftInstance.mc.getThePlayer().getPosX() + 1.0,
                                                MinecraftInstance.mc.getThePlayer().getPosY()
                                                        - (MinecraftInstance.mc.getThePlayer().getPosY()
                                                                        != (int)
                                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                + 0.5D
                                                                ? 1.0
                                                                : 0.0),
                                                MinecraftInstance.mc.getThePlayer().getPosZ());
                                PlaceInfo placeInfo2 = PlaceInfo.the(blockPos2);
                                if (BlockUtils.and(blockPos2) && placeInfo2 != null) {
                                    double doubleValue4 = MinecraftInstance.mc.getThePlayer().getPosX() - blockPos2.getX();
                                    double doubleValue5 = doubleValue4 - 0.5D;
                                    if (doubleValue5 < 0.0) {
                                        doubleValue5 *= (-1.0D);
                                    }

                                    doubleValue4 = doubleValue5 - 0.5D;
                                    if (doubleValue4 < doubleValue) {
                                        doubleValue = doubleValue4;
                                    }
                                }
                            case 2:
                                WBlockPos blockPos3 =
                                        new WBlockPos(
                                                MinecraftInstance.mc.getThePlayer().getPosX(),
                                                MinecraftInstance.mc.getThePlayer().getPosY()
                                                        - (MinecraftInstance.mc.getThePlayer().getPosY()
                                                                        != (int)
                                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                + 0.5D
                                                                ? 1.0
                                                                : 0.0),
                                                MinecraftInstance.mc.getThePlayer().getPosZ()
                                                        - 1.0);
                                PlaceInfo placeInfo3 = PlaceInfo.the(blockPos3);
                                if (BlockUtils.and(blockPos3) && placeInfo3 != null) {
                                    double doubleValue6 = MinecraftInstance.mc.getThePlayer().getPosZ() - blockPos3.getZ();
                                    double doubleValue7 = doubleValue6 - 0.5D;
                                    if (doubleValue7 < 0.0) {
                                        doubleValue7 *= (-1.0D);
                                    }

                                    doubleValue6 = doubleValue7 - 0.5D;
                                    if (doubleValue6 < doubleValue) {
                                        doubleValue = doubleValue6;
                                    }
                                }
                            case 3:
                                WBlockPos blockPos4 =
                                        new WBlockPos(
                                                MinecraftInstance.mc.getThePlayer().getPosX(),
                                                MinecraftInstance.mc.getThePlayer().getPosY()
                                                        - (MinecraftInstance.mc.getThePlayer().getPosY()
                                                                        != (int)
                                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                + 0.5D
                                                                ? 1.0
                                                                : 0.0),
                                                MinecraftInstance.mc.getThePlayer().getPosZ()
                                                        + 1.0);
                                PlaceInfo placeInfo4 = PlaceInfo.the(blockPos4);
                                if (BlockUtils.and(blockPos4) && placeInfo4 != null) {
                                    double doubleValue8 = MinecraftInstance.mc.getThePlayer().getPosZ() - blockPos4.getZ();
                                    double doubleValue9 = doubleValue8 - 0.5D;
                                    if (doubleValue9 < 0.0) {
                                        doubleValue9 *= (-1.0D);
                                    }

                                    doubleValue8 = doubleValue9 - 0.5D;
                                    if (doubleValue8 < doubleValue) {
                                        doubleValue = doubleValue8;
                                    }
                                }
                            default:
                                intValue++;
                        }
                    }
                }

                some = this.some;

                if (some < ((Integer) this.blocksToEagleValue.get()).intValue()) {
                    this.some = this.some + 1;
                } else {
                    boolean flag3;

                    if (!MinecraftInstance.mc.getTheWorld().getBlockState(
                                    new WBlockPos(
                                            MinecraftInstance.mc.getThePlayer().getPosX(),
                                            MinecraftInstance.mc.getThePlayer().getPosY() - 1.0,
                                            MinecraftInstance.mc.getThePlayer().getPosZ())).getBlock().equals(MinecraftInstance.classProvider.getBlockEnum(BlockType.AIR))) {
                        if (doubleValue < ((Float) this.eagleEdgeDistanceValue.get()).floatValue()
                                && ((String) this.eagleValue.get()).equalsIgnoreCase("EdgeDistance")) {

                            flag3 = true;

                        } else {
                            flag3 = false;
                        }
                    } else {
                        flag3 = true;
                    }

                    boolean pressed = flag3;

                    if (((String) this.eagleValue.get()).equalsIgnoreCase("Silent")
                            && !this.people) {
                        if (this.me != pressed) {
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                            MinecraftInstance.classProvider.createCPacketEntityAction(
                                                            MinecraftInstance.mc.getThePlayer(),
                                                            (!pressed)
                                                                    ? WAction.STOP_SNEAKING
                                                                    : WAction.START_SNEAKING));
                        }

                        this.me = pressed;
                    } else {
                        MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(pressed);
                    }

                    byte byteValue3 = 0;
                    this.some = byteValue3;
                }
            }

            if ((Boolean) this.zitterValue.get()
                    && ((String) this.zitterModeValue.get()).equalsIgnoreCase("teleport")) {
                MovementUtils.strafe(((Float) this.or.get()).floatValue());
                double doubleValue10 = Math.toRadians(MinecraftInstance.mc.getThePlayer().getRotationYaw() + (this.think ? 90.0D : (-90.0D)));
                IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                double motionX = MinecraftInstance.mc.getThePlayer().getMotionX();
                double doubleValue11 = Math.sin(doubleValue10);

                player.setMotionX(motionX - doubleValue11 * ((Float) this.as.get()).floatValue());
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                double motionZ = MinecraftInstance.mc.getThePlayer().getMotionZ();
                doubleValue11 = Math.cos(doubleValue10);

                player2.setMotionZ(motionZ + doubleValue11 * ((Float) this.as.get()).floatValue());

                this.think = !this.think;
            }
        }

        if (!this.people) {
            if (!(Boolean) this.sameYValue.get()) {
                MinecraftInstance.mc.getThePlayer().jump();
            }
        } else {
            this.one = (int) MinecraftInstance.mc.getThePlayer().getPosY() - 1;
        }
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        IPacket iPacket;

        if (MinecraftInstance.mc.getThePlayer() != null) {
            iPacket = packetEvent.getPacket();

            if (!MinecraftInstance.classProvider.isCPacketHeldItemChange(iPacket)) {
                return;
            }

            this.so = iPacket.asCPacketHeldItemChange().getSlotId();

            return;
        }
    }

    @EventTarget
    private void onStrafe(StrafeEvent strafeEvent) {
        if (((Boolean) ((Value) this.rotationStrafeValue).get()).booleanValue()) {
            RotationUtils.be.applyStrafeToPlayer(strafeEvent);

            ((CancellableEvent) strafeEvent).be();
            return;
        }
    }

    @EventTarget
    public void onMotion(MotionEvent motionEvent) {
        EventState eventState;

        eventState = motionEvent.be();
        if (!((String) ((Value) this.rotationModeValue).get()).equalsIgnoreCase("Off")
                && ((Boolean) ((Value) this.keepRotationValue).get()).booleanValue()
                && this.time != null) {
            this.the(this.time);
        }
        if (this.be()
                && !(!this.year
                        && !((String)((Value) this.rotationModeValue).get()).equalsIgnoreCase("Off"))) {
            ListValue listValue = this.placeTimingValue;
            String text = eventState.the();

            if (((String) ((Value) listValue).get()).equalsIgnoreCase(text)) {
                this.to();
            }
        }

        if (eventState == EventState.PRE) {
            this.in();
        }

        if (this.up != null) {
            return;
        }

        if (!((Boolean) ((Value) this.placeableDelayValue).get()).booleanValue()) {
            return;
        }

        this.when.the();
    }

    private void in() {

        boolean flag =
                MinecraftInstance.mc.getThePlayer().getHeldItem() != null
                        && MinecraftInstance.classProvider.isItemBlock(MinecraftInstance.mc.getThePlayer().getHeldItem().getItem());
        int intValue = this.be() ? 1 : 0;
        if (intValue != 0) {
            intValue = ((String) this.autoBlockValue.get()).equalsIgnoreCase("Off") ? 1 : 0;
            if (intValue != 0) {
                if (!flag) {
                    return;
                }

            } else {
                intValue = InventoryUtils.be();
                if (intValue == -1 && !flag) {
                    return;
                }
            }
        } else {
            intValue = InventoryUtils.be();
            if (intValue == -1 && !flag) {
                return;
            }
        }

        this.the(((String) this.the.get()).equalsIgnoreCase("expand"));
    }

    private void the(Rotation rotation, int intValue) {
        if (!((Boolean) ((Value) this.silentRotationValue).get()).booleanValue()) {
            MinecraftInstance.mc.getThePlayer().setRotationYaw(rotation.the());

            MinecraftInstance.mc.getThePlayer().setRotationPitch(rotation.be());
            return;
        }
        RotationUtils.the(rotation, intValue);
    }

    private void the(Rotation rotation) {
        this.the(rotation, 0);
    }

    private void the(boolean flag) {

        byte byteValue;
        WBlockPos blockPos;
        int x;
        byteValue = -1;
        if (!(this.people)) {
            Boolean sameY = (Boolean) this.sameYValue.get();
            if (!(sameY)) {
                if (!((Boolean) this.autoJumpValue.get())) {
                    if (!!((((Boolean) this.smartSpeedValue.get())))) {
                        Class<Speed> type = Speed.class;
                        if (((LiquidBounce.moduleManager.requireModule(type).getState())
                                        && (!(MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown())))
                                && (this.one <= MinecraftInstance.mc.getThePlayer().getPosY())) {

                            blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer().getPosX(), (double)(this.one - 1), MinecraftInstance.mc.getThePlayer().getPosZ());

                        } else {

                            if (MinecraftInstance.mc.getThePlayer().getPosY()
                                    != (int) MinecraftInstance.mc.getThePlayer().getPosY() + 0.5D) {
                                blockPos =
                                        new WBlockPos(
                                                        MinecraftInstance.mc.getThePlayer().getPosX(),
                                                        MinecraftInstance.mc.getThePlayer().getPosY(),
                                                        MinecraftInstance.mc.getThePlayer().getPosZ()).down();
                            } else {
                                blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer());
                            }
                        }
                    } else {

                        if (MinecraftInstance.mc.getThePlayer().getPosY()
                                != (int) MinecraftInstance.mc.getThePlayer().getPosY() + 0.5D) {
                            blockPos =
                                    new WBlockPos(
                                                    MinecraftInstance.mc.getThePlayer().getPosX(),
                                                    MinecraftInstance.mc.getThePlayer().getPosY(),
                                                    MinecraftInstance.mc.getThePlayer().getPosZ()).down();
                        } else {
                            blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer());
                        }
                    }
                } else {
                    if ((!(MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()))
                            && (this.one <= MinecraftInstance.mc.getThePlayer().getPosY())) {

                        blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer().getPosX(), (double)(this.one - 1), MinecraftInstance.mc.getThePlayer().getPosZ());

                    } else {

                        if (MinecraftInstance.mc.getThePlayer().getPosY()
                                != (int) MinecraftInstance.mc.getThePlayer().getPosY() + 0.5D) {
                            blockPos =
                                    new WBlockPos(
                                                    MinecraftInstance.mc.getThePlayer().getPosX(),
                                                    MinecraftInstance.mc.getThePlayer().getPosY(),
                                                    MinecraftInstance.mc.getThePlayer().getPosZ()).down();
                        } else {
                            blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer());
                        }
                    }
                }
            } else {

                blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer().getPosX(), (double)(this.one - 1), MinecraftInstance.mc.getThePlayer().getPosZ());
            }
        } else {

            if (MinecraftInstance.mc.getThePlayer().getPosY()
                    != (int) MinecraftInstance.mc.getThePlayer().getPosY() + 0.5D) {
                blockPos =
                        new WBlockPos(
                                        MinecraftInstance.mc.getThePlayer().getPosX(),
                                        MinecraftInstance.mc.getThePlayer().getPosY() - 0.6D,
                                        MinecraftInstance.mc.getThePlayer().getPosZ()).down();
            } else {
                double posX = MinecraftInstance.mc.getThePlayer().getPosX();
                double posY = MinecraftInstance.mc.getThePlayer().getPosY();
                long longValue = -32425917317067572L;

                longValue >>>= 2049;

                blockPos = new WBlockPos(posX, posY - Double.longBitsToDouble(longValue >>> 23745), MinecraftInstance.mc.getThePlayer().getPosZ());
            }
        }
        WBlockPos blockPos2 = blockPos;
        if (!flag) {
            if (!BlockUtils.and(blockPos2)) {
                return;
            }

            if (this.the(blockPos2, !this.people)) {
                return;
            }
        }
        if (!flag) {
            if ((Boolean) this.searchValue.get()) {
                for (int x2 = byteValue; x2 <= 1; x2++) {
                    for (int z = byteValue; z <= 1; z++) {
                        if (this.the(blockPos2.add(x2, 0, z), !this.people)) {
                            return;
                        }
                    }
                }
            }
        } else {
            int intValue = 0;

            for (; (intValue < ((Integer) this.expandLengthValue.get()).intValue()); intValue++) {
                if (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.WEST))) {
                    x = (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.EAST))) ? 0 : intValue;
                } else {
                    x = -intValue;
                }

                int z2 =
                        !MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.NORTH))
                                ? (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.SOUTH))
                                        ? 0
                                        : intValue)
                                : -intValue;
                byte y2 = 0;

                if (this.the(blockPos2.add(x, y2, z2), false)) {
                    return;
                }
            }
        }
        return;
    }

    private void to() {
        IItemStack iItemStack;

        int intValue;
        int intValue2;
        intValue2 = 36;
        if (this.up == null) {
            if (((Boolean) ((Value) this.placeableDelayValue).get()).booleanValue()) {
                this.when.the();
            }
            return;
        }
        if (!this.when.the(this.them)) return;
        if (((Boolean) ((Value) this.sameYValue).get()).booleanValue()) {
            WVec3 wVec3 = this.up.getVec3();
            if (this.one - 1 != (int) wVec3.getYCoord()) {
                return;
            }
        }
        iItemStack = MinecraftInstance.mc.getThePlayer().getHeldItem();
        if (!(iItemStack != null
                && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem())
                && !MinecraftInstance.classProvider.isBlockBush(iItemStack.getItem().asItemBlock().getBlock())
                && MinecraftInstance.mc.getThePlayer().getHeldItem().getStackSize() > 0)) {
            if (((String) ((Value) this.autoBlockValue).get()).equalsIgnoreCase("Off")) {
                return;
            }
            intValue = InventoryUtils.be();
            if (intValue == -1) {
                return;
            }
            if (((String) ((Value) this.autoBlockValue).get()).equalsIgnoreCase("Pick")) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - intValue2));
            }
            MinecraftInstance.mc.getPlayerController().updateController();
            if (!((String) ((Value) this.autoBlockValue).get()).equalsIgnoreCase("Spoof")) {
                if (!((String) ((Value) this.autoBlockValue).get()).equalsIgnoreCase("Switch")) {
                    MinecraftInstance.mc.getThePlayer().getInventory().setCurrentItem(intValue - intValue2);
                    MinecraftInstance.mc.getPlayerController().updateController();

                } else {
                    MinecraftInstance.mc.getThePlayer().getInventory().setCurrentItem(intValue - intValue2);
                    MinecraftInstance.mc.getPlayerController().updateController();
                }
            } else {
                if (intValue - intValue2 != this.so) {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - intValue2));
                }
            }
            iItemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getStack();
        }

        PlaceInfo placeInfo = this.up;

        PlaceInfo placeInfo2 = this.up;

        PlaceInfo placeInfo3 = this.up;
        if (MinecraftInstance.mc.getPlayerController().onPlayerRightClick(
                        MinecraftInstance.mc.getThePlayer(),
                        MinecraftInstance.mc.getTheWorld(),
                        iItemStack,
                        placeInfo.getBlockPos(),
                        placeInfo2.getEnumFacing(),
                        placeInfo3.getVec3())) {
            this.when.the();

            Integer intValue3 = (Integer) ((Value) this.and).get();

            Integer intValue4 = (Integer) ((Value) this.be).get();

            this.them = DualClockTimer.the(((Number) intValue3).intValue(), ((Number) intValue4).intValue());
            if (MinecraftInstance.mc.getThePlayer().getOnGround()) {
                float floatValue = ((Number)((Float)((Value) this.speedModifierValue).get())).floatValue();
                MinecraftInstance.mc.getThePlayer().setMotionX(MinecraftInstance.mc.getThePlayer().getMotionX() * (double) floatValue);
                MinecraftInstance.mc.getThePlayer().setMotionZ(MinecraftInstance.mc.getThePlayer().getMotionZ() * (double) floatValue);
            }

            if (!((Boolean) ((Value) this.swingValue).get()).booleanValue()) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
            } else {
                MinecraftInstance.mc.getThePlayer().swingItem();
            }
        }
        Object value = null;

        this.up = (PlaceInfo) value;
    }

    @Override
    public void onDisable() {
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindSneak())) {
            MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(false);

            if (this.me) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketEntityAction(MinecraftInstance.mc.getThePlayer(), ICPacketEntityAction.WAction.STOP_SNEAKING));
            }
        }
        if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindRight())) {
            MinecraftInstance.mc.getGameSettings().getKeyBindRight().setPressed(false);
        }
        if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindLeft())) {
            MinecraftInstance.mc.getGameSettings().getKeyBindLeft().setPressed(false);
        }

        if (((Boolean) ((Value) this.autoTimerValue).get()).booleanValue()) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<Timer> type = Timer.class;

            ((Module) ((Timer) he2.getModuleManager().requireModule(type))).setState(false);
        }
        Object value = null;

        this.time = (Rotation) value;
        Object value2 = null;

        this.there = (Rotation) value2;

        this.year = false;
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);

        this.people = false;

        if (this.so != MinecraftInstance.mc.getThePlayer().getInventory().getCurrentItem()) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketHeldItemChange(MinecraftInstance.mc.getThePlayer().getInventory().getCurrentItem()));
        }
    }

    @EventTarget
    public void onMove(MoveEvent moveEvent) {
        if (!((Boolean) ((Value) this.safeWalkValue).get()).booleanValue()) {
            return;
        }

        if (this.people) return;

        if (!((Boolean) ((Value) this.airSafeValue).get()).booleanValue()
                && !MinecraftInstance.mc.getThePlayer().getOnGround()) {
            return;
        }

        moveEvent.setSafeWalk(true);
    }

    @EventTarget
    public void onRender2D(Render2DEvent render2DEvent) {
        int intValue;

        intValue = 2;

        if (((Boolean) ((Value) this.counterValue).get()).booleanValue()) {
            this.get = (float) (System.currentTimeMillis() - this.who) / 100.0F;

            if (this.get >= 1.0f) {
                this.get = 1.0f;
            }
            ScaledResolution scaledResolution = new ScaledResolution(MinecraftInstance.mc2);

            String text = "" + this.have() + " blocks";
            int stringWidth = FontCatalog.by.getStringWidth(text);
            int intValue2 = this.have();

            FontCatalog.the.getStringWidth("" + intValue2 + "");

            GlStateManager.func_179109_b(0.0f, -14.0F - this.get * 4.0F, 0.0f);
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);

            GL11.glColor4f(0.15F, 0.15F, 0.15F, this.get);
            GL11.glBegin(6);
            GL11.glVertex2d(scaledResolution.func_78326_a() / intValue - 3, scaledResolution.func_78328_b() - 60);
            GL11.glVertex2d(scaledResolution.func_78326_a() / intValue, scaledResolution.func_78328_b() - 57);
            GL11.glVertex2d(scaledResolution.func_78326_a() / intValue + 3, scaledResolution.func_78328_b() - 60);
            GL11.glEnd();
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDisable(2848);

            Color color = new Color(0.15F, 0.15F, 0.15F, this.get);
            RenderUtilities.of(
                    scaledResolution.func_78326_a() / intValue - stringWidth / intValue - 4,
                    scaledResolution.func_78328_b() - 60,
                    scaledResolution.func_78326_a() / intValue + stringWidth / intValue + 4,
                    scaledResolution.func_78328_b() - 74,
                    2.0f,
                    color.getRGB());
            GlStateManager.func_179117_G();

            Color color2 = new Color(1.0f, 1.0f, 1.0f, 0.8F * this.get);
            FontCatalog.t.drawCenteredString(text, (float)(scaledResolution.func_78326_a() / intValue) + 0.1F, scaledResolution.func_78328_b() - 70, color2.getRGB(), false);

            GlStateManager.func_179109_b(0.0f, 14.0F + this.get * 4.0F, 0.0f);
        }
    }

    @EventTarget
    public void onRender3D(Render3DEvent render3DEvent) {
        if ((Boolean) this.markValue.get()) {
            int intValue = 0;

            while (true) {

                String text = (String) this.the.get();
                int intValue2;
                if (!text.equalsIgnoreCase("Expand")) {

                    intValue2 = 2;
                } else {
                    intValue2 = ((Integer) this.expandLengthValue.get()).intValue() + 1;
                }

                if (intValue >= intValue2) {
                    break;
                }

                WBlockPos blockPos =
                        new WBlockPos(
                                MinecraftInstance.mc.getThePlayer().getPosX()
                                        + (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.WEST))
                                                ? (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(
                                                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.EAST))
                                                        ? 0
                                                        : intValue)
                                                : -intValue),
                                MinecraftInstance.mc.getThePlayer().getPosY()
                                        - (MinecraftInstance.mc.getThePlayer().getPosY()
                                                        != (int)
                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                + 0.5D
                                                ? 1.0
                                                : 0.0)
                                        - (!this.people ? 0.0 : 1.0),
                                MinecraftInstance.mc.getThePlayer().getPosZ()
                                        + (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.NORTH))
                                                ? (MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(
                                                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.SOUTH))
                                                        ? intValue
                                                        : 0)
                                                : -intValue));
                PlaceInfo placeInfo = PlaceInfo.the(blockPos);

                if (BlockUtils.and(blockPos) && placeInfo != null) {
                    RenderUtilities.the(blockPos, new Color(68, 117, 255, 100), false);
                    break;
                }

                intValue++;
            }
        }
    }

    public static float[] the(BlockPos blockPos, EnumFacing enumFacing) {
        double d = (double) blockPos.func_177958_n() + 0.5D - MinecraftInstance.mc2.field_71439_g.field_70165_t + (double) enumFacing.func_82601_c() / 2.0D;
        double doubleValue = (double) blockPos.func_177952_p() + 0.5D - MinecraftInstance.mc2.field_71439_g.field_70161_v + (double) enumFacing.func_82599_e() / 2.0D;
        double doubleValue2 = (double) blockPos.func_177956_o() + 0.5D;
        double doubleValue3 = MinecraftInstance.mc2.field_71439_g.field_70163_u + (double) MinecraftInstance.mc2.field_71439_g.func_70047_e() - doubleValue2;
        double doubleValue4 = Math.sqrt(d * d + doubleValue * doubleValue);
        float f = (float) (Math.atan2(doubleValue, d) * 180.0D / 3.141592653589793D) - 82.0F;
        float floatValue = (float)(Math.atan2(doubleValue3, doubleValue4) * 180.0D / 3.141592653589793D);
        if (f < 0.0f) {
            f += 360.0F;
        }
        return new float[] {f, floatValue};
    }

    private boolean the(WBlockPos wBlockPos, boolean flag) {
        String rotationMode;

        byte byteValue = 2;

        if (!BlockUtils.and(wBlockPos)) {
            return false;
        }

        boolean flag2;
        boolean flag3;
        boolean flag4;

        rotationMode = (String) this.rotationModeValue.get();
        flag2 = rotationMode.equalsIgnoreCase("Basic");
        rotationMode = (String) this.rotationModeValue.get();
        flag3 = rotationMode.equalsIgnoreCase("Static");
        if (!flag3) {
            rotationMode = (String) this.rotationModeValue.get();
            if (!rotationMode.equalsIgnoreCase("StaticPitch")) {
                flag4 = false;

            } else {
                flag4 = true;
            }
        } else {
            flag4 = true;
        }

        boolean flag5;
        boolean flag6;

        flag5 = flag4;
        if (!flag3) {
            rotationMode = (String) this.rotationModeValue.get();
            if (!rotationMode.equalsIgnoreCase("StaticYaw")) {
                flag6 = false;

            } else {
                flag6 = true;
            }
        } else {
            flag6 = true;
        }

        boolean flag7 = flag6;

        float floatValue = ((Float) this.but.get()).floatValue();

        float floatValue2 = ((Float) this.staticYawOffsetValue.get()).floatValue();

        double doubleValue = ((Float) this.xzRangeValue.get()).floatValue();
        double doubleValue2 = this.the(doubleValue);

        double doubleValue3 = ((Float) this.yRangeValue.get()).floatValue();
        double doubleValue4 = this.the(doubleValue3);
        double x = 0.0;
        double y = 0.0;
        double z = 0.0;
        WVec3 wVec3 =
                new WVec3(
                        MinecraftInstance.mc.getThePlayer().getPosX(),
                        MinecraftInstance.mc.getThePlayer().getEntityBoundingBox().getMinY()
                                + MinecraftInstance.mc.getThePlayer().getEyeHeight(),
                        MinecraftInstance.mc.getThePlayer().getPosZ());
        PlaceRotation placeRotation = null;

        for (EnumFacingType enumFacingType : EnumFacingType.values()) {
            IEnumFacing enumFacing = MinecraftInstance.classProvider.getEnumFacing(enumFacingType);
            WBlockPos blockPos = wBlockPos.offset(enumFacing);
            if (BlockUtils.a(blockPos)) {
                WVec3 vec = new WVec3(enumFacing.getDirectionVec());

                for (double x2 = 0.5D - doubleValue / 2.0D;
                        x2 <= 0.5D + doubleValue / 2.0D;
                        x2 += doubleValue2) {
                    for (double y2 = 0.5D - doubleValue3 / 2.0D;
                            y2 <= 0.5D + doubleValue3 / 2.0D;
                            y2 += doubleValue4) {
                        for (double z2 = 0.5D - doubleValue / 2.0D;
                                z2 <= 0.5D + doubleValue / 2.0D;
                                z2 += doubleValue2) {
                            WVec3 vec2 = new WVec3(wBlockPos).addVector(x2, y2, z2);
                            double doubleValue5 = wVec3.squareDistanceTo(vec2);

                            WVec3 vec3 = vec2.add(new WVec3(vec.getXCoord() * 0.5D, vec.getYCoord() * 0.5D, vec.getZCoord() * 0.5D));
                            if (flag) {
                                if (wVec3.squareDistanceTo(vec3) > 18.0D) {
                                    continue;
                                }

                                if (doubleValue5 > wVec3.squareDistanceTo(vec2.add(vec))) {
                                    continue;
                                }

                                if (MinecraftInstance.mc.getTheWorld().rayTraceBlocks(wVec3, vec3, false, true, false)
                                        != null) {
                                    continue;
                                }
                            }

                            int intValue = 0;

                            for (; (intValue < (!flag7 ? 1 : byteValue)); intValue++) {
                                double doubleValue6 = flag7 && intValue == 0 ? 0.0 : vec3.getXCoord() - wVec3.getXCoord();
                                double doubleValue7 = vec3.getYCoord() - wVec3.getYCoord();
                                double doubleValue8 = flag7 && intValue == 1 ? 0.0 : vec3.getZCoord() - wVec3.getZCoord();
                                double doubleValue9 = Math.sqrt(doubleValue6 * doubleValue6 + doubleValue8 * doubleValue8);
                                float[] floatValueArray = the(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()), EnumFacingImplKt.unwrap(enumFacing));
                                float floatValue3;
                                if (!flag5) {
                                    if (!flag2) {
                                        floatValue3 = WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(doubleValue7, doubleValue9))));
                                    } else {
                                        floatValue3 = floatValueArray[1];
                                    }
                                } else {
                                    floatValue3 = floatValue;
                                }

                                float floatValue4;

                                double doubleValue10 = Math.toDegrees(Math.atan2(doubleValue8, doubleValue6));
                                if (!flag7) {
                                    if (!flag2) {
                                        floatValue4 = WMathHelper.wrapAngleTo180_float((float) doubleValue10 - 90.0F);
                                    } else {
                                        floatValue4 = floatValueArray[0];
                                    }
                                } else {
                                    floatValue4 = WMathHelper.wrapAngleTo180_float((float) doubleValue10 - 90.0F + floatValue2);
                                }

                                Rotation rotation = new Rotation(floatValue4, floatValue3);
                                WVec3 wVec32 = RotationUtils.be(rotation);
                                double x3 = wVec32.getXCoord() * 4.0D;
                                double z3 = wVec32.getZCoord() * 4.0D;

                                WVec3 wVec33 = wVec3.addVector(x3, wVec32.getYCoord() * 4.0D, z3);
                                IMovingObjectPosition movingObjectPosition = MinecraftInstance.mc.getTheWorld().rayTraceBlocks(wVec3, wVec33, false, false, true);
                                if (movingObjectPosition.getTypeOfHit() == WMovingObjectType.BLOCK
                                        && movingObjectPosition.getBlockPos().equals(blockPos)) {
                                    if (placeRotation == null
                                            || RotationUtils.the(rotation)
                                                    < RotationUtils.the(placeRotation.be())) {
                                        placeRotation = new PlaceRotation(new PlaceInfo(blockPos, enumFacing.getOpposite(), vec3), rotation);
                                    }

                                    x = x2;
                                    y = y2;
                                    z = z2;
                                }
                            }
                        }
                    }
                }
            }
        }

        if (placeRotation != null && this.be()) {
            rotationMode = (String) this.rotationModeValue.get();

            if (!rotationMode.equalsIgnoreCase("Off")) {
                if (!(((Float) this.t.get()).floatValue() < 180.0F)) {
                    this.time = placeRotation.be();

                    this.the(this.time, ((Integer) this.keepRotationLengthValue.get()).intValue());

                    this.year = true;
                } else {

                    this.there =
                            RotationUtils.the(
                                    RotationUtils.be,
                                    placeRotation.be(),
                                    (float)
                                            (Math.random()
                                                            * (((Float) this.n.get()).floatValue()
                                                                    - ((Float) this.t.get()).floatValue())
                                                    + ((Float) this.t.get()).floatValue()));

                    this.the(this.there, ((Integer) this.keepRotationLengthValue.get()).intValue());

                    this.time = this.there;

                    this.year = false;

                    for (EnumFacingType enumFacingType2 : EnumFacingType.values()) {
                        IEnumFacing enumFacing2 = MinecraftInstance.classProvider.getEnumFacing(enumFacingType2);
                        WBlockPos blockPos2 = wBlockPos.offset(enumFacing2);
                        if (BlockUtils.a(blockPos2)) {
                            WVec3 vec4 = new WVec3(enumFacing2.getDirectionVec());

                            WVec3 vec5 = new WVec3(wBlockPos).addVector(x, y, z);
                            double doubleValue11 = wVec3.squareDistanceTo(vec5);

                            WVec3 vec6 = vec5.add(new WVec3(vec4.getXCoord() * 0.5D, vec4.getYCoord() * 0.5D, vec4.getZCoord() * 0.5D));
                            if (flag) {
                                if (wVec3.squareDistanceTo(vec6) > 18.0D) {
                                    continue;
                                }

                                if (doubleValue11 > wVec3.squareDistanceTo(vec5.add(vec4))) {
                                    continue;
                                }

                                if (MinecraftInstance.mc.getTheWorld().rayTraceBlocks(wVec3, vec6, false, true, false)
                                        != null) {
                                    continue;
                                }
                            }

                            WVec3 wVec34 = RotationUtils.be(this.there);
                            double x4 = wVec34.getXCoord() * 4.0D;
                            double z4 = wVec34.getZCoord() * 4.0D;

                            WVec3 wVec35 = wVec3.addVector(x4, wVec34.getYCoord() * 4.0D, z4);
                            IMovingObjectPosition movingObjectPosition2 = MinecraftInstance.mc.getTheWorld().rayTraceBlocks(wVec3, wVec35, false, false, true);
                            if (movingObjectPosition2.getTypeOfHit() == WMovingObjectType.BLOCK
                                    && movingObjectPosition2.getBlockPos().equals(blockPos2)) {
                                this.year = true;
                                break;
                            }
                        }
                    }
                }
            }

            this.up = placeRotation.the();
            return true;
        }

        return false;
    }

    private double the(double d) {
        double doubleValue = ((Number) ((Integer) ((Value) this.not).get())).intValue();
        doubleValue += doubleValue % 2.0D;
        if (!(d / doubleValue < 0.01D)) {
            return d / doubleValue;
        }
        return 0.01D;
    }

    private int have() {
        int intValue = 0;

        for (int intValue2 = 36; intValue2 < 45; intValue2++) {
            IItemStack itemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue2).getStack();
            if (itemStack != null) {
                if (!MinecraftInstance.classProvider.isItemBlock(itemStack.getItem())) {
                    continue;
                }

                IBlock block = itemStack.getItem().asItemBlock().getBlock();
                IItemStack itemStack2 = MinecraftInstance.mc.getThePlayer().getHeldItem();
                if (itemStack2 == null || !itemStack2.equals(itemStack)) {
                    if (InventoryUtils.be.contains(block)) {
                        continue;
                    }

                    if (MinecraftInstance.classProvider.isBlockBush(block)) {
                        continue;
                    }
                }

                intValue += itemStack.getStackSize();
            }
        }

        return intValue;
    }

    @Override
    public String getTag() {
        return (String) ((Value) this.the).get();
    }

    public void and() {
        int intValue;
        int intValue2;
        int intValue3;
        int intValue4;
        IItemStack iItemStack;
        int intValue5;
        intValue3 = 36;
        if (this.have() == 0) {
            return;
        }
        if (!(((Boolean) ((Value) this.pickerValue).get()).booleanValue())) {

            if (!this.I()) {
                return;
            }
            iItemStack = MinecraftInstance.functions.getItemById(261).getDefaultInstance();
            intValue4 = 9;

            while (intValue4 < intValue3) {
                if (MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue4).getHasStack()) {
                    IItem iItem2 = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue4).getStack().getItem();
                    int intValue8 = 0;
                    if (iItem2 instanceof IItemBlock) {
                        for (int i3 = intValue3; i3 < 45; i3 -= 48) {
                            if (!MinecraftInstance.functions.canAddItemToSlot(MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(i3), iItemStack, true)) {
                                i3 += 49;
                                continue;
                            }

                            this.the(intValue4, i3 - intValue3);
                            intValue8++;
                            break;
                        }
                        if (intValue8 != 0) {
                            return;
                        }

                        this.the(intValue4, 7);
                        return;
                    }
                }
                intValue4++;
            }
            return;

        } else {
            int intValue6 = this.a();
            int intValue7 = this.of();
            if (this.of() <= 0) {
                intValue5 = this.a();
            } else {
                intValue5 = this.of();
            }
            intValue2 = intValue5;
            intValue = 42;
            if (intValue7 > 0
                    && intValue6 > 0
                    && MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue6).getHasStack()
                    && MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue7).getHasStack()
                    && MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue7).getStack().getStackSize()
                            < MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue6).getStack().getStackSize()) {
                intValue2 = intValue6;
            }
            if ((this.it())) {

                for (int i4 = intValue3; i4 < 45; ++i4) {
                    IItem iItem3;

                    if (!MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(i4).getHasStack()) {
                        continue;
                    }
                    if (!((iItem3 =
                                    MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(i4).getStack().getItem())
                            instanceof IItemBlock)) {
                        continue;
                    }
                    intValue = i4;
                    break;
                }

            } else {
                for (int i2 = intValue3; i2 < 45; i2 += 11) {
                    if ((MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(i2).getHasStack())) {
                        i2 -= 10;
                        continue;
                    } else {
                        intValue = i2;
                        if (MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getSlotNumber()
                                == intValue2) {
                            return;
                        }
                        this.the(intValue2, intValue - intValue3);
                        MinecraftInstance.mc.getPlayerController().updateController();
                        return;
                    }
                }
            }
            if (MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getSlotNumber()
                    == intValue2) {
                return;
            }
            this.the(intValue2, intValue - intValue3);
            MinecraftInstance.mc.getPlayerController().updateController();
            return;
        }
    }

    private boolean it() {
        int intValue = 36;
        while (intValue < 45) {
            try {
                IItemStack iItemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getStack();
                if (iItemStack != null
                        && iItemStack.getItem() != null
                        && iItemStack.getItem() instanceof IItemBlock) {
                    return true;
                }
                intValue++;
                continue;
            } catch (Exception exception) {
                continue;
            }
        }
        return false;
    }

    public int of() {
        int intValue;

        int intValue2 = -1;
        int stackSize = 0;
        intValue = this.have();
        if (intValue != 0 && intValue != 0) {
            int intValue3 = 36;

            while (true) {
                if (intValue3 >= 45) {
                    return intValue2;
                }

                if (MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue3).getHasStack()) {
                    IItem item = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue3).getStack().getItem();
                    IItemStack itemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue3).getStack();
                    if (item instanceof IItemBlock && itemStack.getStackSize() > stackSize) {
                        stackSize = itemStack.getStackSize();
                        intValue2 = intValue3;
                    }
                }

                intValue3++;
            }
        }

        return -1;
    }

    protected void the(int intValue, int intValue2) {
        MinecraftInstance.mc.getPlayerController().windowClick(
                        MinecraftInstance.mc.getThePlayer().getInventoryContainer().getWindowId(),
                        intValue,
                        intValue2,
                        2,
                        MinecraftInstance.mc.getThePlayer());
    }

    private boolean I() {
        int intValue = 36;

        while (true) {
            if (intValue >= 45) {
                return true;
            }

            if (MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getHasStack()) {
                IItem item = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getStack().getItem();
                if (item instanceof IItemBlock) {
                    return false;
                }
            }

            intValue++;
        }
    }

    public int a() {
        int intValue = -1;
        int stackSize = 0;
        if (this.have() == 0) {
            return -1;
        }
        int intValue2 = 9;
        for (; (intValue2 < 36); intValue2++) {
            if (MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue2).getHasStack()) {
                IItem iItem = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue2).getStack().getItem();
                IItemStack iItemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue2).getStack();
                if (iItem instanceof IItemBlock && iItemStack.getStackSize() > stackSize) {
                    stackSize = iItemStack.getStackSize();
                    intValue = intValue2;
                }
            }
        }
        return intValue;
    }

    public static ListValue the(Scaffold scaffold) {
        return scaffold.sprintModeValue;
    }

    public static ListValue be(Scaffold scaffold) {
        return scaffold.placeConditionValue;
    }

    public static IntegerValue and(Scaffold scaffold) {
        return scaffold.and;
    }

    public static IntegerValue of(Scaffold scaffold) {
        return scaffold.be;
    }

    public static FloatValue a(Scaffold scaffold) {
        return scaffold.t;
    }

    public static FloatValue in(Scaffold scaffold) {
        return scaffold.n;
    }
}
