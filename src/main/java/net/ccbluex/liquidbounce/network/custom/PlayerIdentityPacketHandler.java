package net.ccbluex.liquidbounce.network.custom;

import java.util.UUID;
import net.minecraft.network.PacketBuffer;

public class PlayerIdentityPacketHandler implements CustomPayloadHandler {
    private final int be;
    private final UUID and;

    public PlayerIdentityPacketHandler(int intValue, UUID uUID) {
        this.be = intValue;
        this.and = uUID;
    }

    @Override
    public void the(PacketBuffer packetBuffer) {}

    @Override
    public void the() {}

    @Override
    public int be() {
        return 19;
    }

    @Override
    public void be(PacketBuffer packetBuffer) {
        packetBuffer.writeInt(this.be);

        packetBuffer.func_179252_a(this.and);
    }
}
