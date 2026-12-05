package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.awt.AWTException;
import java.awt.Color;
import java.awt.Robot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.IParticleManager;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction.WAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorldSettings.WGameType;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EntityMovementEvent;
import net.ccbluex.liquidbounce.event.Event;
import net.ccbluex.liquidbounce.event.EventManager;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.misc.AntiBot;
import net.ccbluex.liquidbounce.features.module.modules.misc.Teams;
import net.ccbluex.liquidbounce.features.module.modules.movement.NoC03s;
import net.ccbluex.liquidbounce.features.module.modules.player.Blink;
import net.ccbluex.liquidbounce.features.module.modules.render.Animations;
import net.ccbluex.liquidbounce.features.module.modules.render.FreeCam;
import net.ccbluex.liquidbounce.injection.backend.EntityImpl;
import net.ccbluex.liquidbounce.injection.backend.EntityPlayerImpl;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.entity.EntityRaycastUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityUtils;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.render.EaseUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.block.Block;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.SPacketSpawnGlobalEntity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;

@ModuleInfo(
        name = "KillAura",
        description = "Automatically attacks targets around you.",
        category = ModuleCategory.COMBAT,
        keyBind = 19,
        autoDisableMode = Module$AutoDisableMode.WORLDCHANGE)
public final class KillAura extends Module {
    @NotNull private final IntegerValue and;
    @NotNull private final IntegerValue of;
    @NotNull private final IntegerValue hurtTimeValue;
    private final FloatValue coolDownValue;
    private final IntegerValue switchDelayValue;
    @NotNull private FloatValue rangeValue;
    private final BoolValue autoChangeRangeValue;
    private final FloatValue standingRangeValue;
    private final FloatValue throughWallsRangeValue;
    private final FloatValue rangeSprintReducementValue;
    private final ListValue priorityValue;
    @NotNull private final ListValue targetModeValue;
    private final BoolValue swingValue;
    @NotNull private final BoolValue keepSprintValue;
    @NotNull private final BoolValue airStopSprintValue;
    private final BoolValue noHitableCheckValue;
    @NotNull private final ListValue autoBlockValue;
    private final BoolValue interactAutoBlockValue;
    private final IntegerValue blockRateValue;
    private final BoolValue rayCastValue;
    private final BoolValue rayCastIgnoredValue;
    private final BoolValue livingRayCastValue;
    private final BoolValue aACValue;
    @NotNull private final FloatValue not;
    @NotNull private final FloatValue n;
    private final ListValue t;
    private final BoolValue silentRotationValue;
    private final ListValue strafeValue;
    private final BoolValue randomCenterValue;
    private final BoolValue outborderValue;
    @NotNull private final FloatValue fOVValue;
    private final BoolValue predictValue;
    private final FloatValue their;
    private final FloatValue can;
    private final FloatValue who;
    private final BoolValue fakeSwingValue;
    private final BoolValue noInvAttackValue;
    private final IntegerValue would;
    private final IntegerValue limitedMultiTargetsValue;
    private final ListValue all;
    private final BoolValue lightningValue;
    private final ListValue make;
    private final BoolValue lightingSoundValue;
    private final BoolValue fakeSharpValue;
    private final BoolValue circleValue;
    private final FloatValue circleThicknessValue;
    private final IntegerValue circleAccuracyValue;
    @Nullable private IEntityLivingBase time;
    private IEntityLivingBase there;
    private boolean year;
    private final List<Integer> prevTargetEntities;
    private IEntityLivingBase think;
    private final Stopwatch when;
    private final Stopwatch which;
    private long them;
    private int clicks;
    private long me;
    private boolean people;
    @NotNull public static Object the;
    public static final KillAuraCompanion be;

    @NotNull
    public final IntegerValue the() {
        return this.and;
    }

    @NotNull
    public final IntegerValue be() {
        return this.of;
    }

    @NotNull
    public final IntegerValue getHurtTimeValue() {
        return this.hurtTimeValue;
    }

    @NotNull
    public final FloatValue getRangeValue() {
        return this.rangeValue;
    }

    public final void setRangeValue(@NotNull FloatValue floatValue) {
        Intrinsics.checkParameterIsNotNull(floatValue, "");

        this.rangeValue = floatValue;
    }

    @NotNull
    public final ListValue getTargetModeValue() {
        return this.targetModeValue;
    }

    @NotNull
    public final BoolValue getKeepSprintValue() {
        return this.keepSprintValue;
    }

    @NotNull
    public final BoolValue getAirStopSprintValue() {
        return this.airStopSprintValue;
    }

    @NotNull
    public final ListValue getAutoBlockValue() {
        return this.autoBlockValue;
    }

    @NotNull
    public final FloatValue it() {
        return this.not;
    }

    @NotNull
    public final FloatValue I() {
        return this.n;
    }

    @NotNull
    public final FloatValue getFOVValue() {
        return this.fOVValue;
    }

    @Nullable
    public final IEntityLivingBase getTarget() {
        return this.time;
    }

    public final void the(@Nullable IEntityLivingBase iEntityLivingBase) {
        this.time = iEntityLivingBase;
    }

    public final boolean you() {
        return this.people;
    }

    public final void setBlockingStatus(boolean flag) {
        this.people = flag;
    }

    @Override
    public void onEnable() {
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        if (MinecraftInstance.mc.getTheWorld() != null) {
            this.say();
            return;
        }
    }

    @Override
    public void onDisable() {
        IEntityLivingBase entity = null;

        this.time = entity;
        IEntityLivingBase entity2 = null;

        this.there = entity2;

        this.year = false;

        this.prevTargetEntities.clear();

        this.when.the();

        this.clicks = 0;
        IEntityLivingBase entity3 = null;

        this.think = entity3;
        this.they();
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        MotionEvent motionEvent2;

        Intrinsics.checkParameterIsNotNull(motionEvent, "");

        if (((Boolean) ((Value) this.airStopSprintValue).get()).booleanValue()) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            if (!player.getOnGround()) {
                Boolean flag = false;

                ((Value) this.keepSprintValue).set(flag);
            } else {
                Boolean flag2 = true;

                ((Value) this.keepSprintValue).set(flag2);
            }
        }
        if ((motionEvent2 = motionEvent).be() == EventState.POST) {
            if (this.time == null) {
                return;
            }

            if (this.there == null) {
                return;
            }
            this.recoveredMethod_0b1ecbef5069();

            if (StringsKt__StringsJVMKt.equals((String)((Value) this.autoBlockValue).get(), "UseItem", true)) {
                MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().setPressed(true);
            }

            if (StringsKt__StringsJVMKt.equals((String)((Value) this.autoBlockValue).get(), "LiquidBounceC08", true)) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(new WBlockPos(-1, -1, -1), 255, null, 0.0f, 0.0f, 0.0f));
            }

            if (StringsKt__StringsJVMKt.equals((String)((Value) this.autoBlockValue).get(), "Right", true)) {
                Robot robot;
                try {
                    robot = new Robot();
                } catch (AWTException exception) {
                    throw Throwables.rethrow(exception);
                }
                robot.mousePress(4096);
            }

            if (!StringsKt__StringsJVMKt.equals((String)((Value) this.autoBlockValue).get(), "AfterTick", true)) {
                return;
            }

            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            if (player2.getHeldItem() == null) {
                return;
            }
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            IItemStack iItemStack = player3.getHeldItem();
            if (iItemStack == null) {
                Intrinsics.throwNpe();
            }
            if (!MinecraftInstance.classProvider.isItemSword(iItemStack.getItem())) {
                return;
            }

            IEntityLivingBase entity = this.there;
            if (entity == null) {
                Intrinsics.throwNpe();
            }

            this.startBlocking(entity, this.year);
            return;
        }

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.strafeValue).get(), "Off", true)) {
            return;
        }

        this.he();
    }

    @EventTarget
    public final void onStrafe(@NotNull StrafeEvent strafeEvent) {

        IEntityPlayerSP player;
        float f;
        float floatValue;
        float floatValue2;
        float floatValue3;
        float floatValue4;

        Rotation rotation;
        Intrinsics.checkParameterIsNotNull(strafeEvent, "");

        if (StringsKt__StringsJVMKt.equals((String) ((Value) this.strafeValue).get(), "Off", true))
            return;

        this.he();

        if (this.there == null) return;
        if (RotationUtils.the == null) return;

        String strafe = (String) ((Value) this.strafeValue).get();

        String text = strafe;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        strafe = text2;
        switch (strafe) {
            default:
                {
                    return;
                }
            case "silent":
                {
                    this.he();

                    RotationUtils.the.applyStrafeToPlayer(strafeEvent);

                    ((CancellableEvent) strafeEvent).be();
                    return;
                }
            case "strict":
                break;
        }

        Rotation rotation3 = RotationUtils.the;
        if (rotation3 == null) return;

        floatValue4 = (rotation = rotation3).and();

        floatValue3 = strafeEvent.and();

        floatValue2 = strafeEvent.of();

        floatValue = strafeEvent.a();
        f = floatValue3 * floatValue3 + floatValue2 * floatValue2;
        float floatValue5 = f - 1.0E-4F;
        float floatValue6 = floatValue5 == 0.0f ? 0 : (floatValue5 > 0.0f ? 1 : -1);
        if (!(!(floatValue6 >= 0) && floatValue6 < 0)) {

            if ((f = (float) Math.sqrt(f)) < 1.0f) {
                f = 1.0f;
            }
            f = floatValue / f;
            floatValue3 *= f;
            floatValue2 *= f;
            float floatValue7 = (float) ((double) floatValue4 * 3.141592653589793D / 180.0D);

            float floatValue8 = (float) Math.sin(floatValue7);

            floatValue7 = (float) Math.cos((float)((double) floatValue4 * 3.141592653589793D / 180.0D));
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            IEntityPlayerSP player3 = player = player2;
            player3.setMotionX(player3.getMotionX() + (double)(floatValue3 * floatValue7 - floatValue2 * floatValue8));
            IEntityPlayerSP player4 = player;
            player4.setMotionZ(player4.getMotionZ() + (double)(floatValue2 * floatValue7 + floatValue3 * floatValue8));
        }

        ((CancellableEvent) strafeEvent).be();
    }

    public final void he() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.isSpectator()) {
            return;
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        if (!KillAura.the(this, player2)) {
            return;
        }
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Blink> type = Blink.class;

        if (he2.getModuleManager().getModule(type).getState()) {
            return;
        }
        LiquidBounce he3 = LiquidBounce.INSTANCE;
        Class<FreeCam> type2 = FreeCam.class;

        if (he3.getModuleManager().getModule(type2).getState()) {
            return;
        }

        if (((Boolean) ((Value) this.noInvAttackValue).get()).booleanValue()) {
            if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
                return;
            }

            Number number = (Number) ((Value) this.would).get();

            if (System.currentTimeMillis() - this.me < number.longValue()) {
                return;
            }
        }
        this.say();

        if (this.time == null) {
            this.they();
            return;
        }

        this.there = this.time;

        if (StringsKt__StringsJVMKt.equals((String)((Value) this.targetModeValue).get(), "Switch", true)
                && !this.his()) {
            return;
        }

        if (!this.the((IEntity) this.there)) {
            return;
        }

        this.time = this.there;
    }

    @EventTarget
    public final void onUpdate(@NotNull final UpdateEvent value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        if (this.noHitableCheckValue.get()) {
            this.year = true;
        }
        if (this.lightningValue.get()) {
            if (this.time != null) {
                IEntityLivingBase think;
                if (this.think == null) {
                    think = this.time;
                } else {
                    final IEntityLivingBase think2 = this.think;
                    if (think2 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (think2.getHealth() <= 0) {
                        final INetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler2();
                        final World p_i46780_1_ = MinecraftInstance.mc2.field_71441_e;
                        final IEntityLivingBase think3 = this.think;
                        if (think3 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double posX = think3.getPosX();
                        final IEntityLivingBase think4 = this.think;
                        if (think4 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double posY = think4.getPosY();
                        final IEntityLivingBase think5 = this.think;
                        if (think5 == null) {
                            Intrinsics.throwNpe();
                        }
                        netHandler2.func_147292_a(new SPacketSpawnGlobalEntity(new EntityLightningBolt(p_i46780_1_, posX, posY, think5.getPosZ(), true)));
                        if (this.lightingSoundValue.get()) {
                            MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.impact", 0.5F);
                        }
                    }
                    think = this.time;
                }
                this.think = think;
            } else if (this.think != null) {
                final IEntityLivingBase think6 = this.think;
                if (think6 == null) {
                    Intrinsics.throwNpe();
                }
                if (think6.getHealth() <= 0) {
                    final INetHandlerPlayClient netHandler3 = MinecraftInstance.mc.getNetHandler2();
                    final World p_i46780_1_2 = MinecraftInstance.mc2.field_71441_e;
                    final IEntityLivingBase think7 = this.think;
                    if (think7 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posX2 = think7.getPosX();
                    final IEntityLivingBase think8 = this.think;
                    if (think8 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posY2 = think8.getPosY();
                    final IEntityLivingBase think9 = this.think;
                    if (think9 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandler3.func_147292_a(new SPacketSpawnGlobalEntity(new EntityLightningBolt(p_i46780_1_2, posX2, posY2, think9.getPosZ(), true)));
                    if (this.lightingSoundValue.get()) {
                        MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.impact", 0.5F);
                    }
                    this.think = this.time;
                }
            }
        }
        final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
        if (thePlayer == null) {
            Intrinsics.throwNpe();
        }
        boolean b;

        if (!thePlayer.isSpectator()) {
            final IEntityPlayerSP thePlayer2 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer2 == null) {
                Intrinsics.throwNpe();
            }
            if (the(this, thePlayer2)
                    && !LiquidBounce.INSTANCE.getModuleManager().getModule(Blink.class).getState()
                    && !LiquidBounce.INSTANCE.getModuleManager().getModule(FreeCam.class).getState()) {
                b = false;

            } else {
                b = true;
            }
        } else {
            b = true;
        }

        if (!b) {

            if (this.noInvAttackValue.get()
                    && !(!MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())
                            && System.currentTimeMillis() - this.me
                                    >= ((Number) this.would.get()).longValue())) {
                this.time = null;
                this.there = null;
                this.year = false;
                if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
                    this.me = System.currentTimeMillis();
                }
                return;
            }

            if (this.time != null && this.there != null) {
                final IEntityPlayerSP thePlayer3 = MinecraftInstance.mc.getThePlayer();
                if (thePlayer3 == null) {
                    Intrinsics.throwNpe();
                }
                if (thePlayer3.getCooledAttackStrength(0.0f)
                        >= ((Number) this.coolDownValue.get()).floatValue()) {
                    while (this.clicks > 0) {
                        this.recoveredMethod_fecade5d72b2();
                        --this.clicks;
                    }
                }
            }
            return;
        }
        this.time = null;
        this.there = null;
        this.year = false;
        this.they();
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {

        short shortValue = 255;
        short shortValue2 = 2929;

        short shortValue3 = 3042;

        short shortValue4 = 3553;

        short shortValue5 = 2848;
        byte byteValue = 5;
        byte byteValue2 = 4;

        int hurtTime;
        byte byteValue3 = 3;
        byte byteValue4 = 2;

        byte byteValue5 = -1;
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");

        if ((Boolean) this.circleValue.get()) {
            GL11.glPushMatrix();
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            double lastTickPosX = player.getLastTickPosX();
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }

            double posX = player2.getPosX();
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }

            double doubleValue =
                    lastTickPosX
                            + (posX - player3.getLastTickPosX())
                                    * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosX();
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }

            double lastTickPosY = player4.getLastTickPosY();
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }

            double posY = player5.getPosY();
            IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
            if (player6 == null) {
                Intrinsics.throwNpe();
            }

            double doubleValue2 =
                    lastTickPosY
                            + (posY - player6.getLastTickPosY())
                                    * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosY();
            IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
            if (player7 == null) {
                Intrinsics.throwNpe();
            }

            double lastTickPosZ = player7.getLastTickPosZ();
            IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
            if (player8 == null) {
                Intrinsics.throwNpe();
            }

            double posZ = player8.getPosZ();
            IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
            if (player9 == null) {
                Intrinsics.throwNpe();
            }

            GL11.glTranslated(
                    doubleValue,
                    doubleValue2,
                    lastTickPosZ
                            + (posZ - player9.getLastTickPosZ())
                                    * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosZ());
            GL11.glEnable(shortValue3);
            GL11.glEnable(shortValue5);
            GL11.glDisable(shortValue4);
            GL11.glDisable(shortValue2);

            GL11.glBlendFunc(770, 771);

            GL11.glLineWidth(((Number) this.circleThicknessValue.get()).floatValue());
            RenderUtilities.the(new Color((int) shortValue, (int) shortValue, (int) shortValue));

            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glBegin(byteValue3);
            byte byteValue6 = 0;
            IntProgression intProgression = new IntRange(byteValue6, 360);

            Number circleAccuracy = (Number) this.circleAccuracyValue.get();
            IntProgression intProgression2;
            IntProgression intProgression3 = intProgression2 = RangesKt___RangesKt.step(intProgression, 61 - circleAccuracy.intValue());
            int first = intProgression2.getFirst();

            int last = intProgression3.getLast();

            int step = intProgression3.getStep();
            if (step < 0 ? first >= last : first <= last) {
                while (true) {
                    double doubleValue3 = first;

                    long longValue = -381554034;

                    float floatValue = (float) Math.cos(doubleValue3 * Double.longBitsToDouble(-9218230760223905886L + (longValue >>> 18496) >>> 32577) / 180.0D);
                    boolean flag = this.his();
                    float floatValue2;
                    if (!flag) {
                        floatValue2 = ((Number) this.rangeValue.get()).floatValue();
                    } else {
                        floatValue2 = ((Number) this.standingRangeValue.get()).floatValue();
                    }

                    float floatValue3 = floatValue * floatValue2;

                    float floatValue4 = (float) Math.sin(first * 3.141592653589793D / 180.0D);
                    float floatValue5;
                    if (!this.his()) {
                        floatValue5 = ((Number) this.rangeValue.get()).floatValue();
                    } else {
                        floatValue5 = ((Number) this.standingRangeValue.get()).floatValue();
                    }

                    GL11.glVertex2f(floatValue3, floatValue4 * floatValue5);
                    if (first == last) {
                        break;
                    }

                    first += step;
                }
            }

            GL11.glEnd();
            GL11.glDisable(shortValue3);
            GL11.glEnable(shortValue4);
            GL11.glEnable(shortValue2);
            GL11.glDisable(shortValue5);
            GL11.glPopMatrix();
        }

        int clicks;
        IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
        if (player10 == null) {
            Intrinsics.throwNpe();
        }

        boolean flag2;

        if (!player10.isSpectator()) {
            IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
            if (player11 == null) {
                Intrinsics.throwNpe();
            }
            if (the(this, player11)
                    && !LiquidBounce.INSTANCE.getModuleManager().getModule(Blink.class).getState()
                    && !LiquidBounce.INSTANCE.getModuleManager().getModule(FreeCam.class).getState()) {
                flag2 = false;

            } else {
                flag2 = true;
            }
        } else {
            flag2 = true;
        }

        if (flag2) {
            this.time = (IEntityLivingBase) null;

            this.there = (IEntityLivingBase) null;

            this.year = false;
            this.they();
        } else {
            int hurtTime2 = ((Boolean) this.noInvAttackValue.get()).booleanValue() ? 1 : 0;
            if (!(hurtTime2 != 0
                    && (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())
                            || System.currentTimeMillis() - this.me
                                    < ((Number) this.would.get()).longValue()))) {
                if (this.time != null) {
                    IClassProvider classProvider = MinecraftInstance.classProvider;
                    IWorldClient world = MinecraftInstance.mc.getTheWorld();
                    if (world == null) {
                        Intrinsics.throwNpe();
                    }

                    IWorld world3 = world;
                    if (this.time == null) {
                        Intrinsics.throwNpe();
                    }

                    double posX2 = this.time.getPosX();
                    if (this.time == null) {
                        Intrinsics.throwNpe();
                    }

                    double posY2 = this.time.getPosY();
                    if (this.time == null) {
                        Intrinsics.throwNpe();
                    }

                    IEntity entity = classProvider.createEntityLightningBolt(world3, posX2, posY2, this.time.getPosZ(), false);

                    String text = (String) this.make.get();
                    byte byteValue7;
                    if (text == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text2 = text.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text2, "");

                    hurtTime2 = text2.hashCode();

                    switch (hurtTime2) {
                        case 851318879:
                            if (text2.equals("lightningbolt")) {
                                IWorldClient world2 = MinecraftInstance.mc.getTheWorld();
                                if (world2 == null) {
                                    Intrinsics.throwNpe();
                                }

                                world2.addEntityToWorld(byteValue5, entity);

                                if ((Boolean) this.lightingSoundValue.get()) {
                                    MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.impact", 1.0F);
                                    MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.thunder", 1.0F);
                                }
                            }
                            break;
                        case 3143222:
                            if (text2.equals("fire")) {
                                IParticleManager effectRenderer = MinecraftInstance.mc.getEffectRenderer();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                effectRenderer.emitParticleAtEntity(this.time, EnumParticleTypes.LAVA);
                            }
                            break;
                        case 99151942:
                            if (text2.equals("heart")) {
                                IParticleManager effectRenderer2 = MinecraftInstance.mc.getEffectRenderer();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                effectRenderer2.emitParticleAtEntity(this.time, EnumParticleTypes.HEART);
                            }
                            break;
                        case 97513267:
                            if (text2.equals("flame")) {
                                IParticleManager effectRenderer3 = MinecraftInstance.mc.getEffectRenderer();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                effectRenderer3.emitParticleAtEntity(this.time, EnumParticleTypes.FLAME);
                            }
                            break;
                        case 93832698:
                            if (text2.equals("blood")) {
                                byteValue7 = 10;

                                int intValue;
                                int intValue2 = 0;
                                byte byteValue8 = byteValue7;

                                while (intValue2 < byteValue8) {
                                    IParticleManager effectRenderer4 = MinecraftInstance.mc.getEffectRenderer();
                                    hurtTime = EnumParticleTypes.BLOCK_CRACK.func_179348_c();
                                    if (this.time == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double posX3 = this.time.getPosX();
                                    if (this.time == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double posY3 = this.time.getPosY();
                                    if (this.time == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double doubleValue4 = posY3 + this.time.getHeight() / byteValue4;
                                    if (this.time == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double posZ2 = this.time.getPosZ();
                                    if (this.time == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double doubleValue5 = this.time.getMotionX() + RandomUtils.the.nextFloat(-0.5F, 0.5F);
                                    if (this.time == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double doubleValue6 = this.time.getMotionY() + RandomUtils.the.nextFloat(-0.5F, 0.5F);
                                    if (this.time == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double doubleValue7 = this.time.getMotionZ() + RandomUtils.the.nextFloat(-0.5F, 0.5F);
                                    Block field_150451_bX = Blocks.field_150451_bX;
                                    Intrinsics.checkExpressionValueIsNotNull(Blocks.field_150451_bX, "");
                                    effectRenderer4.spawnEffectParticle(
                                            hurtTime,
                                            posX3,
                                            doubleValue4,
                                            posZ2,
                                            doubleValue5,
                                            doubleValue6,
                                            doubleValue7,
                                            Block.func_176210_f(field_150451_bX.func_176223_P()));
                                    intValue = intValue2 - 24;
                                    intValue2 = intValue + 25;
                                }
                            }
                            break;
                        case 112903447:
                            if (text2.equals("water")) {
                                IParticleManager effectRenderer5 = MinecraftInstance.mc.getEffectRenderer();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                effectRenderer5.emitParticleAtEntity(this.time, EnumParticleTypes.WATER_DROP);
                            }
                            break;
                        case 109562223:
                            if (text2.equals("smoke")) {
                                IParticleManager effectRenderer6 = MinecraftInstance.mc.getEffectRenderer();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                effectRenderer6.emitParticleAtEntity(this.time, EnumParticleTypes.SMOKE_LARGE);
                            }
                            break;
                        case 387153076:
                            if (text2.equals("criticals")) {
                                IParticleManager effectRenderer7 = MinecraftInstance.mc.getEffectRenderer();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                effectRenderer7.emitParticleAtEntity(this.time, EnumParticleTypes.CRIT);
                            }
                    }

                    String text3 = (String) this.all.get();
                    int intValue3;
                    if (text3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text4 = text3.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(text4, "");

                    hurtTime2 = text4.hashCode();

                    switch (hurtTime2) {
                        case -1102567108:
                            if (text4.equals("liquid")) {
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                IEntity entity2 = this.time;
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                Color color;
                                if (this.time.getHurtTime() > 0) {
                                    color = new Color(shortValue, 0, 0, 170);
                                } else {

                                    color = new Color(37, 126, shortValue, 170);
                                }

                                RenderUtilities.the(entity2, color);
                            }
                            break;
                        case 3443503:
                            if (text4.equals("plat")) {
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                IEntity entity3 = this.time;
                                Color color2;
                                if (!this.year) {
                                    color2 = new Color(shortValue, 0, 0, 70);
                                } else {

                                    color2 = new Color(37, 126, shortValue, 70);
                                }

                                RenderUtilities.the(entity3, color2);
                            }
                            break;
                        case 3530364:
                            if (text4.equals("sims")) {
                                GL11.glPushMatrix();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosX2 = this.time.getLastTickPosX();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posX4 = this.time.getPosX();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue8 =
                                        lastTickPosX2
                                                + (posX4 - this.time.getLastTickPosX())
                                                        * render3DEvent.getPartialTicks()
                                                - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosY2 = this.time.getLastTickPosY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posY4 = this.time.getPosY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue9 =
                                        lastTickPosY2
                                                + (posY4 - this.time.getLastTickPosY())
                                                        * render3DEvent.getPartialTicks()
                                                - MinecraftInstance.mc.getRenderManager().getViewerPosY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue10 = doubleValue9 + this.time.getHeight() * 1.1D;
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosZ2 = this.time.getLastTickPosZ();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posZ3 = this.time.getPosZ();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                GL11.glTranslated(
                                        doubleValue8,
                                        doubleValue10,
                                        lastTickPosZ2
                                                + (posZ3 - this.time.getLastTickPosZ())
                                                        * render3DEvent.getPartialTicks()
                                                - MinecraftInstance.mc.getRenderManager().getViewerPosZ());
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                GL11.glRotatef(-this.time.getWidth(), 0.0F, 1.0F, 0.0F);
                                IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
                                if (player12 == null) {
                                    Intrinsics.throwNpe();
                                }

                                GL11.glRotatef((player12.getTicksExisted() + MinecraftInstance.mc.getTimer().getRenderPartialTicks()) * byteValue, 0.0F, 1.0F, 0.0F);
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                Color color3;
                                if (this.time.getHurtTime() > 0) {
                                    color3 = new Color(shortValue, 0, 0);
                                } else {

                                    color3 = new Color(80, shortValue, 80);
                                }

                                RenderUtilities.the(color3);
                                RenderUtilities.be(1.5F);
                                Cylinder cylinder = new Cylinder();
                                GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);

                                cylinder.draw(0.0F, 0.15F, 0.3F, byteValue2, 1);

                                cylinder.setDrawStyle(100012);

                                GL11.glTranslated(0.0, 0.0, Double.longBitsToDouble(-259531105L + 4599075939182507967L + 547773653));

                                cylinder.draw(0.15F, 0.0F, 0.3F, byteValue2, 1);

                                GL11.glRotatef(90.0F, 0.0F, 0.0F, 1.0F);
                                GL11.glTranslated(0.0, 0.0, -0.3D);

                                cylinder.draw(0.0F, 0.15F, 0.3F, byteValue2, 1);

                                GL11.glTranslated(0.0, 0.0, Double.longBitsToDouble(4599075939470750515L << 12032 << 7680));
                                cylinder.draw(0.15F, 0.0F, 0.3F, byteValue2, 1);
                                RenderUtilities.on();
                                GL11.glPopMatrix();
                            }
                            break;
                        case 101234:
                            if (text4.equals("fdp")) {

                                intValue3 = (int) (System.currentTimeMillis() % 1500);

                                boolean flag3 = intValue3 > 750;
                                double doubleValue11 = intValue3 / 750.0D;
                                if (flag3) {
                                    doubleValue11 -= 1;
                                } else {
                                    doubleValue11 = 1 - doubleValue11;
                                }

                                double doubleValue12 = EaseUtils.the.in(doubleValue11);
                                GL11.glPushMatrix();
                                GL11.glDisable(shortValue4);
                                GL11.glEnable(shortValue5);

                                GL11.glEnable(2881);

                                GL11.glEnable(2832);
                                GL11.glEnable(shortValue3);

                                GL11.glBlendFunc(770, 771);

                                GL11.glHint(3154, 4354);

                                GL11.glHint(3155, 4354);
                                GL11.glHint(3153, 4354);
                                GL11.glDisable(shortValue2);
                                GL11.glDepthMask(false);
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                IAxisAlignedBB entityBoundingBox = this.time.getEntityBoundingBox();

                                double doubleValue13 = entityBoundingBox.getMaxX() - entityBoundingBox.getMinX() + Double.longBitsToDouble(4599075939470750515L << 20672);
                                double doubleValue14 = entityBoundingBox.getMaxY() - entityBoundingBox.getMinY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosX3 = this.time.getLastTickPosX();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posX5 = this.time.getPosX();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue15 =
                                        lastTickPosX3
                                                + (posX5 - this.time.getLastTickPosX())
                                                        * render3DEvent.getPartialTicks()
                                                - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosY3 = this.time.getLastTickPosY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posY5 = this.time.getPosY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue16 =
                                        lastTickPosY3
                                                + (posY5 - this.time.getLastTickPosY())
                                                        * render3DEvent.getPartialTicks()
                                                - MinecraftInstance.mc.getRenderManager().getViewerPosY()
                                                + doubleValue14 * doubleValue12;
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosZ3 = this.time.getLastTickPosZ();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posZ4 = this.time.getPosZ();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue17 =
                                        lastTickPosZ3
                                                + (posZ4 - this.time.getLastTickPosZ())
                                                        * render3DEvent.getPartialTicks()
                                                - MinecraftInstance.mc.getRenderManager().getViewerPosZ();
                                GL11.glLineWidth((float) (doubleValue13 * 5.0F));
                                GL11.glBegin(byteValue3);
                                int intValue4 = 0;

                                for (short shortValue6 = 360;
                                        intValue4 <= shortValue6;
                                        intValue4++) {
                                    IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
                                    if (player13 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    double doubleValue18 = player13.getTicksExisted() / 70.0D;
                                    double doubleValue19 = intValue4 / 50.0D * 1.75D;

                                    double doubleValue20 = Math.sin(doubleValue19);

                                    int intValue5 = Color.HSBtoRGB((float)(doubleValue18 + doubleValue20) % 1.0F, 0.7F, 1.0F);
                                    Color color4 = new Color(intValue5);
                                    float red = color4.getRed();

                                    float floatValue6 = red / 255.0F;
                                    float green = color4.getGreen();

                                    float floatValue7 = green / 255.0F;
                                    float blue = color4.getBlue();

                                    GL11.glColor3f(floatValue6, floatValue7, blue / 255.0F);
                                    doubleValue19 = intValue4 * 6.283185307179586D / 45.0D;

                                    doubleValue20 = Math.cos(doubleValue19);
                                    double doubleValue21 = doubleValue15 + doubleValue13 * doubleValue20;
                                    doubleValue19 = intValue4 * 6.283185307179586D / 45.0D;

                                    GL11.glVertex3d(doubleValue21, doubleValue16, doubleValue17 + doubleValue13 * Math.sin(doubleValue19));
                                }

                                GL11.glEnd();
                                GL11.glDepthMask(true);
                                GL11.glEnable(shortValue2);
                                GL11.glDisable(shortValue5);

                                GL11.glDisable(2881);

                                GL11.glEnable(2832);
                                GL11.glEnable(shortValue4);
                                GL11.glPopMatrix();
                            }
                            break;
                        case 112785:
                            if (text4.equals("red")) {
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                IEntity entity4 = this.time;
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                Color color5;
                                if (this.time.getHurtTime() > 0) {

                                    color5 = new Color(124, 215, shortValue, shortValue);
                                } else {
                                    color5 = new Color((int) shortValue, (int) shortValue, (int) shortValue, (int) shortValue);
                                }

                                RenderUtilities.the(entity4, color5);
                            }
                            break;
                        case 93832333:
                            boolean flag4 = text4.equals("block");
                            if (!flag4) {
                                break;
                            }

                            if (this.time == null) {
                                Intrinsics.throwNpe();
                            }

                            IAxisAlignedBB entityBoundingBox2 = this.time.getEntityBoundingBox();
                            IEntityLivingBase entity5 = this.time;
                            if (this.time == null) {
                                Intrinsics.throwNpe();
                            }

                            long longValue2 = -2105143512L;
                            String text5 = "-6d2l5ie";
                            byte byteValue9 = 26;
                            ;
                            String text6 = "1a7irpw";
                            byte byteValue10 = 34;
                            double doubleValue22 = Double.longBitsToDouble(longValue2 >>> 13120 ^ -4596373780957260110L);
                            long longValue3 = 2735206125L;
                            String text7 = "121e";
                            byte byteValue11 = 21;
                            double doubleValue23 = Double.longBitsToDouble(longValue3 - 653705643L ^ 4596373780968289496L);
                            long longValue4 = 4596373779568006105L;
                            String text8 = "24";
                            entity5.setEntityBoundingBox(entityBoundingBox2.expand(doubleValue22, doubleValue23, Double.longBitsToDouble(longValue4 + 126322113L)));
                            if (this.time == null) {
                                Intrinsics.throwNpe();
                            }

                            IEntity entity6 = this.time;
                            if (this.time == null) {
                                Intrinsics.throwNpe();
                            }

                            Color color6;
                            {
                                hurtTime = this.time.getHurtTime();
                                if (hurtTime > 0) {
                                    color6 = Color.RED;
                                } else {
                                    color6 = Color.GREEN;
                                }
                            }

                            RenderUtilities.the(entity6, color6, true);
                            if (this.time == null) {
                                Intrinsics.throwNpe();
                            }

                            this.time.setEntityBoundingBox(entityBoundingBox2);
                            break;
                        case 101009364:
                            if (text4.equals("jello")) {

                                intValue3 = (int) (System.currentTimeMillis() % 2000);

                                boolean flag5 = intValue3 > 1000;
                                double doubleValue24 = intValue3 / 1000.0D;
                                if (!flag5) {
                                    doubleValue24 = 1 - doubleValue24;
                                } else {
                                    doubleValue24 -= 1;
                                }

                                double doubleValue25 = EaseUtils.the.in(doubleValue24);

                                List valueList = new ArrayList();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                IAxisAlignedBB entityBoundingBox3 = this.time.getEntityBoundingBox();
                                double doubleValue26 = entityBoundingBox3.getMaxX() - entityBoundingBox3.getMinX();
                                double doubleValue27 = entityBoundingBox3.getMaxY() - entityBoundingBox3.getMinY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosX4 = this.time.getLastTickPosX();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posX6 = this.time.getPosX();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue28 = lastTickPosX4 + (posX6 - this.time.getLastTickPosX()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosY4 = this.time.getLastTickPosY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posY6 = this.time.getPosY();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue29 = lastTickPosY4 + (posY6 - this.time.getLastTickPosY()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                                if (!flag5) {
                                    doubleValue29 += 0.5D;
                                } else {
                                    doubleValue29 -= 0.5D;
                                }

                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double lastTickPosZ4 = this.time.getLastTickPosZ();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double posZ5 = this.time.getPosZ();
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                double doubleValue30 = lastTickPosZ4 + (posZ5 - this.time.getLastTickPosZ()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                                byte byteValue12 = 0;
                                IntProgression intProgression4 = new IntRange(byteValue12, 360);

                                IntProgression intProgression5;
                                IntProgression intProgression6 = intProgression5 = RangesKt___RangesKt.step(intProgression4, 7);
                                int first2 = intProgression5.getFirst();

                                int last2 = intProgression6.getLast();

                                int step2 = intProgression6.getStep();
                                if (step2 < 0 ? first2 >= last2 : first2 <= last2) {
                                    while (true) {

                                        double doubleValue31 = Math.sin(first2 * 3.141592653589793D / 180.0F);
                                        double doubleValue32 = doubleValue28 - doubleValue31 * doubleValue26;
                                        double doubleValue33 = doubleValue29 + doubleValue27 * doubleValue25;
                                        double doubleValue34 = first2;

                                        double doubleValue35 = doubleValue34 * Double.longBitsToDouble(576782082069005731L << 4483) / 180.0F;
                                        doubleValue31 = doubleValue33;

                                        double doubleValue36 = doubleValue30 + Math.cos(doubleValue35) * doubleValue26;
                                        valueList.add(new WVec3(doubleValue32, doubleValue31, doubleValue36));
                                        if (first2 == last2) {
                                            break;
                                        }

                                        first2 += step2;
                                    }
                                }

                                valueList.add(valueList.get(0));
                                MinecraftInstance.mc.getEntityRenderer().disableLightmap();
                                GL11.glPushMatrix();
                                GL11.glDisable(shortValue4);

                                GL11.glBlendFunc(770, 771);
                                GL11.glEnable(shortValue5);
                                GL11.glEnable(shortValue3);
                                GL11.glDisable(shortValue2);
                                GL11.glBegin(byteValue3);
                                double doubleValue37 = (!(doubleValue25 > 0.5D) ? doubleValue25 : 1 - doubleValue25) * byteValue4;
                                double doubleValue38 = doubleValue27 / 60 * 20 * (1 - doubleValue37) * (!flag5 ? 1 : byteValue5);
                                int intValue6 = 0;

                                for (byte byteValue13 = 20; intValue6 <= byteValue13; intValue6++) {
                                    double doubleValue39 = doubleValue27 / 60.0F * intValue6 * doubleValue37;
                                    if (flag5) {
                                        doubleValue39 = -doubleValue39;
                                    }

                                    WVec3 wVec3 = (WVec3) valueList.get(0);
                                    GL11.glVertex3d(
                                            wVec3.getXCoord()
                                                    - MinecraftInstance.mc.getRenderManager().getViewerPosX(),
                                            wVec3.getYCoord()
                                                    - doubleValue39
                                                    - doubleValue38
                                                    - MinecraftInstance.mc.getRenderManager().getViewerPosY(),
                                            wVec3.getZCoord()
                                                    - MinecraftInstance.mc.getRenderManager().getViewerPosZ());
                                    RenderUtilities.the(new Color((int) shortValue, (int) shortValue, (int) shortValue));

                                    for (WVec3 wVec32 : (Iterable<WVec3>) valueList) {
                                        GL11.glVertex3d(
                                                wVec32.getXCoord()
                                                        - MinecraftInstance.mc.getRenderManager().getViewerPosX(),
                                                wVec32.getYCoord()
                                                        - doubleValue39
                                                        - doubleValue38
                                                        - MinecraftInstance.mc.getRenderManager().getViewerPosY(),
                                                wVec32.getZCoord()
                                                        - MinecraftInstance.mc.getRenderManager().getViewerPosZ());
                                    }

                                    GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
                                }

                                GL11.glEnd();
                                GL11.glEnable(shortValue2);
                                GL11.glDisable(shortValue5);
                                GL11.glDisable(shortValue3);
                                GL11.glEnable(shortValue4);
                                GL11.glPopMatrix();
                            }
                    }

                    if (this.there != null) {
                        long them = this.them;

                        if (this.when.the(them)) {
                            if (this.there == null) {
                                Intrinsics.throwNpe();
                            }

                            hurtTime2 = this.there.getHurtTime();

                            if (hurtTime2 <= ((Number) this.hurtTimeValue.get()).intValue()) {
                                clicks = this.clicks;

                                this.clicks = this.clicks + 1;

                                this.when.the();

                                hurtTime = ((Number) this.of.get()).intValue();

                                this.them = DualClockTimer.be(hurtTime, ((Number) this.and.get()).intValue());
                            }
                        }
                    }

                    return;
                }

                return;
            }

            this.time = (IEntityLivingBase) null;

            this.there = (IEntityLivingBase) null;

            this.year = false;
            if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
                this.me = System.currentTimeMillis();
            }
        }
    }

    @EventTarget
    public final void onEntityMove(@NotNull EntityMovementEvent entityMovementEvent) {
        Intrinsics.checkParameterIsNotNull(entityMovementEvent, "");

        IEntity iEntity = entityMovementEvent.the();

        if (this.time == null) {
            return;
        }

        if (!Intrinsics.areEqual(iEntity, this.there)) {
            return;
        }

        this.recoveredMethod_0b1ecbef5069();
    }

    private final void recoveredMethod_fecade5d72b2() {
        if (this.time != null && this.there != null) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player != null) {
                IWorldClient world = MinecraftInstance.mc.getTheWorld();
                if (world != null) {
                    IWorldClient world2;
                    float floatValue;
                    boolean swing;
                    boolean flag;
                    boolean flag2;

                    world2 = world;
                    floatValue = ((Number) this.who.get()).floatValue();
                    swing = (Boolean) this.swingValue.get();
                    flag = StringsKt__StringsJVMKt.equals((String) this.targetModeValue.get(), "Multi", true) || this.his();
                    if (!((Boolean) this.aACValue.get()
                            && MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen()))) {
                        flag2 = false;
                    } else {
                        flag2 = true;
                    }

                    boolean flag3;
                    boolean flag4;

                    flag3 = flag2;
                    if (floatValue > 0) {
                        Random random = new Random();
                        byte byteValue = 100;
                        if (random.nextInt(byteValue) <= floatValue) {
                            flag4 = true;

                        } else {
                            flag4 = false;
                        }
                    } else {
                        flag4 = false;
                    }

                    boolean flag5 = flag4;
                    if (flag3) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
                    }

                    if (this.year && !flag5) {
                        if (!flag) {
                            if (this.there == null) {
                                Intrinsics.throwNpe();
                            }

                            this.be(this.there);
                        } else {
                            int intValue = 0;
                            Iterator iterator = world2.getLoadedEntityList().iterator();

                            while ((byte) (iterator.hasNext() ? 1 : 0) != 0) {
                                IEntity entity = (IEntity) iterator.next();
                                double doubleValue = EntityUtils.the(player, entity);

                                if (MinecraftInstance.classProvider.isEntityLivingBase(entity)
                                        && this.the(entity)
                                        && doubleValue <= this.getRange(entity)) {
                                    this.be(entity.asEntityLivingBase());
                                    intValue++;

                                    if (((Number) this.limitedMultiTargetsValue.get()).intValue()
                                                    != 0
                                            && ((Number) this.limitedMultiTargetsValue.get()).intValue()
                                                    <= intValue) {
                                        break;
                                    }
                                }
                            }
                        }

                        Stopwatch which = this.which;

                        long longValue = ((Number) this.switchDelayValue.get()).intValue();

                        if (!(!which.the(longValue)
                                && (Intrinsics.areEqual((String) this.targetModeValue.get(), "Switch")
                                        || this.his()))) {
                            List prevTargetEntities = this.prevTargetEntities;

                            Boolean aAC = (Boolean) this.aACValue.get();
                            int entityId;
                            if (!aAC) {
                                if (this.there == null) {
                                    Intrinsics.throwNpe();
                                }

                                entityId = this.there.getEntityId();
                            } else {
                                if (this.time == null) {
                                    Intrinsics.throwNpe();
                                }

                                entityId = this.time.getEntityId();
                            }

                            prevTargetEntities.add(entityId);

                            this.which.the();
                        }

                        List prevTargetEntities2 = this.prevTargetEntities;

                        Boolean aAC2 = (Boolean) this.aACValue.get();
                        int entityId2;
                        if (!aAC2) {
                            if (this.there == null) {
                                Intrinsics.throwNpe();
                            }

                            entityId2 = this.there.getEntityId();
                        } else {
                            if (this.time == null) {
                                Intrinsics.throwNpe();
                            }

                            entityId2 = this.time.getEntityId();
                        }

                        prevTargetEntities2.add(entityId2);
                        if (Intrinsics.areEqual(this.time, this.there)) {
                            this.time = (IEntityLivingBase) null;
                        }
                    } else {
                        if (swing && ((Boolean) this.fakeSwingValue.get() || flag5)) {
                            player.swingItem();
                        }
                    }

                    if (flag3) {
                        IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();

                        IClassProvider classProvider = WrapperImpl.INSTANCE.getClassProvider();

                        IEntityPlayerSP player2 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        IPacket packet = classProvider.createCPacketEntityAction(player2, WAction.OPEN_INVENTORY);
                        netHandler.addToSendQueue(packet);
                    }
                }
            }
        }
    }

    private final void say() {
        this.time = null;
        final int intValue = ((Number) this.hurtTimeValue.get()).intValue();
        final float floatValue = ((Number) this.fOVValue.get()).floatValue();
        boolean b;

        if (StringsKt__StringsJVMKt.equals((String) this.targetModeValue.get(), "Switch", true)
                && !this.his()) {
            b = true;
        } else {
            b = false;
        }

        final boolean b2 = b;
        final List list = new ArrayList();
        final IWorldClient theWorld = MinecraftInstance.mc.getTheWorld();
        if (theWorld == null) {
            Intrinsics.throwNpe();
        }

        final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
        if (thePlayer == null) {
            Intrinsics.throwNpe();
        }

        for (final IEntity entity : theWorld.getLoadedEntityList()) {
            if (!MinecraftInstance.classProvider.isEntityLivingBase(entity)) {
                continue;
            }
            if (!this.the(entity)) {
                continue;
            }
            if (b2 && this.prevTargetEntities.contains(entity.getEntityId())) {
                continue;
            }
            final double the = EntityUtils.the(thePlayer, entity);
            final double the2 = RotationUtils.the(entity);
            if (the > this.getMaxRange()) {
                continue;
            }
            if (floatValue != 180.0F && the2 > floatValue) {
                continue;
            }
            if (entity.asEntityLivingBase().getHurtTime() > intValue) {
                continue;
            }
            list.add(entity.asEntityLivingBase());
        }
        final String s = (String) this.priorityValue.get();
        if (s == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final String lowerCase = s.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "");

        switch (lowerCase) {
            case "direction":
                {
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>) list, new KillAuraRotationComparator());
                    }
                    break;
                }
            case "distance":
                {
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>) list, new KillAuraDistanceComparator(thePlayer));
                    }
                    break;
                }
            case "health":
                {
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>) list, new KillAuraHealthComparator());
                    }
                    break;
                }
            case "livingtime":
                {
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>) list, new KillAuraAgeComparator());
                    }
                    break;
                }
        }
        for (final IEntityLivingBase time : (Iterable<IEntityLivingBase>) list) {
            if (this.be((IEntity) time)) {
                this.time = time;
                return;
            }
        }

        if (!this.prevTargetEntities.isEmpty()) {
            this.prevTargetEntities.clear();
            this.say();
        }
    }

    private final boolean the(IEntity iEntity) {
        Object value;

        boolean bot;

        if (!MinecraftInstance.classProvider.isEntityLivingBase(iEntity)) {
            return false;
        }
        if (iEntity == null) {
            return false;
        }
        if (!EntityTargetingUtils.a && !this.isAlive(iEntity.asEntityLivingBase())) {
            return false;
        }
        if (!(Intrinsics.areEqual(iEntity, MinecraftInstance.mc.getThePlayer()) ^ true)) {
            return false;
        }
        if (!EntityTargetingUtils.the && iEntity.isInvisible()) {
            return false;
        }
        if (!EntityTargetingUtils.be || !MinecraftInstance.classProvider.isEntityPlayer(iEntity)) {
            int intValue;
            if (EntityTargetingUtils.and
                    && (intValue = EntityUtils.be(iEntity) ? 1 : 0) != 0
                    && intValue != 0) {
                return true;
            }
            return EntityTargetingUtils.of && EntityUtils.the(iEntity);
        }
        IEntityPlayer iEntityPlayer = iEntity.asEntityPlayer();

        if (iEntityPlayer.isSpectator()) {
            return false;
        }
        if ((bot = AntiBot.isBot(iEntityPlayer)) && bot) {
            return false;
        }
        value = iEntityPlayer;

        if (EntityTargetingUtils.the((EntityPlayer)((EntityImpl)((EntityPlayerImpl) value)).getWrapped())) {
            return false;
        }

        if (EntityUtils.the(iEntityPlayer)) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<NoFriends> type = NoFriends.class;

            if (!he2.getModuleManager().getModule(type).getState()) {
                return false;
            }
        }
        LiquidBounce he3 = LiquidBounce.INSTANCE;
        Class<Teams> type2 = Teams.class;

        Module module2 = he3.getModuleManager().getModule(type2);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.rename.modules.misc.Teams");
        }
        value = (Teams) module2;

        if (!((Module) value).getState()) {
            return true;
        }
        IEntityLivingBase entity = iEntity.asEntityLivingBase();

        return !((Teams) value).isInYourTeam(entity);
    }

    private final void be(IEntityLivingBase entityLivingBase) {

        byte byteValue = 2;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.isBlocking() || this.people) {
            this.they();
        }

        EventManager eventManager = LiquidBounce.INSTANCE.getEventManager();
        Event event2 = new AttackEvent(entityLivingBase);

        eventManager.callEvent(event2);

        if ((Boolean) this.swingValue.get()) {}

        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity(entityLivingBase, ICPacketUseEntity.WAction.ATTACK));

        if ((Boolean) this.swingValue.get()) {
            player.swingItem();
        }

        if (!(Boolean) this.keepSprintValue.get()) {
            if (MinecraftInstance.mc.getPlayerController().getCurrentGameType()
                    != WGameType.SPECTATOR) {
                player.attackTargetEntityWithCurrentItem(entityLivingBase);
            }
        } else {

            if (player.getFallDistance() > 0.0F
                    && !player.getOnGround()
                    && !player.isOnLadder()
                    && !player.isInWater()
                    && !player.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.BLINDNESS))
                    && !player.isRiding()) {
                player.onCriticalHit(entityLivingBase);
            }

            if (with().getModifierForCreature(player.getHeldItem(), entityLivingBase.getCreatureAttribute())
                    > 0.0F) {
                player.onEnchantmentCritical(entityLivingBase);
            }
        }

        Module criticalsModule = LiquidBounce.INSTANCE.getModuleManager().getModule(Criticals.class);
        if (criticalsModule == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.Criticals");
        }

        Criticals criticalsModule2 = (Criticals) criticalsModule;
        int intValue = 0;

        while (true) {
            if (intValue > byteValue) {
                if (StringsKt__StringsJVMKt.equals((String) this.autoBlockValue.get(), "More", true)) {
                    IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }

                    boolean flag;

                    if (player2.getHeldItem() != null) {
                        IClassProvider classProvider = MinecraftInstance.classProvider;
                        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                        if (player3 == null) {
                            Intrinsics.throwNpe();
                        }
                        IItemStack itemStack = player3.getHeldItem();
                        if (itemStack == null) {
                            Intrinsics.throwNpe();
                        }
                        if (classProvider.isItemSword(itemStack.getItem())) {
                            flag = true;

                        } else {
                            flag = false;
                        }
                    } else {
                        flag = false;
                    }

                    if (flag) {
                        IEntity entity = entityLivingBase;

                        this.startBlocking(entity, (Boolean) this.interactAutoBlockValue.get());
                    }
                }

                player.resetCooldown();
                return;
            }

            if (!(player.getFallDistance() <= 0)
                            && !player.getOnGround()
                            && !player.isOnLadder()
                            && !player.isInWater()
                            && !player.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.BLINDNESS))
                            && player.getRidingEntity() == null
                    || criticalsModule2.getState()
                            && criticalsModule2.a().the((long)((Number) criticalsModule2.getDelayValue().get()).intValue())
                            && !player.isInWater()
                            && !player.isInLava()
                            && !player.isInWeb()) {
                if (this.time == null) {
                    Intrinsics.throwNpe();
                }

                player.onCriticalHit(this.time);
            }

            IExtractedFunctions extractedFunctions = with();
            IItemStack itemStack2 = player.getHeldItem();
            if (this.time == null) {
                Intrinsics.throwNpe();
            }

            if (!(!(extractedFunctions.getModifierForCreature(itemStack2, this.time.getCreatureAttribute())
                            > 0.0F)
                    && !(Boolean) this.fakeSharpValue.get())) {
                if (this.time == null) {
                    Intrinsics.throwNpe();
                }

                player.onEnchantmentCritical(this.time);
            }

            intValue++;
        }
    }

    private final boolean be(IEntity iEntity2) {
        byte byteValue = 15;

        byte byteValue2 = 2;
        IAxisAlignedBB entityBoundingBox = iEntity2.getEntityBoundingBox();

        if (!StringsKt__StringsJVMKt.equals((String) this.t.get(), "Vanilla", true)) {
            if (!StringsKt__StringsJVMKt.equals((String) this.t.get(), "Other", true)) {
                if (!StringsKt__StringsJVMKt.equals((String) this.t.get(), "MoreTest", true)) {
                    byte byteValue3 = (byte)(StringsKt__StringsJVMKt.equals((String) this.t.get(), "More", true) ? 1 : 0);
                    if (byteValue3 != 0) {
                        if ((Boolean) this.predictValue.get()) {
                            double doubleValue = iEntity2.getPosX() - iEntity2.getPrevPosX();
                            RandomUtils randomUtils = RandomUtils.the;

                            float floatValue = ((Number) this.can.get()).floatValue();

                            float floatValue2 = ((Number) this.their.get()).floatValue();

                            doubleValue *= randomUtils.nextFloat(floatValue, floatValue2);

                            entityBoundingBox =
                                    entityBoundingBox.offset(
                                            doubleValue,
                                            (iEntity2.getPosY() - iEntity2.getPrevPosY())
                                                    * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()),
                                            (iEntity2.getPosZ() - iEntity2.getPrevPosZ())
                                                    * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()));
                        }

                        boolean flag;

                        if ((Boolean) this.outborderValue.get()) {
                            long longValue = this.them / byteValue2;
                            if (!this.when.the(longValue)) {
                                flag = true;

                            } else {
                                flag = false;
                            }
                        } else {
                            flag = false;
                        }

                        boolean randomCenter = (Boolean) this.randomCenterValue.get();

                        boolean predict = (Boolean) this.predictValue.get();
                        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                        if (player == null) {
                            Intrinsics.throwNpe();
                        }

                        VecRotation vecRotation =
                                RotationUtils.the(
                                        entityBoundingBox,
                                        flag,
                                        randomCenter,
                                        predict,
                                        EntityUtils.the(player, iEntity2)
                                                < ((Number) this.throughWallsRangeValue.get()).doubleValue(),
                                        this.getMaxRange());
                        if (vecRotation == null) {
                            return false;
                        }

                        Rotation rotation = vecRotation.of();

                        Rotation rotation3 =
                                RotationUtils.the(
                                        RotationUtils.be,
                                        rotation,
                                        (float)
                                                (Math.random()
                                                                * (((Number) this.not.get()).floatValue()
                                                                        - ((Number) this.n.get()).floatValue())
                                                        + ((Number) this.n.get()).doubleValue()));
                        Intrinsics.checkExpressionValueIsNotNull(rotation3, "");

                        if (!(Boolean) this.silentRotationValue.get()) {
                            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                            if (player2 == null) {
                                Intrinsics.throwNpe();
                            }

                            IEntityPlayer player3 = player2;
                            rotation3.toPlayer(player3);
                            return true;
                        }

                        RotationUtils.the(rotation3, !((Boolean) this.aACValue.get()) ? 0 : byteValue);
                    }

                    if (!StringsKt__StringsJVMKt.equals((String) this.t.get(), "Center", true)) {
                        return true;
                    }

                    if (!(((Number) this.not.get()).floatValue() <= 0.0F)) {
                        if ((Boolean) this.predictValue.get()) {
                            double doubleValue2 = iEntity2.getPosX() - iEntity2.getPrevPosX();
                            RandomUtils randomUtils2 = RandomUtils.the;

                            float floatValue3 = ((Number) this.can.get()).floatValue();

                            float floatValue4 = ((Number) this.their.get()).floatValue();

                            doubleValue2 *= randomUtils2.nextFloat(floatValue3, floatValue4);

                            entityBoundingBox =
                                    entityBoundingBox.offset(
                                            doubleValue2,
                                            (iEntity2.getPosY() - iEntity2.getPrevPosY())
                                                    * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()),
                                            (iEntity2.getPosZ() - iEntity2.getPrevPosZ())
                                                    * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()));
                        }

                        boolean flag2;

                        if ((Boolean) this.outborderValue.get()) {
                            long longValue2 = this.them / byteValue2;
                            if (!this.when.the(longValue2)) {
                                flag2 = true;

                            } else {
                                flag2 = false;
                            }
                        } else {
                            flag2 = false;
                        }

                        byte byteValue4 = (byte)(((Boolean) this.randomCenterValue.get()).booleanValue() ? 1 : 0);

                        boolean predict2 = (Boolean) this.predictValue.get();
                        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                        if (player4 == null) {
                            Intrinsics.throwNpe();
                        }

                        double doubleValue3 = EntityUtils.the(player4, iEntity2);

                        Number throughWallsRange = (Number) this.throughWallsRangeValue.get();
                        VecRotation vecRotation2 =
                                RotationUtils.be(entityBoundingBox, flag2, byteValue4 != 0, predict2, doubleValue3 < throughWallsRange.doubleValue(), this.getMaxRange());
                        if (vecRotation2 != null) {
                            vecRotation2.and();
                            vecRotation2.of();

                            Rotation rotation7 =
                                    RotationUtils.the(
                                            RotationUtils.be,
                                            RotationUtils.be(RotationUtils.the(iEntity2.getEntityBoundingBox()), false),
                                            (float)
                                                    (Math.random()
                                                                    * (((Number) this.not.get()).floatValue()
                                                                            - ((Number) this.n.get()).floatValue())
                                                            + ((Number) this.n.get()).doubleValue()));
                            Intrinsics.checkExpressionValueIsNotNull(rotation7, "");

                            byteValue3 = (byte)(((Boolean) this.silentRotationValue.get()).booleanValue() ? 1 : 0);

                            if (byteValue3 != 0) {
                                RotationUtils.the(rotation7, !((Boolean) this.aACValue.get()) ? 0 : byteValue);

                            } else {
                                IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                                if (player5 == null) {
                                    Intrinsics.throwNpe();
                                }

                                IEntityPlayer player6 = player5;
                                rotation7.toPlayer(player6);
                            }

                            return true;
                        }

                        return false;
                    }

                    return true;
                }

                if (((Number) this.not.get()).floatValue() <= 0.0F) {
                    return true;
                }

                if ((Boolean) this.predictValue.get()) {
                    double doubleValue4 = iEntity2.getPosX() - iEntity2.getPrevPosX();
                    RandomUtils randomUtils3 = RandomUtils.the;

                    float floatValue5 = ((Number) this.can.get()).floatValue();

                    float floatValue6 = ((Number) this.their.get()).floatValue();

                    doubleValue4 *= randomUtils3.nextFloat(floatValue5, floatValue6);

                    entityBoundingBox =
                            entityBoundingBox.offset(
                                    doubleValue4,
                                    (iEntity2.getPosY() - iEntity2.getPrevPosY())
                                            * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()),
                                    (iEntity2.getPosZ() - iEntity2.getPrevPosZ())
                                            * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()));
                }

                boolean flag3;

                if ((Boolean) this.outborderValue.get()) {
                    long longValue3 = this.them / byteValue2;
                    if (!this.when.the(longValue3)) {
                        flag3 = true;

                    } else {
                        flag3 = false;
                    }
                } else {
                    flag3 = false;
                }

                boolean randomCenter2 = (Boolean) this.randomCenterValue.get();

                boolean predict3 = (Boolean) this.predictValue.get();
                IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                if (player7 == null) {
                    Intrinsics.throwNpe();
                }

                VecRotation vecRotation3 =
                        RotationUtils.be(
                                entityBoundingBox,
                                flag3,
                                randomCenter2,
                                predict3,
                                EntityUtils.the(player7, iEntity2)
                                        < ((Number) this.throughWallsRangeValue.get()).doubleValue(),
                                this.getMaxRange());
                if (vecRotation3 != null) {
                    vecRotation3.and();
                    vecRotation3.of();

                    Rotation rotation11 =
                            RotationUtils.the(
                                    RotationUtils.be,
                                    RotationUtils.the(RotationUtils.the(iEntity2.getEntityBoundingBox()), false),
                                    (float)
                                            (Math.random()
                                                            * (((Number) this.not.get()).floatValue()
                                                                    - ((Number) this.n.get()).floatValue())
                                                    + ((Number) this.n.get()).doubleValue()));
                    Intrinsics.checkExpressionValueIsNotNull(rotation11, "");

                    if ((Boolean) this.silentRotationValue.get()) {
                        RotationUtils.the(rotation11, !((Boolean) this.aACValue.get()) ? 0 : byteValue);
                    } else {
                        IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                        if (player8 == null) {
                            Intrinsics.throwNpe();
                        }

                        IEntityPlayer player9 = player8;
                        rotation11.toPlayer(player9);
                    }

                    return true;
                }

                return false;
            }

            if ((Boolean) this.predictValue.get()) {
                double doubleValue5 = iEntity2.getPosX() - iEntity2.getPrevPosX();
                RandomUtils randomUtils4 = RandomUtils.the;

                float floatValue7 = ((Number) this.can.get()).floatValue();

                float floatValue8 = ((Number) this.their.get()).floatValue();

                doubleValue5 *= randomUtils4.nextFloat(floatValue7, floatValue8);

                entityBoundingBox =
                        entityBoundingBox.offset(
                                doubleValue5,
                                (iEntity2.getPosY() - iEntity2.getPrevPosY())
                                        * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()),
                                (iEntity2.getPosZ() - iEntity2.getPrevPosZ())
                                        * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()));
            }

            boolean flag4;

            if ((Boolean) this.outborderValue.get()) {
                long longValue4 = this.them / byteValue2;
                if (!this.when.the(longValue4)) {
                    flag4 = true;

                } else {
                    flag4 = false;
                }
            } else {
                flag4 = false;
            }

            boolean randomCenter3 = (Boolean) this.randomCenterValue.get();

            boolean predict4 = (Boolean) this.predictValue.get();
            IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
            if (player10 == null) {
                Intrinsics.throwNpe();
            }

            VecRotation vecRotation4 =
                    RotationUtils.the(
                            entityBoundingBox,
                            flag4,
                            randomCenter3,
                            predict4,
                            EntityUtils.the(player10, iEntity2)
                                    < ((Number) this.throughWallsRangeValue.get()).doubleValue(),
                            this.getMaxRange());
            if (vecRotation4 != null) {
                Rotation rotation12 = vecRotation4.of();

                Rotation rotation14 =
                        RotationUtils.the(
                                RotationUtils.be,
                                rotation12,
                                (float)
                                        (Math.random()
                                                        * (((Number) this.not.get()).floatValue()
                                                                - ((Number) this.n.get()).floatValue())
                                                + ((Number) this.n.get()).doubleValue()));
                Intrinsics.checkExpressionValueIsNotNull(rotation14, "");

                if (!(Boolean) this.silentRotationValue.get()) {
                    IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                    if (player11 == null) {
                        Intrinsics.throwNpe();
                    }

                    IEntityPlayer player12 = player11;
                    rotation14.toPlayer(player12);
                } else {
                    RotationUtils.the(rotation14, !((Boolean) this.aACValue.get()) ? 0 : byteValue);
                }

                return true;
            }

            return false;
        }

        if (!(((Number) this.not.get()).floatValue() <= 0.0F)) {
            if ((Boolean) this.predictValue.get()) {
                double doubleValue6 = iEntity2.getPosX() - iEntity2.getPrevPosX();
                RandomUtils randomUtils5 = RandomUtils.the;

                float floatValue9 = ((Number) this.can.get()).floatValue();

                float floatValue10 = ((Number) this.their.get()).floatValue();

                doubleValue6 *= randomUtils5.nextFloat(floatValue9, floatValue10);

                entityBoundingBox =
                        entityBoundingBox.offset(
                                doubleValue6,
                                (iEntity2.getPosY() - iEntity2.getPrevPosY())
                                        * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()),
                                (iEntity2.getPosZ() - iEntity2.getPrevPosZ())
                                        * RandomUtils.the.nextFloat(((Number) this.can.get()).floatValue(), ((Number) this.their.get()).floatValue()));
            }

            boolean flag5;

            if ((Boolean) this.outborderValue.get()) {
                long longValue5 = this.them / byteValue2;
                if (!this.when.the(longValue5)) {
                    flag5 = true;

                } else {
                    flag5 = false;
                }
            } else {
                flag5 = false;
            }

            boolean randomCenter4 = (Boolean) this.randomCenterValue.get();

            boolean predict5 = (Boolean) this.predictValue.get();
            IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
            if (player13 == null) {
                Intrinsics.throwNpe();
            }

            VecRotation vecRotation5 =
                    RotationUtils.be(
                            entityBoundingBox,
                            flag5,
                            randomCenter4,
                            predict5,
                            EntityUtils.the(player13, iEntity2)
                                    < ((Number) this.throughWallsRangeValue.get()).doubleValue(),
                            this.getMaxRange());
            if (vecRotation5 != null) {
                vecRotation5.and();
                Rotation rotation15 = vecRotation5.of();

                Rotation rotation17 =
                        RotationUtils.the(
                                RotationUtils.be,
                                rotation15,
                                (float)
                                        (Math.random()
                                                        * (((Number) this.not.get()).floatValue()
                                                                - ((Number) this.n.get()).floatValue())
                                                + ((Number) this.n.get()).doubleValue()));
                Intrinsics.checkExpressionValueIsNotNull(rotation17, "");

                boolean silentRotation = (Boolean) this.silentRotationValue.get();

                if (!silentRotation) {
                    IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
                    if (player14 == null) {
                        Intrinsics.throwNpe();
                    }

                    IEntityPlayer player15 = player14;
                    rotation17.toPlayer(player15);
                } else {
                    RotationUtils.the(rotation17, !((Boolean) this.aACValue.get()) ? 0 : byteValue);
                }

                return true;
            }

            return false;
        }

        return true;
    }

    private final void recoveredMethod_0b1ecbef5069() {
        boolean flag;

        if (((Number) ((Value) this.not).get()).floatValue() <= 0.0f) {
            this.year = true;
            return;
        }
        double d = this.getMaxRange();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        IEntity iEntity = player;

        IEntityLivingBase entity = this.time;
        if (entity == null) {
            Intrinsics.throwNpe();
        }

        double doubleValue = Math.min(d, EntityUtils.the(iEntity, entity)) + 1.0;

        if (!((Boolean) ((Value) this.rayCastValue).get()).booleanValue()) {
            this.year = RotationUtils.the((IEntity) this.there, doubleValue);
            return;
        }
        IEntity iEntity2 = EntityRaycastUtils.the(doubleValue, new KillAuraRaycastFilter(this));

        if (((Boolean) ((Value) this.rayCastValue).get()).booleanValue()
                && iEntity2 != null
                && MinecraftInstance.classProvider.isEntityLivingBase(iEntity2)) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<NoFriends> type = NoFriends.class;

            if (he2.getModuleManager().getModule(type).getState()
                    || !MinecraftInstance.classProvider.isEntityPlayer(iEntity2)
                    || !EntityUtils.the(iEntity2.asEntityPlayer())) {
                this.there = iEntity2.asEntityLivingBase();
            }
        }

        if (!(((Number) ((Value) this.not).get()).floatValue() > 0.0f)) {
            flag = true;
        } else {
            flag = Intrinsics.areEqual(this.there, iEntity2);
        }

        this.year = flag;
    }

    private final void startBlocking(IEntity iEntity, boolean flag) {
        IEntityPlayerSP player;
        IINetHandlerPlayClient iINetHandlerPlayClient;
        Object value;
        if (((Number) ((Value) this.blockRateValue).get()).intValue() <= 0) return;
        Random random = new Random();
        Number number2 = (Number) ((Value) this.blockRateValue).get();
        if (random.nextInt(100) > number2.intValue()) {
            return;
        }
        if (flag) {
            WVec3 wVec3;
            Rotation rotation;
            IEntity iEntity2 = MinecraftInstance.mc.getRenderViewEntity();
            value = iEntity2 != null ? iEntity2.getPositionEyes(1.0f) : null;
            double d = iEntity.getCollisionBorderSize();
            IAxisAlignedBB iAxisAlignedBB = iEntity.getEntityBoundingBox().expand(d, d, d);
            Rotation rotation2 = RotationUtils.the;
            if (rotation2 == null) {
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }
                float f2 = player2.getRotationYaw();
                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                if (player3 == null) {
                    Intrinsics.throwNpe();
                }
                rotation2 = new Rotation(f2, player3.getRotationPitch());
            }

            float f3 = (rotation = rotation2).and();

            float floatValue = rotation.of();
            float floatValue2 = -f3 * 0.017453292F - 3.1415927F;

            float floatValue3 = (float) Math.cos(floatValue2);
            float floatValue4 = -f3 * 0.017453292F - 3.1415927F;

            floatValue2 = (float) Math.sin(floatValue4);
            float floatValue5 = -floatValue * 0.017453292F;

            floatValue4 = -((float) Math.cos(floatValue5));

            floatValue5 = (float) Math.sin(-floatValue * 0.017453292F);
            double maxRange = this.getMaxRange();
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            double doubleValue = EntityUtils.the((IEntity) player4, iEntity);

            double doubleValue2 = Math.min(maxRange, doubleValue) + 1.0;
            Object value2 = value;
            if (value2 == null) {
                Intrinsics.throwNpe();
            }
            Object iMovingObjectPosition2 = value2;
            doubleValue = (double) (floatValue2 * floatValue4) * doubleValue2;
            double doubleValue3 = (double) floatValue5 * doubleValue2;
            double doubleValue4 = (double) (floatValue3 * floatValue4) * doubleValue2;

            Object value3 = iMovingObjectPosition2;
            Object value4 = iMovingObjectPosition2;
            Object value5 = iMovingObjectPosition2;
            WVec3 wVec32 = new WVec3(((WVec3) value3).getXCoord() + doubleValue, ((WVec3) value4).getYCoord() + doubleValue3, ((WVec3) value5).getZCoord() + doubleValue4);
            IMovingObjectPosition iMovingObjectPosition = iAxisAlignedBB.calculateIntercept((WVec3) value, wVec32);
            if (iMovingObjectPosition == null) {
                return;
            }
            iMovingObjectPosition2 = iMovingObjectPosition;
            WVec3 wVec33 = wVec3 = ((IMovingObjectPosition) iMovingObjectPosition2).getHitVec();
            WVec3 wVec34 = wVec3;
            WVec3 wVec35 = wVec3;
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketUseEntity(
                                    iEntity,
                                    new WVec3(wVec33.getXCoord() - iEntity.getPosX(), wVec34.getYCoord() - iEntity.getPosY(), wVec35.getZCoord() - iEntity.getPosZ())));
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity(iEntity, ICPacketUseEntity.WAction.INTERACT));
        }
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Animations> type = Animations.class;
        if (!(he2.getModuleManager().getModule(type).getState())) {
            iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            player = MinecraftInstance.mc.getThePlayer();
            if ((player == null)) {

                Intrinsics.throwNpe();
            }

            player.getInventory().getCurrentItemInHand();
            WEnumHand wEnumHand3 = WEnumHand.MAIN_HAND;
            IINetHandlerPlayClient iINetHandlerPlayClient4 = iINetHandlerPlayClient;

            IPacket iPacket3 = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand3);
            iINetHandlerPlayClient4.addToSendQueue(iPacket3);
            IINetHandlerPlayClient iINetHandlerPlayClient5 = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
            if (player6 == null) {
                Intrinsics.throwNpe();
            }
            player6.getInventory().getCurrentItemInHand();
            wEnumHand3 = WEnumHand.OFF_HAND;
            iINetHandlerPlayClient4 = iINetHandlerPlayClient5;

            iPacket3 = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand3);
            iINetHandlerPlayClient4.addToSendQueue(iPacket3);

        } else {
            IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }
            player5.getInventory().getCurrentItemInHand();
            WEnumHand wEnumHand2 = WEnumHand.MAIN_HAND;
            IPacket iPacket2 = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand2);
            iINetHandlerPlayClient2.addToSendQueue(iPacket2);
        }
        this.people = true;
        return;
    }

    private final void they() {
        if (this.people) {
            WBlockPos.Companion companion = WBlockPos.Companion;
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                    ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM,
                                    companion.getORIGIN(),
                                    MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));

            this.people = false;
        }
    }

    private final boolean at() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.isSpectator()) return true;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        if (KillAura.the(this, player2)) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<Blink> type = Blink.class;

            if (!he2.getModuleManager().getModule(type).getState()) {
                LiquidBounce he3 = LiquidBounce.INSTANCE;
                Class<FreeCam> type2 = FreeCam.class;

                return he3.getModuleManager().getModule(type2).getState();
            }
        }
        return true;
    }

    private final boolean isAlive(IEntityLivingBase iEntityLivingBase) {
        if (iEntityLivingBase.isEntityAlive() && iEntityLivingBase.getHealth() > 0.0f) return true;

        return ((Boolean)((Value) this.aACValue).get()).booleanValue() && iEntityLivingBase.getHurtTime() > 5;
    }

    private final boolean but() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.getHeldItem() == null) return false;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack = player2.getHeldItem();
        if (iItemStack == null) {
            Intrinsics.throwNpe();
        }
        return MinecraftInstance.classProvider.isItemSword(iItemStack.getItem());
    }

    private final float getMaxRange() {
        float f;
        if (!this.his()) {
            f = ((Number) ((Value) this.rangeValue).get()).floatValue();
        } else {
            f = ((Number) ((Value) this.standingRangeValue).get()).floatValue();
        }

        return Math.max(f, ((Number) ((Value) this.throughWallsRangeValue).get()).floatValue());
    }

    private final float getRange(IEntity iEntity) {
        float f;
        float floatValue;

        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        Number number = (Number) ((Value) this.throughWallsRangeValue).get();
        if (!(EntityUtils.the((IEntity) player, iEntity) >= number.doubleValue())) {
            floatValue = ((Number) ((Value) this.throughWallsRangeValue).get()).floatValue();
        } else if (!this.his()) {
            floatValue = ((Number) ((Value) this.rangeValue).get()).floatValue();
        } else {
            floatValue = ((Number) ((Value) this.standingRangeValue).get()).floatValue();
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        if (!player2.getSprinting()) {
            f = 0.0f;
            return floatValue - f;
        }

        f = ((Number) ((Value) this.rangeSprintReducementValue).get()).floatValue();
        return floatValue - f;
    }

    private final boolean his() {
        if (((Boolean) ((Value) this.autoChangeRangeValue).get()).booleanValue()) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<NoC03s> type = NoC03s.class;

            if (he2.getModuleManager().requireModule(type).getState()) {
                return !MovementUtils.of();
            }
        }
        return false;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.targetModeValue).get();
    }

    public KillAura() {
        List list;

        this.and = new KillAura$MaxCPSValue(this, "MaxCPS", 8, 1, 20);
        this.of = new KillAura$MinCPSValue(this, "MinCPS", 5, 1, 20);
        this.hurtTimeValue = new IntegerValue("HurtTime", 10, 0, 10);
        this.coolDownValue = new FloatValue("Cool down", 1.0f, 0.0f, 1.0f);
        this.switchDelayValue = new IntegerValue("SwitchDelay", 700, 0, 2000);
        this.rangeValue = new FloatValue("Range", 3.7F, 1.0f, 8.0F);
        this.autoChangeRangeValue = new BoolValue("Auto-Change-Range", false);
        this.standingRangeValue = new FloatValue("Standing-Range", 5.0F, 1.0f, 8.0F);
        this.throughWallsRangeValue = new FloatValue("ThroughWallsRange", 3.0F, 0.0f, 8.0F);
        this.rangeSprintReducementValue = new FloatValue("RangeSprintReducement", 0.0f, 0.0f, 0.4F);
        String[] stringArray = new String[] {"Health", "Distance", "Direction", "LivingTime"};

        this.priorityValue = new ListValue("Priority", stringArray, "Distance");
        String[] stringArray2 = new String[] {"Single", "Switch", "Multi"};

        this.targetModeValue = new ListValue("TargetMode", stringArray2, "Switch");
        this.swingValue = new BoolValue("Swing", true);
        this.keepSprintValue = new BoolValue("KeepSprint", true);
        this.airStopSprintValue = new BoolValue("AirStopSprint", true);
        this.noHitableCheckValue = new BoolValue("NoHitableCheck", true);
        String[] stringArray3 = new String[] {"Off", "More", "AfterTick", "Right", "UseItem", "LiquidBounceC08"};

        this.autoBlockValue = new ListValue("AutoBlock", stringArray3, "More");
        this.interactAutoBlockValue = new BoolValue("InteractAutoBlock", true);
        this.blockRateValue = new IntegerValue("BlockRate", 100, 1, 100);
        this.rayCastValue = new BoolValue("RayCast", true);
        this.rayCastIgnoredValue = new BoolValue("RayCastIgnored", false);
        this.livingRayCastValue = new BoolValue("LivingRayCast", true);
        this.aACValue = new BoolValue("AAC", false);
        this.not = new KillAura$MaxTurnSpeedValue(this, "MaxTurnSpeed", 180.0F, 0.0f, 180.0F);
        this.n = new KillAura$MinTurnSpeedValue(this, "MinTurnSpeed", 180.0F, 0.0f, 180.0F);
        String[] stringArray4 = new String[] {"Vanilla", "Other", "Center", "More", "MoreTest"};

        this.t = new ListValue("RotationMode", stringArray4, "Other");
        this.silentRotationValue = new BoolValue("SilentRotation", true);
        String[] stringArray5 = new String[] {"Off", "Strict", "Silent"};

        this.strafeValue = new ListValue("Strafe", stringArray5, "Off");
        this.randomCenterValue = new BoolValue("RandomCenter", true);
        this.outborderValue = new BoolValue("Outborder", false);
        this.fOVValue = new FloatValue("FOV", 180.0F, 0.0f, 180.0F);
        this.predictValue = new BoolValue("Predict", true);
        this.their = new KillAura$MaxPredictSizeValue(this, "MaxPredictSize", 1.0f, 0.1F, 5.0F);
        this.can = new KillAura$MinPredictSizeValue(this, "MinPredictSize", 1.0f, 0.1F, 5.0F);
        this.who = new FloatValue("FailRate", 0.0f, 0.0f, 100.0F);
        this.fakeSwingValue = new BoolValue("FakeSwing", true);
        this.noInvAttackValue = new BoolValue("NoInvAttack", false);
        this.would = new IntegerValue("NoInvDelay", 200, 0, 500);
        this.limitedMultiTargetsValue = new IntegerValue("LimitedMultiTargets", 0, 0, 50);
        String[] stringArray6 = new String[] {"Liquid", "FDP", "Block", "Jello", "Plat", "Red", "Sims", "None"};

        this.all = new ListValue("Mark", stringArray6, "FDP");
        this.lightningValue = new BoolValue("Lightning", false);
        String[] stringArray7 = new String[] { "Lightningbolt", "Criticals", "Blood", "Fire", "Water", "Smoke", "Flame", "Heart", "None" };

        this.make = new ListValue("HitEffect", stringArray7, "Always");
        this.lightingSoundValue = new BoolValue("LightingSound", true);
        this.fakeSharpValue = new BoolValue("FakeSharp", true);
        this.circleValue = new BoolValue("Circle", true);
        this.circleThicknessValue = new FloatValue("CircleThickness", 2.0f, 1.0f, 5.0F);
        this.circleAccuracyValue = new IntegerValue("CircleAccuracy", 15, 0, 60);

        this.prevTargetEntities = list = (List) new ArrayList();
        this.when = new Stopwatch();
        this.which = new Stopwatch();
        this.me = -1L;
    }

    static {
        be = new KillAuraCompanion(null);
    }

    public static final IExtractedFunctions with() {
        return MinecraftInstance.functions;
    }

    public static final boolean the(KillAura killAura, IEntity iEntity) {
        return killAura.the(iEntity);
    }

    public static final BoolValue the(KillAura killAura) {
        return killAura.livingRayCastValue;
    }

    public static final BoolValue be(KillAura killAura) {
        return killAura.rayCastIgnoredValue;
    }

    public static final BoolValue and(KillAura killAura) {
        return killAura.aACValue;
    }

    public static final boolean the(KillAura killAura, IEntityLivingBase iEntityLivingBase) {
        return killAura.isAlive(iEntityLivingBase);
    }

    public static final long of(KillAura killAura) {
        return killAura.them;
    }

    public static final void the(KillAura killAura, long l) {
        killAura.them = l;
    }

    public static final FloatValue a(KillAura killAura) {
        return killAura.can;
    }

    public static final FloatValue in(KillAura killAura) {
        return killAura.their;
    }

    public static final Object on() {
        return the;
    }

    public static final void the(Object value) {
        the = value;
    }
}
