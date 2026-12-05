package net.ccbluex.liquidbounce.script.api;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

public final class ScriptCommand extends Command {
    private final HashMap<String, JSObject> events;
    private final JSObject commandObject;

    public final void on(@NotNull String eventName, @NotNull JSObject handler) {
        Intrinsics.checkParameterIsNotNull(eventName, "");
        Intrinsics.checkParameterIsNotNull(handler, "");
        ((Map) this.events).put(eventName, handler);
    }

    @Override
    public void execute(@NotNull String[] args) {
        Intrinsics.checkParameterIsNotNull(args, "");
        try {
            JSObject jSObject = this.events.get("execute");
            if (jSObject != null) {
                jSObject.call((Object) this.commandObject, args);
            }
        } catch (Throwable throwable) {
            ClientUtils.getLogger().error("[ScriptAPI] Exception in command '" + this.getCommand() + "'!", throwable);
        }
    }

    private static Object checkedCommandName(JSObject commandObject) {
        Intrinsics.checkParameterIsNotNull(commandObject, "");
        Object name = commandObject.getMember("name");
        if (name == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        return name;
    }

    private static String[] commandAliases(JSObject commandObject) {
        Object converted = ScriptUtils.convert((Object) commandObject.getMember("aliases"), String[].class);
        if (converted == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<out kotlin.String>");
        }
        return (String[]) converted;
    }

    public ScriptCommand(@NotNull JSObject commandObject) {
        this(commandObject, checkedCommandName(commandObject), commandAliases(commandObject));
    }

    private ScriptCommand(JSObject commandObject, Object name, String[] aliases) {
        super((String) name, Arrays.copyOf(aliases, aliases.length));
        this.commandObject = commandObject;
        this.events = new HashMap();
    }
}
