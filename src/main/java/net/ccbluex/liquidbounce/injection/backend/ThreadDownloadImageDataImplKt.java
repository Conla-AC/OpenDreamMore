package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IThreadDownloadImageData;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import org.jetbrains.annotations.NotNull;

public final class ThreadDownloadImageDataImplKt {
    @NotNull
    public static final ThreadDownloadImageData unwrap(
            @NotNull IThreadDownloadImageData $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (ThreadDownloadImageData) ((ThreadDownloadImageDataImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IThreadDownloadImageData wrap(@NotNull ThreadDownloadImageData $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ThreadDownloadImageDataImpl<ThreadDownloadImageData>($this$wrap);
    }
}
