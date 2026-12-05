package net.ccbluex.liquidbounce.utils.reflect;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ClassLookupCache {
    private static final Map<String, Boolean> be;
    public static final ClassLookupCache the;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @JvmStatic
    public static final boolean the(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        if (be.containsKey(text)) {
            Boolean value = be.get(text);
            if (value == null) {
                Intrinsics.throwNpe();
            }
            return value.booleanValue();
        }
        try {
            Class.forName(text);
            be.put(text, true);
            return true;
        } catch (ClassNotFoundException exception) {
            be.put(text, false);
            return false;
        }
    }

    public final boolean the() {
        return ClassLookupCache.the("net.minecraftforge.common.MinecraftForge");
    }

    private ClassLookupCache() {}

    static {
        ClassLookupCache whole2;
        the = whole2 = new ClassLookupCache();

        be = new LinkedHashMap();
    }
}
