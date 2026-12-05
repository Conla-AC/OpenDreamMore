package net.ccbluex.liquidbounce.api.minecraft.potion;

import org.jetbrains.annotations.NotNull;

public interface IPotionEffect {
    @NotNull
    public String getDurationString();

    public int getAmplifier();

    public int getDuration();

    public int getPotionID();
}
