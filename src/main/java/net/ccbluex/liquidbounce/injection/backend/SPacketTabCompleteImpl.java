package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketTabComplete;
import net.minecraft.network.play.server.SPacketTabComplete;
import org.jetbrains.annotations.NotNull;

public final class SPacketTabCompleteImpl<T extends SPacketTabComplete> extends PacketImpl<T>
        implements ISPacketTabComplete {
    @Override
    @NotNull
    public String[] getCompletions() {
        String[] stringArray = ((SPacketTabComplete) this.getWrapped()).func_149630_c();
        Intrinsics.checkExpressionValueIsNotNull(stringArray, "");
        return stringArray;
    }

    public SPacketTabCompleteImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
