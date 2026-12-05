package net.ccbluex.liquidbounce.api.minecraft.client.settings;

public interface IKeyBinding {
    public int getKeyCode();

    public boolean getPressed();

    public void setPressed(boolean flag);

    public boolean isKeyDown();

    public void onTick(int intValue);
}
