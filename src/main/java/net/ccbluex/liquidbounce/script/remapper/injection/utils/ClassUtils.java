package net.ccbluex.liquidbounce.script.remapper.injection.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;

public final class ClassUtils {
    public static final ClassUtils INSTANCE;

    @NotNull
    public final ClassNode toClassNode(@NotNull byte[] bytes) {
        Intrinsics.checkParameterIsNotNull(bytes, "");
        ClassReader classReader = new ClassReader(bytes);
        ClassNode classNode = new ClassNode();
        classReader.accept(classNode, 0);
        return classNode;
    }

    @NotNull
    public final byte[] toBytes(@NotNull ClassNode classNode) {
        Intrinsics.checkParameterIsNotNull(classNode, "");
        ClassWriter classWriter = new ClassWriter(3);
        classNode.accept(classWriter);
        byte[] byArray = classWriter.toByteArray();
        Intrinsics.checkExpressionValueIsNotNull(byArray, "");
        return byArray;
    }

    private ClassUtils() {}

    static {
        ClassUtils classUtils;
        INSTANCE = classUtils = new ClassUtils();
    }
}
