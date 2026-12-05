package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.block.ClimbableBlockPredicate;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "FastClimb",
        description = "Allows you to climb up ladders and vines faster.",
        category = ModuleCategory.MOVEMENT)
public final class FastClimb extends Module {
    @NotNull private final ListValue modeValue;
    private final FloatValue speedValue;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "");
        String mode = (String) ((Value) this.modeValue).get();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (StringsKt__StringsJVMKt.equals(mode, "Vanilla", true)
                && player.isCollidedHorizontally()
                && player.isOnLadder()) {
            double climbSpeed = ((Number) ((Value) this.speedValue).get()).floatValue();
            moveEvent.be(climbSpeed);
            player.setMotionY(0.0);
            return;
        }

        if (StringsKt__StringsJVMKt.equals(mode, "AAC3.0.0", true)
                && player.isCollidedHorizontally()) {
            double offsetX = 0.0;
            double offsetZ = 0.0;
            IEnumFacing facing = player.getHorizontalFacing();
            if (facing.isNorth()) offsetZ = -0.99D;
            else if (facing.isEast()) offsetX = 0.99D;
            else if (facing.isSouth()) offsetZ = 0.99D;
            else if (facing.isWest()) offsetX = -0.99D;

            IBlock block = BlockUtils.getBlock(new WBlockPos(player.getPosX() + offsetX, player.getPosY(), player.getPosZ() + offsetZ));
            if (!MinecraftInstance.classProvider.isBlockLadder(block)
                    && !MinecraftInstance.classProvider.isBlockVine(block)) return;
            moveEvent.be(0.5D);
            player.setMotionY(0.0);
            return;
        }

        if (StringsKt__StringsJVMKt.equals(mode, "AAC3.0.5", true)
                && MinecraftInstance.mc.getGameSettings().getKeyBindForward().isKeyDown()
                && BlockUtils.be(player.getEntityBoundingBox(), ClimbableBlockPredicate.the)) {
            moveEvent.the(0.0);
            moveEvent.be(0.5D);
            moveEvent.and(0.0);
            player.setMotionX(0.0);
            player.setMotionY(0.0);
            player.setMotionZ(0.0);
            return;
        }
        if (StringsKt__StringsJVMKt.equals(mode, "SAAC3.1.2", true)
                && player.isCollidedHorizontally()
                && player.isOnLadder()) {
            moveEvent.be(0.1649D);
            player.setMotionY(0.0);
            return;
        }
        if (StringsKt__StringsJVMKt.equals(mode, "AAC3.1.2", true)
                && player.isCollidedHorizontally()
                && player.isOnLadder()) {
            moveEvent.be(0.1699D);
            player.setMotionY(0.0);
            return;
        }
        if (!StringsKt__StringsJVMKt.equals(mode, "Clip", true)
                || !player.isOnLadder()
                || !MinecraftInstance.mc.getGameSettings().getKeyBindForward().isKeyDown()) return;

        int posY = (int) player.getPosY();
        int maxY = (int) player.getPosY() + 8;
        if (posY > maxY) return;
        for (;
                MinecraftInstance.classProvider.isBlockLadder(BlockUtils.getBlock(new WBlockPos(player.getPosX(), (double) posY, player.getPosZ())));
                ++posY) {
            player.setPosition(player.getPosX(), posY, player.getPosZ());
            if (posY == maxY) return;
        }

        double offsetX = 0.0;
        double offsetZ = 0.0;
        IEnumFacing facing = player.getHorizontalFacing();
        if (facing.isNorth()) offsetZ = -1.0D;
        else if (facing.isEast()) offsetX = 1.0;
        else if (facing.isSouth()) offsetZ = 1.0;
        else if (facing.isWest()) offsetX = -1.0D;
        player.setPosition(player.getPosX() + offsetX, posY, player.getPosZ() + offsetZ);
    }

    @EventTarget
    public final void onBlockBB(@NotNull BlockBBEvent blockBBEvent) {
        Intrinsics.checkParameterIsNotNull(blockBBEvent, "");
        if (MinecraftInstance.mc.getThePlayer() == null) return;

        if (!MinecraftInstance.classProvider.isBlockLadder(blockBBEvent.getBlock())
                && !MinecraftInstance.classProvider.isBlockVine(blockBBEvent.getBlock())) {
            return;
        }

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "AAC3.0.5", true)) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (!player.isOnLadder()) {
            return;
        }
        IAxisAlignedBB iAxisAlignedBB = null;

        blockBBEvent.setBoundingBox(iAxisAlignedBB);
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public FastClimb() {
        String[] stringArray = new String[] {"Vanilla", "Clip", "AAC3.0.0", "AAC3.0.5", "SAAC3.1.2", "AAC3.1.2"};

        this.modeValue = new ListValue("Mode", stringArray, "Vanilla");
        this.speedValue = new FloatValue("Speed", 0.2872F, 0.01F, 5.0F);
    }
}
