package net.ccbluex.liquidbounce.utils;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.minecraft.client.Minecraft;

public class MinecraftInstance {
    public static final IMinecraft mc;
    protected static final Minecraft minecraft;
    public static final IClassProvider classProvider;
    protected static final IExtractedFunctions functions;
    public static final Minecraft mc2;

    static {
        mc = LiquidBounce.wrapper.getMinecraft();
        minecraft = Minecraft.func_71410_x();
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        classProvider = he2.getWrapper().getClassProvider();
        LiquidBounce he3 = LiquidBounce.INSTANCE;
        functions = he3.getWrapper().getFunctions();
        mc2 = Minecraft.func_71410_x();
    }
}
