package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

public final class LowercaseValueNameFunction extends Lambda implements Function1 {
    public static final LowercaseValueNameFunction the;

    public Object invoke(Object value) {
        return this.the((Value) value);
    }

    @NotNull
    public final String the(@NotNull Value value2) {
        Intrinsics.checkParameterIsNotNull(value2, "");

        String name = value2.getName();
        if (name != null) {
            String text = name.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            return text;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    LowercaseValueNameFunction() {
        super(1);
    }

    static {
        the = new LowercaseValueNameFunction();
    }
}
