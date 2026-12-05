package net.ccbluex.liquidbounce.ui.client.multiplayer;

import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IServerData;
import net.ccbluex.liquidbounce.ui.client.mainmenu.CustomMainMenuScreen;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value = Side.CLIENT)
public final class ServerReconnectHelper extends MinecraftInstance {
    public static IServerData the;

    public static void the() {
        if (the != null) {
            MinecraftInstance.mc.displayGuiScreen(
                    MinecraftInstance.classProvider.createGuiConnecting(
                            MinecraftInstance.classProvider.createGuiMultiplayer(MinecraftInstance.classProvider.wrapGuiScreen(new CustomMainMenuScreen())),
                            MinecraftInstance.mc,
                            the));
            return;
        }
    }

    public static boolean the(String text) {
        String text2;

        int intValue = 0;
        String text3 = text2 = "www.hypixel.net";
        for (char c : text3.toCharArray()) {
            if (!text.contains(String.valueOf(c))) continue;
            ++intValue;
        }
        return intValue == text2.length();
    }

    public static String be() {
        if (MinecraftInstance.mc.getTheWorld() == null) return "Singleplayer";
        if (!MinecraftInstance.mc.getTheWorld().isRemote()) {
            return "Singleplayer";
        }
        IServerData iServerData = MinecraftInstance.mc.getCurrentServerData();
        if (iServerData == null) return "Singleplayer";
        return iServerData.getServerIP();
    }
}
