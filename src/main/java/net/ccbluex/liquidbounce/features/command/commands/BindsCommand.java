package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

public final class BindsCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 1
                || !StringsKt__StringsJVMKt.equals(stringArray[1], "clear", true)) {
            ((Command) this).chat("§c§lBinds");

            Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();

            Object value = iterable;
            Collection collection = new ArrayList();

            Iterator iterator2 = ((Iterable<?>) value).iterator();
            while (iterator2.hasNext()) {
                Object t = iterator2.next();

                if (((Module) t).getKeyBind() == 0) {
                    continue;
                }
                collection.add(t);
            }
            iterable = (List) collection;

            value = iterable.iterator();
            while (true) {
                if (!((Iterator<?>) value).hasNext()) {
                    ((Command) this).chatSyntax("binds clear");
                    return;
                }
                Object nextModule = ((Iterator<?>) value).next();
                Module module2 = (Module) nextModule;

                ClientUtils.displayChatMessage("§6> §c" + module2.getName() + ": §a§l" + Keyboard.getKeyName(module2.getKeyBind()));
            }
        }

        Iterator iterator3 = LiquidBounce.INSTANCE.getModuleManager().getModules().iterator();
        while (true) {
            if (!iterator3.hasNext()) {
                ((Command) this).chat("Removed all binds.");
                return;
            }

            ((Module) iterator3.next()).setKeyBind(0);
        }
    }

    public BindsCommand() {
        super("binds", new String[0]);
    }
}
