package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.awt.AWTException;
import java.awt.Color;
import java.awt.Robot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.TypeCastException;
import kotlin.Unit;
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
import net.ccbluex.liquidbounce.features.module.modules.player.Blink;
import net.ccbluex.liquidbounce.features.module.modules.render.Animations;
import net.ccbluex.liquidbounce.features.module.modules.render.FreeCam;
import net.ccbluex.liquidbounce.injection.backend.EntityImpl;
import net.ccbluex.liquidbounce.injection.backend.EntityPlayerImpl;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.entity.EntityRaycastUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityUtils;
import net.ccbluex.liquidbounce.utils.jvm.JvmCompare;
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
import net.minecraft.client.particle.ParticleManager;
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
        name = "KillAura2",
        description = "Automatically attacks targets around you.",
        category = ModuleCategory.COMBAT,
        autoDisableMode = Module$AutoDisableMode.WORLDCHANGE)
public final class KillAura2 extends Module {
    private IEntityLivingBase and;
    private final IntegerValue of;
    private final IntegerValue a;
    private final IntegerValue hurtTimeValue;
    private final FloatValue cooldownValue;
    private final IntegerValue switchDelayValue;
    private final FloatValue rangeValue;
    private final FloatValue throughWallsRangeValue;
    private final FloatValue rangeSprintReducementValue;
    private final ListValue priorityValue;
    private final ListValue targetModeValue;
    private final BoolValue swingValue;
    @NotNull private final BoolValue keepSprintValue;
    @NotNull private final ListValue autoBlockValue;
    private final BoolValue interactAutoBlockValue;
    private final IntegerValue blockRateValue;
    private final BoolValue rayCastValue;
    private final BoolValue rayCastIgnoredValue;
    private final BoolValue livingRayCastValue;
    private final BoolValue aACValue;
    private final FloatValue we;
    private final FloatValue his;
    private final ListValue rotationModeValue;
    private final BoolValue silentRotationValue;
    private final ListValue strafeValue;
    private final BoolValue randomCenterValue;
    private final BoolValue outborderValue;
    private final FloatValue fOVValue;
    private final BoolValue predictValue;
    private final FloatValue as;
    private final FloatValue what;
    private final FloatValue failRateValue;
    private final BoolValue fakeSwingValue;
    private final BoolValue noInvAttackValue;
    private final IntegerValue noInvDelayValue;
    private final IntegerValue limitedMultiTargetsValue;
    private final BoolValue lightningBoltValue;
    private final ListValue would;
    private final ListValue hitEffectValue;
    private final BoolValue lightingSoundValue;
    private final BoolValue fakeSharpValue;
    private final BoolValue circleValue;
    private final IntegerValue circleRedValue;
    private final IntegerValue circleGreenValue;
    private final IntegerValue circleBlueValue;
    private final IntegerValue circleAlphaValue;
    private final FloatValue one;
    @Nullable private IEntityLivingBase time;
    private IEntityLivingBase there;
    private boolean year;
    private final List<Integer> prevTargetEntities;
    private final Stopwatch think;
    private final Stopwatch when;
    private long which;
    private int clicks;
    private long some;
    private boolean me;
    @NotNull public static Object the;
    public static final KillAura2Companion be;

    @NotNull
    public final BoolValue getKeepSprintValue() {
        return this.keepSprintValue;
    }

    @NotNull
    public final ListValue getAutoBlockValue() {
        return this.autoBlockValue;
    }

    @Nullable
    public final IEntityLivingBase getTarget() {
        return this.time;
    }

    public final void the(@Nullable IEntityLivingBase iEntityLivingBase) {
        this.time = iEntityLivingBase;
    }

    public final boolean of() {
        return this.me;
    }

    public final void setBlockingStatus(boolean flag) {
        this.me = flag;
    }

    @Override
    public void onEnable() {
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        if (MinecraftInstance.mc.getTheWorld() != null) {
            this.I();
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

        this.think.the();

        this.clicks = 0;
        this.recoveredMethod_caa6c13ec9d2();
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");

        if (motionEvent.be() != EventState.POST) {
            if (!StringsKt__StringsJVMKt.equals((String)((Value) this.strafeValue).get(), "Off", true)) {
                return;
            }

            this.a();
            return;
        }

        if (this.time == null) {
            return;
        }

        if (this.there == null) {
            return;
        }
        this.that();

        if (StringsKt__StringsJVMKt.equals((String)((Value) this.autoBlockValue).get(), "AACBy1.12.2", true)) {
            MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().setPressed(true);
        }

        if (StringsKt__StringsJVMKt.equals((String)((Value) this.autoBlockValue).get(), "Old1.8.9", true)) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(new WBlockPos(-1, -1, -1), 255, null, 0.0f, 0.0f, 0.0f));
        }

        if (StringsKt__StringsJVMKt.equals((String)((Value) this.autoBlockValue).get(), "Hyt1.12.2", true)) {
            return;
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

        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.getHeldItem() == null) {
            return;
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack = player2.getHeldItem();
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
    }

    @EventTarget
    public final void onStrafe(@NotNull StrafeEvent strafeEvent) {
        Intrinsics.checkParameterIsNotNull(strafeEvent, "");

        if (StringsKt__StringsJVMKt.equals((String)((Value) this.strafeValue).get(), "Off", true)) {
            return;
        }

        this.a();

        if (this.there == null) {
            return;
        }
        if (RotationUtils.the == null) {
            return;
        }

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
                    break;
                }
            case "strict":
                {
                    Rotation rotation;

                    Rotation rotation2 = RotationUtils.the;
                    if (rotation2 == null) {
                        return;
                    }

                    float f = (rotation = rotation2).and();

                    float floatValue = strafeEvent.and();

                    float floatValue2 = strafeEvent.of();

                    float floatValue3 = strafeEvent.a();
                    float floatValue4 = floatValue * floatValue + floatValue2 * floatValue2;
                    if (floatValue4 >= 1.0E-4F) {
                        IEntityPlayerSP player;

                        if ((floatValue4 = (float) Math.sqrt(floatValue4)) < 1.0f) {
                            floatValue4 = 1.0f;
                        }
                        floatValue4 = floatValue3 / floatValue4;
                        floatValue *= floatValue4;
                        floatValue2 *= floatValue4;
                        float floatValue5 = (float) ((double) f * 3.141592653589793D / 180.0D);

                        float floatValue6 = (float) Math.sin(floatValue5);

                        floatValue5 = (float) Math.cos((float)((double) f * 3.141592653589793D / 180.0D));
                        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }
                        IEntityPlayerSP player3 = player = player2;
                        player3.setMotionX(player3.getMotionX() + (double)(floatValue * floatValue5 - floatValue2 * floatValue6));
                        IEntityPlayerSP player4 = player;
                        player4.setMotionZ(player4.getMotionZ() + (double)(floatValue2 * floatValue5 + floatValue * floatValue6));
                    }

                    ((CancellableEvent) strafeEvent).be();
                    return;
                }
        }

        this.a();

        RotationUtils.the.applyStrafeToPlayer(strafeEvent);

        ((CancellableEvent) strafeEvent).be();
    }

    public final void a() {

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
        if (!KillAura2.the(this, player2)) {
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

            Number number = (Number) ((Value) this.noInvDelayValue).get();

            if (System.currentTimeMillis() - this.some < number.longValue()) {
                return;
            }
        }
        this.I();

        if (this.time == null) {
            this.recoveredMethod_caa6c13ec9d2();
            return;
        }

        this.there = this.time;

        if (StringsKt__StringsJVMKt.equals((String)((Value) this.targetModeValue).get(), "Switch", true)) {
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
        if (this.lightningBoltValue.get() && this.time != null) {
            IEntityLivingBase and;
            if (this.and == null) {
                and = this.time;
            } else {
                final IEntityLivingBase and2 = this.and;
                if (and2 == null) {
                    Intrinsics.throwNpe();
                }
                if (and2.getHealth() <= 0) {
                    final INetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler2();
                    final World p_i46780_1_ = MinecraftInstance.mc2.field_71441_e;
                    final IEntityLivingBase and3 = this.and;
                    if (and3 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posX = and3.getPosX();
                    final IEntityLivingBase and4 = this.and;
                    if (and4 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posY = and4.getPosY();
                    final IEntityLivingBase and5 = this.and;
                    if (and5 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandler2.func_147292_a(new SPacketSpawnGlobalEntity(new EntityLightningBolt(p_i46780_1_, posX, posY, and5.getPosZ(), true)));
                    if (this.lightingSoundValue.get()) {
                        MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.impact", 0.5F);
                    }
                }
                and = this.time;
            }
            this.and = and;
        }
        final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
        if (thePlayer == null) {
            Intrinsics.throwNpe();
        }
        boolean b2 = false;
        boolean b;

        if (!thePlayer.isSpectator()) {
            final IEntityPlayerSP thePlayer2 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer2 == null) {
                Intrinsics.throwNpe();
            }
            if (the(this, thePlayer2)
                    && !LiquidBounce.INSTANCE.getModuleManager().getModule(Blink.class).getState()
                    && !LiquidBounce.INSTANCE.getModuleManager().getModule(FreeCam.class).getState()) {
                b = b2 = false;

            } else {
                b = b2 = true;
            }
        } else {
            b = b2 = true;
        }

        if (b2 || b) {
            this.time = null;
            this.there = null;
            this.year = false;
            this.recoveredMethod_caa6c13ec9d2();
            return;
        }
        if (this.noInvAttackValue.get()
                && (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())
                        || System.currentTimeMillis() - this.some
                                < ((Number) this.noInvDelayValue.get()).longValue())) {
            this.time = null;
            this.there = null;
            this.year = false;
            if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
                this.some = System.currentTimeMillis();
            }
            return;
        }
        if (this.time != null && this.there != null) {
            final IEntityPlayerSP thePlayer3 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer3 == null) {
                Intrinsics.throwNpe();
            }
            if (thePlayer3.getCooledAttackStrength(0.0f)
                    >= ((Number) this.cooldownValue.get()).floatValue()) {
                while (this.clicks > 0) {
                    this.it();
                    --this.clicks;
                }
            }
        }
    }

    @EventTarget
    public final void onRender3D(@NotNull final Render3DEvent value) {
        Intrinsics.checkParameterIsNotNull(value, "");

        if ((boolean) this.circleValue.get()) {
            GL11.glPushMatrix();
            final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
            if (thePlayer == null) {
                Intrinsics.throwNpe();
            }
            final double lastTickPosX = thePlayer.getLastTickPosX();
            final IEntityPlayerSP thePlayer2 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer2 == null) {
                Intrinsics.throwNpe();
            }
            final double posX = thePlayer2.getPosX();
            final IEntityPlayerSP thePlayer3 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer3 == null) {
                Intrinsics.throwNpe();
            }
            final double x =
                    lastTickPosX
                            + (posX - thePlayer3.getLastTickPosX())
                                    * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosX();
            final IEntityPlayerSP thePlayer4 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer4 == null) {
                Intrinsics.throwNpe();
            }
            final double lastTickPosY = thePlayer4.getLastTickPosY();
            final IEntityPlayerSP thePlayer5 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer5 == null) {
                Intrinsics.throwNpe();
            }
            final double posY = thePlayer5.getPosY();
            final IEntityPlayerSP thePlayer6 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer6 == null) {
                Intrinsics.throwNpe();
            }
            final double y =
                    lastTickPosY
                            + (posY - thePlayer6.getLastTickPosY())
                                    * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosY();
            final IEntityPlayerSP thePlayer7 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer7 == null) {
                Intrinsics.throwNpe();
            }
            final double lastTickPosZ = thePlayer7.getLastTickPosZ();
            final IEntityPlayerSP thePlayer8 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer8 == null) {
                Intrinsics.throwNpe();
            }
            final double posZ = thePlayer8.getPosZ();
            final IEntityPlayerSP thePlayer9 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer9 == null) {
                Intrinsics.throwNpe();
            }
            GL11.glTranslated(
                    x,
                    y,
                    lastTickPosZ
                            + (posZ - thePlayer9.getLastTickPosZ())
                                    * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosZ());
            GL11.glEnable(3042);
            GL11.glEnable(2848);
            GL11.glDisable(3553);
            GL11.glDisable(2929);
            GL11.glBlendFunc(770, 771);
            GL11.glLineWidth(((Number) this.one.get()).floatValue());
            GL11.glColor4f(
                    ((Number) this.circleRedValue.get()).intValue() / 255.0F,
                    ((Number) this.circleGreenValue.get()).intValue() / 255.0F,
                    ((Number) this.circleBlueValue.get()).intValue() / 255.0F,
                    ((Number) this.circleAlphaValue.get()).intValue() / 255.0F);
            GL11.glRotatef(90.0F, 1.0f, 0.0f, 0.0f);
            GL11.glBegin(3);
            final IntProgression step2 = RangesKt___RangesKt.step(new IntRange(0, 360), 5);
            int first = step2.getFirst();
            final int last = step2.getLast();
            final int step3 = step2.getStep();
            final int first3 = first;

            if ((step3 >= 0)) {
                if ((first3 <= last)) {

                    while (true) {
                        GL11.glVertex2f(
                                (float) Math.cos(first * 3.141592653589793D / 180.0D)
                                        * ((Number) this.rangeValue.get()).floatValue(),
                                (float) Math.sin(first * 3.141592653589793D / 180.0D)
                                        * ((Number) this.rangeValue.get()).floatValue());
                        if (first == last) {
                            break;
                        }
                        first += step3;
                    }
                }
            } else {
                if ((first3 >= last)) {

                    while (true) {
                        GL11.glVertex2f(
                                (float) Math.cos(first * 3.141592653589793D / 180.0D)
                                        * ((Number) this.rangeValue.get()).floatValue(),
                                (float) Math.sin(first * 3.141592653589793D / 180.0D)
                                        * ((Number) this.rangeValue.get()).floatValue());
                        if (first == last) {
                            break;
                        }
                        first += step3;
                    }
                }
            }

            GL11.glEnd();
            GL11.glDisable(3042);
            GL11.glEnable(3553);
            GL11.glEnable(2929);
            GL11.glDisable(2848);
            GL11.glPopMatrix();
        }
        final IEntityPlayerSP thePlayer10 = MinecraftInstance.mc.getThePlayer();
        if (thePlayer10 == null) {
            Intrinsics.throwNpe();
        }
        boolean b;

        if (!thePlayer10.isSpectator()) {
            final IEntityPlayerSP thePlayer11 = MinecraftInstance.mc.getThePlayer();
            if (thePlayer11 == null) {
                Intrinsics.throwNpe();
            }
            if (the(this, thePlayer11)
                    && !LiquidBounce.INSTANCE.getModuleManager().getModule(Blink.class).getState()
                    && !LiquidBounce.INSTANCE.getModuleManager().getModule(FreeCam.class).getState()) {
                b = false;

            } else {
                b = true;
            }
        } else {
            b = true;
        }

        if (b) {
            this.time = null;
            this.there = null;
            this.year = false;
            this.recoveredMethod_caa6c13ec9d2();
            return;
        }

        if (this.noInvAttackValue.get()
                && !(!MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())
                        && System.currentTimeMillis() - this.some
                                >= ((Number) this.noInvDelayValue.get()).longValue())) {
            this.time = null;
            this.there = null;
            this.year = false;
            if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
                this.some = System.currentTimeMillis();
            }
            return;
        }

        if (this.time == null) {
            return;
        }
        final String s = (String) this.hitEffectValue.get();
        if (s == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final String lowerCase = s.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "");

        switch (lowerCase) {
            case "lightningbolt":
                {
                    final INetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler2();
                    final World p_i46780_1_ = MinecraftInstance.mc2.field_71441_e;
                    final IEntityLivingBase time = this.time;
                    if (time == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posX2 = time.getPosX();
                    final IEntityLivingBase time2 = this.time;
                    if (time2 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posY2 = time2.getPosY();
                    final IEntityLivingBase time3 = this.time;
                    if (time3 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandler2.func_147292_a(new SPacketSpawnGlobalEntity(new EntityLightningBolt(p_i46780_1_, posX2, posY2, time3.getPosZ(), true)));
                    if (!(boolean) this.lightingSoundValue.get()) {
                        break;
                    }
                    MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.impact", 1.0f);
                    MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.thunder", 1.0f);
                    break;
                }
            case "blood":
                {
                    for (int intValue = 10, i = 0; i < intValue; ++i) {
                        final ParticleManager field_71452_i = MinecraftInstance.mc2.field_71452_i;
                        final int func_179348_c = EnumParticleTypes.BLOCK_CRACK.func_179348_c();
                        final IEntityLivingBase time4 = this.time;
                        if (time4 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double posX3 = time4.getPosX();
                        final IEntityLivingBase time5 = this.time;
                        if (time5 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double posY3 = time5.getPosY();
                        final IEntityLivingBase time6 = this.time;
                        if (time6 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double p_spawnEffectParticle_4_ = posY3 + time6.getHeight() / 2;
                        final IEntityLivingBase time7 = this.time;
                        if (time7 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double posZ2 = time7.getPosZ();
                        final IEntityLivingBase time8 = this.time;
                        if (time8 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double p_spawnEffectParticle_8_ = time8.getMotionX() + RandomUtils.the.nextFloat(-0.5F, 0.5F);
                        final IEntityLivingBase time9 = this.time;
                        if (time9 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double p_spawnEffectParticle_10_ = time9.getMotionY() + RandomUtils.the.nextFloat(-0.5F, 0.5F);
                        final IEntityLivingBase time10 = this.time;
                        if (time10 == null) {
                            Intrinsics.throwNpe();
                        }
                        final double p_spawnEffectParticle_12_ = time10.getMotionZ() + RandomUtils.the.nextFloat(-0.5F, 0.5F);
                        final int[] p_spawnEffectParticle_14_ = {0};

                        final Block field_150451_bX = Blocks.field_150451_bX;
                        Intrinsics.checkExpressionValueIsNotNull(field_150451_bX, "");
                        p_spawnEffectParticle_14_[0] = Block.func_176210_f(field_150451_bX.func_176223_P());
                        field_71452_i.func_178927_a(
                                func_179348_c,
                                posX3,
                                p_spawnEffectParticle_4_,
                                posZ2,
                                p_spawnEffectParticle_8_,
                                p_spawnEffectParticle_10_,
                                p_spawnEffectParticle_12_,
                                p_spawnEffectParticle_14_);
                        final Unit instance = Unit.INSTANCE;
                    }
                    break;
                }
        }
        final String s3 = (String) this.would.get();
        if (s3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final String lowerCase2 = s3.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "");

        switch (lowerCase2) {
            case "red":
                {
                    final IEntityLivingBase time11 = this.time;
                    if (time11 == null) {
                        Intrinsics.throwNpe();
                    }
                    final IEntity entity = time11;
                    final IEntityLivingBase time12 = this.time;
                    if (time12 == null) {
                        Intrinsics.throwNpe();
                    }
                    RenderUtilities.the(entity, (time12.getHurtTime() > 0) ? new Color(124, 215, 255, 255) : new Color(255, 255, 255, 255));
                    break;
                }
            case "jello":
                {
                    final int intValue2 = (int) (System.currentTimeMillis() % 2000);
                    final boolean b2 = intValue2 > 1000;
                    final double doubleValue = intValue2 / 1000.0D;
                    double doubleValue2;
                    if (b2) {
                        doubleValue2 = doubleValue - 1;
                    } else {
                        doubleValue2 = 1 - doubleValue;
                    }
                    final double in = EaseUtils.the.in(doubleValue2);
                    final List list = new ArrayList();
                    final IEntityLivingBase time13 = this.time;
                    if (time13 == null) {
                        Intrinsics.throwNpe();
                    }
                    final IAxisAlignedBB entityBoundingBox = time13.getEntityBoundingBox();
                    final double doubleValue3 = entityBoundingBox.getMaxX() - entityBoundingBox.getMinX();
                    final double doubleValue4 = entityBoundingBox.getMaxY() - entityBoundingBox.getMinY();
                    final IEntityLivingBase time14 = this.time;
                    if (time14 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosX2 = time14.getLastTickPosX();
                    final IEntityLivingBase time15 = this.time;
                    if (time15 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posX4 = time15.getPosX();
                    final IEntityLivingBase time16 = this.time;
                    if (time16 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double doubleValue5 = lastTickPosX2 + (posX4 - time16.getLastTickPosX()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                    final IEntityLivingBase time17 = this.time;
                    if (time17 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosY2 = time17.getLastTickPosY();
                    final IEntityLivingBase time18 = this.time;
                    if (time18 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posY4 = time18.getPosY();
                    final IEntityLivingBase time19 = this.time;
                    if (time19 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double doubleValue6 = lastTickPosY2 + (posY4 - time19.getLastTickPosY()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                    double doubleValue7;
                    if (!b2) {
                        doubleValue7 = doubleValue6 + 0.5D;
                    } else {
                        doubleValue7 = doubleValue6 - 0.5D;
                    }
                    final IEntityLivingBase time20 = this.time;
                    if (time20 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosZ2 = time20.getLastTickPosZ();
                    final IEntityLivingBase time21 = this.time;
                    if (time21 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posZ3 = time21.getPosZ();
                    final IEntityLivingBase time22 = this.time;
                    if (time22 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double doubleValue8 = lastTickPosZ2 + (posZ3 - time22.getLastTickPosZ()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                    final IntProgression step4 = RangesKt___RangesKt.step(new IntRange(0, 360), 7);
                    int first2 = step4.getFirst();
                    final int last2 = step4.getLast();
                    final int step5 = step4.getStep();
                    final int first22 = first2;

                    if ((step5 < 0)) {
                        if ((first22 >= last2)) {

                            while (true) {
                                list.add(
                                        new WVec3(
                                                doubleValue5
                                                        - Math.sin(first2 * 3.141592653589793D / 180.0F)
                                                                * doubleValue3,
                                                doubleValue7 + doubleValue4 * in,
                                                doubleValue8
                                                        + Math.cos(first2 * 3.141592653589793D / 180.0F)
                                                                * doubleValue3));
                                if (first2 == last2) {
                                    break;
                                }
                                first2 += step5;
                            }
                        }
                    } else {
                        if ((first22 <= last2)) {

                            while (true) {
                                list.add(
                                        new WVec3(
                                                doubleValue5
                                                        - Math.sin(first2 * 3.141592653589793D / 180.0F)
                                                                * doubleValue3,
                                                doubleValue7 + doubleValue4 * in,
                                                doubleValue8
                                                        + Math.cos(first2 * 3.141592653589793D / 180.0F)
                                                                * doubleValue3));
                                if (first2 == last2) {
                                    break;
                                }
                                first2 += step5;
                            }
                        }
                    }

                    list.add(list.get(0));
                    MinecraftInstance.mc.getEntityRenderer().disableLightmap();
                    GL11.glPushMatrix();
                    GL11.glDisable(3553);
                    GL11.glBlendFunc(770, 771);
                    GL11.glEnable(2848);
                    GL11.glEnable(3042);
                    GL11.glDisable(2929);
                    GL11.glBegin(3);
                    final double doubleValue9 = ((in <= 0.5D) ? in : (1 - in)) * 2;
                    final double doubleValue10 = doubleValue4 / 60 * 20 * (1 - doubleValue9) * (b2 ? -1 : 1);
                    for (int j = 0; j <= 20; j -= 6, j += 7) {
                        double doubleValue11 = doubleValue4 / 60.0F * j * doubleValue9;
                        if (b2) {
                            doubleValue11 = -doubleValue11;
                        }
                        final WVec3 wVec3 = (WVec3) list.get(0);
                        GL11.glVertex3d(
                                wVec3.getXCoord()
                                        - MinecraftInstance.mc.getRenderManager().getViewerPosX(),
                                wVec3.getYCoord()
                                        - doubleValue11
                                        - doubleValue10
                                        - MinecraftInstance.mc.getRenderManager().getViewerPosY(),
                                wVec3.getZCoord()
                                        - MinecraftInstance.mc.getRenderManager().getViewerPosZ());
                        GL11.glColor4f(1.0f, 1.0f, 1.0f, 0.7F * (j / 20.0F));
                        for (final WVec3 wVec4 : (Iterable<WVec3>) list) {
                            GL11.glVertex3d(
                                    wVec4.getXCoord()
                                            - MinecraftInstance.mc.getRenderManager().getViewerPosX(),
                                    wVec4.getYCoord()
                                            - doubleValue11
                                            - doubleValue10
                                            - MinecraftInstance.mc.getRenderManager().getViewerPosY(),
                                    wVec4.getZCoord()
                                            - MinecraftInstance.mc.getRenderManager().getViewerPosZ());
                        }
                        GL11.glColor4f(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    GL11.glEnd();
                    GL11.glEnable(2929);
                    GL11.glDisable(2848);
                    GL11.glDisable(3042);
                    GL11.glEnable(3553);
                    GL11.glPopMatrix();
                    break;
                }
            case "fdp":
                {
                    final int intValue3 = (int) (System.currentTimeMillis() % 1500);
                    final boolean b3 = intValue3 > 750;
                    final double doubleValue12 = intValue3 / 750.0D;
                    double doubleValue13;
                    if (b3) {
                        doubleValue13 = doubleValue12 - 1;
                    } else {
                        doubleValue13 = 1 - doubleValue12;
                    }
                    final double in2 = EaseUtils.the.in(doubleValue13);
                    GL11.glPushMatrix();
                    GL11.glDisable(3553);
                    GL11.glEnable(2848);
                    GL11.glEnable(2881);
                    GL11.glEnable(2832);
                    GL11.glEnable(3042);
                    GL11.glBlendFunc(770, 771);
                    GL11.glHint(3154, 4354);
                    GL11.glHint(3155, 4354);
                    GL11.glHint(3153, 4354);
                    GL11.glDisable(2929);
                    GL11.glDepthMask(false);
                    final IEntityLivingBase time23 = this.time;
                    if (time23 == null) {
                        Intrinsics.throwNpe();
                    }
                    final IAxisAlignedBB entityBoundingBox2 = time23.getEntityBoundingBox();
                    final double doubleValue14 = entityBoundingBox2.getMaxX() - entityBoundingBox2.getMinX() + 0.3D;
                    final double doubleValue15 = entityBoundingBox2.getMaxY() - entityBoundingBox2.getMinY();
                    final IEntityLivingBase time24 = this.time;
                    if (time24 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosX3 = time24.getLastTickPosX();
                    final IEntityLivingBase time25 = this.time;
                    if (time25 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posX5 = time25.getPosX();
                    final IEntityLivingBase time26 = this.time;
                    if (time26 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double doubleValue16 =
                            lastTickPosX3
                                    + (posX5 - time26.getLastTickPosX()) * value.getPartialTicks()
                                    - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                    final IEntityLivingBase time27 = this.time;
                    if (time27 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosY3 = time27.getLastTickPosY();
                    final IEntityLivingBase time28 = this.time;
                    if (time28 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posY5 = time28.getPosY();
                    final IEntityLivingBase time29 = this.time;
                    if (time29 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double y2 =
                            lastTickPosY3
                                    + (posY5 - time29.getLastTickPosY()) * value.getPartialTicks()
                                    - MinecraftInstance.mc.getRenderManager().getViewerPosY()
                                    + doubleValue15 * in2;
                    final IEntityLivingBase time30 = this.time;
                    if (time30 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosZ3 = time30.getLastTickPosZ();
                    final IEntityLivingBase time31 = this.time;
                    if (time31 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posZ4 = time31.getPosZ();
                    final IEntityLivingBase time32 = this.time;
                    if (time32 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double doubleValue17 =
                            lastTickPosZ3
                                    + (posZ4 - time32.getLastTickPosZ()) * value.getPartialTicks()
                                    - MinecraftInstance.mc.getRenderManager().getViewerPosZ();
                    GL11.glLineWidth((float) (doubleValue14 * 5.0F));
                    GL11.glBegin(3);
                    for (int k = 0; k <= 360; k -= 2, k += 3) {
                        final IEntityPlayerSP thePlayer12 = MinecraftInstance.mc.getThePlayer();
                        if (thePlayer12 == null) {
                            Intrinsics.throwNpe();
                        }
                        final Color color = new Color(Color.HSBtoRGB((float)(thePlayer12.getTicksExisted() / 70.0D + Math.sin(k / 50.0D * 1.75D)) % 1.0f, 0.7F, 1.0f));
                        GL11.glColor3f(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F);
                        GL11.glVertex3d(
                                doubleValue16
                                        + doubleValue14 * Math.cos(k * 6.283185307179586D / 45.0D),
                                y2,
                                doubleValue17
                                        + doubleValue14 * Math.sin(k * 6.283185307179586D / 45.0D));
                    }
                    GL11.glEnd();
                    GL11.glDepthMask(true);
                    GL11.glEnable(2929);
                    GL11.glDisable(2848);
                    GL11.glDisable(2881);
                    GL11.glEnable(2832);
                    GL11.glEnable(3553);
                    GL11.glPopMatrix();
                    break;
                }
            case "liquid":
                {
                    final IEntityLivingBase time33 = this.time;
                    if (time33 == null) {
                        Intrinsics.throwNpe();
                    }
                    final IEntity entity2 = time33;
                    final IEntityLivingBase time34 = this.time;
                    if (time34 == null) {
                        Intrinsics.throwNpe();
                    }
                    RenderUtilities.the(entity2, (time34.getHurtTime() <= 0) ? new Color(37, 126, 255, 170) : new Color(255, 0, 0, 170));
                    break;
                }
            case "sims":
                {
                    GL11.glPushMatrix();
                    final IEntityLivingBase time35 = this.time;
                    if (time35 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosX4 = time35.getLastTickPosX();
                    final IEntityLivingBase time36 = this.time;
                    if (time36 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posX6 = time36.getPosX();
                    final IEntityLivingBase time37 = this.time;
                    if (time37 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double x2 = lastTickPosX4 + (posX6 - time37.getLastTickPosX()) * value.getPartialTicks() - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                    final IEntityLivingBase time38 = this.time;
                    if (time38 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosY4 = time38.getLastTickPosY();
                    final IEntityLivingBase time39 = this.time;
                    if (time39 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posY6 = time39.getPosY();
                    final IEntityLivingBase time40 = this.time;
                    if (time40 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double doubleValue18 =
                            lastTickPosY4
                                    + (posY6 - time40.getLastTickPosY()) * value.getPartialTicks()
                                    - MinecraftInstance.mc.getRenderManager().getViewerPosY();
                    final IEntityLivingBase time41 = this.time;
                    if (time41 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double y3 = doubleValue18 + time41.getHeight() * 1.1D;
                    final IEntityLivingBase time42 = this.time;
                    if (time42 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double lastTickPosZ4 = time42.getLastTickPosZ();
                    final IEntityLivingBase time43 = this.time;
                    if (time43 == null) {
                        Intrinsics.throwNpe();
                    }
                    final double posZ5 = time43.getPosZ();
                    final IEntityLivingBase time44 = this.time;
                    if (time44 == null) {
                        Intrinsics.throwNpe();
                    }
                    GL11.glTranslated(
                            x2,
                            y3,
                            lastTickPosZ4
                                    + (posZ5 - time44.getLastTickPosZ()) * value.getPartialTicks()
                                    - MinecraftInstance.mc.getRenderManager().getViewerPosZ());
                    final IEntityLivingBase time45 = this.time;
                    if (time45 == null) {
                        Intrinsics.throwNpe();
                    }
                    GL11.glRotatef(-time45.getWidth(), 0.0f, 1.0f, 0.0f);
                    final IEntityPlayerSP thePlayer13 = MinecraftInstance.mc.getThePlayer();
                    if (thePlayer13 == null) {
                        Intrinsics.throwNpe();
                    }
                    GL11.glRotatef((thePlayer13.getTicksExisted() + MinecraftInstance.mc.getTimer().getRenderPartialTicks()) * 5, 0.0f, 1.0f, 0.0f);
                    final IEntityLivingBase time46 = this.time;
                    if (time46 == null) {
                        Intrinsics.throwNpe();
                    }
                    RenderUtilities.the((time46.getHurtTime() > 0) ? new Color(255, 0, 0) : new Color(80, 255, 80));
                    RenderUtilities.be(1.5F);
                    final Cylinder cylinder = new Cylinder();
                    GL11.glRotatef(-90.0F, 1.0f, 0.0f, 0.0f);
                    cylinder.draw(0.0f, 0.15F, 0.3F, 4, 1);
                    cylinder.setDrawStyle(100012);
                    GL11.glTranslated(0.0, 0.0, 0.3D);
                    cylinder.draw(0.15F, 0.0f, 0.3F, 4, 1);
                    GL11.glRotatef(90.0F, 0.0f, 0.0f, 1.0f);
                    GL11.glTranslated(0.0, 0.0, -0.3D);
                    cylinder.draw(0.0f, 0.15F, 0.3F, 4, 1);
                    GL11.glTranslated(0.0, 0.0, 0.3D);
                    cylinder.draw(0.15F, 0.0f, 0.3F, 4, 1);
                    RenderUtilities.on();
                    GL11.glPopMatrix();
                    break;
                }
            case "block":
                {
                    final IEntityLivingBase time47 = this.time;
                    if (time47 == null) {
                        Intrinsics.throwNpe();
                    }
                    final IAxisAlignedBB entityBoundingBox3 = time47.getEntityBoundingBox();
                    final IEntityLivingBase time48 = this.time;
                    if (time48 == null) {
                        Intrinsics.throwNpe();
                    }
                    time48.setEntityBoundingBox(entityBoundingBox3.expand(0.2D, 0.2D, 0.2D));
                    final IEntityLivingBase time49 = this.time;
                    if (time49 == null) {
                        Intrinsics.throwNpe();
                    }
                    final IEntity entity3 = time49;
                    final IEntityLivingBase time50 = this.time;
                    if (time50 == null) {
                        Intrinsics.throwNpe();
                    }
                    RenderUtilities.the(entity3, (time50.getHurtTime() > 0) ? Color.RED : Color.GREEN, true);
                    final IEntityLivingBase time51 = this.time;
                    if (time51 == null) {
                        Intrinsics.throwNpe();
                    }
                    time51.setEntityBoundingBox(entityBoundingBox3);
                    break;
                }
            case "plat":
                {
                    final IEntityLivingBase time52 = this.time;
                    if (time52 == null) {
                        Intrinsics.throwNpe();
                    }
                    RenderUtilities.the(time52, this.year ? new Color(37, 126, 255, 70) : new Color(255, 0, 0, 70));
                    break;
                }
        }
        if (this.there != null && this.think.the(this.which)) {
            final IEntityLivingBase there = this.there;
            if (there == null) {
                Intrinsics.throwNpe();
            }
            if (there.getHurtTime() <= ((Number) this.hurtTimeValue.get()).intValue()) {
                ++this.clicks;
                this.think.the();
                this.which = DualClockTimer.be(((Number) this.a.get()).intValue(), ((Number) this.of.get()).intValue());
            }
        }
    }

    @EventTarget
    public final void onEntityMove(@NotNull EntityMovementEvent entityMovementEvent) {
        Intrinsics.checkParameterIsNotNull(entityMovementEvent, "");

        IEntity iEntity = entityMovementEvent.the();

        if (this.time != null && !(Intrinsics.areEqual(iEntity, this.there) ^ true)) {
            this.that();
            return;
        }
    }

    private final void it() {
        if (this.time != null && this.there != null) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player != null) {
                IWorldClient world = MinecraftInstance.mc.getTheWorld();
                if (world != null) {
                    IWorldClient world2;
                    boolean swing;
                    boolean flag;
                    boolean flag2;
                    boolean flag3;

                    world2 = world;
                    float floatValue = ((Number) this.failRateValue.get()).floatValue();
                    swing = (Boolean) this.swingValue.get();
                    flag = StringsKt__StringsJVMKt.equals((String) this.targetModeValue.get(), "Multi", true);
                    flag2 = (Boolean) this.aACValue.get() && MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen());
                    if (floatValue > 0) {
                        Random random = new Random();
                        byte byteValue = 100;
                        if (random.nextInt(byteValue) <= floatValue) {
                            flag3 = true;

                        } else {
                            flag3 = false;
                        }
                    } else {
                        flag3 = false;
                    }

                    boolean flag4 = flag3;
                    if (flag2) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
                    }

                    if (this.year && !flag4) {
                        if (!flag) {
                            if (this.there == null) {
                                Intrinsics.throwNpe();
                            }

                            this.be(this.there);
                        } else {
                            int intValue = 0;
                            Iterator iterator = world2.getLoadedEntityList().iterator();

                            while (iterator.hasNext()) {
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

                        Stopwatch when = this.when;

                        long longValue = ((Number) this.switchDelayValue.get()).intValue();

                        if (!(!when.the(longValue)
                                && Intrinsics.areEqual((String) this.targetModeValue.get(), "Switch"))) {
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

                            this.when.the();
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

                        if (swing && !(!(Boolean) this.fakeSwingValue.get() && !flag4)) {
                            player.swingItem();
                        }
                    }

                    if (flag2) {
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

    private final void I() {
        this.time = null;
        final int intValue = ((Number) this.hurtTimeValue.get()).intValue();
        final float floatValue = ((Number) this.fOVValue.get()).floatValue();
        final boolean equals = StringsKt__StringsJVMKt.equals((String) this.targetModeValue.get(), "Switch", true);
        final List list = new ArrayList();
        final IWorldClient theWorld = MinecraftInstance.mc.getTheWorld();
        if (theWorld == null) {
            Intrinsics.throwNpe();
        }

        final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
        if (thePlayer == null) {
            Intrinsics.throwNpe();
        }

        for (IEntity entity : theWorld.getLoadedEntityList()) {
            if (!MinecraftInstance.classProvider.isEntityLivingBase(entity)) {
                continue;
            }
            if (!this.the(entity)) {
                continue;
            }
            if (equals && this.prevTargetEntities.contains(entity.getEntityId())) {
                continue;
            }
            final double the = EntityUtils.the(thePlayer, entity);
            final double the2 = RotationUtils.the(entity);
            final double n = JvmCompare.dcmpg(the, (double) this.getMaxRange());
            if (n > 0) {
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
            case "distance":
                {
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>) list, new KillAura2DistanceComparator(thePlayer));
                    }
                    break;
                }
            case "health":
                {
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>) list, new KillAura2HealthComparator());
                    }
                    break;
                }
            case "livingtime":
                {
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>) list, new KillAura2AgeComparator());
                    }
                    break;
                }
            case "direction":
                {
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith((List<Object>) list, new KillAura2RotationComparator());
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
            this.I();
        }
    }

    private final boolean the(IEntity iEntity) {
        if (!MinecraftInstance.classProvider.isEntityLivingBase(iEntity)) {
            return false;
        }
        if (iEntity == null) return false;
        if (!EntityTargetingUtils.a && !this.isAlive(iEntity.asEntityLivingBase())) {
            return false;
        }
        if (!(Intrinsics.areEqual(iEntity, MinecraftInstance.mc.getThePlayer()) ^ true)) {
            return false;
        }
        if (!EntityTargetingUtils.the && iEntity.isInvisible()) return false;
        if (EntityTargetingUtils.be && MinecraftInstance.classProvider.isEntityPlayer(iEntity)) {
            IEntityPlayer iEntityPlayer = iEntity.asEntityPlayer();
            if (iEntityPlayer.isSpectator()) return false;
            if (AntiBot.isBot(iEntityPlayer)) {
                return false;
            }
            Object value = iEntityPlayer;

            IEntityPlayer iEntityPlayer2 = (IEntityPlayer) value;
            if (iEntityPlayer2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.EntityPlayerImpl<*>");
            }

            if (EntityTargetingUtils.the((EntityPlayer)((EntityImpl)((EntityPlayerImpl) iEntityPlayer2)).getWrapped()))
                return false;
            if (EntityUtils.the(iEntityPlayer)) {
                LiquidBounce he2 = LiquidBounce.INSTANCE;
                Class<NoFriends> type = NoFriends.class;

                if (!he2.getModuleManager().getModule(type).getState()) return false;
            }
            LiquidBounce he3 = LiquidBounce.INSTANCE;
            Class<Teams> type2 = Teams.class;

            Module module2 = he3.getModuleManager().getModule(type2);
            if (module2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.rename.modules.misc.Teams");
            }
            value = (Teams) module2;

            if (!((Module) value).getState()) return true;
            IEntityLivingBase entity = iEntity.asEntityLivingBase();

            return !((Teams) value).isInYourTeam(entity);
        }
        if (!EntityTargetingUtils.and || !EntityUtils.be(iEntity)) {
            return EntityTargetingUtils.of && EntityUtils.the(iEntity);
        }
        return true;
    }

    private final void be(IEntityLivingBase entityLivingBase) {
        int intValue;

        byte byteValue = 2;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.isBlocking() || this.me) {
            this.recoveredMethod_caa6c13ec9d2();
        }

        EventManager eventManager = LiquidBounce.INSTANCE.getEventManager();
        Event event2 = new AttackEvent(entityLivingBase);

        eventManager.callEvent(event2);

        if ((Boolean) this.swingValue.get()) {}

        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity(entityLivingBase, ICPacketUseEntity.WAction.ATTACK));

        if ((Boolean) this.swingValue.get()) {
            player.swingItem();
        }

        if (!((Boolean) this.keepSprintValue.get()).booleanValue()) {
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

            if (!(to().getModifierForCreature(player.getHeldItem(), entityLivingBase.getCreatureAttribute())
                    <= 0)) {
                player.onEnchantmentCritical(entityLivingBase);
            }
        }

        Module criticalsModule = LiquidBounce.INSTANCE.getModuleManager().getModule(Criticals.class);
        if (criticalsModule == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.Criticals");
        }

        Criticals criticalsModule2 = (Criticals) criticalsModule;
        int intValue2 = 0;

        while (true) {
            if (intValue2 > byteValue) {

                if (StringsKt__StringsJVMKt.equals((String) this.autoBlockValue.get(), "Packet", true)) {
                    if (!player.isBlocking()) {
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
                    } else {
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

            IExtractedFunctions extractedFunctions = to();
            IItemStack itemStack2 = player.getHeldItem();
            if (this.time == null) {
                Intrinsics.throwNpe();
            }

            float modifierForCreature;
            intValue =
                    (modifierForCreature =
                                            extractedFunctions.getModifierForCreature(itemStack2, this.time.getCreatureAttribute())
                                                    - 0.0F)
                                    == 0.0F
                            ? 0
                            : (modifierForCreature < 0.0F ? -1 : 1);

            if (!(intValue <= 0 && !(Boolean) this.fakeSharpValue.get())) {
                if (this.time == null) {
                    Intrinsics.throwNpe();
                }

                player.onEnchantmentCritical(this.time);
            }

            intValue2++;
        }
    }

    private final boolean be(IEntity iEntity2) {
        byte byteValue = 2;

        IAxisAlignedBB entityBoundingBox = iEntity2.getEntityBoundingBox();

        if (!StringsKt__StringsJVMKt.equals((String) this.rotationModeValue.get(), "Vanilla", true)) {
            if (StringsKt__StringsJVMKt.equals((String) this.rotationModeValue.get(), "BackTrack", true)) {
                if ((Boolean) this.predictValue.get()) {

                    entityBoundingBox =
                            entityBoundingBox.offset(
                                    (iEntity2.getPosX() - iEntity2.getPrevPosX())
                                            * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()),
                                    (iEntity2.getPosY() - iEntity2.getPrevPosY())
                                            * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()),
                                    (iEntity2.getPosZ() - iEntity2.getPrevPosZ())
                                            * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()));
                }

                Rotation rotation = RotationUtils.be;
                WVec3 wVec3 = RotationUtils.the(iEntity2.getEntityBoundingBox());

                byte byteValue2 = (byte)(((Boolean) this.predictValue.get()).booleanValue() ? 1 : 0);
                IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                if (player == null) {
                    Intrinsics.throwNpe();
                }

                double doubleValue = EntityUtils.the(player, iEntity2);

                Number throughWallsRange = (Number) this.throughWallsRangeValue.get();

                Rotation rotation3 =
                        RotationUtils.the(
                                rotation,
                                RotationUtils.the(entityBoundingBox, wVec3, byteValue2 != 0, doubleValue < throughWallsRange.doubleValue(), this.getMaxRange()),
                                (float)
                                        (Math.random()
                                                        * (((Number) this.we.get()).floatValue()
                                                                - ((Number) this.his.get()).floatValue())
                                                + ((Number) this.his.get()).doubleValue()));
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

                Boolean aAC = (Boolean) this.aACValue.get();
                byte byteValue3;
                if (!aAC) {
                    byteValue3 = 0;
                } else {

                    byteValue3 = 15;
                }

                RotationUtils.the(rotation3, byteValue3);
            }

            if (StringsKt__StringsJVMKt.equals((String) this.rotationModeValue.get(), "Test", true)) {
                if ((Boolean) this.predictValue.get()) {

                    entityBoundingBox =
                            entityBoundingBox.offset(
                                    (iEntity2.getPosX() - iEntity2.getPrevPosX())
                                            * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()),
                                    (iEntity2.getPosY() - iEntity2.getPrevPosY())
                                            * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()),
                                    (iEntity2.getPosZ() - iEntity2.getPrevPosZ())
                                            * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()));
                }

                boolean flag;

                if ((Boolean) this.outborderValue.get()) {
                    long longValue = this.which / byteValue;
                    if (!this.think.the(longValue)) {
                        flag = true;

                    } else {
                        flag = false;
                    }
                } else {
                    flag = false;
                }

                int intValue = ((Boolean) this.randomCenterValue.get()).booleanValue() ? 1 : 0;

                boolean predict = (Boolean) this.predictValue.get();
                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                if (player4 == null) {
                    Intrinsics.throwNpe();
                }

                double doubleValue2 = EntityUtils.the(player4, iEntity2);

                Number throughWallsRange2 = (Number) this.throughWallsRangeValue.get();
                VecRotation vecRotation = RotationUtils.the(entityBoundingBox, flag, intValue != 0, predict, doubleValue2 < throughWallsRange2.doubleValue(), this.getMaxRange());
                if (vecRotation == null) {
                    return false;
                }

                Rotation rotation4 = vecRotation.of();

                Rotation rotation6 =
                        RotationUtils.the(
                                RotationUtils.be,
                                rotation4,
                                (float)
                                        (Math.random()
                                                        * (((Number) this.we.get()).floatValue()
                                                                - ((Number) this.his.get()).floatValue())
                                                + ((Number) this.his.get()).doubleValue()));
                Intrinsics.checkExpressionValueIsNotNull(rotation6, "");

                if (!(Boolean) this.silentRotationValue.get()) {
                    IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                    if (player5 == null) {
                        Intrinsics.throwNpe();
                    }

                    IEntityPlayer player6 = player5;
                    rotation6.toPlayer(player6);
                    return true;
                }

                Boolean aAC2 = (Boolean) this.aACValue.get();
                byte byteValue4;
                if (!aAC2) {
                    byteValue4 = 0;
                } else {

                    byteValue4 = 15;
                }

                RotationUtils.the(rotation6, byteValue4);
            }

            if (!StringsKt__StringsJVMKt.equals((String) this.rotationModeValue.get(), "LiquidSensePlus", true)) {
                return true;
            }

            if (!(((Number) this.we.get()).floatValue() <= 0.0F)) {
                IAxisAlignedBB entityBoundingBox2 = iEntity2.getEntityBoundingBox();

                if ((Boolean) this.predictValue.get()) {
                    double doubleValue3 = iEntity2.getPosX() - iEntity2.getPrevPosX();
                    IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                    if (player7 == null) {
                        Intrinsics.throwNpe();
                    }

                    double posX = player7.getPosX();
                    IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                    if (player8 == null) {
                        Intrinsics.throwNpe();
                    }

                    double doubleValue4 =
                            (doubleValue3 - (posX - player8.getPrevPosX()))
                                    * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue());
                    double doubleValue5 = iEntity2.getPosY() - iEntity2.getPrevPosY();
                    player8 = MinecraftInstance.mc.getThePlayer();
                    if (player8 == null) {
                        Intrinsics.throwNpe();
                    }

                    double posY = player8.getPosY();
                    IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                    if (player9 == null) {
                        Intrinsics.throwNpe();
                    }

                    double doubleValue6 =
                            (doubleValue5 - (posY - player9.getPrevPosY()))
                                    * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue());
                    double doubleValue7 = iEntity2.getPosZ() - iEntity2.getPrevPosZ();
                    player9 = MinecraftInstance.mc.getThePlayer();
                    if (player9 == null) {
                        Intrinsics.throwNpe();
                    }

                    double posZ = player9.getPosZ();
                    IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                    if (player10 == null) {
                        Intrinsics.throwNpe();
                    }

                    entityBoundingBox2 =
                            entityBoundingBox2.offset(
                                    doubleValue4,
                                    doubleValue6,
                                    (doubleValue7 - (posZ - player10.getPrevPosZ()))
                                            * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()));
                }

                boolean flag2;

                if ((Boolean) this.outborderValue.get()) {
                    long longValue2 = this.which / byteValue;
                    if (!this.think.the(longValue2)) {
                        flag2 = true;

                    } else {
                        flag2 = false;
                    }
                } else {
                    flag2 = false;
                }

                boolean randomCenter = (Boolean) this.randomCenterValue.get();

                boolean predict2 = (Boolean) this.predictValue.get();
                IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                if (player11 == null) {
                    Intrinsics.throwNpe();
                }

                VecRotation vecRotation2 =
                        RotationUtils.be(
                                entityBoundingBox2,
                                flag2,
                                randomCenter,
                                predict2,
                                EntityUtils.the(player11, iEntity2)
                                        < ((Number) this.throughWallsRangeValue.get()).doubleValue(),
                                this.getMaxRange());
                if (vecRotation2 != null) {
                    Rotation rotation7 = vecRotation2.of();

                    Rotation rotation9 =
                            RotationUtils.the(
                                    RotationUtils.be,
                                    rotation7,
                                    (float)
                                            (Math.random()
                                                            * (((Number) this.we.get()).floatValue()
                                                                    - ((Number) this.his.get()).floatValue())
                                                    + ((Number) this.his.get()).doubleValue()));
                    Intrinsics.checkExpressionValueIsNotNull(rotation9, "");

                    if (!(Boolean) this.silentRotationValue.get()) {
                        IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
                        if (player12 == null) {
                            Intrinsics.throwNpe();
                        }

                        IEntityPlayer player13 = player12;
                        rotation9.toPlayer(player13);
                    } else {
                        Boolean aAC3 = (Boolean) this.aACValue.get();
                        byte byteValue5;
                        if (!aAC3) {
                            byteValue5 = 0;
                        } else {
                            byteValue5 = 15;
                        }

                        RotationUtils.the(rotation9, byteValue5);
                    }

                    return true;
                }

                return false;
            }

            return true;
        }

        if (!(((Number) this.we.get()).floatValue() <= 0.0F)) {
            if ((Boolean) this.predictValue.get()) {

                entityBoundingBox =
                        entityBoundingBox.offset(
                                (iEntity2.getPosX() - iEntity2.getPrevPosX())
                                        * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()),
                                (iEntity2.getPosY() - iEntity2.getPrevPosY())
                                        * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()),
                                (iEntity2.getPosZ() - iEntity2.getPrevPosZ())
                                        * RandomUtils.the.nextFloat(((Number) this.what.get()).floatValue(), ((Number) this.as.get()).floatValue()));
            }

            boolean flag3;

            if ((Boolean) this.outborderValue.get()) {
                long longValue3 = this.which / byteValue;
                if (!this.think.the(longValue3)) {
                    flag3 = true;

                } else {
                    flag3 = false;
                }
            } else {
                flag3 = false;
            }

            int intValue2 = ((Boolean) this.randomCenterValue.get()).booleanValue() ? 1 : 0;

            boolean predict3 = (Boolean) this.predictValue.get();
            IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
            if (player14 == null) {
                Intrinsics.throwNpe();
            }

            double doubleValue8 = EntityUtils.the(player14, iEntity2);

            Number throughWallsRange3 = (Number) this.throughWallsRangeValue.get();
            VecRotation vecRotation3 = RotationUtils.be(entityBoundingBox, flag3, intValue2 != 0, predict3, doubleValue8 < throughWallsRange3.doubleValue(), this.getMaxRange());
            if (vecRotation3 != null) {
                vecRotation3.and();
                Rotation rotation10 = vecRotation3.of();

                Rotation rotation12 =
                        RotationUtils.the(
                                RotationUtils.be,
                                rotation10,
                                (float)
                                        (Math.random()
                                                        * (((Number) this.we.get()).floatValue()
                                                                - ((Number) this.his.get()).floatValue())
                                                + ((Number) this.his.get()).doubleValue()));
                Intrinsics.checkExpressionValueIsNotNull(rotation12, "");

                if (!(Boolean) this.silentRotationValue.get()) {
                    IEntityPlayerSP player15 = MinecraftInstance.mc.getThePlayer();
                    if (player15 == null) {
                        Intrinsics.throwNpe();
                    }

                    IEntityPlayer player16 = player15;
                    rotation12.toPlayer(player16);
                } else {
                    Boolean aAC4 = (Boolean) this.aACValue.get();
                    byte byteValue6;
                    if (!aAC4) {
                        byteValue6 = 0;
                    } else {

                        byteValue6 = 15;
                    }

                    RotationUtils.the(rotation12, byteValue6);
                }

                return true;
            }

            return false;
        }

        return true;
    }

    private final void that() {
        boolean flag;
        IEntity iEntity;

        int intValue;
        if (((Number) ((Value) this.we).get()).floatValue() <= 0.0f) {
            this.year = true;
            return;
        }
        double d = this.getMaxRange();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        IEntity iEntity2 = player;
        IEntityLivingBase entity = this.time;
        if (entity == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue = Math.min(d, EntityUtils.the(iEntity2, entity)) + 1.0;
        if (!((Boolean) ((Value) this.rayCastValue).get()).booleanValue()) {
            this.year = RotationUtils.the((IEntity) this.there, doubleValue);
            return;
        }
        iEntity = EntityRaycastUtils.the(doubleValue, new KillAura2RaycastFilter(this));
        if (!(!((Boolean) ((Value) this.rayCastValue).get()).booleanValue()
                || iEntity == null
                || !MinecraftInstance.classProvider.isEntityLivingBase(iEntity))) {

            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<NoFriends> type = NoFriends.class;
            if (!(!(he2.getModuleManager().getModule(type).getState()
                            || !MinecraftInstance.classProvider.isEntityPlayer(iEntity)
                            || (intValue = EntityUtils.the(iEntity.asEntityPlayer()) ? 1 : 0) == 0)
                    && intValue != 0)) {

                this.there = iEntity.asEntityLivingBase();
            }
        }

        if (!(((Number) ((Value) this.we).get()).floatValue() > 0.0f)) {
            flag = true;
        } else {
            flag = Intrinsics.areEqual(this.there, iEntity);
        }

        this.year = flag;
    }

    private final void startBlocking(final IEntity entity, final boolean b) {
        if (((Number) this.blockRateValue.get()).intValue() > 0
                && new Random().nextInt(100) <= ((Number) this.blockRateValue.get()).intValue()) {
            if (b) {
                final IEntity renderViewEntity = MinecraftInstance.mc.getRenderViewEntity();
                final WVec3 wVec3 = (renderViewEntity != null) ? renderViewEntity.getPositionEyes(1.0f) : null;
                final double n = entity.getCollisionBorderSize();
                final IAxisAlignedBB expand = entity.getEntityBoundingBox().expand(n, n, n);
                Rotation the;
                if ((the = RotationUtils.the) == null) {
                    final IEntityPlayerSP thePlayer = MinecraftInstance.mc.getThePlayer();
                    if (thePlayer == null) {
                        Intrinsics.throwNpe();
                    }
                    final float rotationYaw = thePlayer.getRotationYaw();
                    final IEntityPlayerSP thePlayer2 = MinecraftInstance.mc.getThePlayer();
                    if (thePlayer2 == null) {
                        Intrinsics.throwNpe();
                    }
                    the = new Rotation(rotationYaw, thePlayer2.getRotationPitch());
                }
                final Rotation rotation2 = the;
                final float and = rotation2.and();
                final float of = rotation2.of();
                final float floatValue = (float) Math.cos(-and * 0.017453292F - 3.1415927F);
                final float floatValue2 = (float) Math.sin(-and * 0.017453292F - 3.1415927F);
                final float floatValue3 = -(float) Math.cos(-of * 0.017453292F);
                final float floatValue4 = (float) Math.sin(-of * 0.017453292F);
                final double maxRange = this.getMaxRange();
                final IEntityPlayerSP thePlayer3 = MinecraftInstance.mc.getThePlayer();
                if (thePlayer3 == null) {
                    Intrinsics.throwNpe();
                }
                final double doubleValue = Math.min(maxRange, EntityUtils.the(thePlayer3, entity)) + 1;

                if (wVec3 == null) {
                    Intrinsics.throwNpe();
                }

                final IMovingObjectPosition calculateIntercept =
                        expand.calculateIntercept(
                                wVec3,
                                new WVec3(
                                        wVec3.getXCoord() + floatValue2 * floatValue3 * doubleValue,
                                        wVec3.getYCoord() + floatValue4 * doubleValue,
                                        wVec3.getZCoord()
                                                + floatValue * floatValue3 * doubleValue));
                if (calculateIntercept == null) {
                    return;
                }
                final WVec3 hitVec = calculateIntercept.getHitVec();
                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketUseEntity(
                                        entity,
                                        new WVec3(hitVec.getXCoord() - entity.getPosX(), hitVec.getYCoord() - entity.getPosY(), hitVec.getZCoord() - entity.getPosZ())));
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity(entity, ICPacketUseEntity.WAction.INTERACT));
            }
            if (LiquidBounce.INSTANCE.getModuleManager().getModule(Animations.class).getState()) {
                final IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                final IEntityPlayerSP thePlayer4 = MinecraftInstance.mc.getThePlayer();
                if (thePlayer4 == null) {
                    Intrinsics.throwNpe();
                }
                thePlayer4.getInventory().getCurrentItemInHand();
                netHandler.addToSendQueue(WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(WEnumHand.OFF_HAND));
            } else {
                final IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();
                final IEntityPlayerSP thePlayer5 = MinecraftInstance.mc.getThePlayer();
                if (thePlayer5 == null) {
                    Intrinsics.throwNpe();
                }
                thePlayer5.getInventory().getCurrentItemInHand();
                netHandler2.addToSendQueue(WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(WEnumHand.MAIN_HAND));
                final IINetHandlerPlayClient netHandler3 = MinecraftInstance.mc.getNetHandler();
                final IEntityPlayerSP thePlayer6 = MinecraftInstance.mc.getThePlayer();
                if (thePlayer6 == null) {
                    Intrinsics.throwNpe();
                }
                thePlayer6.getInventory().getCurrentItemInHand();
                netHandler3.addToSendQueue(WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(WEnumHand.OFF_HAND));
            }
            this.me = true;
        }
    }

    private final void recoveredMethod_caa6c13ec9d2() {
        if (this.me) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                    ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM,
                                    WBlockPos.Companion.getORIGIN(),
                                    MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
            this.me = false;
        }
    }

    private final boolean you() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.isSpectator()) {
            return true;
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        if (!KillAura2.the(this, player2)) {
            return true;
        }
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Blink> type = Blink.class;

        if (he2.getModuleManager().getModule(type).getState()) {
            return true;
        }
        LiquidBounce he3 = LiquidBounce.INSTANCE;
        Class<FreeCam> type2 = FreeCam.class;

        return he3.getModuleManager().getModule(type2).getState();
    }

    private final boolean isAlive(IEntityLivingBase iEntityLivingBase) {
        if (iEntityLivingBase.isEntityAlive() && iEntityLivingBase.getHealth() > 0.0f) return true;

        if (!((Boolean) ((Value) this.aACValue).get()).booleanValue()) return false;

        return iEntityLivingBase.getHurtTime() > 5;
    }

    private final boolean he() {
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
        return Math.max(((Number)((Value) this.rangeValue).get()).floatValue(), ((Number)((Value) this.throughWallsRangeValue).get()).floatValue());
    }

    private final float getRange(IEntity iEntity) {
        float f;
        float floatValue;

        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        Number number = (Number) ((Value) this.throughWallsRangeValue).get();
        if (EntityUtils.the((IEntity) player, iEntity) >= number.doubleValue()) {
            floatValue = ((Number) ((Value) this.rangeValue).get()).floatValue();
        } else {
            floatValue = ((Number) ((Value) this.throughWallsRangeValue).get()).floatValue();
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

    @Override
    @Nullable
    public String getTag() {
        return (String) ((Value) this.targetModeValue).get();
    }

    public final boolean in() {
        if (!((Module) this).getState()) return false;

        return this.time != null;
    }

    public KillAura2() {
        List list;

        this.of = new KillAura2LowerBoundedCpsValue(this, "MaxCPS", 8, 1, 20);
        this.a = new KillAura2UpperBoundedCpsValue(this, "MinCPS", 5, 1, 20);
        this.hurtTimeValue = new IntegerValue("HurtTime", 10, 0, 10);
        this.cooldownValue = new FloatValue("Cooldown", 1.0f, 0.0f, 1.0f);
        this.switchDelayValue = new IntegerValue("SwitchDelay", 700, 0, 2000);
        this.rangeValue = new FloatValue("Range", 3.7F, 1.0f, 8.0F);
        this.throughWallsRangeValue = new FloatValue("ThroughWallsRange", 3.0F, 0.0f, 8.0F);
        this.rangeSprintReducementValue = new FloatValue("RangeSprintReducement", 0.0f, 0.0f, 0.4F);
        String[] stringArray = new String[] {"Health", "Distance", "Direction", "LivingTime"};

        this.priorityValue = new ListValue("Priority", stringArray, "Distance");
        String[] stringArray2 = new String[] {"Single", "Switch", "Multi"};

        this.targetModeValue = new ListValue("TargetMode", stringArray2, "Switch");
        this.swingValue = new BoolValue("Swing", true);
        this.keepSprintValue = new BoolValue("KeepSprint", true);
        String[] stringArray3 = new String[] { "Off", "Packet", "AfterTick", "Right", "AACBy1.12.2", "Old1.8.9", "Hyt1.12.2" };

        this.autoBlockValue = new ListValue("AutoBlock", stringArray3, "Packet");
        this.interactAutoBlockValue = new BoolValue("InteractAutoBlock", true);
        this.blockRateValue = new IntegerValue("BlockRate", 100, 1, 100);
        this.rayCastValue = new BoolValue("RayCast", true);
        this.rayCastIgnoredValue = new BoolValue("RayCastIgnored", false);
        this.livingRayCastValue = new BoolValue("LivingRayCast", true);
        this.aACValue = new BoolValue("AAC", false);
        this.we = new KillAura2$MaxTurnSpeedValue(this, "MaxTurnSpeed", 180.0F, 0.0f, 180.0F);
        this.his = new KillAura2$MinTurnSpeedValue(this, "MinTurnSpeed", 180.0F, 0.0f, 180.0F);
        String[] stringArray4 = new String[] {"Vanilla", "Other", "BackTrack", "LiquidSensePlus", "Test"};

        this.rotationModeValue = new ListValue("RotationMode", stringArray4, "BackTrack");
        this.silentRotationValue = new BoolValue("SilentRotation", true);
        String[] stringArray5 = new String[] {"Off", "Strict", "Silent"};

        this.strafeValue = new ListValue("Strafe", stringArray5, "Off");
        this.randomCenterValue = new BoolValue("RandomCenter", true);
        this.outborderValue = new BoolValue("Outborder", false);
        this.fOVValue = new FloatValue("FOV", 180.0F, 0.0f, 180.0F);
        this.predictValue = new BoolValue("Predict", true);
        this.as = new KillAura2LowerBoundedRotationValue(this, "MaxPredictSize", 1.0f, 0.1F, 5.0F);
        this.what = new KillAura2$MinPredictSizeValue(this, "MinPredictSize", 1.0f, 0.1F, 5.0F);
        this.failRateValue = new FloatValue("FailRate", 0.0f, 0.0f, 100.0F);
        this.fakeSwingValue = new BoolValue("FakeSwing", true);
        this.noInvAttackValue = new BoolValue("NoInvAttack", false);
        this.noInvDelayValue = new IntegerValue("NoInvDelay", 200, 0, 500);
        this.limitedMultiTargetsValue = new IntegerValue("LimitedMultiTargets", 0, 0, 50);
        this.lightningBoltValue = new BoolValue("LightningBolt", true);
        String[] stringArray6 = new String[] {"Liquid", "FDP", "Block", "Jello", "Plat", "Red", "Sims", "None"};

        this.would = new ListValue("Mark", stringArray6, "FDP");
        String[] stringArray7 = new String[] {"Lightningbolt", "Blood", "None"};

        this.hitEffectValue = new ListValue("HitEffect", stringArray7, "None");
        this.lightingSoundValue = new BoolValue("LightingSound", true);
        this.fakeSharpValue = new BoolValue("FakeSharp", true);
        this.circleValue = new BoolValue("Circle", true);
        this.circleRedValue = new IntegerValue("CircleRed", 255, 0, 255);
        this.circleGreenValue = new IntegerValue("CircleGreen", 255, 0, 255);
        this.circleBlueValue = new IntegerValue("CircleBlue", 255, 0, 255);
        this.circleAlphaValue = new IntegerValue("CircleAlpha", 255, 0, 255);
        this.one = new FloatValue("CircleThickness", 2.0f, 1.0f, 5.0F);

        this.prevTargetEntities = list = (List) new ArrayList();
        this.think = new Stopwatch();
        this.when = new Stopwatch();
        this.some = -1L;
    }

    static {
        be = new KillAura2Companion(null);
    }

    public static final IExtractedFunctions to() {
        return MinecraftInstance.functions;
    }

    public static final boolean the(KillAura2 killAura2, IEntity iEntity) {
        return killAura2.the(iEntity);
    }

    public static final BoolValue the(KillAura2 killAura2) {
        return killAura2.livingRayCastValue;
    }

    public static final BoolValue be(KillAura2 killAura2) {
        return killAura2.rayCastIgnoredValue;
    }

    public static final BoolValue and(KillAura2 killAura2) {
        return killAura2.aACValue;
    }

    public static final boolean the(KillAura2 killAura2, IEntityLivingBase iEntityLivingBase) {
        return killAura2.isAlive(iEntityLivingBase);
    }

    public static final IntegerValue of(KillAura2 killAura2) {
        return killAura2.a;
    }

    public static final long a(KillAura2 killAura2) {
        return killAura2.which;
    }

    public static final void the(KillAura2 killAura2, long l) {
        killAura2.which = l;
    }

    public static final IntegerValue in(KillAura2 killAura2) {
        return killAura2.of;
    }

    public static final FloatValue to(KillAura2 killAura2) {
        return killAura2.his;
    }

    public static final FloatValue have(KillAura2 killAura2) {
        return killAura2.we;
    }

    public static final FloatValue it(KillAura2 killAura2) {
        return killAura2.what;
    }

    public static final FloatValue I(KillAura2 killAura2) {
        return killAura2.as;
    }

    public static final Object have() {
        return the;
    }

    public static final void the(Object value) {
        the = value;
    }
}
