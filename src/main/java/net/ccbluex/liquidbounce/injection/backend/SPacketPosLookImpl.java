package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketPosLook;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import org.jetbrains.annotations.NotNull;

public final class SPacketPosLookImpl<T extends SPacketPlayerPosLook> extends PacketImpl<T>
        implements ISPacketPosLook {
    @Override
    public float getYaw() {
        return ((SPacketPlayerPosLook) this.getWrapped()).field_148936_d;
    }

    @Override
    public void setYaw(float value2) {
        ((SPacketPlayerPosLook) this.getWrapped()).field_148936_d = value2;
    }

    @Override
    public float getPitch() {
        return ((SPacketPlayerPosLook) this.getWrapped()).field_148937_e;
    }

    @Override
    public void setPitch(float value2) {
        ((SPacketPlayerPosLook) this.getWrapped()).field_148937_e = value2;
    }

    public SPacketPosLookImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
