package net.ccbluex.liquidbounce.api.minecraft.client.renderer;

import net.ccbluex.liquidbounce.api.minecraft.client.shader.IShaderGroup;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IEntityRenderer {
    @Nullable
    public IShaderGroup getShaderGroup();

    public void disableLightmap();

    public boolean isShaderActive();

    public void loadShader(@NotNull IResourceLocation resourceLocation);

    public void stopUseShader();

    public void setupCameraTransform(float floatValue, int intValue);

    public void setupOverlayRendering();
}
