package net.ccbluex.liquidbounce.utils.block;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ImageCompanion;
import net.ccbluex.liquidbounce.utils.render.BufferedImageUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlaceInfoCompanion {
    @JvmStatic
    @Nullable
    public final PlaceInfo the(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");

        if (BlockUtils.a(wBlockPos.add(0, -1, 0))) {
            return new PlaceInfo(wBlockPos.add(0, -1, 0), WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.UP), null, 4, null);
        }

        if (BlockUtils.a(wBlockPos.add(0, 0, 1))) {
            return new PlaceInfo(wBlockPos.add(0, 0, 1), WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.NORTH), null, 4, null);
        }

        if (BlockUtils.a(wBlockPos.add(-1, 0, 0))) {
            return new PlaceInfo(wBlockPos.add(-1, 0, 0), WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.EAST), null, 4, null);
        }

        if (BlockUtils.a(wBlockPos.add(0, 0, -1))) {
            return new PlaceInfo(wBlockPos.add(0, 0, -1), WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.SOUTH), null, 4, null);
        }

        if (!BlockUtils.a(wBlockPos.add(1, 0, 0))) return null;

        return new PlaceInfo(wBlockPos.add(1, 0, 0), WrapperImpl.INSTANCE.getClassProvider().getEnumFacing(EnumFacingType.WEST), null, 4, null);
    }

    private PlaceInfoCompanion() {}

    public PlaceInfoCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static Throwable Vn(Throwable throwable) {
        if (ImageCompanion.Tn != null) {
            Throwable throwable2;
            BufferedImageUtils.Gn = throwable2 = throwable;
        }
        return throwable;
    }
}
