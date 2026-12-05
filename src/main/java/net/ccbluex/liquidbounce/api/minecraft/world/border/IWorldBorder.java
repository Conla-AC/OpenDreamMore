package net.ccbluex.liquidbounce.api.minecraft.world.border;

import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import org.jetbrains.annotations.NotNull;

public interface IWorldBorder {
    public boolean contains(@NotNull WBlockPos wBlockPos);
}
