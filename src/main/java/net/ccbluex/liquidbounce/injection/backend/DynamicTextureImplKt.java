package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.IDynamicTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.jetbrains.annotations.NotNull;

public final class DynamicTextureImplKt {
    @NotNull
    public static final DynamicTexture unwrap(@NotNull IDynamicTexture $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (DynamicTexture) ((DynamicTextureImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IDynamicTexture wrap(@NotNull DynamicTexture $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new DynamicTextureImpl<DynamicTexture>($this$wrap);
    }
}
