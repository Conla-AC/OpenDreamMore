package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AutoFish",
        description = "Automatically catches fish when using a rod.",
        category = ModuleCategory.PLAYER)
public final class AutoFish extends Module {
    private final Stopwatch the;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntity iEntity;

        IEntityPlayerSP player;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player2 = player = MinecraftInstance.mc.getThePlayer();
        if ((player2 != null ? player2.getHeldItem() : null) == null) return;
        IItemStack iItemStack = player.getHeldItem();
        if (iItemStack == null) {
            Intrinsics.throwNpe();
        }
        if (!MinecraftInstance.classProvider.isItemFishingRod(iItemStack.getItem())) {
            return;
        }
        iEntity = player.getFishEntity();

        if (!(this.the.the(500L) && iEntity == null)) {
            if (iEntity == null) return;

            if (iEntity.getMotionX() != 0.0) {
                return;
            }

            if (iEntity.getMotionZ() != 0.0) {
                return;
            }

            if (iEntity.getMotionY() == 0.0) {
                return;
            }
        }
        MinecraftInstance.mc.rightClickMouse();

        this.the.the();
    }

    public AutoFish() {
        this.the = new Stopwatch();
    }
}
