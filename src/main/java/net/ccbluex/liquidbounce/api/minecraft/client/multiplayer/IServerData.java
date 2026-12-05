package net.ccbluex.liquidbounce.api.minecraft.client.multiplayer;

import org.jetbrains.annotations.NotNull;

public interface IServerData {
    public long getPingToServer();

    public int getVersion();

    @NotNull
    public String getGameVersion();

    @NotNull
    public String getServerMOTD();

    @NotNull
    public String getPopulationInfo();

    @NotNull
    public String getServerName();

    @NotNull
    public String getServerIP();
}
