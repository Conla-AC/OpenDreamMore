package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBucket;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBucket;
import org.jetbrains.annotations.NotNull;

public final class ItemBucketImpl extends ItemImpl<ItemBucket> implements IItemBucket {
    @Override
    @NotNull
    public IBlock isFull() {
        Block block = ((ItemBucket) this.getWrapped()).field_77876_a;
        Intrinsics.checkExpressionValueIsNotNull(block, "");
        return new BlockImpl(block);
    }

    public ItemBucketImpl(@NotNull ItemBucket wrapped) {
        super(wrapped);
    }
}
