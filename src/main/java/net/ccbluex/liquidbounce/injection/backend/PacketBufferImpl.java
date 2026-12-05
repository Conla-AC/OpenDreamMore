package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.network.IPacketBuffer;
import net.minecraft.network.PacketBuffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PacketBufferImpl implements IPacketBuffer {
    @NotNull private final PacketBuffer wrapped;

    @Override
    public void writeBytes(@NotNull byte[] payload) {
        Intrinsics.checkParameterIsNotNull(payload, "");
        this.wrapped.writeBytes(payload);
    }

    @Override
    public void writeItemStackToBuffer(@NotNull IItemStack itemStack) {
        Intrinsics.checkParameterIsNotNull(itemStack, "");

        this.wrapped.func_150788_a(((ItemStackImpl) itemStack).getWrapped());
    }

    @Override
    @NotNull
    public IPacketBuffer writeString(@NotNull String vanilla) {
        Intrinsics.checkParameterIsNotNull(vanilla, "");
        this.wrapped.func_180714_a(vanilla);
        return this;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof PacketBufferImpl && Intrinsics.areEqual(((PacketBufferImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final PacketBuffer getWrapped() {
        return this.wrapped;
    }

    public PacketBufferImpl(@NotNull PacketBuffer wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
