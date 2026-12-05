package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.item.IItemSword;
import net.minecraft.item.ItemSword;
import org.jetbrains.annotations.NotNull;

public final class ItemSwordImpl extends ItemImpl<ItemSword> implements IItemSword {
    @Override
    public float getDamageVsEntity() {
        return ((ItemSword) this.getWrapped()).func_150931_i();
    }

    public ItemSwordImpl(@NotNull ItemSword wrapped) {
        super(wrapped);
    }
}
