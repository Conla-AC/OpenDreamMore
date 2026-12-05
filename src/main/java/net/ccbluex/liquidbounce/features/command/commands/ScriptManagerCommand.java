package net.ccbluex.liquidbounce.features.command.commands;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.command.CommandManager;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleManager;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.script.Script;
import net.ccbluex.liquidbounce.script.ScriptManager;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.LegacyClickGuiScreen;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.system.SystemTrayNotifier;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;

public final class ScriptManagerCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length <= 1) {
            listScripts();
            this.chatSyntax("scriptmanager <import/delete/reload/folder>");
            return;
        }
        if (StringsKt__StringsJVMKt.equals(stringArray[1], "import", true)) {
            importSelectedScript();
        } else if (StringsKt__StringsJVMKt.equals(stringArray[1], "delete", true)) {
            deleteScript(stringArray);
        } else if (StringsKt__StringsJVMKt.equals(stringArray[1], "reload", true)) {
            reloadScripts();
        } else if (StringsKt__StringsJVMKt.equals(stringArray[1], "folder", true)) {
            openScriptsFolder();
        }
    }

    @NotNull
    @Override
    public List tabComplete(@NotNull String[] strings) {
        int length;

        Intrinsics.checkParameterIsNotNull(strings, "");
        length = strings.length;
        int length2 = strings.length;
        if (length != 0 && length2 != 0) {
            length = 0;
        } else {

            length = 1;
        }

        if (length != 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }

        length = strings.length;

        List valueList;
        switch (length) {
            case 1:
                String text = "2vh58e";
                byte byteValue = 34;
                String[] strings2 = new String[] {"delete", "import", null, null};
                short shortValue = 1024;
                ;
                strings2[2] = "folder";
                byte byteValue2 = 48;
                int intValue = 82720;
                String text2 = "27";
                strings2[3] = "reload";
                Iterable iterable = CollectionsKt__CollectionsKt.listOf(strings2);
                boolean flag = false;
                ArrayList valueList2 = new ArrayList();
                boolean flag2 = false;

                for (Object value : iterable) {
                    if (StringsKt__StringsJVMKt.startsWith((String) value, strings[0], true)) {
                        valueList2.add(value);
                    }
                }

                valueList = valueList2;
                break;
            default:
                valueList = CollectionsKt__CollectionsKt.emptyList();
        }

        return valueList;
    }

    public ScriptManagerCommand() {
        super("scriptmanager", "scripts");
    }

    private void listScripts() {
        ScriptManager manager = LiquidBounce.INSTANCE.getScriptManager();
        List<Script> scripts = manager.getScripts();
        if (scripts.isEmpty()) {
            return;
        }
        this.chat("§c§lScripts");
        scripts = manager.getScripts();
        int index = 0;
        for (Script script : scripts) {
            int currentIndex = index++;
            if (currentIndex < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            this.chat(
                    ""
                            + currentIndex
                            + ": §a§l"
                            + script.getScriptName()
                            + " §a§lv"
                            + script.getScriptVersion()
                            + " §3by §a§l"
                            + ArraysKt___ArraysKt.joinToString(script.getScriptAuthors(), (CharSequence) ", ", "", "", -1, "...", null));
        }
    }

    private void importSelectedScript() {
        List<File> imports;
        try {
            File selected = SystemTrayNotifier.the();
            if (selected == null) {
                return;
            }
            String name = selected.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "");
            if (StringsKt__StringsJVMKt.endsWith(name, ".js", false)) {
                LiquidBounce.INSTANCE.getScriptManager().importScript(selected);
                LiquidBounce.INSTANCE.the(new LegacyClickGuiScreen());
                LiquidBounce.INSTANCE.to().the(LiquidBounce.INSTANCE.to().to);
                this.chat("Successfully imported script.");
                return;
            }
            if (!StringsKt__StringsJVMKt.endsWith(name, ".zip", false)) {
                this.chat("The file extension has to be .js or .zip");
                return;
            }
            ZipFile archive = new ZipFile(selected);
            Enumeration<? extends ZipEntry> entries = archive.entries();
            imports = new ArrayList<File>();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                Intrinsics.checkExpressionValueIsNotNull(entry, "");
                String entryName = entry.getName();
                File destination = new File(LiquidBounce.INSTANCE.getScriptManager().getScriptsFolder(), entryName);
                if (entry.isDirectory()) {
                    destination.mkdir();
                    continue;
                }
                InputStream input = archive.getInputStream(entry);
                OutputStream output = new FileOutputStream(destination);
                IOUtils.copy(input, output);
                output.close();
                input.close();
                Intrinsics.checkExpressionValueIsNotNull(entryName, "");
                if (!StringsKt__StringsKt.contains((CharSequence) entryName, "/", false)) {
                    imports.add(destination);
                }
            }
        } catch (Throwable failure) {
            ClientUtils.getLogger().error("Something went wrong while importing a script.", failure);
            this.chat(failure.getClass().getName() + ": " + failure.getMessage());
            return;
        }
        // Original load/UI operations run after the extraction catch, so their
        // failures retain their original propagation behavior.
        for (File script : imports) {
            LiquidBounce.INSTANCE.getScriptManager().loadScript(script);
        }
        LiquidBounce.INSTANCE.the(new LegacyClickGuiScreen());
        LiquidBounce.INSTANCE.to().the(LiquidBounce.INSTANCE.to().to);
        LiquidBounce.INSTANCE.to().the(LiquidBounce.INSTANCE.to().that);
        this.chat("Successfully imported script.");
    }

    private void deleteScript(String[] stringArray) {
        int index = 2;
        LiquidBounce he2;
        ScriptManager scriptManager;

        try {
            if (stringArray.length <= index) {
                ((Command) this).chatSyntax("scriptmanager delete <index>");
                return;
            }
        } catch (NumberFormatException numberFormatException) {
            ((Command) this).chatSyntaxError();
            return;
        } catch (Throwable throwable8) {
            Throwable throwable7 = throwable8;
            ClientUtils.getLogger().error("Something went wrong while deleting a script.", throwable7);
            Class<?> type4 = throwable7.getClass();

            String text5 = "" + type4.getName() + ": " + throwable7.getMessage();

            ((Command) this).chat(text5);
            return;
        }
        Object value3 = stringArray[index];

        int intValue3 = Integer.parseInt((String) value3);
        if (intValue3
                >= ((List<?>)(value3 = (scriptManager = (he2 = LiquidBounce.INSTANCE).getScriptManager()).getScripts())).size()) {
            String text6 = "Index " + intValue3 + " is too high.";

            ((Command) this).chat(text6);
            return;
        }
        Script script2 = (Script) ((List<?>) value3).get(intValue3);

        LiquidBounce.INSTANCE.getScriptManager().deleteScript(script2);
        LegacyClickGuiScreen party4 = new LegacyClickGuiScreen();

        LiquidBounce.INSTANCE.the(party4);
        LiquidBounce he27 = LiquidBounce.INSTANCE;

        FileConfigBase million5 = LiquidBounce.INSTANCE.to().to;

        he27.to().the(million5);
        LiquidBounce he29 = LiquidBounce.INSTANCE;

        FileConfigBase million6 = LiquidBounce.INSTANCE.to().that;

        he29.to().the(million6);

        ((Command) this).chat("Successfully deleted script.");
        return;
    }

    private void reloadScripts() {

        try {
            CommandManager commandManager = new CommandManager();

            LiquidBounce.INSTANCE.setCommandManager(commandManager);

            LiquidBounce.INSTANCE.getCommandManager().a();

            LiquidBounce.INSTANCE.the(true);

            LiquidBounce.INSTANCE.getScriptManager().disableScripts();

            LiquidBounce.INSTANCE.getScriptManager().unloadScripts();

            Iterator iterator3 = LiquidBounce.INSTANCE.getModuleManager().getModules().iterator();
            while (true) {
                if (!iterator3.hasNext()) {
                    LiquidBounce.INSTANCE.getScriptManager().loadScripts();

                    LiquidBounce.INSTANCE.getScriptManager().enableScripts();

                    LiquidBounce.INSTANCE.the(false);
                    LiquidBounce he18 = LiquidBounce.INSTANCE;

                    FileConfigBase million3 = LiquidBounce.INSTANCE.to().in;

                    he18.to().the(million3);
                    LegacyClickGuiScreen party3 = new LegacyClickGuiScreen();

                    LiquidBounce.INSTANCE.the(party3);
                    LiquidBounce he21 = LiquidBounce.INSTANCE;

                    FileConfigBase million4 = LiquidBounce.INSTANCE.to().to;

                    he21.to().the(million4);

                    ((Command) this).chat("Successfully reloaded all scripts.");
                    return;
                }
                Module module2 = (Module) iterator3.next();

                ModuleManager moduleManager = LiquidBounce.INSTANCE.getModuleManager();
                Intrinsics.checkExpressionValueIsNotNull(module2, "");

                moduleManager.registerModuleCommand(module2);
            }
        } catch (Throwable throwable5) {
            Throwable throwable4 = throwable5;
            ClientUtils.getLogger().error("Something went wrong while reloading all scripts.", throwable4);
            Class<?> type2 = throwable4.getClass();

            String text3 = "" + type2.getName() + ": " + throwable4.getMessage();

            ((Command) this).chat(text3);
            return;
        }
    }

    private void openScriptsFolder() {
        try {
            File file5 = LiquidBounce.INSTANCE.getScriptManager().getScriptsFolder();

            Desktop.getDesktop().open(file5);

            ((Command) this).chat("Successfully opened scripts folder.");
            return;
        } catch (Throwable throwable6) {
            ClientUtils.getLogger().error("Something went wrong while trying to open your scripts folder.", throwable6);
            Class<?> type3 = throwable6.getClass();

            String text4 = "" + type3.getName() + ": " + throwable6.getMessage();

            ((Command) this).chat(text4);
        }
    }
}
