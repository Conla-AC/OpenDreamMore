package net.ccbluex.liquidbounce.api.minecraft.network.play.client;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.network.IPacketBuffer;
import org.jetbrains.annotations.NotNull;

public interface ICPacketCustomPayload extends IPacket {
    @NotNull
    public IPacketBuffer getData();

    public void setData(@NotNull IPacketBuffer packetBuffer);

    @NotNull
    public String getChannelName();
}
