package net.ccbluex.liquidbounce.api.minecraft.util;

import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import org.jetbrains.annotations.Nullable;

public interface IChatStyle {
    @Nullable
    public IClickEvent getChatClickEvent();

    public void setChatClickEvent(@Nullable IClickEvent clickEvent);

    public boolean getUnderlined();

    public void setUnderlined(boolean flag);

    @Nullable
    public WEnumChatFormatting getColor();

    public void setColor(@Nullable WEnumChatFormatting wEnumChatFormatting);
}
