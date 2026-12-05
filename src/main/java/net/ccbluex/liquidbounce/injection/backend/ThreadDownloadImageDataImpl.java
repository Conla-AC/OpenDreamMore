package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IThreadDownloadImageData;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ThreadDownloadImageDataImpl<T extends ThreadDownloadImageData>
        extends AbstractTextureImpl<T> implements IThreadDownloadImageData {
    @Override
    public boolean equals(@Nullable Object other) {
        return other instanceof ThreadDownloadImageDataImpl
                && Intrinsics.areEqual((ThreadDownloadImageData)((ThreadDownloadImageDataImpl) other).getWrapped(), (ThreadDownloadImageData) this.getWrapped());
    }

    public ThreadDownloadImageDataImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
