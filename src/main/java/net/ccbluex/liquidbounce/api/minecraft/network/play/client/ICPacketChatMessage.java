package net.ccbluex.liquidbounce.api.minecraft.network.play.client;

import org.jetbrains.annotations.NotNull;

public interface ICPacketChatMessage {
    @NotNull
    public String getMessage();

    public void setMessage(@NotNull String text);
}
