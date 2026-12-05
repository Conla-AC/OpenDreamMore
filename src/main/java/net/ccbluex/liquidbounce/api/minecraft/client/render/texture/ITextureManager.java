package net.ccbluex.liquidbounce.api.minecraft.client.render.texture;

import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ITextureManager {
    public boolean loadTexture(
            @NotNull IResourceLocation resourceLocation, @NotNull IAbstractTexture abstractTexture);

    public boolean loadTexture(
            @NotNull ResourceLocation resourceLocation, @NotNull ITextureObject textureObject);

    public void bindTexture(@NotNull IResourceLocation resourceLocation);

    public void bindTexture(@NotNull ResourceLocation resourceLocation);

    @Nullable
    public ITextureObject getTexture(@NotNull ResourceLocation resourceLocation);
}
