package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketChat;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.util.text.ChatType;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

public final class SPacketChatImpl<T extends SPacketChat> extends PacketImpl<T>
        implements ISPacketChat {
    @Override
    @NotNull
    public ITextComponent getChatComponent() {
        ITextComponent iTextComponent = ((SPacketChat) this.getWrapped()).func_148915_c();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");
        return iTextComponent;
    }

    @Override
    @NotNull
    public ChatType getType() {
        ChatType chatType = ((SPacketChat) this.getWrapped()).func_192590_c();
        Intrinsics.checkExpressionValueIsNotNull((Object) chatType, "");
        return chatType;
    }

    @Override
    @NotNull
    public ITextComponent getGetChat() {
        ITextComponent iTextComponent = ((SPacketChat) this.getWrapped()).func_148915_c();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");
        return iTextComponent;
    }

    public SPacketChatImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
