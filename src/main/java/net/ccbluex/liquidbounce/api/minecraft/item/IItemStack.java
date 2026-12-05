package net.ccbluex.liquidbounce.api.minecraft.item;

import java.util.Collection;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTBase;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IItemStack {
    @NotNull
    public String getDisplayName();

    @NotNull
    public String getUnlocalizedName();

    public int getMaxItemUseDuration();

    @Nullable
    public INBTTagList getEnchantmentTagList();

    @Nullable
    public INBTTagCompound getTagCompound();

    public void setTagCompound(@Nullable INBTTagCompound inbtTagCompound);

    public int getStackSize();

    public int getItemDamage();

    public void setItemDamage(int intValue);

    @Nullable
    public IItem getItem();

    public long getItemDelay();

    public float getStrVsBlock(@NotNull IIBlockState iiBlockState);

    public void setTagInfo(@NotNull String text, @NotNull INBTBase inbtBase);

    @NotNull
    public IItemStack setStackDisplayName(@NotNull String text);

    public void addEnchantment(@NotNull IEnchantment enchantment, int intValue);

    @NotNull
    public Collection<IAttributeModifier> getAttributeModifier(@NotNull String text);

    public boolean isSplash();
}
