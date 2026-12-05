package net.ccbluex.liquidbounce.api.minecraft.network.play.server;

import org.jetbrains.annotations.NotNull;

public interface ISPacketTabComplete {
    @NotNull
    public String[] getCompletions();
}
