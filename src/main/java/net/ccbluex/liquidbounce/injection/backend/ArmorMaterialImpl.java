package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.minecraft.IArmorMaterial;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ArmorMaterialImpl implements IArmorMaterial {
    @NotNull private final ItemArmor.ArmorMaterial wrapped;

    @Override
    public int getEnchantability() {
        return this.wrapped.func_78045_a();
    }

    @Override
    public int getDamageReductionAmount(int type) {
        ArmorMaterial wrapped = this.wrapped;

        EntityEquipmentSlot entityEquipmentSlot;
        switch (type) {
            case 0:
                entityEquipmentSlot = EntityEquipmentSlot.FEET;
                break;
            case 1:
                entityEquipmentSlot = EntityEquipmentSlot.LEGS;
                break;
            case 2:
                entityEquipmentSlot = EntityEquipmentSlot.CHEST;
                break;
            case 3:
                entityEquipmentSlot = EntityEquipmentSlot.HEAD;
                break;
            case 4:
                entityEquipmentSlot = EntityEquipmentSlot.MAINHAND;
                break;
            case 5:
                entityEquipmentSlot = EntityEquipmentSlot.OFFHAND;
                break;
            default:
                throw new IllegalArgumentException("Invalid armorType " + type);
        }

        return wrapped.func_78044_b(entityEquipmentSlot);
    }

    @Override
    public int getDurability(int type) {
        ArmorMaterial wrapped = this.wrapped;

        EntityEquipmentSlot entityEquipmentSlot;
        switch (type) {
            case 0:
                entityEquipmentSlot = EntityEquipmentSlot.FEET;
                break;
            case 1:
                entityEquipmentSlot = EntityEquipmentSlot.LEGS;
                break;
            case 2:
                entityEquipmentSlot = EntityEquipmentSlot.CHEST;
                break;
            case 3:
                entityEquipmentSlot = EntityEquipmentSlot.HEAD;
                break;
            case 4:
                entityEquipmentSlot = EntityEquipmentSlot.MAINHAND;
                break;
            case 5:
                entityEquipmentSlot = EntityEquipmentSlot.OFFHAND;
                break;
            default:
                throw new IllegalArgumentException("Invalid armorType " + type);
        }

        return wrapped.func_78046_a(entityEquipmentSlot);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ArmorMaterialImpl && ((ArmorMaterialImpl) other).wrapped == this.wrapped;
    }

    @NotNull
    public final ItemArmor.ArmorMaterial getWrapped() {
        return this.wrapped;
    }

    public ArmorMaterialImpl(@NotNull ItemArmor.ArmorMaterial wrapped) {
        Intrinsics.checkParameterIsNotNull((Object) wrapped, "");
        this.wrapped = wrapped;
    }
}
