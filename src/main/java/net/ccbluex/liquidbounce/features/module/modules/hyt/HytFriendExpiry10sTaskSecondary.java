package net.ccbluex.liquidbounce.features.module.modules.hyt;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.utils.ClientUtils;

public final class HytFriendExpiry10sTaskSecondary implements Runnable {
    final String the;

    @Override
    public final void run() {
        try {
            Thread.sleep(10000L);

            FileManager must2 = LiquidBounce.INSTANCE.to();

            String text = this.the;

            must2.it.removeFriend(text);

            ClientUtils.displayChatMessage("§7[§8§6More§7]§fDeleted HYT Bot:" + this.the);
        } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }

    public HytFriendExpiry10sTaskSecondary(String text) {
        this.the = text;
    }
}
