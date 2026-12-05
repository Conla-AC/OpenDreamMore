package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;

final class INetHandlerPlayClientImpl$playerInfoMap$2 extends FunctionReference
        implements Function1 {
    public static final INetHandlerPlayClientImpl$playerInfoMap$2 INSTANCE = new INetHandlerPlayClientImpl$playerInfoMap$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((NetworkPlayerInfo) value);
    }

    @NotNull
    public final INetworkPlayerInfo invoke(@NotNull NetworkPlayerInfo networkPlayerInfo) {
        Intrinsics.checkParameterIsNotNull(networkPlayerInfo, "");

        return new NetworkPlayerInfoImpl(networkPlayerInfo);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(NetworkPlayerInfoImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/client/network/NetworkPlayerInfo;)Lnet/ccbluex/liquidbounce/api/minecraft/client/network/INetworkPlayerInfo;";
    }

    INetHandlerPlayClientImpl$playerInfoMap$2() {
        super(1);
    }
}
