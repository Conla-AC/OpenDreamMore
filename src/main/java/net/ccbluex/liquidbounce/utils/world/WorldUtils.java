package net.ccbluex.liquidbounce.utils.world;

import java.util.ArrayList;
import javax.vecmath.Vector3f;
import net.ccbluex.liquidbounce.utils.geometry.Vector3D;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class WorldUtils {
    private static Minecraft the;

    public static float[] the(Entity entity) {
        return WorldUtils.be(entity.field_70165_t, entity.field_70161_v, entity.field_70163_u + (double)(entity.func_70047_e() / 4.0F));
    }

    public static Block the(double d, double doubleValue, double doubleValue2) {
        return WorldUtils.the.field_71441_e.func_180495_p(new BlockPos(d, doubleValue, doubleValue2)).func_177230_c();
    }

    private static float[] be(double d, double doubleValue, double doubleValue2) {
        double doubleValue3 = d - WorldUtils.the.field_71439_g.field_70165_t;
        double doubleValue4 = doubleValue - WorldUtils.the.field_71439_g.field_70161_v;
        double doubleValue5 = doubleValue2 - WorldUtils.the.field_71439_g.field_70163_u - 0.6D;
        double doubleValue6 = MathHelper.func_76133_a(doubleValue3 * doubleValue3 + doubleValue4 * doubleValue4);
        float f = (float)(Math.atan2(doubleValue4, doubleValue3) * 180.0D / 3.141592653589793D) - 90.0F;
        float floatValue = (float)(-(Math.atan2(doubleValue5, doubleValue6) * 180.0D / 3.141592653589793D));
        return new float[] {f, floatValue};
    }

    public static float the() {
        float f = WorldUtils.the.field_71439_g.field_70759_as;
        float field_191988_bg = WorldUtils.the.field_71439_g.field_191988_bg;
        float field_70702_br = WorldUtils.the.field_71439_g.field_70702_br;
        f += (float) (field_191988_bg < 0.0f ? 180 : 0);
        if (field_70702_br < 0.0f) {
            f += (float) (field_191988_bg < 0.0f ? -45 : (field_191988_bg == 0.0f ? 90 : 45));
        }
        if (field_70702_br > 0.0f) {
            f -= (float) (field_191988_bg < 0.0f ? -45 : (field_191988_bg == 0.0f ? 90 : 45));
        }
        return f * 0.017453292F;
    }

    public static boolean be() {
        return WorldUtils.the.field_71441_e.func_180495_p(
                                new BlockPos(WorldUtils.the.field_71439_g.field_70165_t, WorldUtils.the.field_71439_g.field_70163_u, WorldUtils.the.field_71439_g.field_70161_v)).func_185904_a()
                == Material.field_151586_h;
    }

    public static Block the(BlockPos blockPos) {
        return WorldUtils.the.field_71441_e.func_180495_p(blockPos).func_177230_c();
    }

    public static Block the(
            EntityPlayer entityPlayer, double d, double doubleValue, double doubleValue2) {
        return WorldUtils.the(new BlockPos(entityPlayer.field_70165_t - d, entityPlayer.field_70163_u - doubleValue, entityPlayer.field_70161_v - doubleValue2));
    }

    public static ArrayList the(
            double d, double doubleValue, double doubleValue2, double doubleValue3) {
        double doubleValue4;
        ArrayList<Vector3f> arrayList = new ArrayList<Vector3f>();
        double doubleValue5 = d - WorldUtils.the.field_71439_g.field_70165_t;
        double doubleValue6 = doubleValue - (WorldUtils.the.field_71439_g.field_70163_u + (double) WorldUtils.the.field_71439_g.func_70047_e() + 1.1D);
        double doubleValue7 = doubleValue2 - WorldUtils.the.field_71439_g.field_70161_v;
        float f = (float)(Math.atan2(doubleValue7, doubleValue5) * 180.0D / 3.141592653589793D - 90.0D);
        float floatValue = (float)(-Math.atan2(doubleValue6, Math.sqrt(doubleValue5 * doubleValue5 + doubleValue7 * doubleValue7)) * 180.0D / 3.141592653589793D);
        double field_70165_t = WorldUtils.the.field_71439_g.field_70165_t;
        double field_70163_u = WorldUtils.the.field_71439_g.field_70163_u;
        double field_70161_v = WorldUtils.the.field_71439_g.field_70161_v;
        double doubleValue8 = 1.0;
        for (doubleValue4 = doubleValue3;
                doubleValue4
                        < WorldUtils.the(
                                WorldUtils.the.field_71439_g.field_70165_t,
                                WorldUtils.the.field_71439_g.field_70163_u,
                                WorldUtils.the.field_71439_g.field_70161_v,
                                d,
                                doubleValue,
                                doubleValue2);
                doubleValue4 += doubleValue3) {
            doubleValue8 += 1.0;
        }
        for (doubleValue4 = doubleValue3;
                doubleValue4
                        < WorldUtils.the(
                                WorldUtils.the.field_71439_g.field_70165_t,
                                WorldUtils.the.field_71439_g.field_70163_u,
                                WorldUtils.the.field_71439_g.field_70161_v,
                                d,
                                doubleValue,
                                doubleValue2);
                doubleValue4 += doubleValue3) {
            field_70165_t = WorldUtils.the.field_71439_g.field_70165_t - Math.sin(WorldUtils.the(f)) * doubleValue4;
            field_70161_v = WorldUtils.the.field_71439_g.field_70161_v + Math.cos(WorldUtils.the(f)) * doubleValue4;
            arrayList.add(
                    new Vector3f((float) field_70165_t, (float)(field_70163_u -= (WorldUtils.the.field_71439_g.field_70163_u - doubleValue) / doubleValue8), (float) field_70161_v));
        }
        arrayList.add(new Vector3f((float) d, (float) doubleValue, (float) doubleValue2));
        return arrayList;
    }

    public static float the(float f) {
        if (WorldUtils.the.field_71439_g.field_191988_bg < 0.0f) {
            f += 180.0F;
        }
        float floatValue = 1.0f;

        if (WorldUtils.the.field_71439_g.field_191988_bg < 0.0f) {
            floatValue = -0.5F;
        } else {
            if (WorldUtils.the.field_71439_g.field_191988_bg > 0.0f) {
                floatValue = 0.5F;
            }
        }

        if (WorldUtils.the.field_71439_g.field_70702_br > 0.0f) {
            f -= 90.0F * floatValue;
        }

        if (WorldUtils.the.field_71439_g.field_70702_br < 0.0f) {
            f += 90.0F * floatValue;
        }
        return f *= 0.017453292F;
    }

    public static double the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            double doubleValue5) {
        double doubleValue6 = d - doubleValue3;
        double doubleValue7 = doubleValue - doubleValue4;
        double doubleValue8 = doubleValue2 - doubleValue5;
        return MathHelper.func_76133_a(doubleValue6 * doubleValue6 + doubleValue7 * doubleValue7 + doubleValue8 * doubleValue8);
    }

    public static boolean and() {
        int intValue = 0;
        for (; (intValue <= 36); ++intValue) {
            if (WorldUtils.the.field_71439_g.field_71071_by.func_70301_a(intValue) == null) {
                return false;
            }
        }
        return true;
    }

    public static Vector3D the(float f, float floatValue) {
        float floatValue2 = MathHelper.func_76134_b(-floatValue * 0.017453292F - 3.1415927F);
        float floatValue3 = MathHelper.func_76126_a(-floatValue * 0.017453292F - 3.1415927F);
        float floatValue4 = -MathHelper.func_76134_b(-f * 0.017453292F);
        float floatValue5 = MathHelper.func_76126_a(-f * 0.017453292F);
        return new Vector3D(floatValue3 * floatValue4, floatValue5, floatValue2 * floatValue4);
    }

    public static boolean of() {
        if (WorldUtils.the.field_71439_g.field_70123_F) return false;
        if (WorldUtils.the.field_71439_g.func_70093_af()) {
            return false;
        }
        if (WorldUtils.the.field_71439_g.field_71158_b.field_192832_b != 0.0f) return true;
        return WorldUtils.the.field_71439_g.field_71158_b.field_78902_a != 0.0f;
    }

    public EntityLivingBase a() {
        return null;
    }

    public static double the(double d, double doubleValue) {
        double doubleValue2 = 1.0 / doubleValue;
        return (double) Math.round(d * doubleValue2) / doubleValue2;
    }

    static {
        Minecraft minecraft;
        the = minecraft = Minecraft.func_71410_x();
    }
}
