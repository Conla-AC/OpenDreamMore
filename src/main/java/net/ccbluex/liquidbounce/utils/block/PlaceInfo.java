package net.ccbluex.liquidbounce.utils.block;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlaceInfo {
    @NotNull private final WBlockPos blockPos;
    @NotNull private final IEnumFacing enumFacing;
    @NotNull private WVec3 vec3;
    public static final PlaceInfoCompanion the;

    @NotNull
    public final WBlockPos getBlockPos() {
        return this.blockPos;
    }

    @NotNull
    public final IEnumFacing getEnumFacing() {
        return this.enumFacing;
    }

    @NotNull
    public final WVec3 getVec3() {
        return this.vec3;
    }

    public final void setVec3(@NotNull WVec3 wVec3) {
        Intrinsics.checkParameterIsNotNull(wVec3, "");

        this.vec3 = wVec3;
    }

    public PlaceInfo(
            @NotNull WBlockPos wBlockPos, @NotNull IEnumFacing iEnumFacing, @NotNull WVec3 wVec3) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        Intrinsics.checkParameterIsNotNull(iEnumFacing, "");
        Intrinsics.checkParameterIsNotNull(wVec3, "");
        this.blockPos = wBlockPos;
        this.enumFacing = iEnumFacing;
        this.vec3 = wVec3;
    }

    private static WVec3 defaultPlaceInfoVector(WBlockPos pos, WVec3 vector, int mask) {
        if ((mask & 4) != 0) {
            return new WVec3((double)((WVec3i) pos).getX() + 0.5D, (double)((WVec3i) pos).getY() + 0.5D, (double)((WVec3i) pos).getZ() + 0.5D);
        }
        return vector;
    }

    public PlaceInfo(
            WBlockPos wBlockPos,
            IEnumFacing iEnumFacing,
            WVec3 wVec3,
            int mask,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(wBlockPos, iEnumFacing, defaultPlaceInfoVector(wBlockPos, wVec3, mask));
    }

    static {
        the = new PlaceInfoCompanion(null);
    }

    @JvmStatic
    @Nullable
    public static final PlaceInfo the(@NotNull WBlockPos wBlockPos) {
        return the.the(wBlockPos);
    }
}
