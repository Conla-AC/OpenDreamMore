package net.ccbluex.liquidbounce.api.minecraft.client.renderer;

public interface IGlStateManager {
    public void bindTexture(int intValue);

    public void resetColor();

    public void enableTexture2D();

    public void enableBlend();

    public void tryBlendFuncSeparate(int intValue, int intValue2, int intValue3, int intValue4);

    public void disableTexture2D();

    public void disableBlend();

    public void enableAlpha();

    public void disableLighting();

    public void disableCull();

    public void enableColorMaterial();

    public void disableRescaleNormal();

    public void pushMatrix();

    public void pushAttrib();

    public void popMatrix();

    public void popAttrib();
}
