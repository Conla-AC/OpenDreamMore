package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EnumFacingImpl implements IEnumFacing {
    @NotNull private final EnumFacing wrapped;

    @Override
    public boolean isNorth() {
        return this.wrapped == EnumFacing.NORTH;
    }

    @Override
    public boolean isSouth() {
        return this.wrapped == EnumFacing.SOUTH;
    }

    @Override
    public boolean isEast() {
        return this.wrapped == EnumFacing.EAST;
    }

    @Override
    public boolean isWest() {
        return this.wrapped == EnumFacing.WEST;
    }

    @Override
    public boolean isUp() {
        return this.wrapped == EnumFacing.UP;
    }

    @Override
    public boolean isDown() {
        return this.wrapped == EnumFacing.DOWN;
    }

    @Override
    @NotNull
    public IEnumFacing getOpposite() {
        EnumFacing enumFacing = this.wrapped.func_176734_d();
        Intrinsics.checkExpressionValueIsNotNull(enumFacing, "");

        return new EnumFacingImpl(enumFacing);
    }

    @Override
    @NotNull
    public WVec3i getDirectionVec() {
        Vec3i vec3i = this.wrapped.func_176730_m();
        Intrinsics.checkExpressionValueIsNotNull(vec3i, "");

        return new WVec3i(vec3i.func_177958_n(), vec3i.func_177956_o(), vec3i.func_177952_p());
    }

    @Override
    public int getAxisOrdinal() {
        return this.wrapped.func_176740_k().ordinal();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof EnumFacingImpl && ((EnumFacingImpl) other).wrapped == this.wrapped;
    }

    @NotNull
    public final EnumFacing getWrapped() {
        return this.wrapped;
    }

    public EnumFacingImpl(@NotNull EnumFacing wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
