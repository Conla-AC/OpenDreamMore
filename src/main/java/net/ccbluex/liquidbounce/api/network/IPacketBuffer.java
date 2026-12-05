package net.ccbluex.liquidbounce.api.network;

import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import org.jetbrains.annotations.NotNull;

public interface IPacketBuffer {
    public void writeBytes(@NotNull byte[] byteValueArray);

    public void writeItemStackToBuffer(@NotNull IItemStack itemStack);

    @NotNull
    public IPacketBuffer writeString(@NotNull String text);
}
