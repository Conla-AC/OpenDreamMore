package net.ccbluex.liquidbounce.utils;

import java.util.Random;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition.WMovingObjectType;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.TickEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.combat.FastBow;
import net.ccbluex.liquidbounce.utils.entity.EntityRaycastUtils;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

public final class RotationUtils extends MinecraftInstance implements Listenable {
    private static final Random of;
    private static int a;
    public static Rotation the;
    public static Rotation be;
    public static boolean and;
    private static double in;
    private static double to;
    private static double have;

    public static Rotation the(IEntityLivingBase iEntityLivingBase) {
        return RotationUtils.the(iEntityLivingBase.getPosX(), iEntityLivingBase.getPosY() + (double) iEntityLivingBase.getEyeHeight() - 0.4D, iEntityLivingBase.getPosZ());
    }

    public static Rotation the(double d, double doubleValue, double doubleValue2) {
        double doubleValue3 = d - MinecraftInstance.mc.getThePlayer().getPosX();
        double doubleValue4 = doubleValue - (MinecraftInstance.mc.getThePlayer().getPosY() + (double) MinecraftInstance.mc.getThePlayer().getEyeHeight());
        double doubleValue5 = doubleValue2 - MinecraftInstance.mc.getThePlayer().getPosZ();
        double doubleValue6 = MathHelper.func_76133_a(doubleValue3 * doubleValue3 + doubleValue5 * doubleValue5);
        float f = (float)(Math.atan2(doubleValue5, doubleValue3) * 180.0D / 3.141592653589793D) - 90.0F;
        float floatValue = (float)(-(Math.atan2(doubleValue4, doubleValue6) * 180.0D / 3.141592653589793D));
        return new Rotation(f, floatValue);
    }

    public static Rotation the(
            IAxisAlignedBB axisAlignedBB,
            WVec3 wVec3,
            boolean flag,
            boolean flag2,
            float floatValue) {
        WVec3 wVec32 =
                new WVec3(
                        MinecraftInstance.mc.getThePlayer().getPosX(),
                        MinecraftInstance.mc.getThePlayer().getEntityBoundingBox().getMinY()
                                + MinecraftInstance.mc.getThePlayer().getEyeHeight(),
                        MinecraftInstance.mc.getThePlayer().getPosZ());
        WVec3 positionEyes = MinecraftInstance.mc.getThePlayer().getPositionEyes(1.0F);
        VecRotation vecRotation = null;

        for (double doubleValue = 0.15D; doubleValue < 0.85D; doubleValue += 0.1D) {
            long longValue = 9189144676107583796L;

            longValue = (longValue >>> 24065) - -1789588121L;

            for (double doubleValue2 = Double.longBitsToDouble(longValue << 8832);
                    doubleValue2 < 1.0;
                    doubleValue2 += 0.1D) {
                for (double doubleValue3 = 0.15D; doubleValue3 < 0.85D; doubleValue3 += 0.1D) {
                    WVec3 wVec33 =
                            new WVec3(
                                    axisAlignedBB.getMinX()
                                            + (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX())
                                                    * doubleValue,
                                    axisAlignedBB.getMinY()
                                            + (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY())
                                                    * doubleValue2,
                                    axisAlignedBB.getMinZ()
                                            + (axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ())
                                                    * doubleValue3);
                    Rotation rotation = be(wVec33, flag);

                    if (!(positionEyes.distanceTo(wVec33) > floatValue) && (flag2 || the(wVec33))) {
                        VecRotation vecRotation2 = new VecRotation(wVec33, rotation);
                        if (vecRotation == null) {
                            vecRotation = vecRotation2;
                        }
                    }
                }
            }
        }

        if (flag) {
            double motionX = MinecraftInstance.mc.getThePlayer().getMotionX();
            double motionZ = MinecraftInstance.mc.getThePlayer().getMotionZ();

            wVec32.addVector(motionX, MinecraftInstance.mc.getThePlayer().getMotionY(), motionZ);
        }

        double doubleValue4 = wVec3.getXCoord() - wVec32.getXCoord();
        double doubleValue5 = wVec3.getYCoord() - wVec32.getYCoord();
        double doubleValue6 = wVec3.getZCoord() - wVec32.getZCoord();
        return new Rotation(
                WMathHelper.wrapAngleTo180_float((float) Math.toDegrees(Math.atan2(doubleValue6, doubleValue4)) - 90.0F),
                WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(doubleValue5, Math.sqrt(doubleValue4 * doubleValue4 + doubleValue6 * doubleValue6))))));
    }

    public static Rotation the(WVec3 wVec3, boolean flag) {
        WVec3 wVec32 =
                new WVec3(
                        MinecraftInstance.mc2.field_71439_g.field_70165_t,
                        MinecraftInstance.mc2.field_71439_g.func_174813_aQ().field_72338_b
                                + (double) MinecraftInstance.mc2.field_71439_g.func_70047_e(),
                        MinecraftInstance.mc2.field_71439_g.field_70161_v);

        double d = wVec3.getXCoord() - wVec32.getXCoord();

        double doubleValue = wVec3.getYCoord() - wVec32.getYCoord();

        double doubleValue2 = wVec3.getZCoord() - wVec32.getZCoord();
        double doubleValue3 = MathHelper.func_76133_a(d * d + doubleValue2 * doubleValue2);
        float f = (float) (Math.atan2(doubleValue2, d) * 180.0D / 3.141592653589793D) - 90.0F;
        float floatValue = (float)(-Math.atan2(doubleValue, doubleValue3) * 180.0D / 3.141592653589793D);
        return new Rotation(f, floatValue);
    }

    public static VecRotation the(
            IAxisAlignedBB axisAlignedBB,
            boolean flag,
            boolean flag2,
            boolean flag3,
            boolean flag4,
            float floatValue) {
        if (flag) {
            WVec3 wVec3 =
                    new WVec3(
                            axisAlignedBB.getMinX()
                                    + (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX())
                                            * (in * 0.3D + 1.0),
                            axisAlignedBB.getMinY()
                                    + (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY())
                                            * (to * 0.3D + 1.0),
                            axisAlignedBB.getMinZ()
                                    + (axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ())
                                            * (have * 0.3D + 1.0));
            return new VecRotation(wVec3, be(wVec3, flag3));
        }

        double doubleValue = axisAlignedBB.getMinX() + (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX()) * in * 0.8D;
        double minY = axisAlignedBB.getMinY();
        double doubleValue2 = (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY()) * to;

        Rotation rotation =
                be(
                        new WVec3(
                                doubleValue,
                                minY
                                        + doubleValue2
                                                * Double.longBitsToDouble(4605380979757773448L ^ 673871241L << 4993),
                                axisAlignedBB.getMinZ()
                                        + (axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ())
                                                * have
                                                * 0.8D),
                        flag3);
        WVec3 positionEyes = MinecraftInstance.mc.getThePlayer().getPositionEyes(1.0F);
        double doubleValue3;
        double doubleValue4;
        double doubleValue5;
        double doubleValue6;
        double doubleValue7;
        double doubleValue8;
        double doubleValue9;
        double doubleValue10;
        double doubleValue11;
        VecRotation vecRotation = null;
        doubleValue3 = 0.45D;
        doubleValue6 = 0.55D;
        long longValue = -133306548970166680L;

        doubleValue9 = Double.longBitsToDouble(longValue >>> 9730);
        doubleValue4 = 0.65D;
        doubleValue7 = 0.75D;
        doubleValue10 = 0.0125D;
        longValue = -1885033978L;
        long longValue2 = -1838071869;

        doubleValue5 = Double.longBitsToDouble(longValue ^ longValue2 >>> 11456 ^ 4601778099319298312L);
        longValue = 2301564589567691981L;

        doubleValue8 = Double.longBitsToDouble(longValue << 22849);
        doubleValue11 = 0.0125D;

        for (double doubleValue12 = doubleValue3;
                doubleValue12 < doubleValue6;
                doubleValue12 += doubleValue9) {
            for (double doubleValue13 = doubleValue4;
                    doubleValue13 < doubleValue7;
                    doubleValue13 += doubleValue10) {
                for (double doubleValue14 = doubleValue5;
                        doubleValue14 < doubleValue8;
                        doubleValue14 += doubleValue11) {
                    WVec3 wVec32 =
                            new WVec3(
                                    axisAlignedBB.getMinX()
                                            + (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX())
                                                    * doubleValue12,
                                    axisAlignedBB.getMinY()
                                            + (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY())
                                                    * doubleValue13,
                                    axisAlignedBB.getMinZ()
                                            + (axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ())
                                                    * doubleValue14);
                    Rotation rotation2 = be(wVec32, flag3);

                    if (!(positionEyes.distanceTo(wVec32) > floatValue) && (flag4 || the(wVec32))) {
                        VecRotation vecRotation2 = new VecRotation(wVec32, rotation2);
                        if (vecRotation != null) {
                            if (!flag2) {
                                if (!(the(vecRotation2.be()) < the(vecRotation.be()))) {
                                    continue;
                                }
                            } else if (!(the(vecRotation2.be(), rotation)
                                    < the(vecRotation.be(), rotation))) {
                                continue;
                            }
                        }

                        vecRotation = vecRotation2;
                    }
                }
            }
        }

        return vecRotation;
    }

    public static VecRotation the(WBlockPos wBlockPos) {
        if (wBlockPos == null) {
            return null;
        }

        VecRotation vecRotation = null;
        long longValue = -79263353441720728L;

        double x = Double.longBitsToDouble(longValue >>> 14338);

        while (true) {
            if (!(x < Double.longBitsToDouble(-21617278211378380L >>> 15298))) {
                return vecRotation;
            }

            longValue = 4591870181581986255L;
            long longValue2 = 1385185370;

            double y = Double.longBitsToDouble(longValue ^ (longValue2 << 9409) + -983695455L);

            while (y < 0.9D) {
                double z = 0.1D;

                while (z < 0.9D) {
                    WVec3 wVec3 =
                            new WVec3(
                                    MinecraftInstance.mc.getThePlayer().getPosX(),
                                    MinecraftInstance.mc.getThePlayer().getEntityBoundingBox().getMinY()
                                            + MinecraftInstance.mc.getThePlayer().getEyeHeight(),
                                    MinecraftInstance.mc.getThePlayer().getPosZ());

                    WVec3 vec = new WVec3(wBlockPos).addVector(x, y, z);
                    double doubleValue = wVec3.distanceTo(vec);
                    double doubleValue2 = vec.getXCoord() - wVec3.getXCoord();
                    double doubleValue3 = vec.getYCoord() - wVec3.getYCoord();
                    double doubleValue4 = vec.getZCoord() - wVec3.getZCoord();
                    double doubleValue5 = Math.sqrt(doubleValue2 * doubleValue2 + doubleValue4 * doubleValue4);
                    float floatValue = (float) Math.toDegrees(Math.atan2(doubleValue4, doubleValue2));

                    Rotation rotation =
                            new Rotation(
                                    WMathHelper.wrapAngleTo180_float(floatValue - 90.0F),
                                    WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(doubleValue3, doubleValue5)))));
                    WVec3 wVec32 = be(rotation);
                    double x2 = wVec32.getXCoord() * doubleValue;
                    double z2 = wVec32.getZCoord() * doubleValue;

                    WVec3 wVec33 = wVec3.addVector(x2, wVec32.getYCoord() * doubleValue, z2);
                    IMovingObjectPosition movingObjectPosition = MinecraftInstance.mc.getTheWorld().rayTraceBlocks(wVec3, wVec33, false, false, true);
                    if (movingObjectPosition != null
                            && movingObjectPosition.getTypeOfHit() == WMovingObjectType.BLOCK) {
                        VecRotation vecRotation2 = new VecRotation(vec, rotation);
                        if (vecRotation == null || the(vecRotation2.be()) < the(vecRotation.be())) {
                            vecRotation = vecRotation2;
                        }
                    }

                    long longValue3 = -79263353441720728L >>> 4419;

                    z += Double.longBitsToDouble(longValue3 << 22081);
                }

                y += Double.longBitsToDouble((9183740355935905226L >>> 3009) + 2099005109L);
            }

            x += 0.1D;
        }
    }

    public static void the(IEntity entity, boolean flag, boolean flag2, float floatValue) {
        IEntityPlayerSP player;
        double doubleValue;
        double doubleValue2;
        double posZ;
        double doubleValue3;

        player = MinecraftInstance.mc.getThePlayer();
        doubleValue =
                entity.getPosX()
                        + (!flag2 ? 0.0 : (entity.getPosX() - entity.getPrevPosX()) * floatValue)
                        - (player.getPosX()
                                + (!flag2 ? 0.0 : player.getPosX() - player.getPrevPosX()));
        posZ = entity.getEntityBoundingBox().getMinY() + (!flag2 ? 0.0 : (entity.getEntityBoundingBox().getMinY() - entity.getPrevPosY()) * floatValue) + entity.getEyeHeight();
        doubleValue2 =
                posZ
                        - Double.longBitsToDouble(9189144679686760038L << 29249 >>> 15362)
                        - (player.getEntityBoundingBox().getMinY()
                                + (!flag2 ? 0.0 : player.getPosY() - player.getPrevPosY()))
                        - player.getEyeHeight();
        posZ = entity.getPosZ();
        if (!flag2) {
            doubleValue3 = 0.0;
        } else {
            doubleValue3 = (entity.getPosZ() - entity.getPrevPosZ()) * floatValue;
        }

        double doubleValue4 = posZ + doubleValue3 - (player.getPosZ() + (!flag2 ? 0.0 : player.getPosZ() - player.getPrevPosZ()));
        double doubleValue5 = Math.sqrt(doubleValue * doubleValue + doubleValue4 * doubleValue4);
        Class<FastBow> type = FastBow.class;

        Module module = LiquidBounce.moduleManager.requireModule(type);
        float floatValue2;
        if (module.getState()) {
            floatValue2 = 1.0F;
        } else {
            float itemInUseDuration = player.getItemInUseDuration();

            floatValue2 = itemInUseDuration / 20.0F;
        }

        float floatValue3 = floatValue2;

        float floatValue4 = (floatValue3 * floatValue3 + floatValue3 * 2.0F) / 3.0F;
        if (floatValue4 > 1.0F) {
            floatValue4 = 1.0F;
        }

        float floatValue5 = (float)(Math.atan2(doubleValue4, doubleValue) * 180.0D / 3.141592653589793D);

        Rotation rotation =
                new Rotation(
                        floatValue5 - 90.0F,
                        (float)
                                (-Math.toDegrees(
                                        Math.atan(
                                                (floatValue4 * floatValue4
                                                                - Math.sqrt(
                                                                        floatValue4
                                                                                        * floatValue4
                                                                                        * floatValue4
                                                                                        * floatValue4
                                                                                - 0.006000000052154064D
                                                                                        * (0.006000000052154064D
                                                                                                        * (doubleValue5
                                                                                                                * doubleValue5)
                                                                                                + 2.0D
                                                                                                        * doubleValue2
                                                                                                        * (floatValue4
                                                                                                                * floatValue4))))
                                                        / (0.006000000052154064D
                                                                * doubleValue5)))));
        if (!flag) {
            Rotation rotation2 = new Rotation(player.getRotationYaw(), player.getRotationPitch());

            Random random = new Random();
            byte byteValue = 6;

            the(rotation2, rotation, 10 + random.nextInt(byteValue)).toPlayer(MinecraftInstance.mc.getThePlayer());
        } else {
            and(rotation);
        }
    }

    public static Rotation be(WVec3 wVec3, boolean flag) {
        WVec3 wVec32 =
                new WVec3(
                        MinecraftInstance.mc.getThePlayer().getPosX(),
                        MinecraftInstance.mc.getThePlayer().getEntityBoundingBox().getMinY()
                                + (double) MinecraftInstance.mc.getThePlayer().getEyeHeight(),
                        MinecraftInstance.mc.getThePlayer().getPosZ());
        if (flag) {
            double d = MinecraftInstance.mc.getThePlayer().getMotionZ();
            double motionY = MinecraftInstance.mc.getThePlayer().getMotionY();

            wVec32.addVector(MinecraftInstance.mc.getThePlayer().getMotionX(), motionY, d);
        }

        double d = wVec3.getXCoord() - wVec32.getXCoord();

        double doubleValue = wVec3.getYCoord() - wVec32.getYCoord();

        double doubleValue2 = wVec3.getZCoord() - wVec32.getZCoord();
        return new Rotation(
                WMathHelper.wrapAngleTo180_float((float) Math.toDegrees(Math.atan2(doubleValue2, d)) - 90.0F),
                WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(doubleValue, Math.sqrt(d * d + doubleValue2 * doubleValue2))))));
    }

    public static WVec3 the(IAxisAlignedBB iAxisAlignedBB) {
        return new WVec3(
                iAxisAlignedBB.getMinX()
                        + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * 0.5D,
                iAxisAlignedBB.getMinY()
                        + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * 0.5D,
                iAxisAlignedBB.getMinZ()
                        + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * 0.5D);
    }

    public static VecRotation the(
            IAxisAlignedBB axisAlignedBB,
            boolean flag,
            boolean flag2,
            boolean flag3,
            boolean flag4,
            float floatValue,
            boolean flag5,
            boolean flag6) {
        if (flag) {
            double doubleValue = axisAlignedBB.getMinX() + (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX()) * (in * 0.3D + 1.0);
            double minY = axisAlignedBB.getMinY();
            double minZ = axisAlignedBB.getMaxY() - axisAlignedBB.getMinY();

            minY += minZ * (to * Double.longBitsToDouble((9198151881938189474L >>> 2881) - 1498344222L) + 1.0);
            minZ = axisAlignedBB.getMinZ();
            double doubleValue2 = axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ();

            WVec3 wVec3 = new WVec3(doubleValue, minY, minZ + doubleValue2 * (have * Double.longBitsToDouble(-1431582534L ^ -4599075940329784439L << 1536) + 1.0));
            return new VecRotation(wVec3, be(wVec3, flag3));
        }

        double doubleValue3 = axisAlignedBB.getMinX() + (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX()) * in * 0.8D;
        double minY2 = axisAlignedBB.getMinY();
        double doubleValue4 = (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY()) * to;

        Rotation rotation =
                be(
                        new WVec3(
                                doubleValue3,
                                minY2
                                        + doubleValue4
                                                * Double.longBitsToDouble(2302690489474534605L << 15617),
                                axisAlignedBB.getMinZ()
                                        + (axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ())
                                                * have
                                                * 0.8D),
                        flag3);
        WVec3 positionEyes = MinecraftInstance.mc.getThePlayer().getPositionEyes(1.0F);
        VecRotation vecRotation = null;

        for (double doubleValue5 = 0.15D; doubleValue5 < 0.85D; doubleValue5 += 0.1D) {
            long longValue = -68454714336031540L;

            longValue >>>= 2753;

            double doubleValue6 = Double.longBitsToDouble(longValue >>> 10817);

            while (doubleValue6 < 1.0) {
                double doubleValue7 = 0.15D;

                while (true) {
                    if (!(doubleValue7 < Double.longBitsToDouble(9211662677823612518L >>> 6273))) {
                        doubleValue6 += Double.longBitsToDouble(4591870181022435382L - 955477660L);
                        break;
                    }

                    WVec3 wVec32 =
                            new WVec3(
                                    axisAlignedBB.getMinX()
                                            + (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX())
                                                    * (!flag5 ? 0.5D : doubleValue5),
                                    axisAlignedBB.getMinY()
                                            + (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY())
                                                    * (!flag6 ? 0.5D : doubleValue6),
                                    axisAlignedBB.getMinZ()
                                            + (axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ())
                                                    * (!flag5 ? 0.5D : doubleValue7));
                    Rotation rotation2 = be(wVec32, flag3);

                    if (!(positionEyes.distanceTo(wVec32) > floatValue) && (flag4 || the(wVec32))) {
                        VecRotation vecRotation2 = new VecRotation(wVec32, rotation2);
                        if (vecRotation != null) {
                            if (!flag2) {
                                if (the(vecRotation2.be()) < the(vecRotation.be())) {

                                    vecRotation = vecRotation2;
                                }
                            } else {
                                if (the(vecRotation2.be(), rotation)
                                        < the(vecRotation.be(), rotation)) {

                                    vecRotation = vecRotation2;
                                }
                            }
                        } else {

                            vecRotation = vecRotation2;
                        }
                    }

                    doubleValue7 += Double.longBitsToDouble(2295935090033478861L << 15489);
                }
            }
        }

        return vecRotation;
    }

    public static VecRotation be(
            IAxisAlignedBB axisAlignedBB,
            boolean flag,
            boolean flag2,
            boolean flag3,
            boolean flag4,
            float floatValue) {
        if (flag) {
            double minX = axisAlignedBB.getMinX();
            double doubleValue = axisAlignedBB.getMaxX() - axisAlignedBB.getMinX();

            minX += doubleValue * (in * Double.longBitsToDouble(9198151878941501030L >>> 28929) + 1.0);
            doubleValue = axisAlignedBB.getMinY() + (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY()) * (to * 0.3D + 1.0);
            double minZ = axisAlignedBB.getMinZ();
            double doubleValue2 = axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ();
            double have2 = have;

            WVec3 wVec3 = new WVec3(minX, doubleValue, minZ + doubleValue2 * (have2 * Double.longBitsToDouble(794131062L ^ 9198151878176445066L >>> 5313) + 1.0));
            return new VecRotation(wVec3, be(wVec3, flag3));
        }

        double minX2 = axisAlignedBB.getMinX();
        double minY = (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX()) * in;

        minX2 += minY * Double.longBitsToDouble((4605380977877680267L << 6336) + 1071388943L);
        minY = axisAlignedBB.getMinY();
        double doubleValue3 = (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY()) * to;

        Rotation rotation =
                be(
                        new WVec3(
                                minX2,
                                minY
                                        + doubleValue3
                                                * Double.longBitsToDouble(1466380405L ^ -25220154330011716L >>> 21698),
                                axisAlignedBB.getMinZ()
                                        + (axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ())
                                                * have
                                                * 0.8D),
                        flag3);
        WVec3 positionEyes = MinecraftInstance.mc.getThePlayer().getPositionEyes(1.0F);
        VecRotation vecRotation = null;
        double doubleValue4 = 0.15D;

        while (true) {
            long longValue = 4605831338911806259L;

            if (!(doubleValue4 < Double.longBitsToDouble(longValue << 24512))) {
                return vecRotation;
            }

            double doubleValue5 = 0.15D;

            while (doubleValue5 < 1.0) {
                double doubleValue6 = Double.longBitsToDouble(-68454714336031540L >>> 12034);

                while (doubleValue6 < 0.85D) {
                    WVec3 wVec32 =
                            new WVec3(
                                    axisAlignedBB.getMinX()
                                            + (axisAlignedBB.getMaxX() - axisAlignedBB.getMinX())
                                                    * doubleValue4,
                                    axisAlignedBB.getMinY()
                                            + (axisAlignedBB.getMaxY() - axisAlignedBB.getMinY())
                                                    * doubleValue5,
                                    axisAlignedBB.getMinZ()
                                            + (axisAlignedBB.getMaxZ() - axisAlignedBB.getMinZ())
                                                    * doubleValue6);
                    Rotation rotation2 = be(wVec32, flag3);

                    if (!(positionEyes.distanceTo(wVec32) > floatValue) && (flag4 || the(wVec32))) {
                        VecRotation vecRotation2 = new VecRotation(wVec32, rotation2);
                        if (vecRotation != null) {
                            if (!flag2) {
                                if (the(vecRotation2.be()) < the(vecRotation.be())) {

                                    vecRotation = vecRotation2;
                                }
                            } else {
                                if (the(vecRotation2.be(), rotation)
                                        < the(vecRotation.be(), rotation)) {

                                    vecRotation = vecRotation2;
                                }
                            }
                        } else {

                            vecRotation = vecRotation2;
                        }
                    }

                    longValue = 4591870178018377325L;

                    longValue <<= 27136;

                    doubleValue6 += Double.longBitsToDouble(longValue - -2048580397L);
                }

                longValue = 2295935090033478861L;

                doubleValue5 += Double.longBitsToDouble(longValue << 9729);
            }

            longValue = 4591870181756889819L;

            doubleValue4 += Double.longBitsToDouble(longValue << 8512 ^ 1741321025L);
        }
    }

    public static double the(IEntity iEntity) {
        return RotationUtils.the(
                RotationUtils.be(RotationUtils.the(iEntity.getEntityBoundingBox()), true),
                new Rotation(MinecraftInstance.mc.getThePlayer().getRotationYaw(), MinecraftInstance.mc.getThePlayer().getRotationPitch()));
    }

    public static double the(Rotation rotation) {
        return be == null ? 0.0 : RotationUtils.the(rotation, be);
    }

    public static double the(Rotation rotation, Rotation rotation2) {
        return Math.hypot(RotationUtils.the(rotation.the(), rotation2.the()), rotation.be() - rotation2.be());
    }

    @NotNull
    public static Rotation the(Rotation rotation, Rotation rotation2, float f) {
        float floatValue = RotationUtils.the(rotation2.the(), rotation.the());

        float floatValue2 = RotationUtils.the(rotation2.be(), rotation.be());

        return new Rotation(rotation.the() + (floatValue > f ? f : Math.max(floatValue, -f)), rotation.be() + (floatValue2 > f ? f : Math.max(floatValue2, -f)));
    }

    private static float the(float f, float floatValue) {
        return ((f - floatValue) % 360.0F + 540.0F) % 360.0F - 180.0F;
    }

    public static WVec3 be(Rotation rotation) {
        float floatValue = (float) Math.cos(-rotation.the() * 0.017453292F - 3.1415927F);

        float floatValue2 = (float) Math.sin(-rotation.the() * 0.017453292F - 3.1415927F);

        float floatValue3 = (float) (-Math.cos(-rotation.be() * 0.017453292F));

        float floatValue4 = (float) Math.sin(-rotation.be() * 0.017453292F);
        return new WVec3(floatValue2 * floatValue3, floatValue4, floatValue * floatValue3);
    }

    public static boolean the(IEntity entity, double doubleValue) {
        return EntityRaycastUtils.the(
                        doubleValue, (IEntity iEntity2) -> RotationUtils.the(entity, iEntity2))
                != null;
    }

    private static boolean the(IEntity entity, IEntity entity2) {
        if (entity == null) return false;
        return ((Object) entity).equals(entity2);
    }

    public static boolean the(WVec3 wVec3) {
        WVec3 wVec32 =
                new WVec3(
                        MinecraftInstance.mc.getThePlayer().getPosX(),
                        MinecraftInstance.mc.getThePlayer().getEntityBoundingBox().getMinY()
                                + (double) MinecraftInstance.mc.getThePlayer().getEyeHeight(),
                        MinecraftInstance.mc.getThePlayer().getPosZ());
        return MinecraftInstance.mc.getTheWorld().rayTraceBlocks(wVec32, wVec3) == null;
    }

    @EventTarget
    public void the(TickEvent tickEvent) {
        if (the != null && --a <= 0) {
            this.the();
        }

        if (of.nextGaussian() > 0.8D) {
            in = Math.random();
        }

        if (of.nextGaussian() > 0.8D) {
            to = Math.random();
        }

        if (!(of.nextGaussian() > 0.8D)) return;
        have = Math.random();
    }

    public static Rotation and(WVec3 wVec3, boolean flag) {
        WVec3 wVec32 =
                new WVec3(
                        MinecraftInstance.mc2.field_71439_g.field_70165_t,
                        MinecraftInstance.mc2.field_71439_g.func_174813_aQ().field_72338_b
                                + (double) MinecraftInstance.mc2.field_71439_g.func_70047_e(),
                        MinecraftInstance.mc2.field_71439_g.field_70161_v);
        if (flag) {
            double d = MinecraftInstance.mc2.field_71439_g.field_70179_y;
            double field_70181_x = MinecraftInstance.mc2.field_71439_g.field_70181_x;

            wVec32.addVector(MinecraftInstance.mc2.field_71439_g.field_70159_w, field_70181_x, d);
        }

        double d = wVec3.getXCoord() - wVec32.getXCoord();

        double doubleValue = wVec3.getYCoord() - wVec32.getYCoord();

        double doubleValue2 = wVec3.getZCoord() - wVec32.getZCoord();
        double doubleValue3 = MathHelper.func_76133_a(d * d + doubleValue2 * doubleValue2);
        return new Rotation(
                (float) (Math.atan2(doubleValue2, d) * 180.0D / 3.141592653589793D) - 90.0F,
                (float) (-Math.atan2(doubleValue, doubleValue3) * 180.0D / 3.141592653589793D));
    }

    public static void the(Rotation rotation, int intValue) {
        Rotation rotation2;

        if (!Double.isNaN(rotation.the())
                && !Double.isNaN((rotation2 = rotation).be())
                && !(rotation.be() > 90.0F)
                && !(rotation.be() < -90.0F)) {
            Rotation rotation6;

            rotation.the(MinecraftInstance.mc.getGameSettings().getMouseSensitivity());
            the = rotation6 = rotation;
            a = intValue;
            return;
        }
    }

    public static void and(Rotation rotation) {
        RotationUtils.the(rotation, 0);
    }

    @EventTarget
    public void the(PacketEvent packetEvent) {
        Rotation rotation;
        ICPacketPlayer iCPacketPlayer;

        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isCPacketPlayer(iPacket)) {
            return;
        }
        iCPacketPlayer = iPacket.asCPacketPlayer();
        if (!(the == null || and)) {
            Rotation rotation2 = the;
            Rotation rotation3 = be;
            if (rotation2.the() == rotation3.the()) {
                Rotation rotation4 = the;
                Rotation rotation5 = be;
                if (rotation4.be() != rotation5.be()) {
                    iCPacketPlayer.setYaw(the.the());
                    iCPacketPlayer.setPitch(the.be());
                    iCPacketPlayer.setRotating(true);
                }
            } else {
                iCPacketPlayer.setYaw(the.the());
                iCPacketPlayer.setPitch(the.be());
                iCPacketPlayer.setRotating(true);
            }
        }

        if (!iCPacketPlayer.isRotating()) {
            return;
        }
        be = rotation = new Rotation(iCPacketPlayer.getYaw(), iCPacketPlayer.getPitch());
    }

    public static void the() {
        a = 0;
        Object value = null;
        the = (Rotation) value;
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    static {
        Rotation rotation;
        of = new Random();
        be = rotation = new Rotation(0.0f, 0.0f);
        and = false;
        Random random = of;
        in = random.nextDouble();
        Random random2 = of;
        to = random2.nextDouble();
        Random random3 = of;
        have = random3.nextDouble();
    }
}
