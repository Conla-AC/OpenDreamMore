package net.ccbluex.liquidbounce.api.minecraft.network.play.client;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;

public interface ICPacketClientStatus extends IPacket {
    public enum WEnumState {
        PERFORM_RESPAWN,
        REQUEST_STATS,
        OPEN_INVENTORY_ACHIEVEMENT
    }
}
