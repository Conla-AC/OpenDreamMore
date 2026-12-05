package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import org.jetbrains.annotations.NotNull;

public final class TargetCommand extends Command {
    @Override
    public void execute(@NotNull String[] strings) {
        Intrinsics.checkParameterIsNotNull(strings, "");

        if (strings.length > 1) {
            byte byteValue = (byte)(StringsKt__StringsJVMKt.equals(strings[1], "players", true) ? 1 : 0);
            if (byteValue == 0) {
                byteValue = (byte)(StringsKt__StringsJVMKt.equals(strings[1], "mobs", true) ? 1 : 0);
                if (byteValue != 0) {
                    EntityTargetingUtils.and = !EntityTargetingUtils.and;

                    this.chat("§7Target mobs toggled " + (!EntityTargetingUtils.and ? "off" : "on") + '.');
                    this.playEdit();
                    return;
                }
                byteValue = (byte)(StringsKt__StringsJVMKt.equals(strings[1], "animals", true) ? 1 : 0);
                if (byteValue != 0) {
                    EntityTargetingUtils.of = !EntityTargetingUtils.of;

                    this.chat("§7Target animals toggled " + (EntityTargetingUtils.of ? "on" : "off") + '.');
                    this.playEdit();
                    return;
                }
                byteValue = (byte)(StringsKt__StringsJVMKt.equals(strings[1], "invisible", true) ? 1 : 0);
                if (byteValue != 0) {
                    EntityTargetingUtils.the = !EntityTargetingUtils.the;

                    this.chat("§7Target Invisible toggled " + (!EntityTargetingUtils.the ? "off" : "on") + '.');
                    this.playEdit();
                    return;
                }

            } else {
                EntityTargetingUtils.be = !EntityTargetingUtils.be;
                StringBuilder textBuilder = new StringBuilder();
                textBuilder = textBuilder.append("§7Target player toggled ");
                textBuilder = textBuilder.append(!EntityTargetingUtils.be ? "off" : "on");
                this.chat(textBuilder.append('.').toString());
                this.playEdit();
                return;
            }
        }

        this.chatSyntax("target <players/mobs/animals/invisible>");
    }

    @Override
    @NotNull
    public List tabComplete(@NotNull String[] stringArray) {
        List list;

        Intrinsics.checkParameterIsNotNull(stringArray, "");
        Object stringArray2 = stringArray;

        if (((String[]) stringArray2).length == 0) return CollectionsKt__CollectionsKt.emptyList();
        switch (stringArray.length) {
            case 1:
                {
                    stringArray2 = CollectionsKt__CollectionsKt.listOf(new String[] {"players", "mobs", "animals", "invisible"});

                    Object value = stringArray2;
                    Collection collection = new ArrayList();

                    Iterator iterator2 = ((Iterable<?>) value).iterator();
                    while (true) {
                        if (!iterator2.hasNext()) {
                            list = (List) collection;
                            return list;
                        }
                        Object t = iterator2.next();

                        if (!StringsKt__StringsJVMKt.startsWith((String) t, stringArray[0], true))
                            continue;
                        collection.add(t);
                    }
                }
        }
        list = CollectionsKt__CollectionsKt.emptyList();
        return list;
    }

    public TargetCommand() {
        super("target", new String[0]);
    }
}
