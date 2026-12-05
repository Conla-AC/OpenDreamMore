package net.ccbluex.liquidbounce.utils.network;

import net.minecraft.client.Minecraft;

public class ServerAddressMatcher {
    public static Minecraft the;

    public static boolean the(String text) {
        if (the.func_71356_B()) {
            return false;
        }

        return ServerAddressMatcher.the.func_147104_D().field_78845_b.toLowerCase().contains(text);
    }

    static {
        Minecraft minecraft;
        the = minecraft = Minecraft.func_71410_x();
    }
}
