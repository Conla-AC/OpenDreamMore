package net.ccbluex.liquidbounce.utils;

import java.math.BigDecimal;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;

public final class MovementUtils extends MinecraftInstance {
    private static double bps;
    public static final MovementUtils the;

    public final double getBps() {
        return bps;
    }

    public final void setBps(double d) {
        bps = d;
    }

    public final float getSpeed() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        double d = player.getMotionX();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue = d * player2.getMotionX();
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        double motionZ = player3.getMotionZ();
        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
        if (player4 == null) {
            Intrinsics.throwNpe();
        }

        return (float) Math.sqrt(doubleValue + motionZ * player4.getMotionZ());
    }

    public final void be(double d) {
        float f;
        double moveStrafe;
        double moveForward;

        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        moveForward = player.getMovementInput().getMoveForward();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        moveStrafe = player2.getMovementInput().getMoveStrafe();
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        f = player3.getRotationYaw();
        if (moveForward == 0.0 && moveStrafe == 0.0) {
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            player4.setMotionX(0.0);
            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
            if (player5 == null) {
                Intrinsics.throwNpe();
            }
            player5.setMotionZ(0.0);
            return;
        }
        if (moveForward != 0.0) {
            if (!(moveStrafe > 0.0)) {
                if (moveStrafe < 0.0) {
                    int intValue2 = !(moveForward > 0.0) ? -45 : 45;
                    f += (float) intValue2;
                }
            } else {
                int intValue = !(moveForward > 0.0) ? 45 : -45;
                f += (float) intValue;
            }
            moveStrafe = 0.0;
            if (!(moveForward > 0.0)) {
                if (moveForward < 0.0) {
                    moveForward = -1.0D;
                }
            } else {
                moveForward = 1.0;
            }
        }

        double doubleValue = Math.cos(Math.toRadians((double) f + 90.0D));
        double doubleValue2 = Math.sin(Math.toRadians((double) f + 90.0D));
        IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
        if (player6 == null) {
            Intrinsics.throwNpe();
        }
        player6.setMotionX(moveForward * d * doubleValue + moveStrafe * d * doubleValue2);
        IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
        if (player7 == null) {
            Intrinsics.throwNpe();
        }
        player7.setMotionZ(moveForward * d * doubleValue2 - moveStrafe * d * doubleValue);
    }

    @JvmStatic
    public static void and() {}

    public static final boolean of() {
        if (MinecraftInstance.mc.getThePlayer() == null) return false;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.getMovementInput().getMoveForward() == 0.0f) {
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            return player2.getMovementInput().getMoveStrafe() != 0.0f;
        }
        return true;
    }

    @JvmStatic
    public static final float getScaffoldRotation(float f, float floatValue) {
        float floatValue2 = f;
        floatValue2 += 180.0F;
        float floatValue3 = -0.5F;
        if (floatValue < 0.0f) {
            floatValue2 -= 90.0F * floatValue3;
        }
        if (floatValue > 0.0f) {
            floatValue2 += 90.0F * floatValue3;
        }
        return floatValue2;
    }

    public final void doTargetStrafe(
            @NotNull EntityLivingBase entityLivingBase,
            float f,
            float floatValue,
            @NotNull MoveEvent moveEvent,
            int intValue) {
        double d;
        Intrinsics.checkParameterIsNotNull(entityLivingBase, "");
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
        if (!MovementUtils.of()) {
            return;
        }
        double doubleValue;
        double doubleValue2 = 0.0;

        double doubleValue3 = moveEvent.in() * moveEvent.in() + moveEvent.have() * moveEvent.have();

        double doubleValue4 = Math.sqrt(doubleValue3);
        if (doubleValue4 <= 1.0E-4D) {
            return;
        }
        doubleValue3 = 0.0;
        if ((double) f > 0.001D) {
            doubleValue3 = 1.0;
        } else if ((double) f < -0.001D) {
            doubleValue3 = -1.0D;
        }
        float floatValue2 = 0.01F;
        if (intValue == 1) {
            floatValue2 = MinecraftInstance.mc2.field_71439_g.func_70032_d(entityLivingBase);
        } else if (intValue == 0) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            double doubleValue5 = player.getPosX() - entityLivingBase.field_70165_t;
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            double doubleValue6 = doubleValue5 * (player2.getPosX() - entityLivingBase.field_70165_t);
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            double doubleValue7 = player3.getPosZ() - entityLivingBase.field_70161_v;
            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }
            d = doubleValue6 + doubleValue7 * (player4.getPosZ() - entityLivingBase.field_70161_v);

            floatValue2 = (float) Math.sqrt(d);
        }
        doubleValue =
                (double) floatValue2 < (double) floatValue - doubleValue4
                        ? (-1.0D)
                        : ((double) floatValue2 > (double) floatValue + doubleValue4
                                ? 1.0
                                : (double) (floatValue2 - floatValue) / doubleValue4);
        if ((double) floatValue2 < (double) floatValue + doubleValue4 * 2.0D
                && (double) floatValue2 > (double) floatValue - doubleValue4 * 2.0D) {
            doubleValue2 = 1.0;
        }
        double doubleValue8 = doubleValue * doubleValue + (doubleValue2 *= doubleValue3) * doubleValue2;

        d = Math.sqrt(doubleValue8);
        doubleValue /= d;
        doubleValue2 /= d;

        doubleValue8 = Math.toDegrees(Math.asin(doubleValue2));
        if (doubleValue8 > 0.0) {
            if (doubleValue < 0.0) {}

        } else if (doubleValue < 0.0) {

        }
        IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
        if (player5 == null) {
            Intrinsics.throwNpe();
        }

        player5.setMotionX(moveEvent.in());
        IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
        if (player6 == null) {
            Intrinsics.throwNpe();
        }

        player6.setMotionZ(moveEvent.have());
    }

    public static void the(
            MovementUtils movementUtils,
            EntityLivingBase entityLivingBase,
            float f,
            float floatValue,
            MoveEvent moveEvent,
            int intValue,
            int intValue2,
            Object value) {
        if ((intValue2 & 0x10) != 0) {
            intValue = 0;
        }

        movementUtils.doTargetStrafe(entityLivingBase, f, floatValue, moveEvent, intValue);
    }

    public final boolean a() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (player.getMotionX() != 0.0) {
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            if (player2.getMotionZ() != 0.0) {
                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                if (player3 == null) {
                    Intrinsics.throwNpe();
                }
                return player3.getMotionY() != 0.0;
            }
        }
        return false;
    }

    public final double getBlockSpeed(@NotNull EntityLivingBase entityLivingBase) {
        Intrinsics.checkParameterIsNotNull(entityLivingBase, "");

        return ((Number)
                        BigDecimal.valueOf(
                                        Math.sqrt(
                                                        Math.pow(entityLivingBase.field_70165_t - entityLivingBase.field_70169_q, 2.0D)
                                                                + Math.pow(entityLivingBase.field_70161_v - entityLivingBase.field_70166_s, 2.0D))
                                                * 20.0D).setScale(1, 4)).doubleValue();
    }

    public final boolean isOnGround(double d) {
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        IEntity iEntity = player;
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        return !iWorldClient.getCollidingBoundingBoxes(iEntity, player2.getEntityBoundingBox().offset(0.0, -d, 0.0)).isEmpty();
    }

    @JvmStatic
    @JvmOverloads
    public static final void strafe(float f) {
        IEntityPlayerSP player;
        if (!MovementUtils.of()) {
            return;
        }
        double d = MovementUtils.have();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP player3 = player = player2;

        double doubleValue = Math.sin(d);
        player3.setMotionX(-doubleValue * (double) f);
        player3 = player;

        doubleValue = Math.cos(d);
        player3.setMotionZ(doubleValue * (double) f);
    }

    public static void the(float f, int intValue, Object value) {
        if ((intValue & 1) != 0) {
            f = the.getSpeed();
        }
        MovementUtils.strafe(f);
    }

    @JvmStatic
    @JvmOverloads
    public static final void in() {
        MovementUtils.the(0.0f, 1, null);
    }

    @JvmStatic
    public static final void forward(double d) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        double doubleValue = Math.toRadians(player.getRotationYaw());
        double posX = player.getPosX();

        double posY = Math.sin(doubleValue);
        double doubleValue2 = posX + -posY * d;
        double posZ = player.getPosZ();
        posY = player.getPosY();
        posX = doubleValue2;

        player.setPosition(posX, posY, posZ + Math.cos(doubleValue) * d);
    }

    @JvmStatic
    public static void to() {}

    public static final double have() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        float f = player.getRotationYaw();
        if (player.getMoveForward() < 0.0f) {
            f += 180.0F;
        }
        float floatValue = 1.0f;

        if (player.getMoveForward() < 0.0f) {
            floatValue = -0.5F;
        } else {
            if (player.getMoveForward() > 0.0f) {
                floatValue = 0.5F;
            }
        }

        if (player.getMoveStrafing() > 0.0f) {
            f -= 90.0F * floatValue;
        }

        if (!(player.getMoveStrafing() < 0.0f)) return Math.toRadians(f);
        f += 90.0F * floatValue;
        return Math.toRadians(f);
    }

    private MovementUtils() {}

    static {
        MovementUtils movementUtils;
        the = movementUtils = new MovementUtils();
    }
}
