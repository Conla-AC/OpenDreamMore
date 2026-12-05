package net.ccbluex.liquidbounce.utils.item;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.Nullable;

public final class ItemAxePredicate extends Lambda implements Function1 {
    public static final ItemAxePredicate the;

    public Object invoke(Object value) {
        return this.the((IItem) value);
    }

    public final boolean the(@Nullable IItem iItem) {
        return MinecraftInstance.classProvider.isItemAxe(iItem);
    }

    ItemAxePredicate() {
        super(1);
    }

    static {
        the = new ItemAxePredicate();
    }
}
