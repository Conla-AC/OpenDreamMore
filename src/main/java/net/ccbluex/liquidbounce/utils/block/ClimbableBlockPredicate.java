package net.ccbluex.liquidbounce.utils.block;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.Nullable;

public final class ClimbableBlockPredicate extends Lambda implements Function1 {
    public static final ClimbableBlockPredicate the;

    public Object invoke(Object value) {
        return this.the((IBlock) value);
    }

    public final boolean the(@Nullable IBlock iBlock) {

        if (MinecraftInstance.classProvider.isBlockLadder(iBlock)) {
            return true;
        }
        return MinecraftInstance.classProvider.isBlockVine(iBlock);
    }

    ClimbableBlockPredicate() {
        super(1);
    }

    static {
        the = new ClimbableBlockPredicate();
    }
}
