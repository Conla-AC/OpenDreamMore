package net.ccbluex.liquidbounce.injection.backend;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerDiggingImpl<T extends CPacketPlayerDigging> extends PacketImpl<T>
        implements ICPacketPlayerDigging {
    @Override
    @NotNull
    public WBlockPos getPosition() {
        BlockPos blockPos = ((CPacketPlayerDigging) this.getWrapped()).func_179715_a();
        Intrinsics.checkExpressionValueIsNotNull(blockPos, "");
        int intValue = blockPos.func_177958_n();
        BlockPos blockPos2 = ((CPacketPlayerDigging) this.getWrapped()).func_179715_a();
        Intrinsics.checkExpressionValueIsNotNull(blockPos2, "");
        int intValue2 = blockPos2.func_177956_o();
        BlockPos blockPos3 = ((CPacketPlayerDigging) this.getWrapped()).func_179715_a();
        Intrinsics.checkExpressionValueIsNotNull(blockPos3, "");
        return new WBlockPos(intValue, intValue2, blockPos3.func_177952_p());
    }

    @Override
    @NotNull
    public IEnumFacing getFacing() {
        EnumFacing enumFacing = ((CPacketPlayerDigging) this.getWrapped()).func_179714_b();
        Intrinsics.checkExpressionValueIsNotNull(enumFacing, "");

        return new EnumFacingImpl(enumFacing);
    }

    @Override
    @NotNull
    public ICPacketPlayerDigging.WAction getAction() {
        ICPacketPlayerDigging.WAction wAction;
        CPacketPlayerDigging.Action action2 = ((CPacketPlayerDigging) this.getWrapped()).func_180762_c();
        Intrinsics.checkExpressionValueIsNotNull((Object) action2, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$9[action2.ordinal()]) {
            case 1:
                {
                    wAction = ICPacketPlayerDigging.WAction.ABORT_DESTROY_BLOCK;
                    break;
                }
            case 2:
                {
                    wAction = ICPacketPlayerDigging.WAction.DROP_ALL_ITEMS;
                    break;
                }
            case 3:
                {
                    wAction = ICPacketPlayerDigging.WAction.DROP_ITEM;
                    break;
                }
            case 4:
                {
                    wAction = ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM;
                    break;
                }
            case 5:
                {
                    wAction = ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK;
                    break;
                }
            case 6:
                {
                    wAction = ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK;
                    break;
                }
            case 7:
                {
                    wAction = ICPacketPlayerDigging.WAction.SWAP_HELD_ITEMS;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wAction;
    }

    public CPacketPlayerDiggingImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
