package net.ccbluex.liquidbounce.api.minecraft.enchantments;

import org.jetbrains.annotations.NotNull;

public interface IEnchantment {
    public int getEffectId();

    @NotNull
    public String getTranslatedName(int intValue);
}
