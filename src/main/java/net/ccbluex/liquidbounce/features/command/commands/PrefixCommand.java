package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import org.jetbrains.annotations.NotNull;

public final class PrefixCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 1) {
            ((Command) this).chatSyntax("prefix <character>");
            return;
        }
        String text = stringArray[1];
        if (text.length() > 1) {
            ((Command) this).chat("§cPrefix can only be one character long!");
            return;
        }
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        char c = StringsKt___StringsKt.single(text);

        he2.getCommandManager().setPrefix(c);
        LiquidBounce he3 = LiquidBounce.INSTANCE;

        FileConfigBase million2 = LiquidBounce.INSTANCE.to().in;

        he3.to().be(million2);

        String text2 = "Successfully changed command prefix to '§8" + text + "§3'";

        ((Command) this).chat(text2);
    }

    public PrefixCommand() {
        super("prefix", new String[0]);
    }
}
