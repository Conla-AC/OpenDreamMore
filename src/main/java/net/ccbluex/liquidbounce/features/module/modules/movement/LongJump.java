package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "LongJump",
        description = "Allows you to jump further.",
        category = ModuleCategory.MOVEMENT)
public final class LongJump extends Module {
    private final ListValue modeValue;
    private final FloatValue ncpBoostValue;
    private final BoolValue autoJumpValue;
    private boolean of;
    private boolean a;
    private boolean in;
    private boolean to;

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            IEntityPlayerSP player2;
            player2 = player;

            if ((this.of)) {
                String mode = (String) this.modeValue.get();
                if (player2.getOnGround() || player2.getCapabilities().isFlying()) {
                    this.of = false;

                    this.to = false;
                    if (StringsKt__StringsJVMKt.equals(mode, "NCP", true)) {
                        player2.setMotionX(0.0);
                        player2.setMotionZ(0.0);
                    }

                    return;
                }
                if (mode == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String text = mode.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text, "");
                int intValue = text.hashCode();
                switch (intValue) {
                    case -1362669950:
                        {
                            if (text.equals("mineplex")) {
                                player2.setMotionY(player2.getMotionY() + 0.01321D);

                                player2.setJumpMovementFactor(0.08F);
                                MovementUtils.the(0.0F, 1, null);
                            }
                            break;
                        }
                    case 706904561:
                        {
                            boolean flag = text.equals("mineplex3");
                            if (((flag))) {

                                player2.setJumpMovementFactor(0.09F);

                                player2.setMotionY(player2.getMotionY() + Double.longBitsToDouble(2289384334159490832L << 29185));

                                player2.setJumpMovementFactor(0.08F);
                                MovementUtils.the(0.0F, 1, null);
                            }
                            break;
                        }
                    case 706904560:
                        {
                            if (text.equals("mineplex2") && this.to) {
                                player2.setJumpMovementFactor(0.1F);

                                if (player2.getFallDistance() > 1.5F) {
                                    player2.setJumpMovementFactor(0.0F);

                                    player2.setMotionY(-10.0F);
                                }

                                MovementUtils.the(0.0F, 1, null);
                            }
                            break;
                        }
                    case 92570111:
                        {
                            if (((text.equals("aacv2")))) {

                                player2.setJumpMovementFactor(0.09F);

                                player2.setMotionY(player2.getMotionY() + Double.longBitsToDouble(2289384334159490832L << 29185));

                                player2.setJumpMovementFactor(0.08F);
                                MovementUtils.the(0.0F, 1, null);
                            }
                            break;
                        }
                    case 92570110:
                        {
                            if (text.equals("aacv1")) {
                                player2.setMotionY(player2.getMotionY() + 0.05999D);

                                MovementUtils.strafe(MovementUtils.the.getSpeed() * 1.08F);
                            }
                            break;
                        }
                    case 92570112:
                        {
                            if (((text.equals("aacv3")))) {
                                float fallDistance = player2.getFallDistance();

                                if (!((!((fallDistance > 0.5F))) || ((this.in)))) {
                                    double doubleValue = 3.0D;
                                    IEnumFacing horizontalFacing = player2.getHorizontalFacing();
                                    double doubleValue2 = 0.0;
                                    double doubleValue3 = 0.0;
                                    if (!horizontalFacing.isNorth()) {

                                        if (!horizontalFacing.isEast()) {
                                            if (!horizontalFacing.isSouth()) {
                                                if (horizontalFacing.isWest()) {
                                                    doubleValue2 = -doubleValue;
                                                }

                                            } else {
                                                doubleValue3 = doubleValue;
                                            }
                                        } else {

                                            doubleValue2 = doubleValue;
                                        }

                                    } else {
                                        doubleValue3 = -doubleValue;
                                    }
                                    player2.setPosition(player2.getPosX() + doubleValue2, player2.getPosY(), player2.getPosZ() + doubleValue3);
                                    boolean flag2 = true;
                                    this.in = flag2;
                                }
                            }
                            break;
                        }
                    case 108891:
                        {
                            if (text.equals("ncp")) {
                                float speed = MovementUtils.the.getSpeed();
                                float floatValue;
                                if (!this.a) {
                                    floatValue = 1.0F;
                                } else {
                                    floatValue = ((Number) this.ncpBoostValue.get()).floatValue();
                                }

                                MovementUtils.strafe(speed * floatValue);

                                this.a = false;
                            }
                            break;
                        }
                    default:
                        {
                            break;
                        }
                }
            }

            if ((Boolean) this.autoJumpValue.get() && player2.getOnGround() && MovementUtils.of()) {
                this.of = true;
                player2.jump();
            }
        }
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        String mode = (String) ((Value) this.modeValue).get();

        if (StringsKt__StringsJVMKt.equals(mode, "mineplex3", true)) {
            if (player.getFallDistance() == 0.0f) {
                return;
            }

            player.setMotionY(player.getMotionY() + 0.037D);
            return;
        }

        if (!StringsKt__StringsJVMKt.equals(mode, "ncp", true)) {
            return;
        }

        if (MovementUtils.of()) {
            return;
        }

        if (!this.of) {
            return;
        }
        player.setMotionX(0.0);
        player.setMotionZ(0.0);

        moveEvent.a();
    }

    @EventTarget(ignoreCondition = true)
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        Intrinsics.checkParameterIsNotNull(jumpEvent, "");

        this.of = true;

        this.a = true;

        this.in = false;

        if (!((Module) this).getState()) {
            return;
        }

        String mode = (String) ((Value) this.modeValue).get();

        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            default:
                {
                    return;
                }
            case "mineplex2":
                {
                    break;
                }
            case "mineplex":
                {
                    jumpEvent.setMotion(jumpEvent.getMotion() * 4.08F);
                    return;
                }
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (!player.isCollidedHorizontally()) {
            return;
        }

        jumpEvent.setMotion(2.31F);

        this.to = true;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        player2.setOnGround(false);
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public LongJump() {
        String[] stringArray = new String[] { "NCP", "AACv1", "AACv2", "AACv3", "Mineplex", "Mineplex2", "Mineplex3" };

        this.modeValue = new ListValue("Mode", stringArray, "NCP");
        this.ncpBoostValue = new FloatValue("NCPBoost", 4.25F, 1.0f, 10.0F);
        this.autoJumpValue = new BoolValue("AutoJump", false);
    }
}
