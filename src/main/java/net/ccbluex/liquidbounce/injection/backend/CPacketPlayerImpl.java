package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayer;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerImpl<T extends CPacketPlayer> extends PacketImpl<T>
        implements ICPacketPlayer {
    @Override
    public double getX() {
        return ((CPacketPlayer) this.getWrapped()).field_149479_a;
    }

    @Override
    public void setX(double value2) {
        ((CPacketPlayer) this.getWrapped()).field_149479_a = value2;
    }

    @Override
    public double getY() {
        return ((CPacketPlayer) this.getWrapped()).field_149477_b;
    }

    @Override
    public void setY(double value2) {
        ((CPacketPlayer) this.getWrapped()).field_149477_b = value2;
    }

    @Override
    public double getZ() {
        return ((CPacketPlayer) this.getWrapped()).field_149478_c;
    }

    @Override
    public void setZ(double value2) {
        ((CPacketPlayer) this.getWrapped()).field_149478_c = value2;
    }

    @Override
    public float getYaw() {
        return ((CPacketPlayer) this.getWrapped()).field_149476_e;
    }

    @Override
    public void setYaw(float value2) {
        ((CPacketPlayer) this.getWrapped()).field_149476_e = value2;
    }

    @Override
    public float getPitch() {
        return ((CPacketPlayer) this.getWrapped()).field_149473_f;
    }

    @Override
    public void setPitch(float value2) {
        ((CPacketPlayer) this.getWrapped()).field_149473_f = value2;
    }

    @Override
    public boolean getOnGround() {
        return ((CPacketPlayer) this.getWrapped()).field_149474_g;
    }

    @Override
    public void setOnGround(boolean value2) {
        ((CPacketPlayer) this.getWrapped()).field_149474_g = value2;
    }

    public boolean getRotating() {
        return ((CPacketPlayer) this.getWrapped()).field_149481_i;
    }

    @Override
    public boolean isRotating() {
        return this.getRotating();
    }

    @Override
    public void setRotating(boolean value2) {
        ((CPacketPlayer) this.getWrapped()).field_149481_i = value2;
    }

    public CPacketPlayerImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
