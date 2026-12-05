package net.ccbluex.liquidbounce.event;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockBBEvent extends Event {
    private final int the;
    private final int be;
    private final int and;
    @NotNull private final IBlock block;
    @Nullable private IAxisAlignedBB boundingBox;

    public final int the() {
        return this.the;
    }

    public final int be() {
        return this.be;
    }

    public final int and() {
        return this.and;
    }

    @NotNull
    public final IBlock getBlock() {
        return this.block;
    }

    @Nullable
    public final IAxisAlignedBB getBoundingBox() {
        return this.boundingBox;
    }

    public final void setBoundingBox(@Nullable IAxisAlignedBB iAxisAlignedBB) {
        this.boundingBox = iAxisAlignedBB;
    }

    public BlockBBEvent(
            @NotNull WBlockPos wBlockPos,
            @NotNull IBlock iBlock,
            @Nullable IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        Intrinsics.checkParameterIsNotNull(iBlock, "");
        this.block = iBlock;
        this.boundingBox = iAxisAlignedBB;

        this.the = ((WVec3i) wBlockPos).getX();

        this.be = ((WVec3i) wBlockPos).getY();

        this.and = ((WVec3i) wBlockPos).getZ();
    }
}
