package net.ccbluex.liquidbounce.script.remapper.injection.transformers.handlers;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.script.remapper.Remapper;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;

public final class AbstractJavaLinkerHandler {
    public static final AbstractJavaLinkerHandler INSTANCE;

    @JvmStatic
    @NotNull
    public static final String addMember(
            @NotNull Class<?> type,
            @NotNull String name,
            @NotNull AccessibleObject accessibleObject) {
        Intrinsics.checkParameterIsNotNull(type, "");
        Intrinsics.checkParameterIsNotNull(name, "");
        Intrinsics.checkParameterIsNotNull(accessibleObject, "");
        if (!(accessibleObject instanceof Method)) {
            return name;
        }
        Class<?> currentClass = type;
        while (Intrinsics.areEqual(currentClass.getName(), "java.lang.Object") ^ true) {
            String methodDescriptor = Type.getMethodDescriptor((Method) accessibleObject);
            Intrinsics.checkExpressionValueIsNotNull(methodDescriptor, "");
            String remapped = Remapper.INSTANCE.remapMethod(currentClass, name, methodDescriptor);
            if (Intrinsics.areEqual(remapped, name) ^ true) {
                return remapped;
            }
            if (currentClass.getSuperclass() == null) break;
            Intrinsics.checkExpressionValueIsNotNull(currentClass.getSuperclass(), "");
        }
        return name;
    }

    @JvmStatic
    @NotNull
    public static final String addMember(@NotNull Class<?> type, @NotNull String name) {
        Intrinsics.checkParameterIsNotNull(type, "");
        Intrinsics.checkParameterIsNotNull(name, "");
        Class<?> currentClass = type;
        while (Intrinsics.areEqual(currentClass.getName(), "java.lang.Object") ^ true) {
            String remapped = Remapper.INSTANCE.remapField(currentClass, name);
            if (Intrinsics.areEqual(remapped, name) ^ true) {
                return remapped;
            }
            if (currentClass.getSuperclass() == null) break;
            Intrinsics.checkExpressionValueIsNotNull(currentClass.getSuperclass(), "");
        }
        return name;
    }

    @JvmStatic
    @NotNull
    public static final String setPropertyGetter(@NotNull Class<?> type, @NotNull String name) {
        Intrinsics.checkParameterIsNotNull(type, "");
        Intrinsics.checkParameterIsNotNull(name, "");
        Class<?> currentClass = type;
        while (Intrinsics.areEqual(currentClass.getName(), "java.lang.Object") ^ true) {
            String remapped = Remapper.INSTANCE.remapField(currentClass, name);
            if (Intrinsics.areEqual(remapped, name) ^ true) {
                return remapped;
            }
            if (currentClass.getSuperclass() == null) break;
            Intrinsics.checkExpressionValueIsNotNull(currentClass.getSuperclass(), "");
        }
        return name;
    }

    private AbstractJavaLinkerHandler() {}

    static {
        AbstractJavaLinkerHandler abstractJavaLinkerHandler;
        INSTANCE = abstractJavaLinkerHandler = new AbstractJavaLinkerHandler();
    }
}
