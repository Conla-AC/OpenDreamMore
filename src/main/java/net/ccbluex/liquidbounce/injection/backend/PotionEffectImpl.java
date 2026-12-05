package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PotionEffectImpl implements IPotionEffect {
    @NotNull private final PotionEffect wrapped;

    @Override
    @NotNull
    public String getDurationString() {
        String text = Potion.func_188410_a(this.wrapped, 1.0f);
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public int getAmplifier() {
        return this.wrapped.func_76458_c();
    }

    @Override
    public int getDuration() {
        return this.wrapped.func_76459_b();
    }

    @Override
    public int getPotionID() {
        return Potion.func_188409_a(this.wrapped.func_188419_a());
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof PotionEffectImpl && Intrinsics.areEqual(((PotionEffectImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final PotionEffect getWrapped() {
        return this.wrapped;
    }

    public PotionEffectImpl(@NotNull PotionEffect wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
