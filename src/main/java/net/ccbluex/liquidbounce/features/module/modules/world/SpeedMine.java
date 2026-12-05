package net.ccbluex.liquidbounce.features.module.modules.world;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "SpeedMine", description = "faq", category = ModuleCategory.WORLD)
public final class SpeedMine extends Module {
    private boolean bzs;
    private float bzx;
    @Nullable private WBlockPos blockPos;
    @Nullable private IEnumFacing facing;

    @Nullable
    public final WBlockPos getBlockPos() {
        return this.blockPos;
    }

    public final void setBlockPos(@Nullable WBlockPos wBlockPos) {
        this.blockPos = wBlockPos;
    }

    @Nullable
    public final IEnumFacing getFacing() {
        return this.facing;
    }

    public final void setFacing(@Nullable IEnumFacing iEnumFacing) {
        this.facing = iEnumFacing;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isCPacketPlayerDigging(iPacket)) {
            return;
        }
        IPacket iPacket2 = iPacket.asCPacketPlayerDigging();
        if (iPacket.asCPacketPlayerDigging().getAction()
                == ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK) {
            this.bzs = true;

            this.blockPos = iPacket2.asCPacketPlayerDigging().getPosition();

            this.facing = iPacket.asCPacketPlayerDigging().getFacing();

            this.bzx = 0.0f;
            return;
        }
        if (iPacket.asCPacketPlayerDigging().getAction()
                        != ICPacketPlayerDigging.WAction.ABORT_DESTROY_BLOCK
                && iPacket.asCPacketPlayerDigging().getAction()
                        != ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK) return;

        this.bzs = false;
        WBlockPos blockPos = null;

        this.blockPos = blockPos;
        IEnumFacing iEnumFacing = null;

        this.facing = iEnumFacing;
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        if (MinecraftInstance.mc.getPlayerController().extendedReach()) {
            MinecraftInstance.mc.getPlayerController().setBlockHitDelay(0);
            return;
        }

        if (!this.bzs) {
            return;
        }
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }

        WBlockPos blockPos = this.blockPos;
        if (blockPos == null) {
            Intrinsics.throwNpe();
        }
        IBlock block2 = iWorldClient.getBlockState(blockPos).getBlock();

        float f = this.bzx;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient2 == null) {
            Intrinsics.throwNpe();
        }
        IWorld iWorld = iWorldClient2;

        WBlockPos blockPos2 = this.blockPos;
        if (blockPos2 == null) {
            Intrinsics.throwNpe();
        }

        this.bzx = f + (float)((double) block2.getPlayerRelativeBlockHardness(player, iWorld, blockPos2) * 1.4D);

        if (!(this.bzx >= 1.0f)) {
            return;
        }
        IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient3 == null) {
            Intrinsics.throwNpe();
        }

        WBlockPos blockPos3 = this.blockPos;
        Block block = Blocks.field_150350_a;
        Intrinsics.checkExpressionValueIsNotNull(block, "");
        iWorldClient3.setBlockState(blockPos3, block.func_176223_P(), 11);
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();

        WBlockPos blockPos4 = this.blockPos;
        if (blockPos4 == null) {
            Intrinsics.throwNpe();
        }

        IEnumFacing iEnumFacing = this.facing;
        if (iEnumFacing == null) {
            Intrinsics.throwNpe();
        }
        iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, blockPos4, iEnumFacing));

        this.bzx = 0.0f;

        this.bzs = false;
    }
}
