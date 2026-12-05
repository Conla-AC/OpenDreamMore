package net.ccbluex.liquidbounce.features.module.modules.misc.info;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.network.play.server.SPacketTitle;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Recorder implements Listenable {
    @Nullable private static IEntityLivingBase syncEntity;
    private static int and;
    private static int of;
    private static int a;
    private static int in;
    private static long startTime;
    public static final Recorder the;

    @Nullable
    public final IEntityLivingBase getSyncEntity() {
        return syncEntity;
    }

    public final void setSyncEntity(@Nullable IEntityLivingBase iEntityLivingBase) {
        syncEntity = iEntityLivingBase;
    }

    public final int be() {
        return and;
    }

    public final void the(int intValue) {
        and = intValue;
    }

    public final int and() {
        return of;
    }

    public final void be(int intValue) {
        of = intValue;
    }

    public final int of() {
        return a;
    }

    public final void and(int intValue) {
        a = intValue;
    }

    public final int a() {
        return in;
    }

    public final void of(int intValue) {
        in = intValue;
    }

    public final long getStartTime() {
        return startTime;
    }

    public final void setStartTime(long l) {
        startTime = l;
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "");

        syncEntity = (IEntityLivingBase) attackEvent.getTargetEntity();
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityLivingBase entity = syncEntity;
        if (entity == null) {
            Intrinsics.throwNpe();
        }
        if (!entity.isDead()) {
            return;
        }
        ++and;
        syncEntity = null;
    }

    @EventTarget
    private final void onPacket(PacketEvent packetEvent) {
        String text;

        int intValue;
        String text2;

        if (packetEvent.getPacket() instanceof C00Handshake) {
            startTime = System.currentTimeMillis();
        }
        IPacket iPacket = packetEvent.getPacket();
        if (iPacket == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketChat");
        }
        ITextComponent iTextComponent = ((SPacketChat) ((Object) iPacket)).func_148915_c();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");
        text = iTextComponent.func_150260_c();
        IPacket iPacket2 = packetEvent.getPacket();
        if (iPacket2 instanceof SPacketTitle) {
            ITextComponent iTextComponent2 = ((SPacketTitle) ((Object) iPacket2)).func_179805_b();
            if (iTextComponent2 == null) {
                return;
            }
            String text3 = text2 = iTextComponent2.func_150254_d();
            Intrinsics.checkExpressionValueIsNotNull(text3, "");
            if (!(!(StringsKt__StringsJVMKt.startsWith(text3, "§6§l", false)
                                    && StringsKt__StringsJVMKt.endsWith(text2, "§r", false)
                            || StringsKt__StringsJVMKt.startsWith(text2, "§c§lYOU", false)
                                    && StringsKt__StringsJVMKt.endsWith(text2, "§r", false)
                            || StringsKt__StringsJVMKt.startsWith(text2, "§c§lGame", false)
                                    && StringsKt__StringsJVMKt.endsWith(text2, "§r", false))
                    && !(StringsKt__StringsJVMKt.startsWith(text2, "§c§lWITH", false)
                            && StringsKt__StringsJVMKt.endsWith(text2, "§r", false))
                    && (!StringsKt__StringsJVMKt.startsWith(text2, "§c§lYARR", false)
                            || !StringsKt__StringsJVMKt.endsWith(text2, "§r", false)))) {

                intValue = of;
                of = intValue + 1;
            }

            if (StringsKt__StringsJVMKt.startsWith(text2, "§6§l", false)
                    && StringsKt__StringsJVMKt.endsWith(text2, "§r", false)) {
                intValue = a;
                a = intValue + 1;
            }
        }
        String text4 = text;
        Intrinsics.checkExpressionValueIsNotNull(text4, "");
        if (!StringsKt__StringsKt.contains((CharSequence) text4, "Reason", false)) {
            return;
        }
        int intValue2 = in;
        in = intValue2 + 1;
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    private Recorder() {}

    static {
        Recorder recorder = new Recorder();
        the = recorder;
        startTime = System.currentTimeMillis();
    }
}
