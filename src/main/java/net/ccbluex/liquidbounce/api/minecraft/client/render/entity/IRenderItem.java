package net.ccbluex.liquidbounce.api.minecraft.client.render.entity;

import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import org.jetbrains.annotations.NotNull;

public interface IRenderItem {
    public float getZLevel();

    public void setZLevel(float floatValue);

    public void renderItemAndEffectIntoGUI(
            @NotNull IItemStack itemStack, int intValue, int intValue2);

    public void renderItemIntoGUI(@NotNull IItemStack itemStack, int intValue, int intValue2);

    public void renderItemOverlays(
            @NotNull IFontRenderer fontRenderer,
            @NotNull IItemStack itemStack,
            int intValue,
            int intValue2);
}
