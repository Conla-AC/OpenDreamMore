package net.ccbluex.liquidbounce.features.module.modules.misc.hytjoin.packets;

import net.ccbluex.liquidbounce.network.custom.CustomPayloadHandler;
import net.minecraft.network.PacketBuffer;

public class VersionPacket implements CustomPayloadHandler {
    private final String be;
    private final int and;
    private final String of;

    @Override
    public void the(PacketBuffer packetBuffer) {}

    @Override
    public int be() {
        return 16;
    }

    public VersionPacket(String text, String text2) {
        this.and = 16;
        this.be = text;
        this.of = text2;
    }

    @Override
    public void be(PacketBuffer packetBuffer) {
        packetBuffer.func_180714_a(this.be);

        packetBuffer.func_180714_a(this.of);
    }

    @Override
    public void the() {}
}
