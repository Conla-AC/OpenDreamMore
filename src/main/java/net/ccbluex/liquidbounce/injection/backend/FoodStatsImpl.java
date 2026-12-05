package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IFoodStats;
import net.minecraft.util.FoodStats;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FoodStatsImpl implements IFoodStats {
    @NotNull private final FoodStats wrapped;

    @Override
    public int getFoodLevel() {
        return this.wrapped.func_75116_a();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof FoodStatsImpl && Intrinsics.areEqual(((FoodStatsImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final FoodStats getWrapped() {
        return this.wrapped;
    }

    public FoodStatsImpl(@NotNull FoodStats wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
