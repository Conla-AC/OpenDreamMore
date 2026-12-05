package net.ccbluex.liquidbounce.utils.item;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.Nullable;

public final class ItemSwordPredicate extends Lambda implements Function1 {
    public static final ItemSwordPredicate the;

    public Object invoke(Object value) {
        return this.the((IItem) value);
    }

    public final boolean the(@Nullable IItem iItem) {
        return MinecraftInstance.classProvider.isItemSword(iItem);
    }

    ItemSwordPredicate() {
        super(1);
    }

    static {
        the = new ItemSwordPredicate();
    }
}
