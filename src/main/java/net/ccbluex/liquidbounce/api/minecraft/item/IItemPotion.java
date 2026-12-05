package net.ccbluex.liquidbounce.api.minecraft.item;

import java.util.Collection;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import org.jetbrains.annotations.NotNull;

public interface IItemPotion extends IItem {
    @NotNull
    public Collection<IPotionEffect> getEffects(@NotNull IItemStack itemStack);

    public static final class DefaultImpls {
        @NotNull
        public static IItem getItemByID(IItemPotion $this, int id) {
            return IItem.DefaultImpls.getItemByID($this, id);
        }
    }
}
