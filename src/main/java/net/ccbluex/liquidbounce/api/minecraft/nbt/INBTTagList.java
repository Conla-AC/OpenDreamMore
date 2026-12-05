package net.ccbluex.liquidbounce.api.minecraft.nbt;

import org.jetbrains.annotations.NotNull;

public interface INBTTagList extends INBTBase {
    public boolean hasNoTags();

    public int tagCount();

    @NotNull
    public INBTTagCompound getCompoundTagAt(int intValue);

    public void appendTag(@NotNull INBTBase inbtBase);
}
