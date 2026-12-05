package net.ccbluex.liquidbounce.features.command.commands;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.command.CommandManager;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleManager;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.LegacyClickGuiScreen;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import org.jetbrains.annotations.NotNull;

public final class ReloadCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");

        ((Command) this).chat("Reloading...");

        ((Command) this).chat("§c§lReloading commands...");
        CommandManager commandManager = new CommandManager();

        LiquidBounce.INSTANCE.setCommandManager(commandManager);

        LiquidBounce.INSTANCE.getCommandManager().a();

        LiquidBounce.INSTANCE.the(true);

        LiquidBounce.INSTANCE.getScriptManager().disableScripts();

        LiquidBounce.INSTANCE.getScriptManager().unloadScripts();

        Iterator iterator2 = LiquidBounce.INSTANCE.getModuleManager().getModules().iterator();
        while (true) {
            if (!iterator2.hasNext()) {
                ((Command) this).chat("§c§lReloading scripts...");

                LiquidBounce.INSTANCE.getScriptManager().loadScripts();

                LiquidBounce.INSTANCE.getScriptManager().enableScripts();

                ((Command) this).chat("§c§lReloading fonts...");
                FontCatalog.initializeFonts();

                LiquidBounce.INSTANCE.the(false);

                ((Command) this).chat("§c§lReloading values...");
                LiquidBounce he11 = LiquidBounce.INSTANCE;

                FileConfigBase million2 = LiquidBounce.INSTANCE.to().in;

                he11.to().the(million2);

                ((Command) this).chat("§c§lReloading accounts...");
                LiquidBounce he13 = LiquidBounce.INSTANCE;

                FileConfigBase million3 = LiquidBounce.INSTANCE.to().have;

                he13.to().the(million3);

                ((Command) this).chat("§c§lReloading friends...");
                LiquidBounce he15 = LiquidBounce.INSTANCE;

                FileConfigBase million4 = LiquidBounce.INSTANCE.to().it;

                he15.to().the(million4);

                ((Command) this).chat("§c§lReloading xray...");
                LiquidBounce he17 = LiquidBounce.INSTANCE;

                FileConfigBase million5 = LiquidBounce.INSTANCE.to().I;

                he17.to().the(million5);

                ((Command) this).chat("§c§lReloading HUD...");
                LiquidBounce he19 = LiquidBounce.INSTANCE;

                FileConfigBase million6 = LiquidBounce.INSTANCE.to().that;

                he19.to().the(million6);

                ((Command) this).chat("§c§lReloading ClickGUI...");
                LegacyClickGuiScreen party2 = new LegacyClickGuiScreen();

                LiquidBounce.INSTANCE.the(party2);
                LiquidBounce he22 = LiquidBounce.INSTANCE;

                FileConfigBase million7 = LiquidBounce.INSTANCE.to().to;

                he22.to().the(million7);

                ((Command) this).chat("Reloaded.");
                return;
            }
            Module module2 = (Module) iterator2.next();

            ModuleManager moduleManager = LiquidBounce.INSTANCE.getModuleManager();
            Intrinsics.checkExpressionValueIsNotNull(module2, "");

            moduleManager.registerModuleCommand(module2);
        }
    }

    public ReloadCommand() {
        super("reload", "configreload");
    }
}
