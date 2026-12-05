package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntityVelocity;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import org.jetbrains.annotations.NotNull;

public final class SPacketEntityVelocityImpl<T extends SPacketEntityVelocity> extends PacketImpl<T>
        implements ISPacketEntityVelocity {
    @Override
    public int getMotionX() {
        return ((SPacketEntityVelocity) this.getWrapped()).field_149415_b;
    }

    @Override
    public void setMotionX(int value2) {
        ((SPacketEntityVelocity) this.getWrapped()).field_149415_b = value2;
    }

    @Override
    public int getMotionY() {
        return ((SPacketEntityVelocity) this.getWrapped()).field_149416_c;
    }

    @Override
    public void setMotionY(int value2) {
        ((SPacketEntityVelocity) this.getWrapped()).field_149416_c = value2;
    }

    @Override
    public int getMotionZ() {
        return ((SPacketEntityVelocity) this.getWrapped()).field_149414_d;
    }

    @Override
    public void setMotionZ(int value2) {
        ((SPacketEntityVelocity) this.getWrapped()).field_149414_d = value2;
    }

    @Override
    public int getEntityID() {
        return ((SPacketEntityVelocity) this.getWrapped()).func_149412_c();
    }

    public SPacketEntityVelocityImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
