package net.ccbluex.liquidbounce.utils.extensions;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2AgeComparator;
import net.ccbluex.liquidbounce.utils.ModuleUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.BufferedImageUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockExtensionKt extends Throwable {
    @Nullable
    public static final IBlock getBlock(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        return BlockUtils.getBlock(wBlockPos);
    }

    @NotNull
    public static final WVec3 getVec(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");

        return new WVec3((double)((WVec3i) wBlockPos).getX() + 0.5D, (double)((WVec3i) wBlockPos).getY() + 0.5D, (double)((WVec3i) wBlockPos).getZ() + 0.5D);
    }

    public static Throwable D(Throwable throwable) {
        if (KillAura2AgeComparator.C == null) {
            Throwable throwable2;
            ModuleUtils.O = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable Dn(Throwable throwable) {
        if (BufferedImageUtils.$n == null) {
            Throwable throwable2;
            BufferedImageUtils.$n = throwable2 = throwable;
        }
        return throwable;
    }
}
