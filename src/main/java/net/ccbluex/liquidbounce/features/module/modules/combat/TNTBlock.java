package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "TNTBlock",
        description = "Automatically blocks with your sword when TNT around you explodes.",
        category = ModuleCategory.COMBAT)
public final class TNTBlock extends Module {
    private final IntegerValue fuseValue;
    private final FloatValue rangeValue;
    private final BoolValue autoSwordValue;
    private boolean blocked;

    @EventTarget
    public final void onMotionUpdate(@Nullable MotionEvent motionEvent) {
        byte byteValue = -1;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            IWorldClient world = MinecraftInstance.mc.getTheWorld();
            if (world != null) {
                for (IEntity entity : world.getLoadedEntityList()) {
                    if (MinecraftInstance.classProvider.isEntityTNTPrimed(entity)
                            && player.getDistanceToEntity(entity)
                                    <= ((Number) this.rangeValue.get()).floatValue()
                            && entity.asEntityTNTPrimed().getFuse()
                                    <= ((Number) this.fuseValue.get()).intValue()) {
                        if ((Boolean) this.autoSwordValue.get()) {
                            int currentItem = byteValue;
                            float floatValue = 1.0F;
                            int intValue = 0;

                            byte byteValue2 = 8;

                            for (; (intValue <= byteValue2); intValue++) {
                                IItemStack itemStack = player.getInventory().getStackInSlot(intValue);
                                if (itemStack != null
                                        && MinecraftInstance.classProvider.isItemSword(itemStack.getItem())) {
                                    IItem item = itemStack.getItem();
                                    if (item == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    float damageVsEntity = item.asItemSword().getDamageVsEntity() + 4.0F;
                                    if (damageVsEntity > floatValue) {
                                        floatValue = damageVsEntity;
                                        currentItem = intValue;
                                    }
                                }
                            }

                            if (currentItem != byteValue
                                    && currentItem != player.getInventory().getCurrentItem()) {
                                player.getInventory().setCurrentItem(currentItem);
                                MinecraftInstance.mc.getPlayerController().updateController();
                            }
                        }

                        if (player.getHeldItem() != null) {
                            IClassProvider classProvider = MinecraftInstance.classProvider;
                            IItemStack itemStack2 = player.getHeldItem();
                            if (itemStack2 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (classProvider.isItemSword(itemStack2.getItem())) {
                                MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().setPressed(true);

                                this.blocked = true;
                            }
                        }

                        return;
                    }
                }

                if (this.blocked
                        && !MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindUseItem())) {
                    MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().setPressed(false);

                    this.blocked = false;
                }
            }
        }
    }

    public TNTBlock() {
        this.fuseValue = new IntegerValue("Fuse", 10, 0, 80);
        this.rangeValue = new FloatValue("Range", 9.0F, 1.0f, 20.0F);
        this.autoSwordValue = new BoolValue("AutoSword", true);
    }
}
