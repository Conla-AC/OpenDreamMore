package net.ccbluex.liquidbounce.utils.math;

import java.util.ArrayList;
import java.util.List;
import javax.vecmath.Vector3d;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;

public final class VectorPathUtils extends MinecraftInstance {
    public static List the(double d, double doubleValue, double doubleValue2) {
        ArrayList<Vector3d> arrayList = new ArrayList<Vector3d>();
        double posX = MinecraftInstance.mc.getThePlayer().getPosX();
        double posY = MinecraftInstance.mc.getThePlayer().getPosY();
        double posZ = MinecraftInstance.mc.getThePlayer().getPosZ();
        double doubleValue3 = Math.abs(posX - d) + Math.abs(posY - doubleValue) + Math.abs(posZ - doubleValue2);
        int intValue = 0;
        for (; (doubleValue3 > 0.0); ++intValue) {
            doubleValue3 = Math.abs(posX - d) + Math.abs(posY - doubleValue) + Math.abs(posZ - doubleValue2);
            double doubleValue4 = posX - d;
            double doubleValue5 = posY - doubleValue;
            double doubleValue6 = posZ - doubleValue2;
            double doubleValue7 = ((intValue & 1) == 0) ? 0.4D : 0.1D;
            double doubleValue8 = Math.min(Math.abs(doubleValue4), doubleValue7);
            if (doubleValue4 < 0.0) {
                posX += doubleValue8;
            }
            if (doubleValue4 > 0.0) {
                posX -= doubleValue8;
            }
            double doubleValue9 = Math.min(Math.abs(doubleValue5), 0.25D);
            if (doubleValue5 < 0.0) {
                posY += doubleValue9;
            }
            if (doubleValue5 > 0.0) {
                posY -= doubleValue9;
            }
            double doubleValue10 = Math.min(Math.abs(doubleValue6), doubleValue7);
            if (doubleValue6 < 0.0) {
                posZ += doubleValue10;
            }
            if (doubleValue6 > 0.0) {
                posZ -= doubleValue10;
            }
            arrayList.add(new Vector3d(posX, posY, posZ));
        }
        return arrayList;
    }

    public static List the(double d, double doubleValue, double doubleValue2, double doubleValue3) {
        ArrayList<Vector3d> arrayList = new ArrayList<Vector3d>();
        double doubleValue4 =
                Math.ceil(
                        VectorPathUtils.the(
                                        MinecraftInstance.mc.getThePlayer().getPosX(),
                                        MinecraftInstance.mc.getThePlayer().getPosY(),
                                        MinecraftInstance.mc.getThePlayer().getPosZ(),
                                        d,
                                        doubleValue,
                                        doubleValue2)
                                / doubleValue3);
        double doubleValue5 = d - MinecraftInstance.mc.getThePlayer().getPosX();
        double doubleValue6 = doubleValue - MinecraftInstance.mc.getThePlayer().getPosY();
        double doubleValue7 = doubleValue2 - MinecraftInstance.mc.getThePlayer().getPosZ();
        double doubleValue8 = 1.0;
        while (doubleValue8 <= doubleValue4) {
            arrayList.add(
                    new Vector3d(
                            MinecraftInstance.mc.getThePlayer().getPosX()
                                    + doubleValue5 * doubleValue8 / doubleValue4,
                            MinecraftInstance.mc.getThePlayer().getPosY()
                                    + doubleValue6 * doubleValue8 / doubleValue4,
                            MinecraftInstance.mc.getThePlayer().getPosZ()
                                    + doubleValue7 * doubleValue8 / doubleValue4));
            doubleValue8 += 1.0;
        }
        return arrayList;
    }

    private static double the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            double doubleValue5) {
        double doubleValue6 = d - doubleValue3;
        double doubleValue7 = doubleValue - doubleValue4;
        double doubleValue8 = doubleValue2 - doubleValue5;
        return Math.sqrt(doubleValue6 * doubleValue6 + doubleValue7 * doubleValue7 + doubleValue8 * doubleValue8);
    }
}
