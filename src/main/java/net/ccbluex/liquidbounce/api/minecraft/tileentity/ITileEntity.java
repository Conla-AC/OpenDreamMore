package net.ccbluex.liquidbounce.api.minecraft.tileentity;

import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import org.jetbrains.annotations.NotNull;

public interface ITileEntity {
    @NotNull
    public WBlockPos getPos();
}
