package net.ccbluex.liquidbounce.api.minecraft.network.handshake.client;

import net.ccbluex.liquidbounce.api.minecraft.network.IEnumConnectionState;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import org.jetbrains.annotations.NotNull;

public interface ICPacketHandshake extends IPacket {
    public int getPort();

    @NotNull
    public String getIp();

    public void setIp(@NotNull String text);

    @NotNull
    public IEnumConnectionState getRequestedState();
}
