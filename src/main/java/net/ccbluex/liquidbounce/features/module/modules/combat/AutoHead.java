package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IKeyBinding;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IInventoryPlayer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;

@ModuleInfo(name = "AutoHead", description = "faq", category = ModuleCategory.COMBAT)
public final class AutoHead extends Module {
    private boolean the;
    private int switched;
    private boolean and;
    private final DualClockTimer of;
    private final BoolValue eatHeadValue;
    private final BoolValue eatApplesValue;
    private final FloatValue health;
    private final IntegerValue delay;

    public final boolean the() {
        return this.and;
    }

    public final void setDoingStuff(boolean flag) {
        this.and = flag;
    }

    @Override
    public void onEnable() {
        this.and = false;

        this.the = this.and;

        this.switched = -1;

        this.of.and();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        this.and = false;

        if (this.the) {
            this.and();
            this.of();
        }
        super.onDisable();
    }

    private final void and() {
        IKeyBinding iKeyBinding;

        if (MinecraftInstance.mc.getGameSettings() != null
                && (iKeyBinding = MinecraftInstance.mc.getGameSettings().getKeyBindUseItem())
                        != null) {
            iKeyBinding.setPressed(false);
        }
    }

    @EventTarget
    public final void onUpdate(@Nullable MotionEvent motionEvent) {
        int itemFromHotbar;

        if (MinecraftInstance.mc.getThePlayer() != null) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            IInventoryPlayer inventory = player.getInventory();
            if (inventory != null) {
                this.and = false;
                if (!Mouse.isButtonDown(0) && !Mouse.isButtonDown(1)) {
                    IKeyBinding keyBindUseItem = MinecraftInstance.mc.getGameSettings().getKeyBindUseItem();
                    DualClockTimer dualClockTimer = this.of;

                    double doubleValue = ((Number) this.delay.get()).intValue();

                    if (dualClockTimer.the(doubleValue)) {
                        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        if (!player2.getCapabilities().isCreativeMode()) {
                            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                            if (player3 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (!player3.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.REGENERATION))) {
                                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                                if (player4 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (!(player4.getHealth()
                                        >= ((Number) this.health.get()).floatValue())) {
                                    int intValue = 0;
                                    byte byteValue = 1;

                                    for (; (intValue <= byteValue); intValue++) {

                                        boolean flag;

                                        flag = intValue != 0;
                                        if (!flag) {
                                            if (!(Boolean) this.eatApplesValue.get()) {
                                                this.the = false;
                                                this.and();
                                                this.of();
                                                continue;
                                            }
                                        } else {
                                            if (!(Boolean) this.eatHeadValue.get()) {
                                                continue;
                                            }
                                        }

                                        int currentItem;
                                        if (!flag) {
                                            itemFromHotbar = this.getItemFromHotbar(322);
                                        } else {
                                            itemFromHotbar = this.getItemFromHotbar(397);
                                        }

                                        currentItem = itemFromHotbar;
                                        if (currentItem != -1) {
                                            int currentItem2 = inventory.getCurrentItem();

                                            this.and = true;
                                            if (flag) {
                                                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(currentItem));
                                                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                                MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(WEnumHand.MAIN_HAND));
                                                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(currentItem2));

                                                this.of.and();
                                            } else {
                                                inventory.setCurrentItem(currentItem);
                                                keyBindUseItem.setPressed(true);
                                                if (!this.the && this.switched == -1) {
                                                    this.the = true;
                                                    this.switched = currentItem2;
                                                }
                                            }
                                        }
                                    }

                                    return;
                                }
                            }
                        }

                        this.of.and();
                        if (this.the) {
                            this.the = false;
                            this.and();
                            this.of();
                        }
                    } else {
                        this.the = false;
                        this.and();
                        this.of();
                    }
                }
            }
        }
    }

    private final void of() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        IInventoryPlayer iInventoryPlayer = player.getInventory();
        if (iInventoryPlayer == null) {
            return;
        }

        int currentItem = this.switched;
        if (currentItem == -1) {
            return;
        }
        iInventoryPlayer.setCurrentItem(currentItem);
        currentItem = -1;

        this.switched = currentItem;
    }

    private final int getItemFromHotbar(int intValue) {
        int intValue2 = 0;

        byte byteValue = 8;

        for (; (intValue2 <= byteValue); intValue2++) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            if (player.getInventory().getMainInventory().get(intValue2) != null) {
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }

                IItemStack itemStack = player2.getInventory().getMainInventory().get(intValue2);
                if (itemStack == null) {
                    Intrinsics.throwNpe();
                }

                IItem item = itemStack.getItem();
                IExtractedFunctions extractedFunctions = be();
                if (item == null) {
                    Intrinsics.throwNpe();
                }

                if (extractedFunctions.getIdFromItem(item) == intValue) {
                    return intValue2;
                }
            }
        }

        return -1;
    }

    public AutoHead() {
        this.switched = -1;
        this.of = new DualClockTimer();
        this.eatHeadValue = new BoolValue("EatHead", true);
        this.eatApplesValue = new BoolValue("EatApples", true);
        this.health = new FloatValue("Health", 10.0F, 1.0f, 20.0F);
        this.delay = new IntegerValue("Delay", 750, 100, 2000);
    }

    public static final IExtractedFunctions be() {
        return MinecraftInstance.functions;
    }
}
