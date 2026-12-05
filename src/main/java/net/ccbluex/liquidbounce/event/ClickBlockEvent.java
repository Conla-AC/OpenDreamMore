package net.ccbluex.liquidbounce.event;

import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import org.jetbrains.annotations.Nullable;

public final class ClickBlockEvent extends Event {
    @Nullable private final WBlockPos clickedBlock;
    @Nullable private final IEnumFacing WEnumFacing;

    @Nullable
    public final WBlockPos getClickedBlock() {
        return this.clickedBlock;
    }

    @Nullable
    public final IEnumFacing getWEnumFacing() {
        return this.WEnumFacing;
    }

    public ClickBlockEvent(@Nullable WBlockPos wBlockPos, @Nullable IEnumFacing iEnumFacing) {
        this.clickedBlock = wBlockPos;
        this.WEnumFacing = iEnumFacing;
    }
}
