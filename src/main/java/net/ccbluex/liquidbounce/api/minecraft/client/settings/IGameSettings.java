package net.ccbluex.liquidbounce.api.minecraft.client.settings;

import java.util.Set;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.WEnumPlayerModelParts;
import org.jetbrains.annotations.NotNull;

public interface IGameSettings {
    public boolean getEntityShadows();

    public void setEntityShadows(boolean flag);

    public float getGammaSetting();

    public void setGammaSetting(float floatValue);

    @NotNull
    public Set<WEnumPlayerModelParts> getModelParts();

    public float getMouseSensitivity();

    public int getGuiScale();

    @NotNull
    public IKeyBinding getKeyBindAttack();

    @NotNull
    public IKeyBinding getKeyBindUseItem();

    @NotNull
    public IKeyBinding getKeyBindJump();

    @NotNull
    public IKeyBinding getKeyBindSneak();

    @NotNull
    public IKeyBinding getKeyBindForward();

    @NotNull
    public IKeyBinding getKeyBindBack();

    @NotNull
    public IKeyBinding getKeyBindRight();

    @NotNull
    public IKeyBinding getKeyBindLeft();

    @NotNull
    public IKeyBinding getKeyBindSprint();

    public boolean isKeyDown(@NotNull IKeyBinding keyBinding);

    public void setModelPartEnabled(
            @NotNull WEnumPlayerModelParts wEnumPlayerModelParts, boolean flag);
}
