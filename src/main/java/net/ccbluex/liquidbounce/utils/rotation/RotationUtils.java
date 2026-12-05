package net.ccbluex.liquidbounce.utils.rotation;

import java.util.Random;
import net.ccbluex.liquidbounce.utils.network.ServerAddressMatcher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class RotationUtils {
    public static float the() {
        return ServerAddressMatcher.the.field_71439_g.field_70125_A;
    }

    public static void the(float f) {
        ServerAddressMatcher.the.field_71439_g.field_70125_A = f;
    }

    public static float be() {
        return ServerAddressMatcher.the.field_71439_g.field_70177_z;
    }

    public static void be(float f) {
        ServerAddressMatcher.the.field_71439_g.field_70177_z = f;
    }

    public static float[] the(EntityLivingBase entityLivingBase) {
        if (entityLivingBase == null) {
            return null;
        }
        EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
        double d = entityLivingBase.field_70165_t - entityPlayerSP.field_70165_t;
        double doubleValue =
                entityLivingBase.field_70163_u
                        + (double) entityLivingBase.func_70047_e() * 0.9D
                        - (entityPlayerSP.field_70163_u + (double) entityPlayerSP.func_70047_e());
        double doubleValue2 = entityLivingBase.field_70161_v - entityPlayerSP.field_70161_v;
        double doubleValue3 = MathHelper.func_76133_a(d * d + doubleValue2 * doubleValue2);
        float f = (float) (Math.atan2(doubleValue2, d) * 180.0D / 3.141592653589793D) - 90.0F;
        float floatValue = (float)(-(Math.atan2(doubleValue, doubleValue3) * 180.0D / 3.141592653589793D));
        return new float[] {
            entityPlayerSP.field_70177_z
                    + MathHelper.func_76142_g(f - entityPlayerSP.field_70177_z),
            entityPlayerSP.field_70125_A
                    + MathHelper.func_76142_g(floatValue - entityPlayerSP.field_70125_A)
        };
    }

    public static float[] the(Entity entity, float f, float floatValue, boolean flag) {
        Object entity2;
        double d;
        double doubleValue = entity.field_70165_t - ServerAddressMatcher.the.field_71439_g.field_70165_t;
        double doubleValue2 = entity.field_70161_v - ServerAddressMatcher.the.field_71439_g.field_70161_v;
        if (!(entity instanceof EntityLivingBase)) {
            d =
                    (entity.func_174813_aQ().field_72338_b + entity.func_174813_aQ().field_72337_e)
                                    / 2.0D
                            - (ServerAddressMatcher.the.field_71439_g.field_70163_u
                                    + (double)
                                            ServerAddressMatcher.the.field_71439_g.func_70047_e());
        } else {
            entity2 = (EntityLivingBase) entity;
            d =
                    ((EntityLivingBase) entity2).field_70163_u
                            + (double) ((Entity) entity2).func_70047_e()
                            - (ServerAddressMatcher.the.field_71439_g.field_70163_u
                                    + (double)
                                            ServerAddressMatcher.the.field_71439_g.func_70047_e());
        }
        new Random();
        double doubleValue3 = MathHelper.func_76133_a(doubleValue * doubleValue + doubleValue2 * doubleValue2);
        float floatValue2 = (float)(Math.atan2(doubleValue2, doubleValue) * 180.0D / 3.141592653589793D) - 90.0F;

        float floatValue3 = (float)(-Math.atan2(d - (!(entity instanceof EntityPlayer) ? 0.0 : 0.25D), doubleValue3) * 180.0D / 3.141592653589793D);
        float floatValue4 = RotationUtils.the(ServerAddressMatcher.the.field_71439_g.field_70125_A, floatValue3, floatValue);
        float floatValue5 = RotationUtils.the(ServerAddressMatcher.the.field_71439_g.field_70177_z, floatValue2, f);
        return new float[] {floatValue5, floatValue4};
    }

    public static float the(float f, float floatValue, float floatValue2) {
        float floatValue3 = MathHelper.func_76142_g(floatValue - f);
        if (floatValue3 > floatValue2) {
            floatValue3 = floatValue2;
        }
        if (!(floatValue3 < -floatValue2)) return f + floatValue3;
        floatValue3 = -floatValue2;
        return f + floatValue3;
    }

    public static double[] the(Entity entity) {
        double d = ServerAddressMatcher.the.field_71439_g.field_70165_t;
        double doubleValue = ServerAddressMatcher.the.field_71439_g.field_70163_u + (double) ServerAddressMatcher.the.field_71439_g.func_70047_e();
        double field_70161_v = ServerAddressMatcher.the.field_71439_g.field_70161_v;
        double field_70165_t = entity.field_70165_t;
        double doubleValue2 = entity.field_70163_u + (double) (entity.field_70131_O / 2.0f);
        double field_70161_v2 = entity.field_70161_v;
        double doubleValue3 = d - field_70165_t;
        double doubleValue4 = doubleValue - doubleValue2;
        double doubleValue5 = field_70161_v - field_70161_v2;
        double doubleValue6 = Math.sqrt(Math.pow(doubleValue3, 2.0D) + Math.pow(doubleValue5, 2.0D));
        double doubleValue7 = Math.toDegrees(Math.atan2(doubleValue5, doubleValue3)) + 90.0D;
        double doubleValue8 = Math.toDegrees(Math.atan2(doubleValue6, doubleValue4));
        return new double[] {doubleValue7, 90.0D - doubleValue8};
    }

    public static float[] be(Entity entity2) {
        if (entity2 == null) {
            return null;
        }

        double doubleValue;
        double doubleValue2;
        double doubleValue3;

        doubleValue2 = entity2.field_70165_t - ServerAddressMatcher.the.field_71439_g.field_70165_t;
        doubleValue3 = entity2.field_70161_v - ServerAddressMatcher.the.field_71439_g.field_70161_v;
        byte byteValue = (byte) (entity2 instanceof EntityLivingBase ? 1 : 0);
        boolean flag = entity2 instanceof EntityLivingBase;
        if (byteValue == 0 && !flag) {
            doubleValue =
                    (entity2.func_70046_E().field_72338_b + entity2.func_70046_E().field_72337_e)
                                    / 2.0D
                            - (ServerAddressMatcher.the.field_71439_g.field_70163_u
                                    + ServerAddressMatcher.the.field_71439_g.func_70047_e());
        } else {

            EntityLivingBase entity = (EntityLivingBase) entity2;
            double field_70163_u = entity.field_70163_u;
            double doubleValue4 = entity.func_70047_e();
            doubleValue =
                    field_70163_u
                            + (doubleValue4 - Double.longBitsToDouble(2300438689660849357L << 2881))
                            - (ServerAddressMatcher.the.field_71439_g.field_70163_u
                                    + ServerAddressMatcher.the.field_71439_g.func_70047_e());
        }

        double doubleValue5 = MathHelper.func_76133_a(doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3);

        float floatValue = (float)(Math.atan2(doubleValue3, doubleValue2) * 180.0D / Double.longBitsToDouble(4614256656581191973L + -29146125L)) - 90.0F;
        float floatValue2 = (float)(-Math.atan2(doubleValue, doubleValue5) * 180.0D / 3.141592653589793D);
        return new float[] {floatValue, floatValue2};
    }

    public static float the(float f, float floatValue) {
        float floatValue2 = Math.abs(f - floatValue) % 360.0F;
        if (!(floatValue2 > 180.0F)) return floatValue2;
        return 0.0f;
    }

    public static float[] the(BlockPos blockPos) {
        return RotationUtils.the(
                ServerAddressMatcher.the.field_71439_g.func_174791_d().func_72441_c(0.0, ServerAddressMatcher.the.field_71439_g.func_70047_e(), 0.0),
                new Vec3d((double) blockPos.func_177958_n() + 0.5D, (double) blockPos.func_177956_o() + 0.5D, (double) blockPos.func_177952_p() + 0.5D));
    }

    public static float[] the(Vec3d vec3d) {
        return RotationUtils.the(ServerAddressMatcher.the.field_71439_g.func_174791_d().func_72441_c(0.0, ServerAddressMatcher.the.field_71439_g.func_70047_e(), 0.0), vec3d);
    }

    public static Vec3d be(Vec3d vec3d) {
        return new Vec3d(vec3d.field_72450_a, 0.0, vec3d.field_72449_c);
    }

    public static float[] the(Vec3d vec3d, Vec3d vec3d2) {
        Vec3d vec3d3 = vec3d2.func_178788_d(vec3d);
        double d = RotationUtils.be(vec3d3).func_72433_c();
        float f = (float) Math.toDegrees(Math.atan2(vec3d3.field_72449_c, vec3d3.field_72450_a)) - 90.0F;
        float floatValue = (float) (-Math.toDegrees(Math.atan2(vec3d3.field_72448_b, d)));
        return new float[] {f, floatValue};
    }

    public static int the(float f, int intValue) {
        int intValue2 = (int) ((double) (f + (float) (360 / (2 * intValue))) + 0.5D) % 360;
        if (intValue2 >= 0) return intValue2 / (360 / intValue);
        return (intValue2 += 360) / (360 / intValue);
    }
}
