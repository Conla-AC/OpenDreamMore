package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketAnimation;
import net.minecraft.network.play.server.SPacketAnimation;
import org.jetbrains.annotations.NotNull;

public final class SPacketAnimationImpl<T extends SPacketAnimation> extends PacketImpl<T>
        implements ISPacketAnimation {
    @Override
    public int getAnimationType() {
        return ((SPacketAnimation) this.getWrapped()).func_148977_d();
    }

    @Override
    public int getEntityID() {
        return ((SPacketAnimation) this.getWrapped()).func_148978_c();
    }

    public SPacketAnimationImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
