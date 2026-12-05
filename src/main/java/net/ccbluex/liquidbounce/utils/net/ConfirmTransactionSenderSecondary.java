package net.ccbluex.liquidbounce.utils.net;

import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import org.jetbrains.annotations.Nullable;

public final class ConfirmTransactionSenderSecondary implements Consumer {
    public static final ConfirmTransactionSenderSecondary the;

    public void accept(Object value) {
        this.the((CPacketConfirmTransaction) value);
    }

    public final void the(@Nullable CPacketConfirmTransaction cPacketConfirmTransaction) {
        Minecraft minecraft = MinecraftInstance.mc2;
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
        NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
        if (netHandlerPlayClient == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(netHandlerPlayClient, "");
        netHandlerPlayClient.func_147298_b().func_179290_a(cPacketConfirmTransaction);
    }

    ConfirmTransactionSenderSecondary() {}

    static {
        the = new ConfirmTransactionSenderSecondary();
    }
}
