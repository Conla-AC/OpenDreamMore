package net.ccbluex.liquidbounce.features.command.commands;

import java.util.Comparator;
import java.util.List;
import joptsimple.internal.Strings;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

public final class HelpCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        int intValue;
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        int intValue2 = 1;
        if (stringArray.length > 1) {
            Object value;
            try {
                value = stringArray[1];

                intValue2 = Integer.parseInt((String) value);
            } catch (NumberFormatException numberFormatException) {
                value = numberFormatException;

                ((Command) this).chatSyntaxError();
            }
        }
        if (intValue2 <= 0) {
            ((Command) this).chat("The number you have entered is too low, it must be over 0");
            return;
        }

        double d = (double) LiquidBounce.INSTANCE.getCommandManager().getCommands().size() / 8.0D;
        int intValue3 = intValue = !(d > (double) ((int) d)) ? (int) d : (int) d + 1;
        if (intValue2 > intValue) {
            String text = "The number you have entered is too big, it must be under " + intValue + '.';

            ((Command) this).chat(text);
            return;
        }

        ((Command) this).chat("§c§lHelp");

        ClientUtils.displayChatMessage("§7> Page: §8" + intValue2 + " / " + intValue);

        Iterable commandList = (Iterable) LiquidBounce.INSTANCE.getCommandManager().getCommands();
        Comparator comparator = new CommandNameComparator();
        List list = CollectionsKt___CollectionsKt.sortedWith(commandList, comparator);
        for (int i = 8 * (intValue2 - 1); i < 8 * intValue2 && i < list.size(); ++i) {
            String text2;
            Command command = (Command) list.get(i);

            StringBuilder textBuilder = new StringBuilder();

            char c = LiquidBounce.INSTANCE.getCommandManager().getPrefix();
            StringBuilder textBuilder2 = textBuilder.append("§6> §7");

            String command2 = command.getCommand();
            StringBuilder textBuilder3 = textBuilder2.append(c);

            String[] aliases = command.getAlias();
            StringBuilder textBuilder4 = textBuilder3.append(command2);

            if (aliases.length != 0) {
                text2 = " §7(§8" + Strings.join(command.getAlias(), "§7, §8") + "§7)";
            } else {
                text2 = "";
            }

            ClientUtils.displayChatMessage(((Object) textBuilder4.append(text2)).toString());
        }

        ClientUtils.displayChatMessage("§a------------\n§7> §c" + LiquidBounce.INSTANCE.getCommandManager().getPrefix() + "help §8<§7§lpage§8>");
    }

    public HelpCommand() {
        super("help", new String[0]);
    }
}
