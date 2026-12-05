package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerTryToUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerTryUseItemImpl<T extends CPacketPlayerTryUseItem>
        extends PacketImpl<T> implements ICPacketPlayerTryToUseItem {
    @Override
    @NotNull
    public WEnumHand getHand() {
        return WEnumHand.valueOf(((CPacketPlayerTryUseItem) this.getWrapped()).func_187028_a().name());
    }

    public CPacketPlayerTryUseItemImpl(@NotNull T wrapper) {
        super(wrapper);
    }
}
