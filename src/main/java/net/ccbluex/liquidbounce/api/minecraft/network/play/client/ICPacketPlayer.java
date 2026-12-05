package net.ccbluex.liquidbounce.api.minecraft.network.play.client;

import kotlin.jvm.JvmName;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;

public interface ICPacketPlayer extends IPacket {
    public double getX();

    public void setX(double doubleValue);

    public double getY();

    public void setY(double doubleValue);

    public double getZ();

    public void setZ(double doubleValue);

    public float getYaw();

    public void setYaw(float floatValue);

    public float getPitch();

    public void setPitch(float floatValue);

    public boolean getOnGround();

    public void setOnGround(boolean flag);

    @JvmName(name = "isRotating")
    public boolean isRotating();

    public void setRotating(boolean flag);
}
