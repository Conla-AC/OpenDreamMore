package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Parkour",
        description = "Automatically jumps when reaching the edge of a block.",
        category = ModuleCategory.MOVEMENT)
public final class Parkour extends Module {
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!MovementUtils.of()) {
            return;
        }

        if (!player.getOnGround()) {
            return;
        }

        if (player.isSneaking()) {
            return;
        }

        if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) return;

        if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
            return;
        }
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }

        if (!iWorldClient.getCollidingBoundingBoxes(player, player.getEntityBoundingBox().offset(0.0, -0.5D, 0.0).expand(-0.001D, 0.0, -0.001D)).isEmpty()) {
            return;
        }
        player.jump();
    }
}
