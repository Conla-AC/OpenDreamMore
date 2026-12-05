package net.ccbluex.liquidbounce.features.module.modules.hyt;

import net.ccbluex.liquidbounce.utils.ClientUtils;

public final class HytBotExpiryNotice10sTask implements Runnable {
    final String the;

    @Override
    public final void run() {
        try {
            Thread.sleep(10000L);

            ClientUtils.displayChatMessage("§7[§8§6More§7]§fDeleted HYT Bot:" + this.the);
        } catch (InterruptedException interruptedException) {
            InterruptedException interruptedException2;

            ((Throwable) (interruptedException2 = interruptedException)).printStackTrace();
        }
    }

    public HytBotExpiryNotice10sTask(String text) {
        this.the = text;
    }
}
