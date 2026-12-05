package net.ccbluex.liquidbounce.script.api.global;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

public final class Chat {
    public static final Chat INSTANCE;

    @JvmStatic
    public static final void print(@NotNull String message) {
        Intrinsics.checkParameterIsNotNull(message, "");
        ClientUtils.displayChatMessage(message);
    }

    private Chat() {}

    static {
        Chat chat;
        INSTANCE = chat = new Chat();
    }
}
