package net.ccbluex.liquidbounce.script.remapper.injection.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;

public final class NodeUtils {
    public static final NodeUtils INSTANCE;

    @NotNull
    public final InsnList toNodes(AbstractInsnNode... nodes) {
        Intrinsics.checkParameterIsNotNull(nodes, "");
        InsnList insnList = new InsnList();
        for (AbstractInsnNode node : nodes) {
            insnList.add(node);
        }
        return insnList;
    }

    private NodeUtils() {}

    static {
        NodeUtils nodeUtils;
        INSTANCE = nodeUtils = new NodeUtils();
    }
}
