package net.ccbluex.liquidbounce.utils.combat;

import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.Nullable;

public class ProjectileTrajectorySimulator extends MinecraftInstance {
    private double the;
    private double be;
    private double and;
    private double of;
    private double a;
    private double in;
    private final float to;
    private float have;
    private float it;

    public ProjectileTrajectorySimulator(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            double doubleValue5,
            float f,
            float floatValue,
            float floatValue2) {
        this.the = d;
        this.be = doubleValue;
        this.and = doubleValue2;
        this.of = doubleValue3;
        this.a = doubleValue4;
        this.in = doubleValue5;
        this.to = f;
        this.have = floatValue;
        this.it = floatValue2;
    }

    private void the() {
        this.have = this.have * 0.98F;

        this.it = this.it * 0.98F;

        float floatValue = this.have * this.have + this.it * this.it;
        if (floatValue >= 1.0E-4F) {
            if ((floatValue = (float) Math.sqrt(floatValue)) < 1.0f) {
                floatValue = 1.0f;
            }
            floatValue = MinecraftInstance.mc.getThePlayer().getJumpMovementFactor() / floatValue;

            this.have = this.have * floatValue;

            this.it = this.it * floatValue;

            float floatValue2 = (float) Math.sin(this.to * 3.1415927F / 180.0F);

            float floatValue3 = (float) Math.cos(this.to * 3.1415927F / 180.0F);

            this.of = this.of + (double) (this.have * floatValue3 - this.it * floatValue2);

            this.in = this.in + (double) (this.it * floatValue3 + this.have * floatValue2);
        }

        this.a = this.a - 0.08D;

        this.of = this.of * 0.91D;

        this.a = this.a * 0.9800000190734863D;

        this.a = this.a * 0.91D;

        this.in = this.in * 0.91D;

        this.the = this.the + this.of;

        this.be = this.be + this.a;

        this.and = this.and + this.in;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public ProjectileBlockHit the(int intValue) {
        WVec3 wVec3;
        double d;
        double doubleValue;
        float f;
        double doubleValue2;
        WVec3 wVec32;
        WVec3 wVec33;
        WBlockPos blockPos;

        int intValue2 = 0;
        boolean flag = true;
        do {
            if (!flag || (flag = false) || !true) {
                ++intValue2;
            }
            if (intValue2 >= intValue) return null;

            wVec32 = new WVec3(this.the, this.be, this.and);
            this.the();

            wVec3 = new WVec3(this.the, this.be, this.and);
            f = MinecraftInstance.mc.getThePlayer().getWidth() / 2.0f;
            blockPos = this.the(wVec32, wVec3);
            if (blockPos != null) {
                return new ProjectileBlockHit(blockPos, intValue2);
            }
            double z = f;

            double x = f;

            blockPos = this.the(wVec32.addVector(x, 0.0, z), wVec3);
            if (blockPos != null) {
                return new ProjectileBlockHit(blockPos, intValue2);
            }
            WVec3 wVec35 = wVec32;
            double x2 = -f;

            double z2 = f;
            blockPos = this.the(wVec35.addVector(x2, 0.0, z2), wVec3);
            if (blockPos != null) {
                return new ProjectileBlockHit(blockPos, intValue2);
            }
            WVec3 wVec36 = wVec32;
            double x3 = f;

            double z3 = -f;
            blockPos = this.the(wVec36.addVector(x3, 0.0, z3), wVec3);
            if (blockPos != null) {
                return new ProjectileBlockHit(blockPos, intValue2);
            }
            WVec3 wVec37 = wVec32;
            double x4 = -f;

            double z4 = -f;
            blockPos = this.the(wVec37.addVector(x4, 0.0, z4), wVec3);
            if (blockPos != null) {
                return new ProjectileBlockHit(blockPos, intValue2);
            }
            WVec3 wVec38 = wVec32;
            double x5 = f;

            double z5 = f / 2.0f;
            blockPos = this.the(wVec38.addVector(x5, 0.0, z5), wVec3);
            if (blockPos != null) {
                return new ProjectileBlockHit(blockPos, intValue2);
            }
            WVec3 wVec39 = wVec32;
            double x6 = -f;

            double z6 = f / 2.0f;
            blockPos = this.the(wVec39.addVector(x6, 0.0, z6), wVec3);
            if (blockPos != null) {
                return new ProjectileBlockHit(blockPos, intValue2);
            }
            WVec3 wVec310 = wVec32;
            double x7 = f / 2.0f;

            double z7 = f;
            blockPos = this.the(wVec310.addVector(x7, 0.0, z7), wVec3);
            if (blockPos == null) continue;
            return new ProjectileBlockHit(blockPos, intValue2);
        } while ((blockPos =
                        this.the((wVec33 = wVec32).addVector(doubleValue2 = (double)(f / 2.0f), doubleValue = 0.0, d = (double)(-f)), wVec3))
                == null);
        return new ProjectileBlockHit(blockPos, intValue2);
    }

    @Nullable
    private WBlockPos the(WVec3 wVec3, WVec3 wVec32) {
        IMovingObjectPosition iMovingObjectPosition = MinecraftInstance.mc.getTheWorld().rayTraceBlocks(wVec3, wVec32, true);
        if (iMovingObjectPosition == null) return null;
        if (iMovingObjectPosition.getTypeOfHit() != IMovingObjectPosition.WMovingObjectType.BLOCK)
            return null;
        if (iMovingObjectPosition.getSideHit().isUp()) return iMovingObjectPosition.getBlockPos();
        return null;
    }
}
