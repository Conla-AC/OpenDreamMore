package net.ccbluex.liquidbounce.utils.render;

import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumHandSide;

public class FirstPersonArmTransform extends MinecraftInstance {
    public static Boolean the;

    public static void the(EnumHandSide enumHandSide, float f, float floatValue) {
        int intValue = enumHandSide == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179137_b((double) intValue * 0.56D, -0.52D + (double) f * -0.6D, -0.72D);
        GlStateManager.func_179137_b((double) intValue * -0.1414214D, 0.08D, 0.1414214D);
        GlStateManager.func_179114_b(-102.25F, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float) intValue * 13.365F, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) intValue * 78.05F, 0.0f, 0.0f, 1.0f);
        double d = Math.sin((double) (floatValue * floatValue) * 3.141592653589793D);
        double doubleValue = Math.sin(Math.sqrt(floatValue) * 3.141592653589793D);
        GlStateManager.func_179114_b((float) (d * -20.0D), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -20.0D), 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b((float) (doubleValue * -80.0D), 1.0f, 0.0f, 0.0f);
    }

    static {
        Boolean flag;
        the = flag = Boolean.valueOf(false);
    }
}
