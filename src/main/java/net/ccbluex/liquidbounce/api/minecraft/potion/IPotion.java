package net.ccbluex.liquidbounce.api.minecraft.potion;

import org.jetbrains.annotations.NotNull;

public interface IPotion {
    public int getLiquidColor();

    public int getId();

    @NotNull
    public String getName();

    public boolean getHasStatusIcon();

    public int getStatusIconIndex();
}
