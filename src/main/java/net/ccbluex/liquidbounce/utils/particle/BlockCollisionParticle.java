package net.ccbluex.liquidbounce.utils.particle;

import net.ccbluex.liquidbounce.utils.geometry.Vector3D;
import net.ccbluex.liquidbounce.utils.timer.ElapsedTimeTimer;
import net.ccbluex.liquidbounce.utils.world.WorldUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockLiquid;

public class BlockCollisionParticle {
    private final ElapsedTimeTimer be;
    public final Vector3D the;
    private final Vector3D and;

    public BlockCollisionParticle(Vector3D easy2) {
        this.be = new ElapsedTimeTimer();
        this.the = easy2;
        this.and = new Vector3D((Math.random() * 2.5D - 1.25D) * 0.01D, (Math.random() * 0.5D - 0.2D) * 0.01D, (Math.random() * 2.5D - 1.25D) * 0.01D);

        this.be.and();
    }

    public BlockCollisionParticle(Vector3D easy2, Vector3D easy3) {
        this.be = new ElapsedTimeTimer();
        this.the = easy2;

        this.and = new Vector3D(easy3.the * 0.01D, easy3.be * 0.01D, easy3.and * 0.01D);

        this.be.and();
    }

    public void the() {
        Vector3D easy2 = this.the;

        Vector3D easy3 = this.the;

        Vector3D easy4 = this.the;

        Vector3D easy5 = this.and;
        Block block = WorldUtils.the(easy2.the, easy3.be, easy4.and + easy5.and);
        if (!(block instanceof BlockAir
                || block instanceof BlockBush
                || block instanceof BlockLiquid)) {
            Vector3D easy6 = this.and;
            double d = easy6.and * -0.8D;

            easy6.and = d;
        }

        Vector3D easy8 = this.the;

        Vector3D easy9 = this.the;

        Vector3D easy10 = this.and;

        Vector3D easy11 = this.the;
        Block block2 = WorldUtils.the(easy8.the, easy9.be + easy10.be, easy11.and);
        if (!(block2 instanceof BlockAir
                || block2 instanceof BlockBush
                || block2 instanceof BlockLiquid)) {
            Vector3D easy12 = this.and;
            double d = easy12.the * 0.9990000128746033D;

            easy12.the = d;

            Vector3D easy14 = this.and;
            double doubleValue = easy14.and * 0.9990000128746033D;

            easy14.and = doubleValue;

            Vector3D easy16 = this.and;
            double doubleValue2 = easy16.be * -0.6D;

            easy16.be = doubleValue2;
        }

        Vector3D easy18 = this.the;

        Vector3D easy19 = this.and;

        Vector3D easy20 = this.the;

        Vector3D easy21 = this.the;
        Block block3 = WorldUtils.the(easy18.the + easy19.the, easy20.be, easy21.and);
        if (!(block3 instanceof BlockAir)
                && !(block3 instanceof BlockBush)
                && !(block3 instanceof BlockLiquid)) {
            Vector3D easy22 = this.and;
            double d = easy22.the * -0.8D;

            easy22.the = d;
        }

        this.be();
    }

    public void be() {
        Vector3D easy2 = this.the;

        Vector3D easy3 = this.and;
        double d = easy2.the + easy3.the;

        easy2.the = d;

        Vector3D easy5 = this.the;

        Vector3D easy6 = this.and;
        double doubleValue = easy5.be + easy6.be;

        easy5.be = doubleValue;

        Vector3D easy8 = this.the;

        Vector3D easy9 = this.and;
        double doubleValue2 = easy8.and + easy9.and;

        easy8.and = doubleValue2;

        Vector3D easy11 = this.and;
        double doubleValue3 = easy11.the / 0.9999970197677612D;

        easy11.the = doubleValue3;

        Vector3D easy13 = this.and;
        double doubleValue4 = easy13.be - 1.7E-6D;

        easy13.be = doubleValue4;

        Vector3D easy15 = this.and;
        double doubleValue5 = easy15.and / 0.9999970197677612D;

        easy15.and = doubleValue5;
    }
}
