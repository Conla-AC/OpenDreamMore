package net.ccbluex.liquidbounce.api.minecraft.item;

import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import org.jetbrains.annotations.NotNull;

public interface IItemBucket extends IItem {
    @NotNull
    public IBlock isFull();

    public static final class DefaultImpls {
        @NotNull
        public static IItem getItemByID(IItemBucket $this, int id) {
            return IItem.DefaultImpls.getItemByID($this, id);
        }
    }
}
