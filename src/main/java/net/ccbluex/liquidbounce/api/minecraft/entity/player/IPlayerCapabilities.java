package net.ccbluex.liquidbounce.api.minecraft.entity.player;

public interface IPlayerCapabilities {
    public boolean getAllowFlying();

    public boolean isFlying();

    public void setFlying(boolean flag);

    public boolean isCreativeMode();
}
