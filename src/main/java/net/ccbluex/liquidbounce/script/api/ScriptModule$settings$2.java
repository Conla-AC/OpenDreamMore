package net.ccbluex.liquidbounce.script.api;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

final class ScriptModule$settings$2 extends Lambda<LinkedHashMap<String, Value<?>>>
        implements Function0<LinkedHashMap<String, Value<?>>> {
    final ScriptModule this$0;

    @NotNull
    public final LinkedHashMap<String, Value<?>> invoke() {
        return ScriptModule.access$get_values$p(this.this$0);
    }

    ScriptModule$settings$2(ScriptModule scriptModule) {
        super(0);
        this.this$0 = scriptModule;
    }
}
