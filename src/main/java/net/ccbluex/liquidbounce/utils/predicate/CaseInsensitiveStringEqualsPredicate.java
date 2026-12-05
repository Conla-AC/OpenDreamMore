package net.ccbluex.liquidbounce.utils.predicate;

import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

public final class CaseInsensitiveStringEqualsPredicate implements Predicate {
    final String the;

    public boolean test(Object value) {
        return this.the((String) value);
    }

    public final boolean the(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        return StringsKt__StringsJVMKt.equals(text, this.the, true);
    }

    public CaseInsensitiveStringEqualsPredicate(String text) {
        this.the = text;
    }
}
