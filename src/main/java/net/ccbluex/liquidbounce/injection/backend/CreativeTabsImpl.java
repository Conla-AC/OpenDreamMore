package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.creativetabs.ICreativeTabs;
import net.minecraft.creativetab.CreativeTabs;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CreativeTabsImpl implements ICreativeTabs {
    @NotNull private final CreativeTabs wrapped;

    @Override
    @NotNull
    public String getBackgroundImageName() {
        String text = this.wrapped.func_78015_f();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public void setBackgroundImageName(@NotNull String value2) {
        Intrinsics.checkParameterIsNotNull(value2, "");
        this.wrapped.func_78025_a(value2);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof CreativeTabsImpl && Intrinsics.areEqual(((CreativeTabsImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final CreativeTabs getWrapped() {
        return this.wrapped;
    }

    public CreativeTabsImpl(@NotNull CreativeTabs wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
