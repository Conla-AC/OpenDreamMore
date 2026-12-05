package net.ccbluex.liquidbounce.api.minecraft.client.entity;

import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovementInput;
import org.jetbrains.annotations.NotNull;

public interface IEntityPlayerSP extends IAbstractClientPlayer {
    public int getHorseJumpPowerCounter();

    public void setHorseJumpPowerCounter(int intValue);

    public float getHorseJumpPower();

    public void setHorseJumpPower(float floatValue);

    @NotNull
    public IINetHandlerPlayClient getSendQueue();

    @NotNull
    public IMovementInput getMovementInput();

    public boolean isHandActive();

    public boolean getServerSprintState();

    public void setServerSprintState(boolean flag);

    public void sendChatMessage(@NotNull String text);

    public void respawnPlayer();

    public void addChatMessage(@NotNull IIChatComponent iiChatComponent);

    public void closeScreen();
}
