package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.minecraft.enchantment.Enchantment;
import org.jetbrains.annotations.NotNull;

public final class EnchantmentImpl implements IEnchantment {
    @NotNull private final Enchantment wrapped;

    @Override
    public int getEffectId() {
        return Enchantment.func_185258_b(this.wrapped);
    }

    @Override
    @NotNull
    public String getTranslatedName(int level2) {
        String text = this.wrapped.func_77316_c(level2);
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @NotNull
    public final Enchantment getWrapped() {
        return this.wrapped;
    }

    public EnchantmentImpl(@NotNull Enchantment wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
