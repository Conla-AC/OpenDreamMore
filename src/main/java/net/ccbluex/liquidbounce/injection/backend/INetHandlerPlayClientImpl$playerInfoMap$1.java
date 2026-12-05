package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;

final class INetHandlerPlayClientImpl$playerInfoMap$1 extends FunctionReference
        implements Function1 {
    public static final INetHandlerPlayClientImpl$playerInfoMap$1 INSTANCE = new INetHandlerPlayClientImpl$playerInfoMap$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((INetworkPlayerInfo) value);
    }

    @NotNull
    public final NetworkPlayerInfo invoke(@NotNull INetworkPlayerInfo iNetworkPlayerInfo) {
        Intrinsics.checkParameterIsNotNull(iNetworkPlayerInfo, "");

        return ((NetworkPlayerInfoImpl) iNetworkPlayerInfo).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(NetworkPlayerInfoImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/client/network/INetworkPlayerInfo;)Lnet/minecraft/client/network/NetworkPlayerInfo;";
    }

    INetHandlerPlayClientImpl$playerInfoMap$1() {
        super(1);
    }
}
