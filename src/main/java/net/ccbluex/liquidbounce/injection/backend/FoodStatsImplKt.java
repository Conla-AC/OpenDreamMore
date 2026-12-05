package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IFoodStats;
import net.minecraft.util.FoodStats;
import org.jetbrains.annotations.NotNull;

public final class FoodStatsImplKt {
    @NotNull
    public static final FoodStats unwrap(@NotNull IFoodStats $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((FoodStatsImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IFoodStats wrap(@NotNull FoodStats $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new FoodStatsImpl($this$wrap);
    }
}
