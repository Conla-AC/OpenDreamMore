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
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;
import org.jetbrains.annotations.NotNull;

public final class AutoDisableCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length < 2) {
            ((Command) this).chat(".autodisable <Module> <WorldChange/Dead/LagBack/None>");
            return;
        }
        if (stringArray.length == 2) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            String text = stringArray[1];

            Module module2 = he2.getModuleManager().getModule(text);
            if (module2 == null) {
                ((Command) this).chat("Module not found.");
                return;
            }

            module2.setAutoDisableMode(Module$AutoDisableMode.NONE);

            String text2 = "The auto disable mode of this module is:" + ((Enum) module2.getAutoDisableMode()).name();

            ((Command) this).chat(text2);
            return;
        }
        LiquidBounce he3 = LiquidBounce.INSTANCE;
        String text3 = stringArray[1];

        Module module3 = he3.getModuleManager().getModule(text3);
        if (module3 == null) {
            ((Command) this).chat("Module not found.");
            return;
        }
        Module$AutoDisableMode module$AutoDisableMode = null;
        try {
            String text4 = stringArray[2];
            if (text4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String name = text4.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(name, "");
            module$AutoDisableMode = Module$AutoDisableMode.valueOf(name);
        } catch (IllegalArgumentException illegalArgumentException) {
            IllegalArgumentException illegalArgumentException2 = illegalArgumentException;

            ((Command) this).chat("The auto disable mode not found.");
            return;
        }

        module3.setAutoDisableMode(module$AutoDisableMode);

        String text5 = "The auto disable mode of this module is set to:" + ((Enum) module$AutoDisableMode).name();

        ((Command) this).chat(text5);
    }

    @Override
    @NotNull
    public List tabComplete(@NotNull String[] stringArray) {
        List list;
        Intrinsics.checkParameterIsNotNull(stringArray, "");

        if (stringArray.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String text = stringArray[0];
        switch (stringArray.length) {
            default:
                {
                    list = CollectionsKt__CollectionsKt.emptyList();
                    return list;
                }
            case 1:
                {
                    Object value;

                    Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();

                    Iterable iterable2 = iterable;
                    Collection collection = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));

                    for (Object t : iterable2) {
                        value = (Module) t;

                        collection.add(((Module) value).getName());
                    }
                    Iterable iterable3 = (List) collection;

                    iterable2 = iterable3;
                    collection = new ArrayList();

                    Iterator iterator2 = iterable2.iterator();
                    while (true) {
                        if (!iterator2.hasNext()) {
                            list = CollectionsKt___CollectionsKt.toList((List) collection);
                            return list;
                        }
                        Object t = iterator2.next();
                        value = (String) t;

                        if (!StringsKt__StringsJVMKt.startsWith((String) value, text, true))
                            continue;
                        collection.add(t);
                    }
                }
            case 2:
        }
        Module$AutoDisableMode[] module$AutoDisableModeArray = Module$AutoDisableMode.values();
        Collection collection = new ArrayList(module$AutoDisableModeArray.length);
        int length = module$AutoDisableModeArray.length;
        for (int i = 0; i < length; ++i) {
            Module$AutoDisableMode module$AutoDisableMode;

            collection.add(((Enum)(module$AutoDisableMode = module$AutoDisableModeArray[i])).name());
        }
        List modeNames = (List) collection;
        Collection filteredModeNames = new ArrayList();
        Iterator modeNameIterator = modeNames.iterator();
        while (true) {
            if (!modeNameIterator.hasNext()) {
                list = CollectionsKt___CollectionsKt.toList((List) filteredModeNames);
                return list;
            }
            Object e = modeNameIterator.next();

            if (!StringsKt__StringsJVMKt.startsWith((String) e, stringArray[1], true)) continue;
            filteredModeNames.add(e);
        }
    }

    public AutoDisableCommand() {
        super("autodisable", "ad");
    }
}
