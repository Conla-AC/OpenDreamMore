package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "AutoRespawn",
        description = "Automatically respawns you after dying.",
        category = ModuleCategory.PLAYER)
public final class AutoRespawn extends Module {
    private final BoolValue instantValue;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {

        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        if (((Boolean) ((Value) this.instantValue).get()).booleanValue()) {
            if (player.getHealth() != 0.0f && !player.isDead()) {
                return;
            }

        } else {
            if (!MinecraftInstance.classProvider.isGuiGameOver(MinecraftInstance.mc.getCurrentScreen())) {
                return;
            }
            IGuiScreen iGuiScreen = MinecraftInstance.mc.getCurrentScreen();
            if (iGuiScreen == null) {
                Intrinsics.throwNpe();
            }

            if (iGuiScreen.asGuiGameOver().getEnableButtonsTimer() < 20) {
                return;
            }
        }

        player.respawnPlayer();
        MinecraftInstance.mc.displayGuiScreen(null);
    }

    public AutoRespawn() {
        this.instantValue = new BoolValue("Instant", true);
    }
}
