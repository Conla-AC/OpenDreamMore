package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AntiCactus",
        description = "Prevents cactuses from damaging you.",
        category = ModuleCategory.PLAYER)
public final class AntiCactus extends Module {
    @EventTarget
    public final void onBlockBB(@NotNull BlockBBEvent blockBBEvent) {
        Intrinsics.checkParameterIsNotNull(blockBBEvent, "");

        if (!MinecraftInstance.classProvider.isBlockCactus(blockBBEvent.getBlock())) {
            return;
        }

        blockBBEvent.setBoundingBox(
                MinecraftInstance.classProvider.createAxisAlignedBB(
                        blockBBEvent.the(),
                        blockBBEvent.be(),
                        blockBBEvent.and(),
                        (double) blockBBEvent.the() + 1.0,
                        (double) blockBBEvent.be() + 1.0,
                        (double) blockBBEvent.and() + 1.0));
    }
}
