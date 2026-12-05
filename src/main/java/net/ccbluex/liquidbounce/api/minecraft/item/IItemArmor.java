package net.ccbluex.liquidbounce.api.minecraft.item;

import net.ccbluex.liquidbounce.api.minecraft.minecraft.IArmorMaterial;
import org.jetbrains.annotations.NotNull;

public interface IItemArmor extends IItem {
    @NotNull
    public IArmorMaterial getArmorMaterial();

    public int getArmorType();

    public int getColor(@NotNull IItemStack itemStack);

    public static final class DefaultImpls {
        @NotNull
        public static IItem getItemByID(IItemArmor $this, int id) {
            return IItem.DefaultImpls.getItemByID($this, id);
        }
    }
}
