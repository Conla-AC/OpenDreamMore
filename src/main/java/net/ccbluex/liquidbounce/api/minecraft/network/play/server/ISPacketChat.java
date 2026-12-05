package net.ccbluex.liquidbounce.api.minecraft.network.play.server;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.minecraft.util.text.ChatType;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

public interface ISPacketChat extends IPacket {
    @NotNull
    public ITextComponent getChatComponent();

    @NotNull
    public ChatType getType();

    @NotNull
    public ITextComponent getGetChat();
}
