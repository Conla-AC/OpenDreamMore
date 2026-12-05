package net.ccbluex.liquidbounce.api.minecraft.item;

import kotlin.TypeCastException;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;

public interface IItem {
    @NotNull
    public String getUnlocalizedName();

    @NotNull
    public IItemArmor asItemArmor();

    @NotNull
    public IItemPotion asItemPotion();

    @NotNull
    public IItemBlock asItemBlock();

    @NotNull
    public IItemSword asItemSword();

    @NotNull
    public IItemBucket asItemBucket();

    @NotNull
    public IItemStack getDefaultInstance();

    @NotNull
    public IItem getItemByID(int intValue);

    public static final class DefaultImpls {
        @NotNull
        public static IItem getItemByID(IItem $this, int id) {
            Item item = Item.func_150899_d(id);
            if (item == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.item.IItem");
            }
            return (IItem) ((Object) item);
        }
    }
}
