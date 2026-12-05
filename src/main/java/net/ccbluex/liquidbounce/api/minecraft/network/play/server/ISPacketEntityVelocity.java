package net.ccbluex.liquidbounce.api.minecraft.network.play.server;

public interface ISPacketEntityVelocity {
    public int getMotionX();

    public void setMotionX(int intValue);

    public int getMotionY();

    public void setMotionY(int intValue);

    public int getMotionZ();

    public void setMotionZ(int intValue);

    public int getEntityID();
}
