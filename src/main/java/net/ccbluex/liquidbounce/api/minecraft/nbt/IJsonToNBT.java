package net.ccbluex.liquidbounce.api.minecraft.nbt;

import org.jetbrains.annotations.NotNull;

public interface IJsonToNBT {
    @NotNull
    public INBTTagCompound getTagFromJson(@NotNull String text);
}
