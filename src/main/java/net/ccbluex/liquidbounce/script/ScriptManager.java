package net.ccbluex.liquidbounce.script;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

public final class ScriptManager {
    @NotNull private final List<Script> scripts;
    @NotNull private final File scriptsFolder;
    private final String scriptFileExtension;

    @NotNull
    public final List<Script> getScripts() {
        return this.scripts;
    }

    @NotNull
    public final File getScriptsFolder() {
        return this.scriptsFolder;
    }

    public final void loadScripts() {
        if (!this.scriptsFolder.exists()) {
            this.scriptsFolder.mkdir();
        }
        File[] fileArray = this.scriptsFolder.listFiles(new ScriptManager$loadScripts$1(this));
        Intrinsics.checkExpressionValueIsNotNull(fileArray, "");

        int length = fileArray.length;
        for (int i = 0; i < length; ++i) {
            File element$iv;

            File file = element$iv = fileArray[i];
            Intrinsics.checkExpressionValueIsNotNull(file, "");
            this.loadScript(file);
        }
    }

    public final void unloadScripts() {
        this.scripts.clear();
    }

    public final void loadScript(@NotNull File scriptFile) {
        Intrinsics.checkParameterIsNotNull(scriptFile, "");
        try {
            this.scripts.add(new Script(scriptFile));
            ClientUtils.getLogger().info("[ScriptAPI] Successfully loaded script '" + scriptFile.getName() + "'.");
        } catch (Throwable t) {
            ClientUtils.getLogger().error("[ScriptAPI] Failed to load script '" + scriptFile.getName() + "'.", t);
        }
    }

    public final void enableScripts() {
        Iterable $this$forEach$iv = this.scripts;

        for (Object element$iv : $this$forEach$iv) {
            ((Script) element$iv).onEnable();
        }
    }

    public final void disableScripts() {
        Iterable $this$forEach$iv = this.scripts;

        for (Object element$iv : $this$forEach$iv) {
            ((Script) element$iv).onDisable();
        }
    }

    public final void importScript(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "");
        File scriptFile = new File(this.scriptsFolder, file.getName());
        FilesKt.copyTo(file, scriptFile, false, 8192);
        this.loadScript(scriptFile);
        ClientUtils.getLogger().info("[ScriptAPI]  Successfully imported script '" + scriptFile.getName() + "'.");
    }

    public final void deleteScript(@NotNull Script script) {
        Intrinsics.checkParameterIsNotNull(script, "");
        script.onDisable();
        this.scripts.remove(script);
        script.getScriptFile().delete();
        ClientUtils.getLogger().info("[ScriptAPI]  Successfully deleted script '" + script.getScriptFile().getName() + "'.");
    }

    public final void reloadScripts() {
        this.disableScripts();
        this.unloadScripts();
        this.loadScripts();
        this.enableScripts();
        ClientUtils.getLogger().info("[ScriptAPI]  Successfully reloaded scripts.");
    }

    public ScriptManager() {
        List list;

        this.scripts = list = (List) new ArrayList();
        this.scriptsFolder = new File(LiquidBounce.INSTANCE.to().the, "scripts");
        this.scriptFileExtension = ".js";
    }

    public static final String access$getScriptFileExtension$p(ScriptManager $this) {
        return $this.scriptFileExtension;
    }
}
