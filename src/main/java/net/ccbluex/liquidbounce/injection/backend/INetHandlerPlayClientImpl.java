package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.network.NetworkManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class INetHandlerPlayClientImpl implements IINetHandlerPlayClient {
    @NotNull private final NetHandlerPlayClient wrapped;

    @Override
    @NotNull
    public INetworkManager getNetworkManager() {
        NetworkManager networkManager = this.wrapped.func_147298_b();
        Intrinsics.checkExpressionValueIsNotNull(networkManager, "");

        return new NetworkManagerImpl(networkManager);
    }

    @Override
    @NotNull
    public Collection<INetworkPlayerInfo> getPlayerInfoMap() {
        return new WrappedCollection(this.wrapped.func_175106_d(), INetHandlerPlayClientImpl$playerInfoMap$1.INSTANCE, INetHandlerPlayClientImpl$playerInfoMap$2.INSTANCE);
    }

    @Override
    @Nullable
    public INetworkPlayerInfo getPlayerInfo(@NotNull UUID uuid) {
        INetworkPlayerInfo iNetworkPlayerInfo;
        Intrinsics.checkParameterIsNotNull(uuid, "");
        NetworkPlayerInfo networkPlayerInfo = this.wrapped.func_175102_a(uuid);
        if (networkPlayerInfo != null) {
            iNetworkPlayerInfo = new NetworkPlayerInfoImpl(networkPlayerInfo);
        } else {
            iNetworkPlayerInfo = null;
        }
        return iNetworkPlayerInfo;
    }

    @Override
    public void addToSendQueue(@NotNull IPacket packet) {
        Intrinsics.checkParameterIsNotNull(packet, "");

        this.wrapped.func_147297_a(((PacketImpl) packet).getWrapped());
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof INetHandlerPlayClientImpl && Intrinsics.areEqual(((INetHandlerPlayClientImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final NetHandlerPlayClient getWrapped() {
        return this.wrapped;
    }

    public INetHandlerPlayClientImpl(@NotNull NetHandlerPlayClient wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
