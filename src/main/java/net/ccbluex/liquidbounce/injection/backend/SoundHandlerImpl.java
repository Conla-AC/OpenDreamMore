package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.audio.ISoundHandler;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SoundHandlerImpl implements ISoundHandler {
    @NotNull private final SoundHandler wrapped;

    @Override
    public void playSound(@NotNull String name, float pitch) {
        Intrinsics.checkParameterIsNotNull(name, "");
        this.wrapped.func_147682_a(PositionedSoundRecord.func_194007_a(new SoundEvent(new ResourceLocation(name)), pitch, 1.0f));
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof SoundHandlerImpl && Intrinsics.areEqual(((SoundHandlerImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final SoundHandler getWrapped() {
        return this.wrapped;
    }

    public SoundHandlerImpl(@NotNull SoundHandler wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
