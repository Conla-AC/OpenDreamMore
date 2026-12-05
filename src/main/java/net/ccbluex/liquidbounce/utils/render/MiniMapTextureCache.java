package net.ccbluex.liquidbounce.utils.render;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.world.IChunk;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MiniMapTextureCache extends MinecraftInstance {
    private static final HashMap<MiniMapChunkLocation, MiniMapRegister$MiniMapTexture> be;
    private static final HashSet<IChunk> and;
    private static final HashSet<MiniMapChunkLocation> of;
    private static final AtomicBoolean a;
    public static final MiniMapTextureCache the;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void the(@NotNull IChunk iChunk) {
        Intrinsics.checkParameterIsNotNull(iChunk, "");
        HashSet<IChunk> hashSet = and;

        synchronized (hashSet) {
            try {
                and.add(iChunk);
                return;
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }
    }

    @Nullable
    public final MiniMapRegister$MiniMapTexture the(int intValue, int intValue2) {
        return (MiniMapRegister$MiniMapTexture) be.get(new MiniMapChunkLocation(intValue, intValue2));
    }

    public final void the() {
        synchronized (and) {
            if (a.get()) {
                synchronized (of) {
                    of.clear();
                    Unit clearedRemovals = Unit.INSTANCE;
                }
                and.clear();
                for (Map.Entry<MiniMapChunkLocation, MiniMapRegister$MiniMapTexture> entry :
                        be.entrySet()) {
                    entry.getValue().and();
                }
                be.clear();
                a.set(false);
            } else {
                synchronized (of) {
                    for (MiniMapChunkLocation key : of) {
                        MiniMapRegister$MiniMapTexture texture = be.remove(key);
                        if (texture != null) {
                            texture.and();
                        }
                    }
                    of.clear();
                    Unit removedTextures = Unit.INSTANCE;
                }
            }
            for (IChunk chunk : and) {
                be.computeIfAbsent(new MiniMapChunkLocation(chunk.getX(), chunk.getZ()), MiniMapTextureFactory.the).updateChunkData(chunk);
            }
            and.clear();
            Unit completed = Unit.INSTANCE;
        }
    }

    public final int be() {
        return be.size();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void be(int intValue, int intValue2) {
        HashSet<MiniMapChunkLocation> hashSet = of;

        synchronized (hashSet) {
            try {
                of.add(new MiniMapChunkLocation(intValue, intValue2));
                return;
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }
    }

    public final void and() {
        a.set(true);
    }

    private MiniMapTextureCache() {}

    static {
        MiniMapTextureCache clear2 = new MiniMapTextureCache();
        the = clear2;
        be = new HashMap();
        and = new HashSet(256);
        of = new HashSet(256);
        a = new AtomicBoolean(false);
    }
}
