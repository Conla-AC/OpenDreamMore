package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.text.StringUtils;
import org.jetbrains.annotations.NotNull;

public final class SayCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 1) {
            ((Command) this).chatSyntax("say <message...>");
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        String text = StringUtils.the(stringArray, 1);
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        player.sendChatMessage(text);

        ((Command) this).chat("Message was sent to the chat.");
    }

    public SayCommand() {
        super("say", new String[0]);
    }
}
