package net.ccbluex.liquidbounce.script;

import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

final class ScriptManager$loadScripts$1 implements FileFilter {
    final ScriptManager this$0;

    public final boolean accept(File it2) {
        Intrinsics.checkExpressionValueIsNotNull(it2, "");
        String name = it2.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "");
        return StringsKt.endsWith(name, ScriptManager.access$getScriptFileExtension$p(this.this$0), false);
    }

    ScriptManager$loadScripts$1(ScriptManager scriptManager) {
        this.this$0 = scriptManager;
    }
}
