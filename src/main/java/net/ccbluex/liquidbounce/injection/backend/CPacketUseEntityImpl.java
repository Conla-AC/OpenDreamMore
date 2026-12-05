package net.ccbluex.liquidbounce.injection.backend;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.network.play.client.CPacketUseEntity;
import org.jetbrains.annotations.NotNull;

public final class CPacketUseEntityImpl<T extends CPacketUseEntity> extends PacketImpl<T>
        implements ICPacketUseEntity {
    @Override
    @NotNull
    public ICPacketUseEntity.WAction getAction() {
        ICPacketUseEntity.WAction wAction;
        CPacketUseEntity.Action action2 = ((CPacketUseEntity) this.getWrapped()).func_149565_c();
        Intrinsics.checkExpressionValueIsNotNull((Object) action2, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$7[action2.ordinal()]) {
            case 1:
                {
                    wAction = ICPacketUseEntity.WAction.INTERACT;
                    break;
                }
            case 2:
                {
                    wAction = ICPacketUseEntity.WAction.ATTACK;
                    break;
                }
            case 3:
                {
                    wAction = ICPacketUseEntity.WAction.INTERACT_AT;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wAction;
    }

    public CPacketUseEntityImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
