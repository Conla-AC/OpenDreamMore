package net.ccbluex.liquidbounce.features.module.modules.player;

import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.ItemImplKt;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

@ModuleInfo(name = "AntiLeave", description = "Pass", category = ModuleCategory.PLAYER)
public class AutoLeave extends Module {
    private final BoolValue runningTalkValue;
    private final TextValue runawayWordValue;
    private final TextValue leaveCommandValue;
    private final BoolValue keepArmorValue;
    private final BoolValue noChainArmorValue;
    private final FloatValue healthValue;

    public AutoLeave() {
        this.runningTalkValue = new BoolValue("Running-talk", true);
        this.runawayWordValue = new TextValue("Runaway-word", "[More] 拜拜了您嘞");
        this.leaveCommandValue = new TextValue("Leave-command", "/hub");
        this.keepArmorValue = new BoolValue("Keep-Armor", true);
        this.noChainArmorValue = new BoolValue("No-Chain-Armor", true);
        this.healthValue = new FloatValue("Health", 7.0F, 0.0f, 20.0F);
    }

    private boolean the(IItem iItem) {
        Item item = ItemImplKt.unwrap(iItem);

        if (item == Items.field_151020_U) return false;

        if (item == Items.field_151029_X) return false;

        if (item == Items.field_151023_V) return false;

        return item != Items.field_151022_W;
    }

    private void the(int intValue) {
        boolean flag;
        if (MinecraftInstance.mc.getThePlayer() == null
                || MinecraftInstance.mc.getTheWorld() == null) {
            return;
        }
        if (intValue != -1) {
            flag = !(MinecraftInstance.mc2.field_71462_r instanceof GuiInventory);
            if (flag) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketEntityAction(MinecraftInstance.mc.getThePlayer(), ICPacketEntityAction.WAction.OPEN_INVENTORY));
            }
            if (!(((Boolean) ((Value) this.noChainArmorValue).get()).booleanValue()
                    && (MinecraftInstance.mc.getThePlayer().getInventory().armorItemInSlot(intValue).getItem()
                                    == null
                            || !this.the(MinecraftInstance.mc.getThePlayer().getInventory().armorItemInSlot(intValue).getItem())))) {
                MinecraftInstance.mc.getPlayerController().windowClick(
                                MinecraftInstance.mc.getThePlayer().getInventoryContainer().getWindowId(),
                                intValue,
                                0,
                                1,
                                MinecraftInstance.mc.getThePlayer());
            }
            if (flag) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
            }
        }
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        if (MinecraftInstance.mc.getThePlayer() == null) return;
        if (MinecraftInstance.mc.getTheWorld() != null) {
            Float f = (Float) ((Value) this.healthValue).get();
            if (!(MinecraftInstance.mc.getThePlayer().getHealth() <= ((Number) f).floatValue())) {
                return;
            }

            if (((Boolean) ((Value) this.runningTalkValue).get()).booleanValue()) {
                TextValue textValue = this.runawayWordValue;
                MinecraftInstance.mc.getThePlayer().sendChatMessage((String)((Value) textValue).get());
            }

            if (((Boolean) ((Value) this.keepArmorValue).get()).booleanValue()) {
                for (int i = 0; i < 4; ++i) {
                    this.the(8 - (3 - i));
                }
            }

            TextValue textValue = this.leaveCommandValue;
            MinecraftInstance.mc.getThePlayer().sendChatMessage((String) ((Value) textValue).get());
            return;
        }
    }
}
