package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.minecraft.IArmorMaterial;
import net.minecraft.item.ItemArmor;
import org.jetbrains.annotations.NotNull;

public final class ArmorMaterialImplKt {
    @NotNull
    public static final ItemArmor.ArmorMaterial unwrap(@NotNull IArmorMaterial $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ArmorMaterialImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IArmorMaterial wrap(@NotNull ItemArmor.ArmorMaterial $this$wrap) {
        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        return new ArmorMaterialImpl($this$wrap);
    }
}
