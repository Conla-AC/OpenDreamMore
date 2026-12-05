package net.ccbluex.liquidbounce.utils.collision;

import java.lang.ref.SoftReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.utils.RingBuffer;
import net.ccbluex.liquidbounce.utils.geometry.PositionRotationLocation;
import org.jetbrains.annotations.NotNull;

public final class EntityCollisionHistoryCompanion {
    @NotNull
    public final IAxisAlignedBB the(
            int intValue, int intValue2, @NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");
        if (EntityCollisionHistory.the().isEmpty()) return iAxisAlignedBB;
        SoftReference<?> softReference = (SoftReference<?>) EntityCollisionHistory.the().get(intValue);
        if (softReference != null) {
            RingBuffer<?> ringBuffer = (RingBuffer<?>) softReference.get();
            if (ringBuffer != null) {
                IAxisAlignedBB cached = (IAxisAlignedBB) ringBuffer.get(ringBuffer.the() - intValue2 - 1);
                if (cached != null) return cached;
            }
        }
        return iAxisAlignedBB;
    }

    @NotNull
    public final PositionRotationLocation the(
            int intValue, @NotNull PositionRotationLocation less2) {
        Intrinsics.checkParameterIsNotNull(less2, "");

        int intValue2 = EntityCollisionHistory.be().the() - intValue - 1;

        PositionRotationLocation less3 = (PositionRotationLocation) EntityCollisionHistory.be().get(intValue2);
        if (less3 != null) {
            return less3;
        }
        less3 = less2;
        return less3;
    }

    private EntityCollisionHistoryCompanion() {}

    public EntityCollisionHistoryCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
