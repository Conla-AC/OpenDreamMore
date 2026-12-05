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
import net.ccbluex.liquidbounce.ui.client.hud.element.NotificationStatus;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

public final class BindCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 2) {
            String[] stringArray2 = new String[] {"<module> <key>", "<module> none"};

            ((Command) this).chatSyntax(stringArray2);
            return;
        }
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        String text = stringArray[1];

        Module module2 = he2.getModuleManager().getModule(text);
        if (module2 == null) {
            String text2 = "Module §a§l" + stringArray[1] + "§3 not found.";

            ((Command) this).chat(text2);
            return;
        }

        String text3 = stringArray[2];
        if (text3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text4 = text3.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(text4, "");
        int keyIndex = Keyboard.getKeyIndex(text4);

        module2.setKeyBind(keyIndex);

        String text5 = "Bound module §a§l" + module2.getName() + "§3 to key §a§l" + Keyboard.getKeyName(keyIndex) + "§3.";

        ((Command) this).chat(text5);
        LiquidBounce he3 = LiquidBounce.INSTANCE;

        StringBuilder textBuilder = new StringBuilder();

        String name = module2.getName();

        StringBuilder textBuilder2 = textBuilder.append("Bound ").append(name);
        String keyName = Keyboard.getKeyName(keyIndex);
        StringBuilder textBuilder3 = textBuilder2.append(" to ");
        Notification notification = new Notification("Bind", ((Object) textBuilder3.append(keyName)).toString(), NotificationStatus.INFO, 1500, 500);

        he3.getHud().the(notification);

        ((Command) this).playEdit();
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

    public BindCommand() {
        super("bind", new String[0]);
    }
}
