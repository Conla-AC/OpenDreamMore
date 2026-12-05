package net.ccbluex.liquidbounce.utils;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayServer;
import org.jetbrains.annotations.NotNull;

public final class PacketUtils extends MinecraftInstance {
    private static final ArrayList<Packet<INetHandlerPlayServer>> be;
    public static final PacketUtils the;

    @JvmStatic
    public static final boolean the(@NotNull Packet packet) {
        Intrinsics.checkParameterIsNotNull(packet, "");
        if (!CollectionsKt___CollectionsKt.contains((Iterable) be, packet)) {
            return false;
        }
        Collection collection = be;

        if (collection == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
        }
        TypeIntrinsics.asMutableCollection(collection).remove(packet);
        return true;
    }

    @JvmStatic
    public static final void be(@NotNull Packet packet) {
        Intrinsics.checkParameterIsNotNull(packet, "");
        be.add(packet);
        Minecraft minecraft = MinecraftInstance.mc2;
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
        NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
        if (netHandlerPlayClient == null) {
            Intrinsics.throwNpe();
        }
        netHandlerPlayClient.func_147297_a(packet);
    }

    @JvmStatic
    @NotNull
    public static final PacketOrigin and(@NotNull Packet packet) {
        Intrinsics.checkParameterIsNotNull(packet, "");
        Class<?> type = packet.getClass();
        String simpleName = type.getSimpleName();

        Intrinsics.checkExpressionValueIsNotNull(simpleName, "");
        if (!StringsKt__StringsJVMKt.startsWith(simpleName, "C", true)) {
            if (StringsKt__StringsJVMKt.startsWith(simpleName, "S", true))
                return PacketOrigin.SERVERSIDE;
            return PacketOrigin.UNKNOWN;
        }
        return PacketOrigin.CLIENTSIDE;
    }

    private PacketUtils() {}

    static {
        PacketUtils view2 = new PacketUtils();
        the = view2;
        be = new ArrayList();
    }
}
