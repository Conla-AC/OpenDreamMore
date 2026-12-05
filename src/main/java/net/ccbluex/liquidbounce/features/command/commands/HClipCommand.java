package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

public final class HClipCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 1) {
            ((Command) this).chatSyntax("hclip <value>");
            return;
        }
        try {
            MovementUtils.forward(Double.parseDouble(stringArray[1]));

            ((Command) this).chat("You were teleported.");
            return;
        } catch (NumberFormatException numberFormatException) {
            NumberFormatException numberFormatException2 = numberFormatException;
        }

        ((Command) this).chatSyntaxError();
    }

    public HClipCommand() {
        super("hclip", new String[0]);
    }
}
