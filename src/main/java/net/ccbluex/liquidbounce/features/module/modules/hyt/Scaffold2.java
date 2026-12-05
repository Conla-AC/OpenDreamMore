package net.ccbluex.liquidbounce.features.module.modules.hyt;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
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
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.features.module.modules.world.Timer;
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
import org.lwjgl.opengl.GL11;

@ModuleInfo(name = "ScaffoldTwo", description = "修复版", category = ModuleCategory.HYT, keyBind = 34)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public class Scaffold2 extends Module {
    public final ListValue the;
    private final IntegerValue and;
    private final IntegerValue of;
    private final BoolValue placeableDelayValue;
    private final ListValue autoBlockValue;
    public final BoolValue sprintValue;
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
    private final FloatValue staticPitchOffsetValue;
    private final FloatValue staticYawOffsetValue;
    private final FloatValue xzRangeValue;
    private final FloatValue his;
    private final IntegerValue from;
    private final FloatValue not;
    private final FloatValue n;
    private final BoolValue zitterValue;
    private final ListValue zitterModeValue;
    private final FloatValue zitterSpeedValue;
    private final FloatValue or;
    private final FloatValue as;
    private final FloatValue speedModifierValue;
    private final BoolValue go;
    private final FloatValue their;
    private long can;
    private float who;
    private final BoolValue sameYValue;
    private final BoolValue smartSpeedValue;
    private final BoolValue autoJumpValue;
    private final BoolValue safeWalkValue;
    private final BoolValue airSafeValue;
    private final BoolValue counterValue;
    private final BoolValue markValue;
    private final BoolValue autoTimerValue;
    private PlaceInfo know;
    private int will;
    private Rotation up;
    private Rotation one;
    private boolean time;
    private int there;
    private boolean year;
    private final Stopwatch so;
    private final Stopwatch think;
    private long when;
    private int which;
    private boolean them;
    private boolean some;

    public Scaffold2() {
        String[] stringArray = new String[] {"Normal", "Rewinside", "Expand"};

        this.the = new ListValue("Mode", stringArray, "Normal");
        this.and = new Scaffold2$MaxDelayValue(this, "MaxDelay", 0, 0, 1000);
        this.of = new Scaffold2$MinDelayValue(this, "MinDelay", 0, 0, 1000);
        this.placeableDelayValue = new BoolValue("PlaceableDelay", false);
        String[] stringArray2 = new String[] {"Off", "Spoof", "Pick", "Switch"};

        this.autoBlockValue = new ListValue("AutoBlock", stringArray2, "Spoof");
        this.sprintValue = new BoolValue("Sprint", true);
        this.swingValue = new BoolValue("Swing", true);
        this.searchValue = new BoolValue("Search", true);
        this.downValue = new BoolValue("Down", true);
        this.pickerValue = new BoolValue("Picker", false);
        String[] stringArray3 = new String[] {"Pre", "Post"};

        this.placeTimingValue = new ListValue("PlaceTiming", stringArray3, "Post");
        String[] stringArray4 = new String[] {"Normal", "EdgeDistance", "Silent", "Off"};

        this.eagleValue = new ListValue("Eagle", stringArray4, "Off");
        this.blocksToEagleValue = new IntegerValue("BlocksToEagle", 0, 0, 10);
        this.eagleEdgeDistanceValue = new FloatValue("EagleEdgeDistance", 0.2F, 0.0f, 0.5F);
        this.expandLengthValue = new IntegerValue("ExpandLength", 5, 1, 6);
        this.rotationStrafeValue = new BoolValue("RotationStrafe", false);
        String[] stringArray5 = new String[] {"Normal", "Static", "StaticPitch", "StaticYaw", "Off"};

        this.rotationModeValue = new ListValue("RotationMode", stringArray5, "Normal");
        this.silentRotationValue = new BoolValue("SilentRotation", true);
        this.keepRotationValue = new BoolValue("KeepRotation", false);
        this.keepRotationLengthValue = new IntegerValue("KeepRotationLength", 0, 0, 20);
        this.staticPitchOffsetValue = new FloatValue("StaticPitchOffset", 86.0F, 70.0F, 90.0F);
        this.staticYawOffsetValue = new FloatValue("StaticYawOffset", 0.0f, 0.0f, 90.0F);
        this.xzRangeValue = new FloatValue("xzRange", 0.8F, 0.1F, 1.0f);
        this.his = new FloatValue("yRange", 0.8F, 0.1F, 1.0f);
        this.from = new Scaffold2$SearchAccuracyValue(this, "SearchAccuracy", 8, 1, 24);
        this.not = new Scaffold2$MaxTurnSpeedValue(this, "MaxTurnSpeed", 180.0F, 1.0f, 180.0F);
        this.n = new Scaffold2$MinTurnSpeedValue(this, "MinTurnSpeed", 180.0F, 1.0f, 180.0F);
        this.zitterValue = new BoolValue("Zitter", false);
        String[] stringArray6 = new String[] {"Teleport", "Smooth"};

        this.zitterModeValue = new ListValue("ZitterMode", stringArray6, "Teleport");
        this.zitterSpeedValue = new FloatValue("ZitterSpeed", 0.13F, 0.1F, 0.3F);
        this.or = new FloatValue("ZitterStrength", 0.072F, 0.05F, 0.2F);
        this.as = new FloatValue("Timer", 1.0f, 0.1F, 10.0F);
        this.speedModifierValue = new FloatValue("SpeedModifier", 1.0f, 0.0f, 2.0f);
        this.go = new Scaffold2$SlowValue(this, "Slow", false);
        this.their = new FloatValue("SlowSpeed", 0.6F, 0.2F, 0.8F);
        this.can = 0L;
        this.who = 0.0f;
        this.sameYValue = new BoolValue("SameY", false);
        this.smartSpeedValue = new BoolValue("SmartSpeed", false);
        this.autoJumpValue = new BoolValue("AutoJump", false);
        this.safeWalkValue = new BoolValue("SafeWalk", true);
        this.airSafeValue = new BoolValue("AirSafe", false);
        this.counterValue = new BoolValue("Counter", true);
        this.markValue = new BoolValue("Mark", false);
        this.autoTimerValue = new BoolValue("AutoTimer", false);
        this.time = false;
        this.so = new Stopwatch();
        this.think = new Stopwatch();
        this.which = 0;
        this.some = false;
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

        this.who = 0.0f;

        this.will = (int) MinecraftInstance.mc.getThePlayer().getPosY();
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        byte byteValue = 4;
        int which;
        if (this.in() == 0) {
            this.toggle();
        }
        boolean flag;
        this.the();
        MinecraftInstance.mc.getTimer().setTimerSpeed(((Float) this.as.get()).floatValue());
        if ((Boolean) this.downValue.get()
                && !(Boolean) this.sameYValue.get()
                && MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()
                && this.in() > 1) {
            flag = true;
        } else {
            flag = false;
        }
        this.some = flag;
        if (this.some) {
            MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(false);
        }
        if ((Boolean) this.go.get()) {
            MinecraftInstance.mc.getThePlayer().setMotionX(MinecraftInstance.mc.getThePlayer().getMotionX() * ((Float) this.their.get()).floatValue());

            MinecraftInstance.mc.getThePlayer().setMotionZ(MinecraftInstance.mc.getThePlayer().getMotionZ() * ((Float) this.their.get()).floatValue());
        }
        if ((Boolean) this.sprintValue.get()) {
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
        if ((MinecraftInstance.mc.getThePlayer().getOnGround())) {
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

                if (this.think.the(100L)) {
                    this.year = !this.year;

                    this.think.the();
                }

                if (!this.year) {
                    MinecraftInstance.mc.getGameSettings().getKeyBindRight().setPressed(false);
                    MinecraftInstance.mc.getGameSettings().getKeyBindLeft().setPressed(true);
                } else {
                    MinecraftInstance.mc.getGameSettings().getKeyBindRight().setPressed(true);
                    MinecraftInstance.mc.getGameSettings().getKeyBindLeft().setPressed(false);
                }
            }
            if ((!(((String) this.eagleValue.get()).equalsIgnoreCase("Off"))) && (!(this.some))) {
                double doubleValue = 0.5D;
                if ((((String) this.eagleValue.get()).equalsIgnoreCase("EdgeDistance"))
                        && (!(this.some))) {
                    int intValue = 0;
                    for (; (intValue < byteValue); intValue++) {
                        switch (intValue) {
                            case 2:
                                {
                                    {
                                        double doubleValue10;
                                        int intValue4 =
                                                (doubleValue10 =
                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                - ((int)
                                                                                                MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                        + 0.5D))
                                                                == 0.0
                                                        ? 0
                                                        : (doubleValue10 < 0.0 ? -1 : 1);
                                        WBlockPos blockPos3 =
                                                new WBlockPos(
                                                        MinecraftInstance.mc.getThePlayer().getPosX(),
                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                - ((intValue4 != 0) ? 1.0 : 0.0),
                                                        MinecraftInstance.mc.getThePlayer().getPosZ()
                                                                - 1.0);
                                        PlaceInfo placeInfo3 = PlaceInfo.the(blockPos3);
                                        if (BlockUtils.and(blockPos3) && placeInfo3 != null) {
                                            double doubleValue11 = MinecraftInstance.mc.getThePlayer().getPosZ() - blockPos3.getZ();
                                            double doubleValue12 = doubleValue11 - 0.5D;
                                            if (doubleValue12 < 0.0) {
                                                doubleValue12 *= (-1.0D);
                                            }

                                            doubleValue11 = doubleValue12 - 0.5D;
                                            if (doubleValue11 < doubleValue) {
                                                doubleValue = doubleValue11;
                                            }
                                        }
                                    }
                                    break;
                                }
                            case 3:
                                {
                                    break;
                                }
                            case 0:
                                {
                                    WBlockPos blockPos =
                                            new WBlockPos(
                                                    MinecraftInstance.mc.getThePlayer().getPosX()
                                                            - 1.0,
                                                    MinecraftInstance.mc.getThePlayer().getPosY()
                                                            - (MinecraftInstance.mc.getThePlayer().getPosY()
                                                                            != (int)
                                                                                            MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                    + 0.5D
                                                                    ? 1.0
                                                                    : 0.0),
                                                    MinecraftInstance.mc.getThePlayer().getPosZ());
                                    PlaceInfo placeInfo = PlaceInfo.the(blockPos);
                                    if (BlockUtils.and(blockPos) && placeInfo != null) {
                                        double doubleValue2;

                                        doubleValue2 = MinecraftInstance.mc.getThePlayer().getPosX() - blockPos.getX() - 0.5D;
                                        double doubleValue3;
                                        which = (doubleValue3 = doubleValue2 - 0.0) == 0.0 ? 0 : (doubleValue3 < 0.0 ? -1 : 1);
                                        double doubleValue4;
                                        int intValue2 = (doubleValue4 = doubleValue2 - 0.0) == 0.0 ? 0 : (doubleValue4 < 0.0 ? -1 : 1);
                                        if (!(which >= 0 && intValue2 >= 0)) {
                                            doubleValue2 *= (-1.0D);
                                        }

                                        double doubleValue5 = doubleValue2 - 0.5D;
                                        if (doubleValue5 < doubleValue) {
                                            doubleValue = doubleValue5;
                                        }
                                    }
                                    WBlockPos blockPos2 =
                                            new WBlockPos(
                                                    MinecraftInstance.mc.getThePlayer().getPosX()
                                                            + 1.0,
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
                                        double doubleValue6;

                                        doubleValue6 = MinecraftInstance.mc.getThePlayer().getPosX() - blockPos2.getX() - 0.5D;
                                        double doubleValue7;
                                        which = (doubleValue7 = doubleValue6 - 0.0) == 0.0 ? 0 : (doubleValue7 < 0.0 ? -1 : 1);
                                        double doubleValue8;
                                        int intValue3 = (doubleValue8 = doubleValue6 - 0.0) == 0.0 ? 0 : (doubleValue8 < 0.0 ? -1 : 1);
                                        if (!(which >= 0 && intValue3 >= 0)) {
                                            doubleValue6 *= (-1.0D);
                                        }

                                        double doubleValue9 = doubleValue6 - 0.5D;
                                        if (doubleValue9 < doubleValue) {
                                            doubleValue = doubleValue9;
                                        }
                                    }
                                    {
                                        double doubleValue10;
                                        int intValue4 =
                                                (doubleValue10 =
                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                - ((int)
                                                                                                MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                        + 0.5D))
                                                                == 0.0
                                                        ? 0
                                                        : (doubleValue10 < 0.0 ? -1 : 1);
                                        WBlockPos blockPos3 =
                                                new WBlockPos(
                                                        MinecraftInstance.mc.getThePlayer().getPosX(),
                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                - ((intValue4 != 0) ? 1.0 : 0.0),
                                                        MinecraftInstance.mc.getThePlayer().getPosZ()
                                                                - 1.0);
                                        PlaceInfo placeInfo3 = PlaceInfo.the(blockPos3);
                                        if (BlockUtils.and(blockPos3) && placeInfo3 != null) {
                                            double doubleValue11 = MinecraftInstance.mc.getThePlayer().getPosZ() - blockPos3.getZ();
                                            double doubleValue12 = doubleValue11 - 0.5D;
                                            if (doubleValue12 < 0.0) {
                                                doubleValue12 *= (-1.0D);
                                            }

                                            doubleValue11 = doubleValue12 - 0.5D;
                                            if (doubleValue11 < doubleValue) {
                                                doubleValue = doubleValue11;
                                            }
                                        }
                                    }
                                    break;
                                }
                            case 1:
                                {
                                    WBlockPos blockPos2 =
                                            new WBlockPos(
                                                    MinecraftInstance.mc.getThePlayer().getPosX()
                                                            + 1.0,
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
                                        double doubleValue6;

                                        doubleValue6 = MinecraftInstance.mc.getThePlayer().getPosX() - blockPos2.getX() - 0.5D;
                                        double doubleValue7;
                                        which = (doubleValue7 = doubleValue6 - 0.0) == 0.0 ? 0 : (doubleValue7 < 0.0 ? -1 : 1);
                                        double doubleValue8;
                                        int intValue3 = (doubleValue8 = doubleValue6 - 0.0) == 0.0 ? 0 : (doubleValue8 < 0.0 ? -1 : 1);
                                        if (!(which >= 0 && intValue3 >= 0)) {
                                            doubleValue6 *= (-1.0D);
                                        }

                                        double doubleValue9 = doubleValue6 - 0.5D;
                                        if (doubleValue9 < doubleValue) {
                                            doubleValue = doubleValue9;
                                        }
                                    }
                                    {
                                        double doubleValue10;
                                        int intValue4 =
                                                (doubleValue10 =
                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                - ((int)
                                                                                                MinecraftInstance.mc.getThePlayer().getPosY()
                                                                                        + 0.5D))
                                                                == 0.0
                                                        ? 0
                                                        : (doubleValue10 < 0.0 ? -1 : 1);
                                        WBlockPos blockPos3 =
                                                new WBlockPos(
                                                        MinecraftInstance.mc.getThePlayer().getPosX(),
                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                - ((intValue4 != 0) ? 1.0 : 0.0),
                                                        MinecraftInstance.mc.getThePlayer().getPosZ()
                                                                - 1.0);
                                        PlaceInfo placeInfo3 = PlaceInfo.the(blockPos3);
                                        if (BlockUtils.and(blockPos3) && placeInfo3 != null) {
                                            double doubleValue11 = MinecraftInstance.mc.getThePlayer().getPosZ() - blockPos3.getZ();
                                            double doubleValue12 = doubleValue11 - 0.5D;
                                            if (doubleValue12 < 0.0) {
                                                doubleValue12 *= (-1.0D);
                                            }

                                            doubleValue11 = doubleValue12 - 0.5D;
                                            if (doubleValue11 < doubleValue) {
                                                doubleValue = doubleValue11;
                                            }
                                        }
                                    }
                                    break;
                                }
                            default:
                                {
                                    continue;
                                }
                        }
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
                                        MinecraftInstance.mc.getThePlayer().getPosZ() + 1.0);
                        PlaceInfo placeInfo4 = PlaceInfo.the(blockPos4);
                        if (BlockUtils.and(blockPos4) && placeInfo4 != null) {
                            double doubleValue13 = MinecraftInstance.mc.getThePlayer().getPosZ() - blockPos4.getZ();
                            double doubleValue14 = doubleValue13 - 0.5D;
                            if (doubleValue14 < 0.0) {
                                doubleValue14 *= (-1.0D);
                            }

                            doubleValue13 = doubleValue14 - 0.5D;
                            if (doubleValue13 < doubleValue) {
                                doubleValue = doubleValue13;
                            }
                        }
                    }
                }
                which = this.which;
                if (which < ((Integer) this.blocksToEagleValue.get()).intValue()) {
                    this.which = this.which + 1;
                } else {
                    boolean flag2;

                    if (!MinecraftInstance.mc.getTheWorld().getBlockState(
                                    new WBlockPos(
                                            MinecraftInstance.mc.getThePlayer().getPosX(),
                                            MinecraftInstance.mc.getThePlayer().getPosY() - 1.0,
                                            MinecraftInstance.mc.getThePlayer().getPosZ())).getBlock().equals(MinecraftInstance.classProvider.getBlockEnum(BlockType.AIR))) {
                        if (doubleValue < ((Float) this.eagleEdgeDistanceValue.get()).floatValue()
                                && ((String) this.eagleValue.get()).equalsIgnoreCase("EdgeDistance")) {

                            flag2 = true;

                        } else {
                            flag2 = false;
                        }
                    } else {
                        flag2 = true;
                    }

                    boolean pressed = flag2;

                    if (((String) this.eagleValue.get()).equalsIgnoreCase("Silent") && !this.some) {
                        if (this.them != pressed) {
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                            MinecraftInstance.classProvider.createCPacketEntityAction(
                                                            MinecraftInstance.mc.getThePlayer(),
                                                            !pressed
                                                                    ? WAction.STOP_SNEAKING
                                                                    : WAction.START_SNEAKING));
                        }

                        this.them = pressed;
                    } else {
                        MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(pressed);
                    }

                    byte byteValue2 = 0;
                    this.which = byteValue2;
                }
            }
            if ((Boolean) this.zitterValue.get()
                    && ((String) this.zitterModeValue.get()).equalsIgnoreCase("teleport")) {
                MovementUtils.strafe(((Float) this.zitterSpeedValue.get()).floatValue());
                double doubleValue15 = Math.toRadians(MinecraftInstance.mc.getThePlayer().getRotationYaw() + (this.year ? 90.0D : (-90.0D)));

                MinecraftInstance.mc.getThePlayer().setMotionX(MinecraftInstance.mc.getThePlayer().getMotionX() - Math.sin(doubleValue15) * ((Float) this.or.get()).floatValue());

                MinecraftInstance.mc.getThePlayer().setMotionZ(MinecraftInstance.mc.getThePlayer().getMotionZ() + Math.cos(doubleValue15) * ((Float) this.or.get()).floatValue());

                this.year = !this.year;
            }
        }
        if (!this.some) {
            if (!(Boolean) this.sameYValue.get()) {
                MinecraftInstance.mc.getThePlayer().jump();
            }
        } else {
            this.will = (int) MinecraftInstance.mc.getThePlayer().getPosY() - 1;
        }
        return;
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }

        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isCPacketHeldItemChange(iPacket)) {
            return;
        }

        this.there = iPacket.asCPacketHeldItemChange().getSlotId();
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
                && this.up != null) {
            this.the(this.up);
        }

        if (!(!this.time
                && !((String) ((Value) this.rotationModeValue).get()).equalsIgnoreCase("Off"))) {
            ListValue listValue = this.placeTimingValue;
            String text = eventState.the();
            if (((String) ((Value) listValue).get()).equalsIgnoreCase(text)) {
                this.a();
            }
        }

        if (eventState == EventState.PRE) {
            this.of();
        }

        if (this.know != null) {
            return;
        }

        if (!((Boolean) ((Value) this.placeableDelayValue).get()).booleanValue()) {
            return;
        }

        this.so.the();
    }

    private void of() {

        boolean flag;
        flag =
                MinecraftInstance.mc.getThePlayer().getHeldItem() != null
                        && MinecraftInstance.classProvider.isItemBlock(MinecraftInstance.mc.getThePlayer().getHeldItem().getItem());
        if (!(!((String) ((Value) this.autoBlockValue).get()).equalsIgnoreCase("Off")
                        && InventoryUtils.be() != -1)
                && !flag) {
            return;
        }

        this.the(((String) ((Value) this.the).get()).equalsIgnoreCase("expand"));
    }

    private void the(Rotation rotation, int intValue) {

        if (!(Boolean) ((Value) this.silentRotationValue).get()) {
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

        WBlockPos blockPos;
        if (!(this.some)) {
            Boolean sameY = (Boolean) this.sameYValue.get();
            if (!(sameY)) {
                if (!((Boolean) this.autoJumpValue.get())) {
                    if (!!((((Boolean) this.smartSpeedValue.get())))) {
                        Class<Speed> type = Speed.class;
                        if (((LiquidBounce.moduleManager.requireModule(type).getState())
                                        && (!(MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown())))
                                && (this.will <= MinecraftInstance.mc.getThePlayer().getPosY())) {

                            blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer().getPosX(), (double)(this.will - 1), MinecraftInstance.mc.getThePlayer().getPosZ());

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
                            && (this.will <= MinecraftInstance.mc.getThePlayer().getPosY())) {

                        blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer().getPosX(), (double)(this.will - 1), MinecraftInstance.mc.getThePlayer().getPosZ());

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

                blockPos = new WBlockPos(MinecraftInstance.mc.getThePlayer().getPosX(), (double)(this.will - 1), MinecraftInstance.mc.getThePlayer().getPosZ());
            }
        } else {

            if (MinecraftInstance.mc.getThePlayer().getPosY()
                    == (int) MinecraftInstance.mc.getThePlayer().getPosY() + 0.5D) {
                double posX = MinecraftInstance.mc.getThePlayer().getPosX();
                double posY = MinecraftInstance.mc.getThePlayer().getPosY();

                blockPos =
                        new WBlockPos(posX, posY - Double.longBitsToDouble((-32425913389876712L >>> 31361) - 1963595430L >>> 10177), MinecraftInstance.mc.getThePlayer().getPosZ());
            } else {
                blockPos =
                        new WBlockPos(
                                        MinecraftInstance.mc.getThePlayer().getPosX(),
                                        MinecraftInstance.mc.getThePlayer().getPosY() - 0.6D,
                                        MinecraftInstance.mc.getThePlayer().getPosZ()).down();
            }
        }
        WBlockPos blockPos2 = blockPos;
        if (!flag) {
            if (!BlockUtils.and(blockPos2)) {
                return;
            }

            if (this.the(blockPos2, !this.some)) {
                return;
            }
        }
        if (!flag) {
            if ((Boolean) this.searchValue.get()) {
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        if (this.the(blockPos2.add(x, 0, z), !this.some || !this.some)) {
                            return;
                        }
                    }
                }
            }
        } else {
            int intValue = 0;

            for (; (intValue < ((Integer) this.expandLengthValue.get()).intValue()); intValue++) {
                int x2 =
                        MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.WEST))
                                ? -intValue
                                : (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.EAST))
                                        ? 0
                                        : intValue);

                int z2 =
                        (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.NORTH)))
                                ? (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.SOUTH))
                                        ? 0
                                        : intValue)
                                : -intValue;
                byte y2 = 0;

                if (this.the(blockPos2.add(x2, y2, z2), false)) {
                    return;
                }
            }
        }
        return;
    }

    private void a() {
        byte byteValue = 36;
        if (this.know == null) {
            if ((Boolean) this.placeableDelayValue.get()) {
                this.so.the();
            }
        } else {
            long when = this.when;

            if (this.so.the(when)) {
                if ((Boolean) this.sameYValue.get()
                        && this.will - 1 != (int) this.know.getVec3().getYCoord()) {
                    return;
                }

                int intValue;
                IItemStack itemStack = MinecraftInstance.mc.getThePlayer().getHeldItem();
                if (itemStack == null
                        || !MinecraftInstance.classProvider.isItemBlock(itemStack.getItem())
                        || MinecraftInstance.classProvider.isBlockBush(itemStack.getItem().asItemBlock().getBlock())
                        || MinecraftInstance.mc.getThePlayer().getHeldItem().getStackSize() <= 0) {
                    if (((String) this.autoBlockValue.get()).equalsIgnoreCase("Off")) {
                        return;
                    }

                    intValue = InventoryUtils.be();

                    if (intValue == -1) {
                        return;
                    }

                    if (((String) this.autoBlockValue.get()).equalsIgnoreCase("Pick")) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - byteValue));
                    }

                    MinecraftInstance.mc.getPlayerController().updateController();
                    if (!((String) this.autoBlockValue.get()).equalsIgnoreCase("Spoof")) {
                        if (!((String) this.autoBlockValue.get()).equalsIgnoreCase("Switch")) {
                            MinecraftInstance.mc.getThePlayer().getInventory().setCurrentItem(intValue - byteValue);
                            MinecraftInstance.mc.getPlayerController().updateController();
                        } else {
                            MinecraftInstance.mc.getThePlayer().getInventory().setCurrentItem(intValue - byteValue);
                            MinecraftInstance.mc.getPlayerController().updateController();
                        }
                    } else {
                        if (intValue - byteValue != this.there) {
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - byteValue));
                        }
                    }

                    itemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getStack();
                }

                if (MinecraftInstance.mc.getPlayerController().onPlayerRightClick(
                                MinecraftInstance.mc.getThePlayer(),
                                MinecraftInstance.mc.getTheWorld(),
                                itemStack,
                                this.know.getBlockPos(),
                                this.know.getEnumFacing(),
                                this.know.getVec3())) {
                    this.so.the();

                    this.when = DualClockTimer.the(((Integer) this.of.get()).intValue(), ((Integer) this.and.get()).intValue());
                    if (MinecraftInstance.mc.getThePlayer().getOnGround()) {
                        float floatValue = ((Float) this.speedModifierValue.get()).floatValue();
                        MinecraftInstance.mc.getThePlayer().setMotionX(MinecraftInstance.mc.getThePlayer().getMotionX() * floatValue);
                        MinecraftInstance.mc.getThePlayer().setMotionZ(MinecraftInstance.mc.getThePlayer().getMotionZ() * floatValue);
                    }

                    if (!(Boolean) this.swingValue.get()) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
                    } else {
                        MinecraftInstance.mc.getThePlayer().swingItem();
                    }
                }

                Object value = null;
                this.know = (PlaceInfo) value;
            }
        }
    }

    @Override
    public void onDisable() {

        boolean keyDown;

        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindSneak())) {
            MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(false);
            if (this.them) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketEntityAction(MinecraftInstance.mc.getThePlayer(), ICPacketEntityAction.WAction.STOP_SNEAKING));
            }
        }

        if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindRight())) {
            MinecraftInstance.mc.getGameSettings().getKeyBindRight().setPressed(false);
        }
        if (!((keyDown =
                        MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindLeft()))
                && keyDown)) {
            MinecraftInstance.mc.getGameSettings().getKeyBindLeft().setPressed(false);
        }

        if (((Boolean) ((Value) this.autoTimerValue).get()).booleanValue()) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<Timer> type = Timer.class;

            ((Module) ((Timer) he2.getModuleManager().requireModule(type))).setState(false);
        }
        Object value = null;

        this.up = (Rotation) value;
        Object value2 = null;

        this.one = (Rotation) value2;

        this.time = false;
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);

        this.some = false;

        if (this.there != MinecraftInstance.mc.getThePlayer().getInventory().getCurrentItem()) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketHeldItemChange(MinecraftInstance.mc.getThePlayer().getInventory().getCurrentItem()));
        }
        return;
    }

    @EventTarget
    public void onMove(MoveEvent moveEvent) {
        if (!((Boolean) ((Value) this.safeWalkValue).get()).booleanValue()) {
            return;
        }

        if (this.some) return;

        if (!((Boolean) ((Value) this.airSafeValue).get()).booleanValue()
                && !MinecraftInstance.mc.getThePlayer().getOnGround()) {
            return;
        }

        moveEvent.setSafeWalk(true);
    }

    @EventTarget
    public void onRender2D(Render2DEvent render2DEvent) {
        if (!((Boolean) ((Value) this.counterValue).get()).booleanValue()) {
            return;
        }

        this.who = (float) (System.currentTimeMillis() - this.can) / 100.0F;

        if (this.who >= 1.0f) {
            this.who = 1.0f;
        }
        ScaledResolution scaledResolution = new ScaledResolution(MinecraftInstance.mc2);

        String text = "" + this.in() + " blocks";
        int stringWidth = FontCatalog.by.getStringWidth(text);
        int intValue = this.in();

        FontCatalog.the.getStringWidth("" + intValue + "");

        GlStateManager.func_179109_b(0.0f, -14.0F - this.who * 4.0F, 0.0f);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);

        GL11.glColor4f(0.15F, 0.15F, 0.15F, this.who);
        GL11.glBegin(6);
        GL11.glVertex2d(scaledResolution.func_78326_a() / 2 - 3, scaledResolution.func_78328_b() - 60);
        GL11.glVertex2d(scaledResolution.func_78326_a() / 2, scaledResolution.func_78328_b() - 57);
        GL11.glVertex2d(scaledResolution.func_78326_a() / 2 + 3, scaledResolution.func_78328_b() - 60);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);

        Color color = new Color(0.15F, 0.15F, 0.15F, this.who);
        RenderUtilities.of(
                scaledResolution.func_78326_a() / 2 - stringWidth / 2 - 4,
                scaledResolution.func_78328_b() - 60,
                scaledResolution.func_78326_a() / 2 + stringWidth / 2 + 4,
                scaledResolution.func_78328_b() - 74,
                2.0f,
                color.getRGB());
        GlStateManager.func_179117_G();

        Color color2 = new Color(1.0f, 1.0f, 1.0f, 0.8F * this.who);
        FontCatalog.t.drawCenteredString(text, (float)(scaledResolution.func_78326_a() / 2) + 0.1F, scaledResolution.func_78328_b() - 70, color2.getRGB(), false);

        GlStateManager.func_179109_b(0.0f, 14.0F + this.who * 4.0F, 0.0f);
    }

    @EventTarget
    public void onRender3D(final Render3DEvent render3DEvent) {
        if (this.markValue.get()) {
            for (int i = 0;
                    i
                            < (((String) this.the.get()).equalsIgnoreCase("Expand")
                                    ? (((Number) this.expandLengthValue.get()).intValue() + 1)
                                    : 2);
                    ++i) {
                final double posX = MinecraftInstance.mc.getThePlayer().getPosX();
                int n;
                if (!MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.WEST))) {
                    n = MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.EAST)) ? i : 0;
                } else {
                    n = -i;
                }
                final WBlockPos blockPos =
                        new WBlockPos(
                                posX + n,
                                MinecraftInstance.mc.getThePlayer().getPosY()
                                        - ((MinecraftInstance.mc.getThePlayer().getPosY()
                                                        == (int)
                                                                        MinecraftInstance.mc.getThePlayer().getPosY()
                                                                + 0.5D)
                                                ? 0.0
                                                : 1.0)
                                        - (this.some ? 1.0 : 0.0),
                                MinecraftInstance.mc.getThePlayer().getPosZ()
                                        + (MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.NORTH))
                                                ? (-i)
                                                : (MinecraftInstance.mc.getThePlayer().getHorizontalFacing().equals(
                                                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.SOUTH))
                                                        ? i
                                                        : 0)));
                final PlaceInfo the = PlaceInfo.the(blockPos);
                if (BlockUtils.and(blockPos) && the != null) {
                    RenderUtilities.the(blockPos, new Color(68, 117, 255, 100), false);
                    break;
                }
            }
        }
    }

    private boolean the(WBlockPos wBlockPos, boolean flag) {
        byte byteValue = 2;

        if (!BlockUtils.and(wBlockPos)) {
            return false;
        }

        boolean flag2;
        boolean flag3;

        flag2 = ((String) this.rotationModeValue.get()).equalsIgnoreCase("Static");
        if (!flag2 && !((String) this.rotationModeValue.get()).equalsIgnoreCase("StaticPitch")) {
            flag3 = false;
        } else {
            flag3 = true;
        }

        boolean flag4;
        boolean flag5;

        flag4 = flag3;
        if (!flag2 && !((String) this.rotationModeValue.get()).equalsIgnoreCase("StaticYaw")) {
            flag5 = false;
        } else {
            flag5 = true;
        }

        boolean flag6 = flag5;

        float floatValue = ((Float) this.staticPitchOffsetValue.get()).floatValue();

        float floatValue2 = ((Float) this.staticYawOffsetValue.get()).floatValue();

        double doubleValue = ((Float) this.xzRangeValue.get()).floatValue();
        double doubleValue2 = this.the(doubleValue);

        double doubleValue3 = ((Float) this.his.get()).floatValue();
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

                            for (; (intValue < (!flag6 ? 1 : byteValue)); intValue++) {
                                double doubleValue6 = flag6 && intValue == 0 ? 0.0 : vec3.getXCoord() - wVec3.getXCoord();
                                double doubleValue7 = vec3.getYCoord() - wVec3.getYCoord();
                                double doubleValue8 = flag6 && intValue == 1 ? 0.0 : vec3.getZCoord() - wVec3.getZCoord();
                                double doubleValue9 = Math.sqrt(doubleValue6 * doubleValue6 + doubleValue8 * doubleValue8);
                                float floatValue3 = !flag4 ? WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(doubleValue7, doubleValue9)))) : floatValue;
                                float floatValue4 = (float) Math.toDegrees(Math.atan2(doubleValue8, doubleValue6));

                                Rotation rotation = new Rotation(WMathHelper.wrapAngleTo180_float(floatValue4 - 90.0F + (!flag6 ? 0.0F : floatValue2)), floatValue3);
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

        if (placeRotation == null) {
            return false;
        }

        if (!((String) this.rotationModeValue.get()).equalsIgnoreCase("Off")) {
            if (!(((Float) this.n.get()).floatValue() < 180.0F)) {
                this.the(placeRotation.be(), ((Integer) this.keepRotationLengthValue.get()).intValue());

                this.up = placeRotation.be();

                this.time = true;
            } else {
                Rotation rotation2 = RotationUtils.be;
                Rotation rotation3 = placeRotation.be();
                double doubleValue10 = Math.random();

                float floatValue5 = ((Float) this.not.get()).floatValue();

                Float floatValue6 = (Float) this.n.get();
                doubleValue10 *= floatValue5 - floatValue6.floatValue();

                this.one = RotationUtils.the(rotation2, rotation3, (float)(doubleValue10 + ((Float) this.n.get()).floatValue()));

                this.the(this.one, ((Integer) this.keepRotationLengthValue.get()).intValue());

                this.up = this.one;

                this.time = false;
                EnumFacingType[] enumFacingTypeArray = EnumFacingType.values();
                int length = enumFacingTypeArray.length;
                int index = 0;

                for (; (index < length); index++) {
                    EnumFacingType enumFacingType2 = enumFacingTypeArray[index];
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

                        WVec3 wVec34 = RotationUtils.be(this.one);
                        double x4 = wVec34.getXCoord() * 4.0D;
                        double z4 = wVec34.getZCoord() * 4.0D;

                        WVec3 wVec35 = wVec3.addVector(x4, wVec34.getYCoord() * 4.0D, z4);
                        IMovingObjectPosition movingObjectPosition2 = MinecraftInstance.mc.getTheWorld().rayTraceBlocks(wVec3, wVec35, false, false, true);
                        if (movingObjectPosition2.getTypeOfHit() == WMovingObjectType.BLOCK
                                && movingObjectPosition2.getBlockPos().equals(blockPos2)) {
                            this.time = true;
                            break;
                        }
                    }
                }
            }
        }

        this.know = placeRotation.the();
        return true;
    }

    private double the(double d) {
        double doubleValue = ((Number) ((Integer) ((Value) this.from).get())).intValue();
        if (!(d / (doubleValue += doubleValue % 2.0D) < 0.01D)) return d / doubleValue;
        return 0.01D;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    private int in() {
        int intValue = 0;
        int intValue2 = 36;
        boolean flag = true;
        while (true) {
            if (!flag || (flag = false) || !true) {
                ++intValue2;
            }
            if (intValue2 >= 45) {
                return intValue;
            }
            IItemStack iItemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue2).getStack();
            if (iItemStack == null
                    || !MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem())) continue;
            IBlock block = iItemStack.getItem().asItemBlock().getBlock();
            IItemStack iItemStack2 = MinecraftInstance.mc.getThePlayer().getHeldItem();
            if ((iItemStack2 == null || !iItemStack2.equals(iItemStack))
                    && (InventoryUtils.be.contains(block)
                            || MinecraftInstance.classProvider.isBlockBush(block))) continue;
            intValue += iItemStack.getStackSize();
        }
    }

    @Override
    public String getTag() {
        return (String) ((Value) this.the).get();
    }

    public void the() {
        int intValue;
        int intValue2;
        int intValue3;
        int intValue4;
        IItemStack iItemStack;
        int intValue5;
        int intValue6;
        int intValue7;
        intValue3 = 36;
        if (this.in() == 0) {
            return;
        }
        if (!(((Boolean) ((Value) this.pickerValue).get()).booleanValue())) {

            if (!this.have()) {
                return;
            }
            iItemStack = (IItemStack) ((Object) MinecraftInstance.functions.getItemById(261));
            intValue4 = 9;

            while (intValue4 < intValue3) {
                if (MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue4).getHasStack()) {
                    IItem iItem2 = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue4).getStack().getItem();
                    int intValue8 = 0;
                    if (iItem2 instanceof IItemBlock) {
                        for (int i3 = intValue3; i3 < 45; i3 -= 63) {
                            if (!MinecraftInstance.functions.canAddItemToSlot(MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(i3), iItemStack, true)) {
                                i3 += 64;
                                continue;
                            }

                            this.the(intValue4, i3 - intValue3);
                            break;
                        }
                        if (++intValue8 != 0) {
                            return;
                        }

                        this.the(intValue4, 7);
                        return;
                    }
                }
                ++intValue4;
            }
            return;

        } else {
            intValue6 = this.and();
            intValue5 = this.be();
            if (this.be() <= 0) {
                intValue7 = this.and();
            } else {
                intValue7 = this.be();
            }
            intValue2 = intValue7;
            intValue = 42;
            if (!(intValue5 <= 0
                            || intValue6 <= 0
                            || !MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue6).getHasStack()
                            || !MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue5).getHasStack())
                    && MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue5).getStack().getStackSize()
                            < MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue6).getStack().getStackSize()) {
                intValue2 = intValue6;
            }
            if ((this.to())) {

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
                for (int i2 = intValue3; i2 < 45; i2 -= 63) {
                    if ((MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(i2).getHasStack())) {
                        i2 += 64;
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

    private boolean to() {
        int intValue = 36;
        while (intValue < 45) {
            try {
                IItemStack iItemStack = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getStack();
                if (iItemStack != null
                        && iItemStack.getItem() != null
                        && iItemStack.getItem() instanceof IItemBlock) {
                    return true;
                }
                ++intValue;
                continue;
            } catch (Exception exception) {
                continue;
            }
        }
        return false;
    }

    public int be() {
        int intValue = -1;
        int stackSize = 0;
        if (this.in() == 0) return -1;
        int intValue2 = 36;
        for (; (intValue2 < 45); intValue2++) {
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

    protected void the(int intValue, int intValue2) {
        MinecraftInstance.mc.getPlayerController().windowClick(
                        MinecraftInstance.mc.getThePlayer().getInventoryContainer().getWindowId(),
                        intValue,
                        intValue2,
                        2,
                        MinecraftInstance.mc.getThePlayer());
    }

    private boolean have() {
        int intValue = 36;
        for (; (intValue < 45); ++intValue) {
            if (MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getHasStack()) {
                IItem iItem = MinecraftInstance.mc.getThePlayer().getInventoryContainer().getSlot(intValue).getStack().getItem();
                if (iItem instanceof IItemBlock) {
                    return false;
                }
            }
        }
        return true;
    }

    public int and() {
        int intValue = -1;
        int stackSize = 0;
        if (this.in() == 0) return -1;
        int intValue2 = 9;
        for (; (intValue2 < 36); ++intValue2) {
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

    public static IntegerValue the(Scaffold2 scaffold2) {
        return scaffold2.of;
    }

    public static IntegerValue be(Scaffold2 scaffold2) {
        return scaffold2.and;
    }

    public static FloatValue and(Scaffold2 scaffold2) {
        return scaffold2.n;
    }

    public static FloatValue of(Scaffold2 scaffold2) {
        return scaffold2.not;
    }
}
