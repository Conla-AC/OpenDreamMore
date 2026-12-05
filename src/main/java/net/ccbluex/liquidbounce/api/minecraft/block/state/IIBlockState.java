package net.ccbluex.liquidbounce.api.minecraft.block.state;

import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import org.jetbrains.annotations.NotNull;

public interface IIBlockState {
    @NotNull
    public IBlock getBlock();
}
