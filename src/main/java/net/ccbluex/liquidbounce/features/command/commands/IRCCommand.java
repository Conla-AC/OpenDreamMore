package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.social.MoreIrcClient;
import org.jetbrains.annotations.NotNull;

public final class IRCCommand extends Command {
    private final String toString(String[] stringArray) {
        String text = "";

        int length = stringArray.length;
        int index = 0;
        while (true) {
            if (index >= length) {
                StringsKt__StringsKt.removeSuffix(text, (CharSequence) " ");
                return text;
            }
            String text2 = stringArray[index];

            text = "" + text + text2 + ' ';
            ++index;
        }
    }

    @Override
    public void execute(@NotNull String[] strings) {
        Intrinsics.checkParameterIsNotNull(strings, "");
        if (strings.length < 2) {
            this.chat(".irc <login/leave/text>");
        } else {
            String text = strings[1];

            if (text == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text2 = text.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text2, "");
            text = text2;

            switch (text) {
                case "leave":
                    {
                        if (!MoreIrcClient.running) {
                            this.chat("Not connected to server.");
                        } else {
                            MoreIrcClient.disconnect();
                        }

                        return;
                    }

                case "login":
                    {
                        if (MoreIrcClient.running && MoreIrcClient.running) {
                            this.chat("Connected to server.");
                            return;
                        }

                        MoreIrcClient.connect();
                        return;
                    }
            }

            Collection valueList = ArraysKt___ArraysKt.drop(strings, 1);

            Object[] valueArray = valueList.toArray(new String[0]);
            if (valueArray == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }

            MoreIrcClient.sendChatMessage(this.toString((String[]) valueArray));
        }
    }

    @Override
    @NotNull
    public List tabComplete(@NotNull String[] stringArray) {
        String text;
        Object t;
        List list;
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        Object stringArray2 = stringArray;

        if (((String[]) stringArray2).length == 0) return CollectionsKt__CollectionsKt.emptyList();
        if (stringArray.length != 1) {
            list = CollectionsKt__CollectionsKt.emptyList();
            return list;
        }
        Iterable possibleCommands = CollectionsKt__CollectionsKt.arrayListOf("login", "leave");
        Collection commandNames = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(possibleCommands, 10));
        Iterator commandIterator = possibleCommands.iterator();
        while (true) {
            boolean hasNext;
            if (!(hasNext = commandIterator.hasNext()) && !hasNext) break;
            t = commandIterator.next();
            text = (String) t;

            commandNames.add(text);
        }
        List candidateNames = (List) commandNames;

        Collection filteredNames = new ArrayList();
        Iterator filterIterator = candidateNames.iterator();
        while (true) {
            if (!filterIterator.hasNext()) {
                list = CollectionsKt___CollectionsKt.toList((List) filteredNames);
                return list;
            }
            t = filterIterator.next();
            text = (String) t;

            if (!StringsKt__StringsJVMKt.startsWith(text, stringArray[0], true)) continue;
            filteredNames.add(t);
        }
    }

    public IRCCommand() {
        super("irc", new String[0]);
    }
}
