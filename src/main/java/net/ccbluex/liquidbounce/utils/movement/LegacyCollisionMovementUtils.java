package net.ccbluex.liquidbounce.utils.movement;

import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;

public class LegacyCollisionMovementUtils {
    private static Minecraft the;

    public static boolean the() {
        if (MinecraftInstance.mc2.field_71439_g.field_70163_u < 0.0) {
            return false;
        }
        int intValue = 0;
        while (intValue < (int) LegacyCollisionMovementUtils.the.field_71439_g.field_70163_u + 2) {
            AxisAlignedBB axisAlignedBB = LegacyCollisionMovementUtils.the.field_71439_g.func_174813_aQ().func_72317_d(0.0, -intValue, 0.0);
            if (!LegacyCollisionMovementUtils.the.field_71441_e.func_184144_a(LegacyCollisionMovementUtils.the.field_71439_g, axisAlignedBB).isEmpty()) {
                return true;
            }
            intValue += 2;
        }
        return false;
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
        return Math.sqrt(doubleValue6 * doubleValue6 + doubleValue7 * doubleValue7 + doubleValue8 * doubleValue8);
    }

    public static boolean be() {
        if (LegacyCollisionMovementUtils.the.field_71439_g.field_70123_F) {
            return false;
        }
        if (LegacyCollisionMovementUtils.the.field_71439_g.func_70093_af()) {
            return false;
        }
        if (LegacyCollisionMovementUtils.the.field_71439_g.field_71158_b.field_192832_b != 0.0f) {
            return true;
        }
        float f = LegacyCollisionMovementUtils.the.field_71439_g.field_71158_b.field_78902_a - 0.0f;

        return (f == 0.0f ? 0 : (f > 0.0f ? 1 : -1)) != 0;
    }

    public EntityLivingBase and() {
        return null;
    }

    static {
        Minecraft minecraft;
        the = minecraft = Minecraft.func_71410_x();
    }
}
