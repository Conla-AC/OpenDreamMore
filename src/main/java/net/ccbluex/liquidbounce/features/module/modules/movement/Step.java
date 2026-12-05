package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.StatType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.StepConfirmEvent;
import net.ccbluex.liquidbounce.event.StepEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.exploit.Phase;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Step",
        description = "Allows you to step up blocks.",
        category = ModuleCategory.MOVEMENT)
public final class Step extends Module {
    private final ListValue modeValue;
    private final FloatValue heightValue;
    private final FloatValue jumpHeightValue;
    private final IntegerValue delayValue;
    private boolean a;
    private double in;
    private double to;
    private double have;
    private int ncpNextStep;
    private boolean I;
    private boolean that;
    private final Stopwatch recoveredField_fb284e450722;

    @Override
    public void onDisable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        player.setStepHeight(0.5F);
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntityPlayerSP player;
        String mode;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");

        mode = (String) ((Value) this.modeValue).get();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return;
        }
        player = player2;
        if (!(!StringsKt__StringsJVMKt.equals(mode, "jump", true)
                        || !player.isCollidedHorizontally()
                        || !player.getOnGround())
                && !MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
            this.the();

            player.setMotionY(((Number) ((Value) this.jumpHeightValue).get()).floatValue());
            return;
        }
        if (!StringsKt__StringsJVMKt.equals(mode, "laac", true)) {
            if (!StringsKt__StringsJVMKt.equals(mode, "aac3.3.4", true)) {
                return;
            }
            if (player.isCollidedHorizontally() && MovementUtils.of()) {
                if (player.getOnGround() && this.be()) {
                    IEntityPlayerSP player3 = player;
                    player3.setMotionX(player3.getMotionX() * 1.26D);
                    IEntityPlayerSP player4 = player;
                    player4.setMotionZ(player4.getMotionZ() * 1.26D);
                    player.jump();

                    this.that = true;
                }

                if (!this.that) {
                    return;
                }
                IEntityPlayerSP player5 = player;
                player5.setMotionY(player5.getMotionY() - 0.015D);
                if (player.isUsingItem()) {
                    return;
                }
                if (player.getMovementInput().getMoveStrafe() != 0.0f) {
                    return;
                }
                player.setJumpMovementFactor(0.3F);
                return;
            }

            this.that = false;
            return;
        }
        if (!player.isCollidedHorizontally()
                || player.isOnLadder()
                || player.isInWater()
                || player.isInLava()
                || player.isInWeb()) {
            this.a = false;
            return;
        }
        if (player.getOnGround()) {
            Stopwatch evidence2 = this.recoveredField_fb284e450722;

            long l = ((Number) ((Value) this.delayValue).get()).intValue();
            if (evidence2.the(l)) {
                this.a = true;
                this.the();
                IEntityPlayerSP player6 = player;
                player6.setMotionY(player6.getMotionY() + 0.620000001490116D);
                float f = player.getRotationYaw() * 0.017453292F;
                IEntityPlayerSP player7 = player;
                double d = player7.getMotionX();
                IEntityPlayerSP player8 = player7;

                float floatValue = (float) Math.sin(f);
                player8.setMotionX(d - (double) floatValue * 0.2D);
                IEntityPlayerSP player9 = player;
                d = player9.getMotionZ();
                player8 = player9;

                floatValue = (float) Math.cos(f);
                player8.setMotionZ(d + (double) floatValue * 0.2D);

                this.recoveredField_fb284e450722.the();
            }
        }
        player.setOnGround(true);
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");

        String mode = (String) ((Value) this.modeValue).get();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!StringsKt__StringsJVMKt.equals(mode, "motionncp", true)) return;
        if (!player.isCollidedHorizontally()) return;
        if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
            return;
        }
        if (player.getOnGround() && this.be()) {
            this.the();
            player.setMotionY(0.0);

            moveEvent.be(0.41999998688698D);

            this.ncpNextStep = 1;
            return;
        }

        if (this.ncpNextStep == 1) {
            moveEvent.be(0.33319999363422D);

            this.ncpNextStep = 2;
            return;
        }

        if (this.ncpNextStep != 2) return;
        double d = MovementUtils.have();

        moveEvent.be(0.24813599859094704D);
        MoveEvent moveEvent5 = moveEvent;

        double doubleValue = Math.sin(d);

        moveEvent5.the(-doubleValue * 0.7D);
        moveEvent5 = moveEvent;

        doubleValue = Math.cos(d);

        moveEvent5.and(doubleValue * 0.7D);

        this.ncpNextStep = 0;
    }

    @EventTarget
    public final void onStep(@NotNull StepEvent stepEvent) {
        Fly fly;
        ListValue listValue;
        String mode;
        Module module4;

        Intrinsics.checkParameterIsNotNull(stepEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Phase> type = Phase.class;

        Module module5 = he2.getModuleManager().getModule(type);
        if (module5 == null) {
            Intrinsics.throwNpe();
        }
        if ((module4 = module5).getState()) {
            stepEvent.setStepHeight(0.0f);
            return;
        }
        LiquidBounce he3 = LiquidBounce.INSTANCE;
        Class<Fly> type2 = Fly.class;

        Module module6 = he3.getModuleManager().getModule(type2);
        if (module6 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.movement.Fly");
        }
        Fly fly2 = (Fly) module6;

        if (((Module) fly2).getState()
                && (StringsKt__StringsJVMKt.equals(mode = (String)((Value)(listValue = (fly = fly2).getModeValue())).get(), "Hypixel", true)
                        || StringsKt__StringsJVMKt.equals(mode, "OtherHypixel", true)
                        || StringsKt__StringsJVMKt.equals(mode, "LatestHypixel", true)
                        || StringsKt__StringsJVMKt.equals(mode, "Rewinside", true)
                        || StringsKt__StringsJVMKt.equals(mode, "Mineplex", true)
                                && player.getInventory().getCurrentItemInHand() == null)) {
            stepEvent.setStepHeight(0.0f);
            return;
        }

        mode = (String) ((Value) this.modeValue).get();
        if (player.getOnGround()) {
            Stopwatch evidence2 = this.recoveredField_fb284e450722;

            long l = ((Number) ((Value) this.delayValue).get()).intValue();
            if (!(!evidence2.the(l)
                    || StringsKt__StringsJVMKt.equals(mode, "Jump", true)
                    || StringsKt__StringsJVMKt.equals(mode, "MotionNCP", true)
                    || StringsKt__StringsJVMKt.equals(mode, "LAAC", true)
                    || StringsKt__StringsJVMKt.equals(mode, "AAC3.3.4", true))) {
                float f = ((Number) ((Value) this.heightValue).get()).floatValue();
                player.setStepHeight(f);

                stepEvent.setStepHeight(f);

                if (!(stepEvent.getStepHeight() > 0.5F)) return;

                this.a = true;

                this.in = player.getPosX();

                this.to = player.getPosY();

                this.have = player.getPosZ();
                return;
            }
        }
        player.setStepHeight(0.5F);

        stepEvent.setStepHeight(0.5F);
    }

    @EventTarget(ignoreCondition = true)
    public final void onStepConfirm(@NotNull StepConfirmEvent stepConfirmEvent) {

        Intrinsics.checkParameterIsNotNull(stepConfirmEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;
        if (!this.a) return;
        if ((((player.getEntityBoundingBox().getMinY() - this.to > 0.5D)))) {
            String mode = (String) ((Value) this.modeValue).get();
            if ((!(StringsKt__StringsJVMKt.equals(mode, "NCP", true)))
                    && (!(StringsKt__StringsJVMKt.equals(mode, "AAC", true)))) {
                if (!(StringsKt__StringsJVMKt.equals(mode, "Spartan", true))) {
                    if (((StringsKt__StringsJVMKt.equals(mode, "Rewinside", true)))) {
                        this.the();
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 0.41999998688698D, this.have, false));
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 0.7531999805212D, this.have, false));
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 1.001335979112147D, this.have, false));
                        this.recoveredField_fb284e450722.the();
                    }
                } else {
                    this.the();
                    if (this.I) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 0.41999998688698D, this.have, false));

                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 0.7531999805212D, this.have, false));

                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 1.001335979112147D, this.have, false));
                    } else {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 0.6D, this.have, false));
                    }
                    this.I = !this.I;
                    this.recoveredField_fb284e450722.the();
                }
            } else {

                this.the();

                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 0.41999998688698D, this.have, false));

                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerPosition(this.in, this.to + 0.7531999805212D, this.have, false));

                this.recoveredField_fb284e450722.the();
            }
        }

        this.a = false;

        this.in = 0.0;

        this.to = 0.0;

        this.have = 0.0;
    }

    @EventTarget(ignoreCondition = true)
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isCPacketPlayer(iPacket)) {
            return;
        }

        if (!this.a) {
            return;
        }

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "OldNCP", true)) {
            return;
        }
        ICPacketPlayer iCPacketPlayer = iPacket.asCPacketPlayer();
        iCPacketPlayer.setY(iCPacketPlayer.getY() + 0.07D);

        this.a = false;
    }

    private final void the() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            player.setAirBorne(true);
            player.triggerAchievement(MinecraftInstance.classProvider.getStatEnum(StatType.JUMP_STAT));
            return;
        }
    }

    private final boolean be() {
        double d = MovementUtils.have();

        double doubleValue = -Math.sin(d) * 0.4D;

        double doubleValue2 = Math.cos(d) * 0.4D;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null)
            return iWorldClient.getCollisionBoxes(player.getEntityBoundingBox().offset(doubleValue, 1.001335979112147D, doubleValue2)).isEmpty();
        Intrinsics.throwNpe();
        return iWorldClient.getCollisionBoxes(player.getEntityBoundingBox().offset(doubleValue, 1.001335979112147D, doubleValue2)).isEmpty();
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public Step() {
        String[] stringArray = new String[] { "Vanilla", "Jump", "NCP", "MotionNCP", "OldNCP", "AAC", "LAAC", "AAC3.3.4", "Spartan", "Rewinside" };

        this.modeValue = new ListValue("Mode", stringArray, "NCP");
        this.heightValue = new FloatValue("Height", 1.0f, 0.6F, 10.0F);
        this.jumpHeightValue = new FloatValue("JumpHeight", 0.42F, 0.37F, 0.42F);
        this.delayValue = new IntegerValue("Delay", 0, 0, 500);
        this.recoveredField_fb284e450722 = new Stopwatch();
    }
}
