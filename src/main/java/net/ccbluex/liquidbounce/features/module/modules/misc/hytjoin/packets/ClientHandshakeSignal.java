package net.ccbluex.liquidbounce.features.module.modules.misc.hytjoin.packets;

import net.ccbluex.liquidbounce.network.custom.CustomPayloadHandler;
import net.minecraft.network.PacketBuffer;

public class ClientHandshakeSignal implements CustomPayloadHandler {
    public static boolean be;

    @Override
    public void the(PacketBuffer packetBuffer) {}

    @Override
    public void the() {
        be = true;
    }

    @Override
    public int be() {
        return 731;
    }

    @Override
    public void be(PacketBuffer packetBuffer) {}

    static {
        be = false;
    }
}
