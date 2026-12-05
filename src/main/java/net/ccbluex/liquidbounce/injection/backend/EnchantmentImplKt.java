package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.minecraft.enchantment.Enchantment;
import org.jetbrains.annotations.NotNull;

public final class EnchantmentImplKt {
    @NotNull
    public static final Enchantment unwrap(@NotNull IEnchantment $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((EnchantmentImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEnchantment wrap(@NotNull Enchantment $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new EnchantmentImpl($this$wrap);
    }
}
