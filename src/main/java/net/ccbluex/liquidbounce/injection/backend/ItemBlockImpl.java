package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import org.jetbrains.annotations.NotNull;

public final class ItemBlockImpl extends ItemImpl<ItemBlock> implements IItemBlock {
    @Override
    @NotNull
    public IBlock getBlock() {
        Block block = ((ItemBlock) this.getWrapped()).func_179223_d();
        Intrinsics.checkExpressionValueIsNotNull(block, "");
        return new BlockImpl(block);
    }

    @Override
    @NotNull
    public String getUnlocalizedName() {
        String text = ((ItemBlock) this.getWrapped()).func_77658_a();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public ItemBlockImpl(@NotNull ItemBlock wrapped) {
        super(wrapped);
    }
}
