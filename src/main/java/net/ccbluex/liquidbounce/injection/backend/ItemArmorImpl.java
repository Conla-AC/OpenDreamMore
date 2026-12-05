package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemArmor;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.minecraft.IArmorMaterial;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import org.jetbrains.annotations.NotNull;

public final class ItemArmorImpl extends ItemImpl<ItemArmor> implements IItemArmor {
    @Override
    @NotNull
    public IArmorMaterial getArmorMaterial() {
        ItemArmor.ArmorMaterial armorMaterial = ((ItemArmor) this.getWrapped()).func_82812_d();
        Intrinsics.checkExpressionValueIsNotNull((Object) armorMaterial, "");

        return new ArmorMaterialImpl(armorMaterial);
    }

    @Override
    public int getArmorType() {
        EntityEquipmentSlot entityEquipmentSlot = ((ItemArmor) this.getWrapped()).field_77881_a;
        Intrinsics.checkExpressionValueIsNotNull((Object) entityEquipmentSlot, "");
        return entityEquipmentSlot.func_188454_b();
    }

    @Override
    @NotNull
    public String getUnlocalizedName() {
        String text = ((ItemArmor) this.getWrapped()).func_77658_a();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public int getColor(@NotNull IItemStack stack) {
        Intrinsics.checkParameterIsNotNull(stack, "");

        return this.getWrapped().func_82814_b(((ItemStackImpl) stack).getWrapped());
    }

    public ItemArmorImpl(@NotNull ItemArmor wrapped) {
        super(wrapped);
    }
}
