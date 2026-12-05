package net.ccbluex.liquidbounce.ui.font;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;

final class AtlasGlyph {
    public final DynamicTexture the;
    public final int be;
    public final int and;
    final AtlasFontRenderer of;

    public AtlasGlyph(AtlasFontRenderer strong2, DynamicTexture dynamicTexture, int intValue) {
        this.of = strong2;
        this.the = dynamicTexture;
        this.be = intValue;
        this.and = intValue / 2;
    }

    public void the(double d, double doubleValue, boolean flag) {
        GlStateManager.func_179144_i(this.the.func_110552_b());
        double doubleValue2 = !flag ? 0.0 : 2.0D;
        GL11.glBegin(5);
        GL11.glTexCoord2d(0.0, 0.0);
        GL11.glVertex3d(d + doubleValue2, doubleValue, 0.0);
        GL11.glTexCoord2d(0.0, 1.0);

        GL11.glVertex3d(d - doubleValue2, doubleValue + (double) AtlasFontRenderer.the(this.of), 0.0);
        GL11.glTexCoord2d(1.0, 0.0);

        GL11.glVertex3d(d + (double) AtlasFontRenderer.the(this.of) + doubleValue2, doubleValue, 0.0);
        GL11.glTexCoord2d(1.0, 1.0);

        GL11.glVertex3d(d + (double) AtlasFontRenderer.the(this.of) - doubleValue2, doubleValue + (double) AtlasFontRenderer.the(this.of), 0.0);
        GL11.glEnd();
    }
}
