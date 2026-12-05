package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.ClickBlockEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AutoTool",
        description = "Automatically selects the best tool in your inventory to mine a block.",
        category = ModuleCategory.PLAYER)
public final class AutoTool extends Module {
    @EventTarget
    public final void onClick(@NotNull ClickBlockEvent clickBlockEvent) {
        Intrinsics.checkParameterIsNotNull(clickBlockEvent, "");

        WBlockPos blockPos = clickBlockEvent.getClickedBlock();
        if (blockPos == null) {
            return;
        }

        this.switchSlot(blockPos);
    }

    public final void switchSlot(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        float f = 1.0f;
        int currentItem = -1;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IIBlockState iIBlockState = iWorldClient.getBlockState(wBlockPos);

        for (int i = 0; i <= 8; ++i) {
            float strVsBlock;
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }
            IItemStack iItemStack = player.getInventory().getStackInSlot(i);
            if (iItemStack == null || !((strVsBlock = iItemStack.getStrVsBlock(iIBlockState)) > f))
                continue;
            f = strVsBlock;
            currentItem = i;
        }
        if (currentItem != -1) {
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            player2.getInventory().setCurrentItem(currentItem);
        }
    }
}
