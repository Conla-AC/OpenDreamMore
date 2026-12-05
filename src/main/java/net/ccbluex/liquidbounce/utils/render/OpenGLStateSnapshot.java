package net.ccbluex.liquidbounce.utils.render;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class OpenGLStateSnapshot {
    private static FloatBuffer the;
    private static Map<Integer, Boolean> be;

    public static void the() {
        GlStateManager.func_179140_f();
        GlStateManager.func_179122_b(0);
        GlStateManager.func_179122_b(1);
        GlStateManager.func_179119_h();
    }

    public static void be() {
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(-30.0F, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(165.0F, 1.0f, 0.0f, 0.0f);
        OpenGLStateSnapshot.and();
        GlStateManager.func_179121_F();
    }

    public static void and() {
        GlStateManager.func_179145_e();
        GlStateManager.func_179085_a(0);
        GlStateManager.func_179085_a(1);
        GlStateManager.func_179142_g();
        GlStateManager.func_179104_a(1032, 5634);

        GL11.glLight(16384, 4609, OpenGLStateSnapshot.the(0.6F, 0.6F, 0.6F, 1.0f));
        GL11.glLight(16384, 4608, OpenGLStateSnapshot.the(0.0f, 0.0f, 0.0f, 1.0f));
        GL11.glLight(16385, 4609, OpenGLStateSnapshot.the(0.6F, 0.6F, 0.6F, 1.0f));
        GL11.glLight(16385, 4608, OpenGLStateSnapshot.the(0.0f, 0.0f, 0.0f, 1.0f));
        GlStateManager.func_179103_j(7424);
        GL11.glLightModel(2899, OpenGLStateSnapshot.the(0.4F, 0.4F, 0.4F, 1.0f));
    }

    public static void of() {
        GL11.glEnable(2848);
        GL11.glEnable(2881);
        GL11.glEnable(2832);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
        GL11.glHint(3153, 4354);
    }

    public static void a() {
        GL11.glDisable(2848);
        GL11.glDisable(2881);
        GL11.glEnable(2832);
    }

    private static FloatBuffer the(
            double d, double doubleValue, double doubleValue2, double doubleValue3) {
        return OpenGLStateSnapshot.the((float) d, (float) doubleValue, (float) doubleValue2, (float) doubleValue3);
    }

    private static FloatBuffer the(
            float f, float floatValue, float floatValue2, float floatValue3) {
        ((Buffer) the).clear();

        the.put(f).put(floatValue).put(floatValue2).put(floatValue3);

        ((Buffer) the).flip();
        return the;
    }

    public static void the(int intValue, boolean flag) {
        be.put(intValue, GL11.glGetBoolean(intValue));
        if (flag) {
            GL11.glEnable(intValue);
            return;
        }
        GL11.glDisable(intValue);
    }

    public static void the(int intValue) {
        Boolean flag = be.get(intValue);
        if (flag == null) return;

        if (!flag.booleanValue()) {
            GL11.glDisable(intValue);
            return;
        }
        GL11.glEnable(intValue);
    }

    public static void be(int intValue) {
        OpenGLStateSnapshot.the(intValue, true);
    }

    public static void and(int intValue) {
        OpenGLStateSnapshot.the(intValue, false);
    }

    public static void in() {
        Iterator iterator2 = be.keySet().iterator();
        while (iterator2.hasNext()) {
            OpenGLStateSnapshot.the(((Number) ((Integer) iterator2.next())).intValue());
        }
        return;
    }

    static {
        be = new HashMap<Integer, Boolean>();
    }
}
