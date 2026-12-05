package net.ccbluex.liquidbounce.utils.collision;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RingBuffer;
import net.ccbluex.liquidbounce.utils.geometry.PositionRotationLocation;
import org.jetbrains.annotations.NotNull;

public final class EntityCollisionHistory extends MinecraftInstance implements Listenable {
    private static final int be;
    private static final double and;
    private static final HashMap<Integer, SoftReference<RingBuffer<IAxisAlignedBB>>> of;
    private static final RingBuffer<PositionRotationLocation> a;
    public static final EntityCollisionHistoryCompanion the;

    @EventTarget
    public final void the(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    static {
        and = 64.0D;
        be = 50;
        the = new EntityCollisionHistoryCompanion(null);
        of = new HashMap(50);
        a = new RingBuffer(50);
    }

    public static final HashMap the() {
        return of;
    }

    public static final RingBuffer be() {
        return a;
    }
}
