package net.ccbluex.liquidbounce;

import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.Wrapper;
import net.ccbluex.liquidbounce.event.ClientShutdownEvent;
import net.ccbluex.liquidbounce.event.Event;
import net.ccbluex.liquidbounce.event.EventManager;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.features.account.AccountCredentials;
import net.ccbluex.liquidbounce.features.auth.OfflineClientSession;
import net.ccbluex.liquidbounce.features.command.CommandManager;
import net.ccbluex.liquidbounce.features.module.ModuleManager;
import net.ccbluex.liquidbounce.features.module.modules.misc.HandshakeAddressSpoofer;
import net.ccbluex.liquidbounce.features.module.modules.misc.MoreChecker;
import net.ccbluex.liquidbounce.features.network.CustomPayloadBrandListener;
import net.ccbluex.liquidbounce.features.social.MoreIrcClient;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.management.CombatManager;
import net.ccbluex.liquidbounce.script.ScriptManager;
import net.ccbluex.liquidbounce.script.remapper.Remapper;
import net.ccbluex.liquidbounce.ui.client.account.AccountScreenBase;
import net.ccbluex.liquidbounce.ui.client.accounts.AltAccountManagerScreen;
import net.ccbluex.liquidbounce.ui.client.clickgui.ClickGuiSoundEffects;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.LegacyClickGuiScreen;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.HudFactory;
import net.ccbluex.liquidbounce.ui.client.hud.editor.ModuleBrowserScreen;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.misc.AutoDisableManager;
import net.ccbluex.liquidbounce.utils.system.MemoryUsageTracker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LiquidBounce {
    @NotNull public static final String the;
    @NotNull public static final String be;
    @NotNull public static final String and;
    @NotNull public static final String of;
    @NotNull public static final String a;
    private static boolean recoveredField_96d54f1a09b4;
    private static float they;
    private static float at;
    @NotNull public static ModuleManager moduleManager;
    @NotNull public static CommandManager commandManager;
    @NotNull public static EventManager eventManager;
    @NotNull public static FileManager it;
    @NotNull public static ScriptManager scriptManager;
    @NotNull public static CombatManager combatManager;
    @NotNull public static ClickGuiSoundEffects recoveredField_17ee9710c892;
    @NotNull public static ModuleBrowserScreen you;
    @NotNull private static ArrayList<String> moreUsers;
    @Nullable private static AccountCredentials we;
    private static boolean his;
    @NotNull public static HUD hud;
    @NotNull public static LegacyClickGuiScreen with;
    @NotNull public static Wrapper wrapper;
    @NotNull public static File tempFile;
    @Nullable private static AccountScreenBase from;
    public static final LiquidBounce INSTANCE;

    public final boolean the() {
        return recoveredField_96d54f1a09b4;
    }

    public final void the(boolean flag) {
        recoveredField_96d54f1a09b4 = flag;
    }

    public final float be() {
        return they;
    }

    public final void the(float f) {
        they = f;
    }

    public final float and() {
        return at;
    }

    public final void be(float f) {
        at = f;
    }

    @NotNull
    public final ModuleManager getModuleManager() {
        ModuleManager moduleManager2 = LiquidBounce.moduleManager;
        if (moduleManager2 != null) return moduleManager2;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return moduleManager2;
    }

    public final void setModuleManager(@NotNull ModuleManager moduleManager) {
        ModuleManager moduleManager3;
        Intrinsics.checkParameterIsNotNull(moduleManager, "");
        LiquidBounce.moduleManager = moduleManager3 = moduleManager;
    }

    @NotNull
    public final CommandManager getCommandManager() {
        CommandManager commandManager = LiquidBounce.commandManager;
        if (commandManager != null) return commandManager;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return commandManager;
    }

    public final void setCommandManager(@NotNull CommandManager commandManager) {
        CommandManager commandManager2;
        Intrinsics.checkParameterIsNotNull(commandManager, "");
        LiquidBounce.commandManager = commandManager2 = commandManager;
    }

    @NotNull
    public final EventManager getEventManager() {
        EventManager not2 = LiquidBounce.eventManager;
        if (not2 != null) return not2;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return not2;
    }

    public final void setEventManager(@NotNull EventManager not2) {
        EventManager not3;
        Intrinsics.checkParameterIsNotNull(not2, "");
        LiquidBounce.eventManager = not3 = not2;
    }

    @NotNull
    public final FileManager to() {
        FileManager must2 = it;
        if (must2 != null) return must2;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return must2;
    }

    public final void the(@NotNull FileManager must2) {
        FileManager must3;
        Intrinsics.checkParameterIsNotNull(must2, "");
        it = must3 = must2;
    }

    @NotNull
    public final ScriptManager getScriptManager() {
        ScriptManager scriptManager = LiquidBounce.scriptManager;
        if (scriptManager != null) return scriptManager;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return scriptManager;
    }

    public final void setScriptManager(@NotNull ScriptManager scriptManager) {
        ScriptManager scriptManager2;
        Intrinsics.checkParameterIsNotNull(scriptManager, "");
        LiquidBounce.scriptManager = scriptManager2 = scriptManager;
    }

    @NotNull
    public final CombatManager getCombatManager() {
        CombatManager combatManager = LiquidBounce.combatManager;
        if (combatManager != null) return combatManager;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return combatManager;
    }

    public final void setCombatManager(@NotNull CombatManager combatManager) {
        CombatManager combatManager2;
        Intrinsics.checkParameterIsNotNull(combatManager, "");
        LiquidBounce.combatManager = combatManager2 = combatManager;
    }

    @NotNull
    public final ClickGuiSoundEffects I() {
        ClickGuiSoundEffects money2 = recoveredField_17ee9710c892;
        if (money2 != null) return money2;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return money2;
    }

    public final void the(@NotNull ClickGuiSoundEffects money2) {
        ClickGuiSoundEffects money3;
        Intrinsics.checkParameterIsNotNull(money2, "");
        recoveredField_17ee9710c892 = money3 = money2;
    }

    @NotNull
    public final ModuleBrowserScreen that() {
        ModuleBrowserScreen early2 = you;
        if (early2 != null) return early2;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return early2;
    }

    public final void the(@NotNull ModuleBrowserScreen early2) {
        ModuleBrowserScreen early3;
        Intrinsics.checkParameterIsNotNull(early2, "");
        you = early3 = early2;
    }

    @JvmStatic
    public static void recoveredMethod_624770a47ad6() {}

    @NotNull
    public static final ArrayList getMoreUsers() {
        return LiquidBounce.moreUsers;
    }

    public static final void setMoreUsers(@NotNull ArrayList arrayList) {
        ArrayList arrayList2;
        Intrinsics.checkParameterIsNotNull(arrayList, "");
        LiquidBounce.moreUsers = arrayList2 = arrayList;
    }

    @JvmStatic
    public static void he() {}

    @Nullable
    public static final AccountCredentials getAccountCredentials() {
        return OfflineClientSession.credentials();
    }

    public static final void the(@Nullable AccountCredentials others2) {
        we = OfflineClientSession.credentials();
    }

    @JvmStatic
    public static void on() {}

    public static final boolean recoveredMethod_d694de5f78e3() {
        return his;
    }

    public static final void be(boolean flag) {
        his = flag;
    }

    @NotNull
    public final HUD getHud() {
        HUD hUD = LiquidBounce.hud;
        if (hUD != null) return hUD;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return hUD;
    }

    public final void setHud(@NotNull HUD hUD) {
        HUD hUD2;
        Intrinsics.checkParameterIsNotNull(hUD, "");
        LiquidBounce.hud = hUD2 = hUD;
    }

    @NotNull
    public final LegacyClickGuiScreen recoveredMethod_7486c101a9bc() {
        LegacyClickGuiScreen party2 = with;
        if (party2 != null) return party2;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return party2;
    }

    public final void the(@NotNull LegacyClickGuiScreen party2) {
        LegacyClickGuiScreen party3;
        Intrinsics.checkParameterIsNotNull(party2, "");
        with = party3 = party2;
    }

    @NotNull
    public final Wrapper getWrapper() {
        Wrapper wrapper = LiquidBounce.wrapper;
        if (wrapper != null) return wrapper;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return wrapper;
    }

    public final void setWrapper(@NotNull Wrapper wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapper, "");
        LiquidBounce.wrapper = wrapper;
    }

    @NotNull
    public final File getTempFile() {
        File file = LiquidBounce.tempFile;
        if (file != null) return file;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return file;
    }

    public final void setTempFile(@NotNull File file) {
        File file2;
        Intrinsics.checkParameterIsNotNull(file, "");
        LiquidBounce.tempFile = file2 = file;
    }

    @JvmStatic
    public static void but() {}

    @Nullable
    public static final AccountScreenBase we() {
        return from;
    }

    public static final void the(@Nullable AccountScreenBase create2) {
        from = null;
    }

    @JvmStatic
    public static final void be(@NotNull AccountCredentials others2) {
        we = OfflineClientSession.credentials();
    }

    @JvmStatic
    public static final boolean his() {
        we = OfflineClientSession.credentials();
        return false;
    }

    public final void startClient() {

        we = OfflineClientSession.credentials();
        from = null;

        HUD hUD;
        ModuleBrowserScreen early2;
        LegacyClickGuiScreen party2;
        ModuleManager moduleManager3;
        CommandManager commandManager;
        ClickGuiSoundEffects money2;
        CombatManager combatManager;
        File file;
        File file2;
        FileManager must2;
        EventManager not2;
        recoveredField_96d54f1a09b4 = true;
        LiquidBounce.eventManager = not2 = new EventManager();
        long l = System.currentTimeMillis();
        ClientUtils.getLogger().info("Starting More v2.4r, by CCBlueX, LvZiQiao");
        FileManager must3 = it = must2 = new FileManager();
        if (must3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        LiquidBounce.tempFile = file2 = new File(must3.the, "temp");
        File file3 = LiquidBounce.tempFile;
        if (file3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        if ((file = file3).mkdir()) {
            ClientUtils.the((Object) "Successfully created temp file.");
        }
        LiquidBounce.combatManager = combatManager = new CombatManager();
        recoveredField_17ee9710c892 = money2 = new ClickGuiSoundEffects();
        EventManager not3 = LiquidBounce.eventManager;
        if (not3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        Listenable listenable = new RotationUtils();
        not3.registerListener(listenable);
        EventManager not5 = LiquidBounce.eventManager;
        if (not5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        Listenable listenable2 = new CustomPayloadBrandListener();
        not5.registerListener(listenable2);
        EventManager not7 = LiquidBounce.eventManager;
        if (not7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        Listenable listenable3 = new HandshakeAddressSpoofer();
        not7.registerListener(listenable3);
        EventManager not9 = LiquidBounce.eventManager;
        if (not9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        Listenable listenable4 = new AutoDisableManager();
        not9.registerListener(listenable4);
        EventManager not11 = LiquidBounce.eventManager;
        if (not11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        Listenable listenable5 = new InventoryUtils();
        not11.registerListener(listenable5);
        EventManager not13 = LiquidBounce.eventManager;
        if (not13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        CombatManager combatManager2 = LiquidBounce.combatManager;
        if (combatManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        Listenable listenable6 = combatManager2;
        not13.registerListener(listenable6);
        EventManager not15 = LiquidBounce.eventManager;
        if (not15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        Listenable listenable7 = new MemoryUsageTracker();
        not15.registerListener(listenable7);
        LiquidBounce.commandManager = commandManager = new CommandManager();
        FontCatalog.initializeFonts();
        UiFontCatalog.the();
        ModuleManager moduleManager4 = LiquidBounce.moduleManager = moduleManager3 = new ModuleManager();
        if (moduleManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        moduleManager4.registerBuiltInModules();
        try {
            ScriptManager scriptManager;

            Remapper.INSTANCE.loadSrg();
            ScriptManager scriptManager2 = LiquidBounce.scriptManager = scriptManager = new ScriptManager();
            if (scriptManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }

            scriptManager2.loadScripts();
            ScriptManager scriptManager4 = LiquidBounce.scriptManager;
            if (scriptManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }

            scriptManager4.enableScripts();
        } catch (Throwable throwable) {
            Throwable throwable2 = throwable;
            ClientUtils.getLogger().error("Failed to load scripts.", throwable2);
        }
        CommandManager commandManager2 = LiquidBounce.commandManager;
        if (commandManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        commandManager2.a();
        FileManager must5 = it;
        if (must5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        FileConfigBase[] millionArray = new FileConfigBase[3];
        FileManager must6 = it;
        if (must6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        millionArray[0] = must6.in;
        FileManager must8 = it;
        if (must8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        millionArray[1] = must8.have;
        FileManager must10 = it;
        if (must10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        millionArray[2] = must10.it;
        must5.the(millionArray);
        with = party2 = new LegacyClickGuiScreen();
        you = early2 = new ModuleBrowserScreen();
        FileManager must13 = it;
        if (must13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        FileManager must14 = it;
        if (must14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        must13.the(must14.to);
        HudFactory foot$the = HUD.the;
        LiquidBounce.hud = hUD = foot$the.be();
        FileManager must17 = it;
        if (must17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        FileManager must18 = it;
        if (must18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        must17.the(must18.that);
        ClientUtils.be();
        AltAccountManagerScreen.the();
        recoveredField_96d54f1a09b4 = false;
        StringBuilder textBuilder = new StringBuilder();
        long longValue = System.currentTimeMillis() - l;
        StringBuilder textBuilder2 = textBuilder.append("Loaded client in ").append(longValue);
        ClientUtils.getLogger().info(((Object) textBuilder2.append(" ms.")).toString());
        we = OfflineClientSession.credentials();
        from = null;
        MoreIrcClient.disconnect();
        moduleManager.requireModule(MoreChecker.class).setState(false);
        System.gc();
    }

    public final void stopClient() {
        EventManager not2 = LiquidBounce.eventManager;
        if (not2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        Event event2 = new ClientShutdownEvent();

        not2.callEvent(event2);
        FileManager must2 = it;
        if (must2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }

        must2.be();
    }

    private LiquidBounce() {}

    static {
        a = "https://cloud.liquidbounce.net/LiquidBounce";
        of = "CCBlueX, LvZiQiao";
        and = "v2.4";
        be = "More";
        the = "More";

        LiquidBounce he2 = new LiquidBounce();
        INSTANCE = he2;
        they = -14.0F;
        at = -14.0F;
        ArrayList arrayList = new ArrayList();
        LiquidBounce.moreUsers = arrayList;
    }
}
