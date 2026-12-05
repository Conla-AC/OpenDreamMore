package net.ccbluex.liquidbounce.features.module.modules.hyt;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ArraylistModuleWidthComparator;
import net.ccbluex.liquidbounce.utils.ClientUtils;

public final class HytFriendExpiry10sTaskPrimary implements Runnable {
    final String the;

    @Override
    public final void run() {
        try {
            Thread.sleep(10000L);

            FileManager must2 = LiquidBounce.INSTANCE.to();

            String text = this.the;

            must2.it.removeFriend(text);

            ClientUtils.displayChatMessage("§7[§8§6More§7]§fDeleted HYT Bot:" + this.the);
            return;
        } catch (InterruptedException interruptedException) {
            InterruptedException interruptedException2;

            ((Throwable) (interruptedException2 = interruptedException)).printStackTrace();
            return;
        }
    }

    public HytFriendExpiry10sTaskPrimary(String text) {
        this.the = text;
    }

    public static Throwable kn(Throwable throwable) {
        if (ArraylistModuleWidthComparator.jn != null) {
            Throwable throwable2;
            ArraylistModuleWidthComparator.jn = throwable2 = throwable;
        }
        return throwable;
    }
}
