package net.ccbluex.liquidbounce.api.minecraft.util;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WBlockPos extends WVec3i {
    @NotNull private static final WBlockPos ORIGIN;
    public static final Companion Companion;

    @NotNull
    public final WBlockPos add(int x, int y, int z) {
        return x == 0 && y == 0 && z == 0 ? this : new WBlockPos(this.getX() + x, this.getY() + y, this.getZ() + z);
    }

    @JvmOverloads
    @NotNull
    public final WBlockPos offset(@NotNull IEnumFacing side2, int intValue) {
        Intrinsics.checkParameterIsNotNull(side2, "");
        return intValue == 0
                ? this
                : new WBlockPos(
                        this.getX() + side2.getDirectionVec().getX() * intValue,
                        this.getY() + side2.getDirectionVec().getY() * intValue,
                        this.getZ() + side2.getDirectionVec().getZ() * intValue);
    }

    public static WBlockPos offset$default(
            WBlockPos wBlockPos,
            IEnumFacing iEnumFacing,
            int intValue,
            int intValue2,
            Object value) {
        if ((intValue2 & 2) != 0) {
            intValue = 1;
        }
        return wBlockPos.offset(iEnumFacing, intValue);
    }

    @JvmOverloads
    @NotNull
    public final WBlockPos offset(@NotNull IEnumFacing side2) {
        return WBlockPos.offset$default(this, side2, 0, 2, null);
    }

    @NotNull
    public final WBlockPos up() {
        return this.up(1);
    }

    @NotNull
    public final WBlockPos up(int intValue) {
        return this.offset(WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.UP), intValue);
    }

    @NotNull
    public final WBlockPos down() {
        return this.down(1);
    }

    @NotNull
    public final WBlockPos down(int intValue) {
        return this.offset(WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.DOWN), intValue);
    }

    @NotNull
    public final WBlockPos west() {
        return this.west(1);
    }

    @NotNull
    public final WBlockPos west(int intValue) {
        return this.offset(WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.WEST), intValue);
    }

    @NotNull
    public final WBlockPos east() {
        return this.east(1);
    }

    @NotNull
    public final WBlockPos east(int intValue) {
        return this.offset(WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.EAST), intValue);
    }

    @NotNull
    public final WBlockPos north() {
        return this.north(1);
    }

    @NotNull
    public final WBlockPos north(int intValue) {
        return this.offset(WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.NORTH), intValue);
    }

    @NotNull
    public final WBlockPos south() {
        return this.south(1);
    }

    @NotNull
    public final WBlockPos south(int intValue) {
        return this.offset(WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.SOUTH), intValue);
    }

    @Nullable
    public final IBlock getBlock() {
        return BlockUtils.getBlock(this);
    }

    public WBlockPos(int x, int y, int z) {
        super(x, y, z);
    }

    public WBlockPos(double x, double y, double z) {
        this((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z));
    }

    private static IEntity requireEntity(IEntity source2) {
        Intrinsics.checkParameterIsNotNull(source2, "");
        return source2;
    }

    public WBlockPos(@NotNull IEntity source2) {
        this(requireEntity(source2).getPosX(), source2.getPosY(), source2.getPosZ());
    }

    static {
        Companion = new Companion(null);
        ORIGIN = new WBlockPos(0, 0, 0);
    }

    public static final WBlockPos access$getORIGIN$cp() {
        return ORIGIN;
    }

    public static final class Companion {
        @NotNull
        public final WBlockPos getORIGIN() {
            return WBlockPos.access$getORIGIN$cp();
        }

        private Companion() {}

        public Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
