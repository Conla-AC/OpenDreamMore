package net.ccbluex.liquidbounce.network.custom;

import net.ccbluex.liquidbounce.features.module.modules.misc.HYTJoin4v4;
import net.ccbluex.liquidbounce.features.module.modules.misc.hytjoin.packets.ClientHandshakeSignal;
import net.ccbluex.liquidbounce.features.module.modules.misc.hytjoin.packets.VersionPacket;
import net.minecraft.network.PacketBuffer;

public class JoinVersionPacketHandler implements CustomPayloadHandler {
    @Override
    public void the(PacketBuffer packetBuffer) {}

    @Override
    public void the() {
        if (!ClientHandshakeSignal.be) {
            return;
        }
        HYTJoin4v4 hYTJoin4v4 = HYTJoin4v4.the;
        VersionPacket ground2 = new VersionPacket("3.4.2", hYTJoin4v4.getBasePacket());

        HYTJoin4v4.the.be(ground2);
        ClientHandshakeSignal.be = false;
    }

    @Override
    public int be() {
        return 72;
    }

    @Override
    public void be(PacketBuffer packetBuffer) {}
}
