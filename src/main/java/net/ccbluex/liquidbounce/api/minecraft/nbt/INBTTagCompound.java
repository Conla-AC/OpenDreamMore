package net.ccbluex.liquidbounce.api.minecraft.nbt;

import org.jetbrains.annotations.NotNull;

public interface INBTTagCompound extends INBTBase {
    public boolean hasKey(@NotNull String text);

    public short getShort(@NotNull String text);

    public void setString(@NotNull String text, @NotNull String text2);

    public void setTag(@NotNull String text, @NotNull INBTBase inbtBase);

    public void setInteger(@NotNull String text, int intValue);
}
