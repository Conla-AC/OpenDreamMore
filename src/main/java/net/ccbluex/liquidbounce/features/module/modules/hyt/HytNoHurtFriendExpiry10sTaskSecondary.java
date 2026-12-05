package net.ccbluex.liquidbounce.features.module.modules.hyt;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.value.Value;

public final class HytNoHurtFriendExpiry10sTaskSecondary implements Runnable {
    final HytNoHurt the;
    final String be;

    @Override
    public final void run() {
        InterruptedException interruptedException;
        try {
            Thread.sleep(10000L);

            FileManager must2 = LiquidBounce.INSTANCE.to();

            String text = this.be;

            must2.it.removeFriend(text);

            if (!((Boolean) ((Value) HytNoHurt.the(this.the)).get()).booleanValue()) {
                return;
            }

            ClientUtils.displayChatMessage("§8[§c§lMore提醒您§8]§c§d删除无敌人：" + this.be);
            return;
        } catch (InterruptedException interruptedException2) {
            interruptedException = interruptedException2;
        }

        ((Throwable) interruptedException).printStackTrace();
    }

    public HytNoHurtFriendExpiry10sTaskSecondary(HytNoHurt hytNoHurt, String text) {
        this.the = hytNoHurt;
        this.be = text;
    }
}
