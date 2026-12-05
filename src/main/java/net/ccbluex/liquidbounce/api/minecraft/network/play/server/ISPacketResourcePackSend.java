package net.ccbluex.liquidbounce.api.minecraft.network.play.server;

import org.jetbrains.annotations.NotNull;

public interface ISPacketResourcePackSend {
    @NotNull
    public String getUrl();

    @NotNull
    public String getHash();
}
