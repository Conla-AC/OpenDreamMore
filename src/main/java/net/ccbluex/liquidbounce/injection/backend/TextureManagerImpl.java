package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.IAbstractTexture;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.ITextureManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TextureManagerImpl implements ITextureManager {
    @NotNull private final TextureManager wrapped;

    @Override
    public boolean loadTexture(
            @NotNull IResourceLocation textureLocation, @NotNull IAbstractTexture textureObj) {
        Intrinsics.checkParameterIsNotNull(textureLocation, "");
        Intrinsics.checkParameterIsNotNull(textureObj, "");

        TextureManager textureManager = this.wrapped;

        ResourceLocation resourceLocation = ((ResourceLocationImpl) textureLocation).getWrapped();

        Object t = ((AbstractTextureImpl) textureObj).getWrapped();
        return textureManager.func_110579_a(resourceLocation, (ITextureObject) t);
    }

    @Override
    public void bindTexture(@NotNull IResourceLocation image) {
        Intrinsics.checkParameterIsNotNull(image, "");

        this.wrapped.func_110577_a(((ResourceLocationImpl) image).getWrapped());
    }

    @Override
    public boolean loadTexture(
            @NotNull ResourceLocation textureLocation, @NotNull ITextureObject textureObj) {
        Intrinsics.checkParameterIsNotNull(textureLocation, "");
        Intrinsics.checkParameterIsNotNull(textureObj, "");
        Object value = textureLocation;
        TextureManager textureManager = this.wrapped;

        TextureManagerImpl $this$unwrap$iv = this;

        $this$unwrap$iv.getWrapped();
        ResourceLocation resourceLocation = (ResourceLocation) value;
        value = textureObj;

        $this$unwrap$iv = this;

        $this$unwrap$iv.getWrapped();

        return textureManager.func_110579_a(resourceLocation, (ITextureObject) value);
    }

    @Override
    public void bindTexture(@NotNull ResourceLocation image2) {
        Intrinsics.checkParameterIsNotNull(image2, "");

        TextureManager textureManager = this.wrapped;

        this.getWrapped();

        textureManager.func_110577_a(image2);
    }

    @Override
    @Nullable
    public ITextureObject getTexture(@NotNull ResourceLocation image2) {
        Intrinsics.checkParameterIsNotNull(image2, "");

        TextureManager textureManager = this.wrapped;

        this.getWrapped();

        return textureManager.func_110581_b(image2);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof TextureManagerImpl && Intrinsics.areEqual(((TextureManagerImpl) other).wrapped, this.wrapped);
    }

    public int hashCode() {
        return this.wrapped.hashCode();
    }

    @NotNull
    public final TextureManager getWrapped() {
        return this.wrapped;
    }

    public TextureManagerImpl(@NotNull TextureManager wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
