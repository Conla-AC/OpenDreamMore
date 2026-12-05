package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AirLadder",
        description = "Allows you to climb up ladders/vines without touching them.",
        category = ModuleCategory.MOVEMENT)
public final class AirLadder extends Module {
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntityPlayerSP player;

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            return;
        }
        player = player2;

        if (!(MinecraftInstance.classProvider.isBlockLadder(BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY() + 1.0, player.getPosZ())))
                        && player.isCollidedHorizontally())
                && !MinecraftInstance.classProvider.isBlockVine(BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY(), player.getPosZ())))
                && !MinecraftInstance.classProvider.isBlockVine(BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY() + 1.0, player.getPosZ())))) return;
        player.setMotionY(0.15D);
        player.setMotionX(0.0);
        player.setMotionZ(0.0);
    }
}
