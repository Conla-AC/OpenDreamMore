package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.Iterator;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.TextEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.minecraft.entity.player.EntityPlayer;

@ModuleInfo(
        name = "MoreChecker",
        description = "Check all players using DreamMore",
        category = ModuleCategory.MISC)
public class MoreChecker extends Module {
    private final BoolValue the;

    public MoreChecker() {
        this.the = new MoreChecker$AutoFriendsValue(this, "Auto-Friends", true);
    }

    @EventTarget
    public void onText(TextEvent textEvent) {
        if (textEvent.getText() == null) {
            return;
        }

        if (textEvent.getText().contains("服务器IP")) {
            return;
        }
        if (MinecraftInstance.mc2.field_71439_g == null) {
            return;
        }
        Iterator iterator2 = MinecraftInstance.mc2.field_71441_e.field_73010_i.iterator();
        while (iterator2.hasNext()) {
            EntityPlayer entityPlayer = (EntityPlayer) iterator2.next();

            if (!(entityPlayer instanceof EntityPlayer)) {
                continue;
            }

            String displayNameString = entityPlayer.getDisplayNameString();

            if (!textEvent.getText().contains(displayNameString)
                    || !LiquidBounce.getMoreUsers().contains(entityPlayer.getDisplayNameString())) {
                continue;
            }

            String text = "§f[§bMore IRC§f] " + entityPlayer.getDisplayNameString();
            String displayNameString2 = entityPlayer.getDisplayNameString();

            textEvent.setText(textEvent.getText().replaceAll(displayNameString2, text));
        }
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {}

    @Override
    public void onDisable() {}

    public BoolValue the() {
        return this.the;
    }
}
