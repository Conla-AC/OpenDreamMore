package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.creativetabs.ICreativeTabs;
import net.minecraft.creativetab.CreativeTabs;
import org.jetbrains.annotations.NotNull;

public final class CreativeTabsImplKt {
    @NotNull
    public static final CreativeTabs unwrap(@NotNull ICreativeTabs $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((CreativeTabsImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICreativeTabs wrap(@NotNull CreativeTabs $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CreativeTabsImpl($this$wrap);
    }
}
