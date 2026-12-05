package net.ccbluex.liquidbounce.injection.backend;

import io.netty.util.concurrent.GenericFutureListener;
import javax.crypto.SecretKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NetworkManagerImpl implements INetworkManager {
    @NotNull private final NetworkManager wrapped;

    @Override
    public void sendPacket(@NotNull IPacket packet) {
        Intrinsics.checkParameterIsNotNull(packet, "");

        this.wrapped.func_179290_a(((PacketImpl) packet).getWrapped());
    }

    @Override
    public void sendPacket(@NotNull IPacket iPacket, @NotNull Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(iPacket, "");
        Intrinsics.checkParameterIsNotNull(function0, "");

        NetworkManager networkManager = this.wrapped;

        Object t = ((PacketImpl) iPacket).getWrapped();
        networkManager.func_179288_a((Packet<?>) t, new NetworkManagerImpl$sendPacket$1(function0), new GenericFutureListener[0]);
    }

    @Override
    public void enableEncryption(@NotNull SecretKey secretKey) {
        Intrinsics.checkParameterIsNotNull(secretKey, "");
        this.wrapped.func_150727_a(secretKey);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof NetworkManagerImpl && Intrinsics.areEqual(((NetworkManagerImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final NetworkManager getWrapped() {
        return this.wrapped;
    }

    public NetworkManagerImpl(@NotNull NetworkManager wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
