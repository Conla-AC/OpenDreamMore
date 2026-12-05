package net.ccbluex.liquidbounce.script;

import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.script.ScriptEngine;
import javax.script.ScriptException;
import jdk.internal.dynalink.beans.StaticClass;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.NashornScriptEngineFactory;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.script.api.ScriptCommand;
import net.ccbluex.liquidbounce.script.api.ScriptModule;
import net.ccbluex.liquidbounce.script.api.ScriptTab;
import net.ccbluex.liquidbounce.script.api.global.Chat;
import net.ccbluex.liquidbounce.script.api.global.Item;
import net.ccbluex.liquidbounce.script.api.global.Setting;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public final class Script extends MinecraftInstance {
    private final ScriptEngine scriptEngine;
    private final String scriptText;
    @NotNull public String scriptName;
    @NotNull public String scriptVersion;
    @NotNull public String[] scriptAuthors;
    private boolean state;
    private final HashMap<String, JSObject> events;
    private final List<Module> registeredModules;
    private final List<Command> registeredCommands;
    @NotNull private final File scriptFile;

    @NotNull
    public final String getScriptName() {
        String scriptName = this.scriptName;
        if (scriptName == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        return scriptName;
    }

    public final void setScriptName(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        this.scriptName = text;
    }

    @NotNull
    public final String getScriptVersion() {
        String scriptVersion = this.scriptVersion;
        if (scriptVersion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        return scriptVersion;
    }

    public final void setScriptVersion(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        this.scriptVersion = text;
    }

    @NotNull
    public final String[] getScriptAuthors() {
        if (this.scriptAuthors == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        return this.scriptAuthors;
    }

    public final void setScriptAuthors(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        this.scriptAuthors = stringArray;
    }

    public final void registerModule(@NotNull JSObject moduleObject, @NotNull JSObject callback) {
        Intrinsics.checkParameterIsNotNull(moduleObject, "");
        Intrinsics.checkParameterIsNotNull(callback, "");
        ScriptModule module = new ScriptModule(moduleObject);
        LiquidBounce.INSTANCE.getModuleManager().registerModule(module);
        Collection collection = this.registeredModules;

        collection.add(module);
        callback.call((Object) moduleObject, module);
    }

    public final void registerCommand(@NotNull JSObject commandObject, @NotNull JSObject callback) {
        Intrinsics.checkParameterIsNotNull(commandObject, "");
        Intrinsics.checkParameterIsNotNull(callback, "");
        ScriptCommand command = new ScriptCommand(commandObject);
        LiquidBounce.INSTANCE.getCommandManager().the(command);
        Collection collection = this.registeredCommands;

        collection.add(command);
        callback.call((Object) commandObject, command);
    }

    public final void registerTab(@NotNull JSObject tabObject) {
        Intrinsics.checkParameterIsNotNull(tabObject, "");
        new ScriptTab(tabObject);
    }

    private final String getMagicComment(String name) {
        Iterable $this$forEach$iv = StringsKt.lines(this.scriptText);

        for (Object element$iv : $this$forEach$iv) {
            String it2 = (String) element$iv;

            if (!StringsKt.startsWith((String) it2, ("///"), false)) {
                return null;
            }
            String text = it2.substring(3);
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            String[] delimiters = new String[] {"="};

            List commentData = kotlinSplitIgnoreCaseDefault((CharSequence) text, delimiters, false, 2);
            String text2 = (String) CollectionsKt.first(commentData);

            if (text2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            if (!Intrinsics.areEqual(((Object) StringsKt.trim((CharSequence) text2)).toString(), name)) continue;
            text2 = (String) CollectionsKt.last(commentData);

            if (text2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            return ((Object) StringsKt.trim((CharSequence) text2)).toString();
        }
        return null;
    }

    private final void supportLegacyScripts() {
        if (Intrinsics.areEqual(this.getMagicComment("api_version"), "2") ^ true) {
            ClientUtils.getLogger().info("[ScriptAPI] Running script '" + this.scriptFile.getName() + "' with legacy support.");
            URL uRL = LiquidBounce.class.getResource("/assets/minecraft/more/scriptapi/legacy.js");
            Intrinsics.checkExpressionValueIsNotNull(uRL, "");

            Charset charset = Charsets.UTF_8;

            byte[] byArray = TextStreamsKt.readBytes(uRL);

            String legacyScript = new String(byArray, charset);
            try {
                this.scriptEngine.eval(legacyScript);
            } catch (ScriptException exception) {
                throw Throwables.rethrow(exception);
            }
        }
    }

    public final void on(@NotNull String eventName, @NotNull JSObject handler) {
        Intrinsics.checkParameterIsNotNull(eventName, "");
        Intrinsics.checkParameterIsNotNull(handler, "");
        ((Map) this.events).put(eventName, handler);
    }

    public final void onEnable() {
        if (this.state) {
            return;
        }
        this.callEvent("enable");
        this.state = true;
    }

    public final void onDisable() {
        MinecraftInstance it2;
        if (!this.state) {
            return;
        }
        Iterable $this$forEach$iv = this.registeredModules;

        for (Object element$iv : $this$forEach$iv) {
            it2 = (Module) element$iv;

            LiquidBounce.INSTANCE.getModuleManager().unregisterModule((Module) it2);
        }
        $this$forEach$iv = this.registeredCommands;

        for (Object element$iv : $this$forEach$iv) {
            it2 = (Command) element$iv;

            LiquidBounce.INSTANCE.getCommandManager().be((Command) it2);
        }
        this.callEvent("disable");
        this.state = false;
    }

    public final void recoveredMethod_1924382f2ecc(@NotNull String scriptFile) {
        Intrinsics.checkParameterIsNotNull(scriptFile, "");
        try {
            this.scriptEngine.eval(FilesKt.readText(new File(LiquidBounce.INSTANCE.getScriptManager().getScriptsFolder(), scriptFile), Charsets.UTF_8));
        } catch (ScriptException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    private static List kotlinSplitIgnoreCaseDefault(
            CharSequence receiver, String[] delimiters, boolean ignoreCaseIgnored, int limit) {
        return StringsKt.split(receiver, delimiters, false, limit);
    }

    private final void callEvent(String eventName) {
        try {
            JSObject jSObject = this.events.get(eventName);
            if (jSObject != null) {
                jSObject.call(null, new Object[0]);
            }
        } catch (Throwable throwable) {
            Logger logger = ClientUtils.getLogger();
            StringBuilder textBuilder = new StringBuilder().append("[ScriptAPI] Exception in script '");
            String scriptName = this.scriptName;
            if (scriptName == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            logger.error(textBuilder.append(scriptName).append("'!").toString(), throwable);
        }
    }

    @NotNull
    public final File getScriptFile() {
        return this.scriptFile;
    }

    public Script(@NotNull File scriptFile) {
        Object value;

        List list;
        Intrinsics.checkParameterIsNotNull(scriptFile, "");
        this.scriptFile = scriptFile;
        this.scriptText = FilesKt.readText(this.scriptFile, Charsets.UTF_8);
        this.events = new HashMap();
        Script script = this;
        this.registeredModules = list = (List) new ArrayList();
        script = this;
        this.registeredCommands = list = (List) new ArrayList();
        value = this.getMagicComment("engine_flags");
        if (!(value == null
                || (value = StringsKt.split((CharSequence) value, new String[] {","}, false, 0))
                        == null)) {
            String[] stringArray = (String[]) ((Collection) value).toArray(new String[0]);
            if (stringArray == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            value = stringArray;
            if (stringArray == null) {
                value = new String[] {};
            }
        } else {
            value = new String[] {};
        }

        String[] engineFlags = (String[]) value;
        ScriptEngine scriptEngine = new NashornScriptEngineFactory().getScriptEngine(Arrays.copyOf(engineFlags, engineFlags.length));
        Intrinsics.checkExpressionValueIsNotNull(scriptEngine, "");
        this.scriptEngine = scriptEngine;
        this.scriptEngine.put("Chat", StaticClass.forClass(Chat.class));
        this.scriptEngine.put("Setting", StaticClass.forClass(Setting.class));
        this.scriptEngine.put("Item", StaticClass.forClass(Item.class));
        this.scriptEngine.put("mc", MinecraftInstance.mc);
        this.scriptEngine.put("moduleManager", LiquidBounce.INSTANCE.getModuleManager());
        this.scriptEngine.put("commandManager", LiquidBounce.INSTANCE.getCommandManager());
        this.scriptEngine.put("scriptManager", LiquidBounce.INSTANCE.getScriptManager());
        this.scriptEngine.put("registerScript", new RegisterScript());
        this.supportLegacyScripts();
        try {
            this.scriptEngine.eval(this.scriptText);
        } catch (ScriptException exception) {
            throw Throwables.rethrow(exception);
        }
        this.callEvent("load");
    }

    public final class RegisterScript implements Function<JSObject, Script> {
        @Override
        @NotNull
        public Script apply(@NotNull JSObject scriptObject) {
            Intrinsics.checkParameterIsNotNull(scriptObject, "");
            Object member = scriptObject.getMember("name");
            if (member == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            Script.this.setScriptName((String) member);
            Object member2 = scriptObject.getMember("version");
            if (member2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            Script.this.setScriptVersion((String) member2);
            Object value = ScriptUtils.convert((Object) scriptObject.getMember("authors"), String[].class);
            if (value == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            Script.this.setScriptAuthors((String[]) value);
            return Script.this;
        }
    }
}
