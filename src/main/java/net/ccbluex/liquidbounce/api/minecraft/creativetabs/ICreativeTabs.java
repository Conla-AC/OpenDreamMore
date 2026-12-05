package net.ccbluex.liquidbounce.api.minecraft.creativetabs;

import org.jetbrains.annotations.NotNull;

public interface ICreativeTabs {
    @NotNull
    public String getBackgroundImageName();

    public void setBackgroundImageName(@NotNull String text);
}
