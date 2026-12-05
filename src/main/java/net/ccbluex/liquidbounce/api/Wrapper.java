package net.ccbluex.liquidbounce.api;

import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.util.IWrappedUser;
import org.jetbrains.annotations.NotNull;

public interface Wrapper {
    @NotNull
    public IClassProvider getClassProvider();

    @NotNull
    public IMinecraft getMinecraft();

    @NotNull
    public IWrappedUser getMicrosoftUser();

    @NotNull
    public IExtractedFunctions getFunctions();
}
