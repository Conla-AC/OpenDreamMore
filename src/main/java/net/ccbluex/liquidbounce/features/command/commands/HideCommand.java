package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.ModuleManager;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

public final class HideCommand extends Command {
    @Override
    public void execute(@NotNull String[] strings) {
        Intrinsics.checkParameterIsNotNull(strings, "");
        if (strings.length <= 1) {
            this.chatSyntax("hide <module/list/clear/reset>");
        } else {
            if ((byte) (StringsKt__StringsJVMKt.equals(strings[1], "list", true) ? 1 : 0) == 0) {
                if (!StringsKt__StringsJVMKt.equals(strings[1], "clear", true)) {
                    if (!StringsKt__StringsJVMKt.equals(strings[1], "reset", true)) {
                        Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(strings[1]);
                        if (module == null) {
                            StringBuilder textBuilder = new StringBuilder();

                            textBuilder = textBuilder.append("Module §a§l");

                            textBuilder = textBuilder.append(strings[1]);

                            this.chat(textBuilder.append("§3 not found.").toString());
                            return;
                        }

                        module.setArray(!module.getArray());
                        StringBuilder textBuilder2 = new StringBuilder();

                        textBuilder2 = textBuilder2.append("Module §a§l");

                        textBuilder2 = textBuilder2.append(module.getName());

                        textBuilder2 = textBuilder2.append("§3 is now §a§l");

                        textBuilder2 = textBuilder2.append(!module.getArray() ? "invisible" : "visible");

                        this.chat(textBuilder2.append("§3 on the array list.").toString());
                        this.playEdit();
                        return;
                    }

                    ModuleManager moduleManager = LiquidBounce.INSTANCE.getModuleManager();

                    for (Module module2 : moduleManager.getModules()) {
                        module2.setArray(module2.getClass().getAnnotation(ModuleInfo.class).array());
                    }

                    this.chat("Reset hidden modules.");
                    return;
                }

                ModuleManager moduleManager2 = LiquidBounce.INSTANCE.getModuleManager();

                for (Module module3 : moduleManager2.getModules()) {
                    module3.setArray(true);
                }

                this.chat("Cleared hidden modules.");
                return;
            }

            this.chat("§c§lHidden");

            Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();

            ArrayList valueList = new ArrayList();

            for (Object value : iterable) {
                if (!((Module) value).getArray()) {
                    valueList.add(value);
                }
            }

            iterable = valueList;

            for (Object value2 : iterable) {
                ClientUtils.displayChatMessage("§6> §c" + ((Module) value2).getName());
            }
        }
    }

    @Override
    @NotNull
    public List tabComplete(@NotNull String[] stringArray) {
        Object value;
        List list;
        Intrinsics.checkParameterIsNotNull(stringArray, "");

        if (stringArray.length == 0) return CollectionsKt__CollectionsKt.emptyList();
        String text = stringArray[0];
        switch (stringArray.length) {
            default:
                {
                    list = CollectionsKt__CollectionsKt.emptyList();
                    return list;
                }
            case 1:
        }

        Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();

        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));

        for (Object t : iterable2) {
            value = (Module) t;

            collection.add(((Module) value).getName());
        }
        iterable = (List) collection;

        iterable2 = iterable;
        collection = new ArrayList();

        Iterator iterator2 = iterable2.iterator();
        while (true) {
            Object t;
            if (!iterator2.hasNext()) {
                list = CollectionsKt___CollectionsKt.toList((List) collection);
                return list;
            }
            t = iterator2.next();
            value = (String) t;

            if (!StringsKt__StringsJVMKt.startsWith((String) value, text, true)) continue;
            collection.add(t);
        }
    }

    public HideCommand() {
        super("hide", new String[0]);
    }
}
