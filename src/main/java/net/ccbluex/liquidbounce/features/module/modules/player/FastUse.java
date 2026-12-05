package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "FastUse",
        description = "Allows you to use items faster.",
        category = ModuleCategory.PLAYER)
public final class FastUse extends Module {
    private final ListValue modeValue;
    private final BoolValue noMoveValue;
    private final IntegerValue customDelayValue;
    private final IntegerValue customSpeedValue;
    private final FloatValue customTimer;
    private final Stopwatch in;
    private boolean usedTimer;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        int intValue;
        IEntityPlayerSP player;

        IItem iItem;
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return;
        }
        player = player2;
        if (this.usedTimer) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);

            this.usedTimer = false;
        }
        if (!player.isUsingItem()) {
            this.in.the();
            return;
        }
        IItemStack iItemStack = player.getItemInUse();
        if (iItemStack == null) {
            Intrinsics.throwNpe();
        }
        if (!(MinecraftInstance.classProvider.isItemFood(iItem = iItemStack.getItem())
                || MinecraftInstance.classProvider.isItemBucketMilk(iItem)
                || MinecraftInstance.classProvider.isItemPotion(iItem))) {
            return;
        }
        String mode = (String) ((Value) this.modeValue).get();
        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            default:
                {
                    return;
                }
            case "aac":
                {
                    MinecraftInstance.mc.getTimer().setTimerSpeed(1.22F);
                    this.usedTimer = true;
                    return;
                }
            case "ncp":
                {
                    if (player.getItemInUseDuration() <= 14) {
                        return;
                    }
                    intValue = 20;
                    int intValue2;
                    intValue2 = 0;
                    int intValue3 = intValue;
                    while (true) {
                        if (intValue2 >= intValue3) {
                            MinecraftInstance.mc.getPlayerController().onStoppedUsingItem(player);
                            return;
                        }
                        int intValue4 = intValue2++;

                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(player.getOnGround()));
                    }
                }
            case "customdelay":
                {
                    break;
                }
            case "instant":
                {
                    intValue = 35;

                    int intValue5;
                    intValue5 = 0;
                    int intValue6 = intValue;
                    while (true) {
                        if (intValue5 >= intValue6) {
                            MinecraftInstance.mc.getPlayerController().onStoppedUsingItem(player);
                            return;
                        }
                        int intValue7 = intValue5++;

                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(player.getOnGround()));
                    }
                }
        }

        Number number = (Number) ((Value) this.customTimer).get();
        MinecraftInstance.mc.getTimer().setTimerSpeed(number.floatValue());

        this.usedTimer = true;

        long l = ((Number) ((Value) this.customDelayValue).get()).intValue();

        if (!this.in.the(l)) {
            return;
        }

        intValue = ((Number) ((Value) this.customSpeedValue).get()).intValue();

        int intValue8;
        intValue8 = 0;
        int intValue9 = intValue;
        while (true) {
            if (intValue8 >= intValue9) {
                this.in.the();
                return;
            }
            int intValue10 = intValue8++;

            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(player.getOnGround()));
        }
    }

    @EventTarget
    public final void onMove(@Nullable MoveEvent moveEvent) {
        IItem iItem;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }
        if (moveEvent != null) {
            if (!((Module) this).getState()) {
                return;
            }
            if (!player.isUsingItem()) {
                return;
            }
            if (!(Boolean) ((Value) this.noMoveValue).get()) {
                return;
            }
            IItemStack iItemStack = player.getItemInUse();
            if (iItemStack == null) {
                Intrinsics.throwNpe();
            }
            iItem = iItemStack.getItem();
            if (!(MinecraftInstance.classProvider.isItemFood(iItem)
                            || MinecraftInstance.classProvider.isItemBucketMilk(iItem))
                    && !MinecraftInstance.classProvider.isItemPotion(iItem)) {
                return;
            }
            moveEvent.of();
            return;
        }
    }

    @Override
    public void onDisable() {
        if (!this.usedTimer) {
            return;
        }
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);

        this.usedTimer = false;
    }

    @Override
    @Nullable
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public FastUse() {
        String[] stringArray = new String[] {"Instant", "NCP", "AAC", "CustomDelay"};

        this.modeValue = new ListValue("Mode", stringArray, "NCP");
        this.noMoveValue = new BoolValue("NoMove", false);
        this.customDelayValue = new IntegerValue("CustomDelay", 0, 0, 300);
        this.customSpeedValue = new IntegerValue("CustomSpeed", 2, 1, 35);
        this.customTimer = new FloatValue("CustomTimer", 1.1F, 0.5F, 2.0f);
        this.in = new Stopwatch();
    }
}
