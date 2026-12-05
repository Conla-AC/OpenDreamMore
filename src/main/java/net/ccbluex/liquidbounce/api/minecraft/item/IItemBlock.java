package net.ccbluex.liquidbounce.api.minecraft.item;

import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import org.jetbrains.annotations.NotNull;

public interface IItemBlock extends IItem {
    @NotNull
    public IBlock getBlock();

    public static final class DefaultImpls {
        @NotNull
        public static IItem getItemByID(IItemBlock $this, int id) {
            return IItem.DefaultImpls.getItemByID($this, id);
        }
    }
}
