package net.ccbluex.liquidbounce.utils.function;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class AlwaysEnabledPredicate extends Lambda implements Function0 {
    public static final AlwaysEnabledPredicate the;

    public Object invoke() {
        return this.the();
    }

    public final boolean the() {
        return true;
    }

    AlwaysEnabledPredicate() {
        super(0);
    }

    static {
        the = new AlwaysEnabledPredicate();
    }
}
