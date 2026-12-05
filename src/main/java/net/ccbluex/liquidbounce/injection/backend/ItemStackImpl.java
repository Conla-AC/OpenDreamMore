package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTBase;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.ccbluex.liquidbounce.injection.implementations.IMixinItemStack;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ItemStackImpl implements IItemStack {
    @NotNull private final ItemStack wrapped;

    @Override
    public float getStrVsBlock(@NotNull IIBlockState block) {
        Intrinsics.checkParameterIsNotNull(block, "");

        return this.wrapped.func_150997_a(((IBlockStateImpl) block).getWrapped());
    }

    @Override
    public void setTagInfo(@NotNull String key, @NotNull INBTBase nbt) {
        Intrinsics.checkParameterIsNotNull(key, "");
        Intrinsics.checkParameterIsNotNull(nbt, "");

        this.wrapped.func_77983_a(key, ((NBTBaseImpl) nbt).getWrapped());
    }

    @Override
    @NotNull
    public IItemStack setStackDisplayName(@NotNull String displayName) {
        Intrinsics.checkParameterIsNotNull(displayName, "");
        ItemStack itemStack = this.wrapped.func_151001_c(displayName);
        Intrinsics.checkExpressionValueIsNotNull(itemStack, "");

        return new ItemStackImpl(itemStack);
    }

    @Override
    public void addEnchantment(@NotNull IEnchantment enchantment, int level) {
        Intrinsics.checkParameterIsNotNull(enchantment, "");

        this.wrapped.func_77966_a(((EnchantmentImpl) enchantment).getWrapped(), level);
    }

    @Override
    @NotNull
    public Collection<IAttributeModifier> getAttributeModifier(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return new WrappedCollection(
                this.wrapped.func_111283_C(EntityEquipmentSlot.MAINHAND).get(text),
                ItemStackImpl$getAttributeModifier$1.INSTANCE,
                ItemStackImpl$getAttributeModifier$2.INSTANCE);
    }

    @Override
    public boolean isSplash() {
        return Intrinsics.areEqual(this.wrapped.func_77973_b(), Items.field_185155_bH);
    }

    @Override
    @NotNull
    public String getDisplayName() {
        String text = this.wrapped.func_82833_r();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    @NotNull
    public String getUnlocalizedName() {
        String text = this.wrapped.func_77977_a();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public int getMaxItemUseDuration() {
        return this.wrapped.func_77988_m();
    }

    @Override
    @Nullable
    public INBTTagList getEnchantmentTagList() {
        INBTTagList iNBTTagList;
        NBTTagList nBTTagList = this.wrapped.func_77986_q();
        if (nBTTagList != null) {
            iNBTTagList = new NBTTagListImpl(nBTTagList);
        } else {
            iNBTTagList = null;
        }
        return iNBTTagList;
    }

    @Override
    @Nullable
    public INBTTagCompound getTagCompound() {
        INBTTagCompound iNBTTagCompound;
        NBTTagCompound nBTTagCompound = this.wrapped.func_77978_p();
        if (nBTTagCompound != null) {
            iNBTTagCompound = new NBTTagCompoundImpl(nBTTagCompound);
        } else {
            iNBTTagCompound = null;
        }
        return iNBTTagCompound;
    }

    @Override
    public void setTagCompound(@Nullable INBTTagCompound value) {
        ItemStack itemStack = this.wrapped;
        NBTTagCompound nbtTagCompound;
        if (value != null) {
            ItemStack itemStack2 = this.wrapped;

            if (value == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.NBTTagCompoundImpl");
            }

            NBTTagCompound wrapped = ((NBTTagCompoundImpl) value).getWrapped();
            itemStack = itemStack2;
            nbtTagCompound = wrapped;
        } else {
            nbtTagCompound = null;
        }

        itemStack.func_77982_d(nbtTagCompound);
    }

    @Override
    public int getStackSize() {
        return this.wrapped.field_77994_a;
    }

    @Override
    public int getItemDamage() {
        return this.wrapped.func_77952_i();
    }

    @Override
    public void setItemDamage(int value2) {
        this.wrapped.func_77964_b(value2);
    }

    @Override
    @Nullable
    public IItem getItem() {
        IItem iItem;
        Item item = this.wrapped.func_77973_b();
        if (item != null) {
            iItem = new ItemImpl<Item>(item);
        } else {
            iItem = null;
        }
        return iItem;
    }

    @Override
    public long getItemDelay() {
        ItemStack itemStack = this.wrapped;
        if (itemStack == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.implementations.IMixinItemStack");
        }
        return ((IMixinItemStack) ((Object) itemStack)).getItemDelay();
    }

    @NotNull
    public final ItemStack getWrapped() {
        return this.wrapped;
    }

    public ItemStackImpl(@NotNull ItemStack wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
