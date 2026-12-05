package net.ccbluex.liquidbounce.utils;

import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class CredentialQueryFunction extends Lambda implements Function2 {
    public static final CredentialQueryFunction the;

    public Object invoke(Object value, Object value2) {
        Map map = (Map) value2;

        return this.the((String) value, map);
    }

    @NotNull
    public final String the(@NotNull String text, @NotNull Map map) {
        return "OFFLINE";
    }

    CredentialQueryFunction() {
        super(2);
    }

    static {
        the = new CredentialQueryFunction();
    }
}
