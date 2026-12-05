package net.ccbluex.liquidbounce.features.network;

import io.netty.buffer.Unpooled;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCustomPayload;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;

public class CustomPayloadBrandListener extends MinecraftInstance implements Listenable {
    public static boolean the;
    public static boolean be;
    public static boolean and;
    public static boolean of;

    @EventTarget
    public void the(PacketEvent packetEvent) {

        IPacket iPacket;

        iPacket = packetEvent.getPacket();
        if (!the) {
            return;
        }
        if (MinecraftInstance.mc.isIntegratedServerRunning()) {
            return;
        }
        if (and) {
            Class<?> type = iPacket.getClass();
            if (type.getName().equals("net.minecraftforge.fml.common.network.internal.FMLProxyPacket")) {
                ((CancellableEvent) packetEvent).be();
            }
        }

        if (!of) {
            return;
        }
        if (!MinecraftInstance.classProvider.isCPacketCustomPayload(iPacket)) {
            return;
        }
        ICPacketCustomPayload iCPacketCustomPayload = iPacket.asCPacketCustomPayload();

        if (!iCPacketCustomPayload.getChannelName().startsWith("MC|")) {
            ((CancellableEvent) packetEvent).be();
            return;
        }

        if (!iCPacketCustomPayload.getChannelName().equalsIgnoreCase("MC|Brand")) {
            return;
        }
        iCPacketCustomPayload.setData(MinecraftInstance.classProvider.createPacketBuffer(Unpooled.buffer()).writeString("vanilla"));
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    static {
        the = true;
        be = true;
        and = true;
        of = true;
    }
}
