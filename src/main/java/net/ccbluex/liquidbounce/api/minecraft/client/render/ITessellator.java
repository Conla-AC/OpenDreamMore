package net.ccbluex.liquidbounce.api.minecraft.client.render;

import org.jetbrains.annotations.NotNull;

public interface ITessellator {
    @NotNull
    public IWorldRenderer getWorldRenderer();

    public void draw();
}
