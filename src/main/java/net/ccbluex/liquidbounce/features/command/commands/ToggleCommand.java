package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import org.jetbrains.annotations.NotNull;

public final class ToggleCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 1) {
            ((Command) this).chatSyntax("toggle <module> [on/off]");
            return;
        }
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        String text = stringArray[1];

        Module module2 = he2.getModuleManager().getModule(text);
        if (module2 == null) {
            String text2 = "Module '" + stringArray[1] + "' not found.";

            ((Command) this).chat(text2);
            return;
        }
        if (stringArray.length <= 2) {
            module2.toggle();
        } else {
            String text3 = stringArray[2];
            if (text3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text4 = text3.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text4, "");

            if (!Intrinsics.areEqual(text4, "on") && !Intrinsics.areEqual(text4, "off")) {
                ((Command) this).chatSyntax("toggle <module> [on/off]");
                return;
            }

            module2.setState(Intrinsics.areEqual(text4, "on"));
        }

        String text5 = "" + (!module2.getState() ? "Disabled" : "Enabled") + " module §8" + module2.getName() + "§3.";

        ((Command) this).chat(text5);
    }

    @Override
    @NotNull
    public List tabComplete(@NotNull String[] stringArray) {
        Object value;
        Object t;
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

        Iterator iterator2 = iterable2.iterator();
        while (iterator2.hasNext()) {
            t = iterator2.next();
            value = (Module) t;

            collection.add(((Module) value).getName());
        }
        iterable = (List) collection;

        iterable2 = iterable;
        collection = new ArrayList();

        iterator2 = iterable2.iterator();
        while (true) {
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

    public ToggleCommand() {
        super("toggle", "t");
    }
}
