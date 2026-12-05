package net.ccbluex.liquidbounce.utils.render;

import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseInOutValue;
import org.lwjgl.opengl.GL11;

public class PrimitiveRenderer {
    public static Throwable cn;

    public static void the(float f, float floatValue, float floatValue2, float floatValue3) {
        GL11.glPushMatrix();
        GL11.glEnable(2848);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 0.8F);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glLineWidth(0.5F);
        GL11.glBegin(1);
        GL11.glVertex2f(f, floatValue);
        GL11.glVertex2f(floatValue2, floatValue3);
        GL11.glEnd();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glPopMatrix();
    }

    public static void the(float f, float floatValue, float floatValue2, int intValue) {
        float floatValue3 = (float) (intValue >> 24 & 0xFF) / 255.0F;

        GL11.glColor4f((float)(intValue >> 16 & 0xFF) / 255.0F, (float)(intValue >> 8 & 0xFF) / 255.0F, (float)(intValue & 0xFF) / 255.0F, floatValue3);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        GL11.glLineWidth(1.0f);
        GL11.glBegin(9);
        int intValue2 = 0;
        while (true) {
            if (intValue2 > 360) {
                GL11.glEnd();
                GL11.glPopMatrix();
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            GL11.glVertex2d(
                    (double) f
                            + Math.sin((double) intValue2 * 3.141592653589793D / 180.0D)
                                    * (double) floatValue2,
                    (double) floatValue
                            + Math.cos((double) intValue2 * 3.141592653589793D / 180.0D)
                                    * (double) floatValue2);
            ++intValue2;
        }
    }

    public static Throwable bn(Throwable throwable) {
        if (cn != null) {
            Throwable throwable2;
            QuadraticEaseInOutValue.ln = throwable2 = throwable;
        }
        return throwable;
    }
}
