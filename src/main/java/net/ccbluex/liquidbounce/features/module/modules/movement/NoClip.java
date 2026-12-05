package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "NoClip",
        description =
                "Allows you to freely move through walls (A sandblock has to fall on your head).",
        category = ModuleCategory.MOVEMENT)
public final class NoClip extends Module {
    @Override
    public void onDisable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;
        player.setNoClip(false);
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        player.setNoClip(true);
        player.setFallDistance(0.0f);
        player.setOnGround(false);
        player.getCapabilities().setFlying(false);
        player.setMotionX(0.0);
        player.setMotionY(0.0);
        player.setMotionZ(0.0);

        player.setJumpMovementFactor(0.32F);
        if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
            player.setMotionY(player.getMotionY() + (double) 0.32F);
        }
        if (!MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
            return;
        }

        player.setMotionY(player.getMotionY() - (double) 0.32F);
    }
}
