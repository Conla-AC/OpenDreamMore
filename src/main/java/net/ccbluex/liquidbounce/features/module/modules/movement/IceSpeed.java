package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "IceSpeed",
        description = "Allows you to walk faster on ice.",
        category = ModuleCategory.MOVEMENT)
public final class IceSpeed extends Module {
    private final ListValue modeValue;

    @Override
    public void onEnable() {
        if (StringsKt__StringsJVMKt.equals((String) ((Value) this.modeValue).get(), "NCP", true)) {
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.39F);
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.39F);
        }
        super.onEnable();
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IMaterial iMaterial;

        IMaterial iMaterial2;

        String mode = (String) ((Value) this.modeValue).get();
        if (!StringsKt__StringsJVMKt.equals(mode, "NCP", true)) {
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.98F);
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.98F);
        } else {
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.39F);
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.39F);
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        if (!player.getOnGround()) {
            return;
        }
        if (player.isOnLadder()) {
            return;
        }

        if (player.isSneaking()) {
            return;
        }
        if (!player.getSprinting()) {
            return;
        }
        if (!((double) player.getMovementInput().getMoveForward() > 0.0)) {
            return;
        }
        if (StringsKt__StringsJVMKt.equals(mode, "AAC", true)) {
            iMaterial2 = BlockUtils.getMaterial(player.getPosition().down());

            iMaterial = iMaterial2;

            if (Intrinsics.areEqual(iMaterial, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE))
                    || Intrinsics.areEqual(iMaterial, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED))) {
                player.setMotionX(player.getMotionX() * 1.342D);

                player.setMotionZ(player.getMotionZ() * 1.342D);
                MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.6F);
                MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.6F);
            }
        }
        if (!StringsKt__StringsJVMKt.equals(mode, "Spartan", true)) {
            return;
        }

        iMaterial2 = BlockUtils.getMaterial(player.getPosition().down());

        iMaterial = iMaterial2;

        if (!Intrinsics.areEqual(iMaterial, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE))
                && !Intrinsics.areEqual(iMaterial, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED))) {
            return;
        }
        IBlock block = BlockUtils.getBlock(new WBlockPos(player.getPosX(), player.getPosY() + 2.0D, player.getPosZ()));
        if (MinecraftInstance.classProvider.isBlockAir(block)) {
            player.setMotionX(player.getMotionX() * 1.18D);

            player.setMotionZ(player.getMotionZ() * 1.18D);
        } else {
            player.setMotionX(player.getMotionX() * 1.342D);

            player.setMotionZ(player.getMotionZ() * 1.342D);
        }
        MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.6F);
        MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.6F);
    }

    @Override
    public void onDisable() {
        MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.98F);
        MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.98F);
        super.onDisable();
    }

    public IceSpeed() {
        this.modeValue = new ListValue("Mode", new String[] {"NCP", "AAC", "Spartan"}, "NCP");
    }
}
