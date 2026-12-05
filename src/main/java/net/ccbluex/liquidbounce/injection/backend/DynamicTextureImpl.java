package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.IDynamicTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.jetbrains.annotations.NotNull;

public final class DynamicTextureImpl<T extends DynamicTexture> extends AbstractTextureImpl<T>
        implements IDynamicTexture {
    public DynamicTextureImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
