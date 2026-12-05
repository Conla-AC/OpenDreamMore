package net.ccbluex.liquidbounce.injection.backend;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemArmor;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBucket;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemPotion;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemSword;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ItemImpl<T extends Item> implements IItem {
    @NotNull private final T wrapped;

    @Override
    @NotNull
    public String getUnlocalizedName() {
        String text = ((Item) this.wrapped).func_77658_a();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    @NotNull
    public IItemArmor asItemArmor() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.item.ItemArmor");
        }
        return new ItemArmorImpl((ItemArmor) t);
    }

    @Override
    @NotNull
    public IItemPotion asItemPotion() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.item.ItemPotion");
        }
        return new ItemPotionImpl((ItemPotion) t);
    }

    @Override
    @NotNull
    public IItemBlock asItemBlock() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.item.ItemBlock");
        }
        return new ItemBlockImpl((ItemBlock) t);
    }

    @Override
    @NotNull
    public IItemSword asItemSword() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.item.ItemSword");
        }
        return new ItemSwordImpl((ItemSword) t);
    }

    @Override
    @NotNull
    public IItemBucket asItemBucket() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.item.ItemBucket");
        }
        return new ItemBucketImpl((ItemBucket) t);
    }

    @Override
    @NotNull
    public IItemStack getDefaultInstance() {
        ItemStack itemStack = ((Item) this.wrapped).func_190903_i();
        Intrinsics.checkExpressionValueIsNotNull(itemStack, "");

        return new ItemStackImpl(itemStack);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ItemImpl && Intrinsics.areEqual(((ItemImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final T getWrapped() {
        return this.wrapped;
    }

    public ItemImpl(@NotNull T wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }

    @Override
    @NotNull
    public IItem getItemByID(int id) {
        return IItem.DefaultImpls.getItemByID(this, id);
    }
}
