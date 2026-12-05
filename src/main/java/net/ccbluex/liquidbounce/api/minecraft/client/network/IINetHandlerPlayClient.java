package net.ccbluex.liquidbounce.api.minecraft.client.network;

import java.util.Collection;
import java.util.UUID;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IINetHandlerPlayClient {
    @NotNull
    public INetworkManager getNetworkManager();

    @NotNull
    public Collection<INetworkPlayerInfo> getPlayerInfoMap();

    @Nullable
    public INetworkPlayerInfo getPlayerInfo(@NotNull UUID uuid);

    public void addToSendQueue(@NotNull IPacket packet);
}
