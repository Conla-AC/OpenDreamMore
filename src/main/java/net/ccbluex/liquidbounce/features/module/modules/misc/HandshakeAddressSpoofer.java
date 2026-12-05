package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.Arrays;
import java.util.Random;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.handshake.client.ICPacketHandshake;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

public final class HandshakeAddressSpoofer extends MinecraftInstance implements Listenable {
    private static final Random and;
    @JvmField public static boolean the;
    public static final HandshakeAddressSpooferCompanion be;

    @EventTarget
    public final void the(@NotNull PacketEvent packetEvent) {
        String text;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isCPacketHandshake(iPacket)) {
            return;
        }
        if (!the) {
            return;
        }
        if (!iPacket.asCPacketHandshake().getRequestedState().isHandshake()) {
            return;
        }
        ICPacketHandshake iCPacketHandshake = iPacket.asCPacketHandshake();
        String text2 = iCPacketHandshake.getIp();

        StringBuilder textBuilder = new StringBuilder().append(text2);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;

        Object[] objectArray2 = new Object[] {this.the(), this.the(), this.the(), this.the()};
        StringBuilder textBuilder2 = textBuilder.append("\u0000");

        String text3 = String.format("%d.%d.%d.%d", Arrays.copyOf(objectArray2, objectArray2.length));
        Intrinsics.checkExpressionValueIsNotNull(text3, "");

        StringBuilder textBuilder3 = textBuilder2.append(text = text3);
        String text4 = StringsKt__StringsJVMKt.replace(MinecraftInstance.mc.getSession().getPlayerId(), "-", "", false);

        iCPacketHandshake.setIp(((Object) textBuilder3.append("\u0000").append(text4)).toString());
    }

    private final String the() {
        return String.valueOf(and.nextInt(256));
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    static {
        be = new HandshakeAddressSpooferCompanion(null);
        and = new Random();
    }
}
