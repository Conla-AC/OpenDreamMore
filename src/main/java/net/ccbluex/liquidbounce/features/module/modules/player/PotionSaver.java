package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "PotionSaver",
        description = "Freezes all potion effects while you are standing still.",
        category = ModuleCategory.PLAYER)
public final class PotionSaver extends Module {
    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket = packetEvent.getPacket();

        if (!MinecraftInstance.classProvider.isCPacketPlayer(iPacket)) {
            return;
        }

        if (MinecraftInstance.classProvider.isCPacketPlayerPosition(iPacket)) {
            return;
        }

        if (MinecraftInstance.classProvider.isCPacketPlayerPosLook(iPacket)) {
            return;
        }

        if (MinecraftInstance.classProvider.isCPacketPlayerPosLook(iPacket)) {
            return;
        }
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (player.isUsingItem()) {
            return;
        }

        ((CancellableEvent) packetEvent).be();
    }
}
