package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "AtAllProvider",
        description =
                "Automatically mentions everyone on the server when using '@a' in your message.",
        category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class AtAllProvider extends Module {
    private final IntegerValue the;
    private final IntegerValue be;
    private final BoolValue retryValue;
    private final LinkedBlockingQueue<String> sendQueue;
    private final List<String> retryQueue;
    private final Stopwatch in;
    private long delay;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void onDisable() {
        LinkedBlockingQueue<String> linkedBlockingQueue = this.sendQueue;

        synchronized (linkedBlockingQueue) {
            try {
                this.sendQueue.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }

        List<String> list = this.retryQueue;

        synchronized (list) {
            try {
                this.retryQueue.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable throwable) {
                Throwable throwable3 = throwable;
                throw Throwables.rethrow(throwable3);
            }
        }
        super.onDisable();
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        if (!this.in.the(this.delay)) return;
        try {
            final LinkedBlockingQueue<String> queue = this.sendQueue;
            synchronized (queue) {
                if (this.sendQueue.isEmpty()) {
                    if (!this.retryValue.get() || this.retryQueue.isEmpty()) return;
                    this.sendQueue.addAll(this.retryQueue);
                }
                final IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                if (player == null) Intrinsics.throwNpe();
                final String nextMessage = this.sendQueue.take();
                Intrinsics.checkExpressionValueIsNotNull(nextMessage, "");
                player.sendChatMessage(nextMessage);
                this.in.the();
                this.delay = DualClockTimer.the(((Number) this.the.get()).intValue(), ((Number) this.be.get()).intValue());
                final Unit unit = Unit.INSTANCE;
            }
        } catch (InterruptedException interrupted) {
            interrupted.printStackTrace();
        }
    }

    @EventTarget
    public final void onPacket(@NotNull final PacketEvent value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        if (!MinecraftInstance.classProvider.isCPacketChatMessage(value.getPacket())) return;
        final String message = value.getPacket().asCPacketChatMessage().getMessage();
        if (!StringsKt__StringsKt.contains(message, "@a", false)) return;
        final LinkedBlockingQueue<String> queue = this.sendQueue;
        synchronized (queue) {
            for (INetworkPlayerInfo info :
                    MinecraftInstance.mc.getNetHandler().getPlayerInfoMap()) {
                final String name = info.getGameProfile().getName();
                final IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                if (player == null) Intrinsics.throwNpe();
                if (!Intrinsics.areEqual(name, player.getName())) {
                    final LinkedBlockingQueue<String> destination = this.sendQueue;
                    Intrinsics.checkExpressionValueIsNotNull(name, "");
                    destination.add(StringsKt__StringsJVMKt.replace(message, "@a", name, false));
                }
            }
            if (this.retryValue.get()) {
                final List<String> retry = this.retryQueue;
                synchronized (retry) {
                    this.retryQueue.clear();
                    final List<String> destination = this.retryQueue;
                    final String[] queued = this.sendQueue.toArray(new String[0]);
                    if (queued == null)
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    destination.addAll(CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(queued, queued.length)));
                }
            }
            final Unit unit = Unit.INSTANCE;
        }
        value.be();
    }

    public AtAllProvider() {
        this.the = new AtAllProvider$MinDelayValue(this, "MinDelay", 500, 0, 20000);
        this.be = new AtAllProvider$MaxDelayValue(this, "MaxDelay", 1000, 0, 20000);
        this.retryValue = new BoolValue("Retry", false);
        this.sendQueue = new LinkedBlockingQueue();
        this.retryQueue = new ArrayList();
        this.in = new Stopwatch();

        Number number = (Number) ((Value) this.the).get();

        Number number2 = (Number) ((Value) this.be).get();
        this.delay = DualClockTimer.the(number.intValue(), number2.intValue());
    }

    public static final IntegerValue the(AtAllProvider atAllProvider) {
        return atAllProvider.be;
    }

    public static final IntegerValue be(AtAllProvider atAllProvider) {
        return atAllProvider.the;
    }
}
