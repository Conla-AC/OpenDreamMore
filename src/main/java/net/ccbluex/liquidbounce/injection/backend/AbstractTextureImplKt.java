package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.IAbstractTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.jetbrains.annotations.NotNull;

public final class AbstractTextureImplKt {
    @NotNull
    public static final AbstractTexture unwrap(@NotNull IAbstractTexture $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((AbstractTextureImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IAbstractTexture wrap(@NotNull AbstractTexture $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new AbstractTextureImpl<AbstractTexture>($this$wrap);
    }
}
