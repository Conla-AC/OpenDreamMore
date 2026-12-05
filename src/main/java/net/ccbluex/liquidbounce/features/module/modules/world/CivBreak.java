package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging.WAction;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.ClickBlockEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventStateSwitchMap;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "CivBreak",
        description = "Allows you to break blocks instantly.",
        category = ModuleCategory.WORLD)
public final class CivBreak extends Module {
    private WBlockPos blockPos;
    private IEnumFacing enumFacing;
    private final FloatValue rangeValue;
    private final BoolValue rotationsValue;
    private final BoolValue visualSwingValue;
    private final BoolValue airResetValue;
    private final BoolValue rangeResetValue;

    @EventTarget
    public final void onBlockClick(@NotNull ClickBlockEvent clickBlockEvent) {
        Intrinsics.checkParameterIsNotNull(clickBlockEvent, "");
        IClassProvider classProvider = MinecraftInstance.classProvider;
        WBlockPos blockPos = clickBlockEvent.getClickedBlock();
        IBlock block;
        if (blockPos != null) {
            WBlockPos blockPos2 = blockPos;
            IClassProvider classProvider2 = classProvider;

            IBlock block2 = BlockUtils.getBlock(blockPos2);
            classProvider = classProvider2;
            block = block2;
        } else {
            block = null;
        }

        if (!classProvider.isBlockBedrock(block)) {
            blockPos = clickBlockEvent.getClickedBlock();
            if (blockPos != null) {
                this.blockPos = blockPos;
                IEnumFacing wEnumFacing = clickBlockEvent.getWEnumFacing();
                if (wEnumFacing != null) {
                    this.enumFacing = wEnumFacing;
                    IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                    if (this.blockPos == null) {
                        Intrinsics.throwNpe();
                    }

                    if (this.enumFacing == null) {
                        Intrinsics.throwNpe();
                    }

                    netHandler.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(WAction.START_DESTROY_BLOCK, this.blockPos, this.enumFacing));
                    IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();
                    if (this.blockPos == null) {
                        Intrinsics.throwNpe();
                    }

                    if (this.enumFacing == null) {
                        Intrinsics.throwNpe();
                    }

                    netHandler2.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(WAction.STOP_DESTROY_BLOCK, this.blockPos, this.enumFacing));
                    return;
                }

                return;
            }

            return;
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull MotionEvent motionEvent) {
        WBlockPos blockPos;
        Intrinsics.checkParameterIsNotNull(motionEvent, "");
        WBlockPos blockPos2 = this.blockPos;
        if (blockPos2 == null) {
            return;
        }
        blockPos = blockPos2;
        if (!((((Boolean) ((Value) this.airResetValue).get()).booleanValue())
                && (MinecraftInstance.classProvider.isBlockAir(BlockUtils.getBlock(blockPos))))) {
            if (!(((Boolean) ((Value) this.rangeResetValue).get()).booleanValue())) {
                if (MinecraftInstance.classProvider.isBlockAir(BlockUtils.getBlock(blockPos))) {
                    return;
                }
                Number number3 = (Number) ((Value) this.rangeValue).get();
                if (BlockUtils.getCenterDistance(blockPos) > number3.doubleValue()) {
                    return;
                }
                EventState eventState = motionEvent.be();
                switch (EventStateSwitchMap.the[((Enum) eventState).ordinal()]) {
                    default:
                        {
                            return;
                        }
                    case 1:
                        {
                            if (!((Boolean) ((Value) this.rotationsValue).get()).booleanValue()) {
                                return;
                            }
                            VecRotation vecRotation = RotationUtils.the(blockPos);
                            if (vecRotation == null) {
                                return;
                            }

                            RotationUtils.and(vecRotation.be());
                            return;
                        }
                    case 2:
                }
                if (!((Boolean) ((Value) this.visualSwingValue).get()).booleanValue()) {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
                } else {
                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }
                    player.swingItem();
                }
                IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                WBlockPos blockPos4 = this.blockPos;
                if (blockPos4 == null) {
                    Intrinsics.throwNpe();
                }
                IEnumFacing iEnumFacing = this.enumFacing;
                if (iEnumFacing == null) {
                    Intrinsics.throwNpe();
                }
                iINetHandlerPlayClient.addToSendQueue(
                        MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK, blockPos4, iEnumFacing));
                IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
                WBlockPos blockPos5 = this.blockPos;
                if (blockPos5 == null) {
                    Intrinsics.throwNpe();
                }
                IEnumFacing iEnumFacing2 = this.enumFacing;
                if (iEnumFacing2 == null) {
                    Intrinsics.throwNpe();
                }
                iINetHandlerPlayClient2.addToSendQueue(
                        MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, blockPos5, iEnumFacing2));
                IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                WBlockPos blockPos6 = this.blockPos;
                if (blockPos6 == null) {
                    Intrinsics.throwNpe();
                }
                IEnumFacing iEnumFacing3 = this.enumFacing;
                if (iEnumFacing3 == null) {
                    Intrinsics.throwNpe();
                }
                iPlayerControllerMP.clickBlock(blockPos6, iEnumFacing3);
                return;
            } else {
                Number number2 = (Number) ((Value) this.rangeValue).get();
                if (!((BlockUtils.getCenterDistance(blockPos) > number2.doubleValue()))) {
                    if (MinecraftInstance.classProvider.isBlockAir(BlockUtils.getBlock(blockPos))) {
                        return;
                    }
                    Number number3 = (Number) ((Value) this.rangeValue).get();
                    if (BlockUtils.getCenterDistance(blockPos) > number3.doubleValue()) {
                        return;
                    }
                    EventState eventState = motionEvent.be();
                    switch (EventStateSwitchMap.the[((Enum) eventState).ordinal()]) {
                        default:
                            {
                                return;
                            }
                        case 1:
                            {
                                if (!((Boolean)((Value) this.rotationsValue).get()).booleanValue()) {
                                    return;
                                }
                                VecRotation vecRotation = RotationUtils.the(blockPos);
                                if (vecRotation == null) {
                                    return;
                                }

                                RotationUtils.and(vecRotation.be());
                                return;
                            }
                        case 2:
                    }
                    if (!((Boolean) ((Value) this.visualSwingValue).get()).booleanValue()) {
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
                    } else {
                        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                        if (player == null) {
                            Intrinsics.throwNpe();
                        }
                        player.swingItem();
                    }
                    IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                    WBlockPos blockPos4 = this.blockPos;
                    if (blockPos4 == null) {
                        Intrinsics.throwNpe();
                    }
                    IEnumFacing iEnumFacing = this.enumFacing;
                    if (iEnumFacing == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient.addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK, blockPos4, iEnumFacing));
                    IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
                    WBlockPos blockPos5 = this.blockPos;
                    if (blockPos5 == null) {
                        Intrinsics.throwNpe();
                    }
                    IEnumFacing iEnumFacing2 = this.enumFacing;
                    if (iEnumFacing2 == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient2.addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, blockPos5, iEnumFacing2));
                    IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                    WBlockPos blockPos6 = this.blockPos;
                    if (blockPos6 == null) {
                        Intrinsics.throwNpe();
                    }
                    IEnumFacing iEnumFacing3 = this.enumFacing;
                    if (iEnumFacing3 == null) {
                        Intrinsics.throwNpe();
                    }
                    iPlayerControllerMP.clickBlock(blockPos6, iEnumFacing3);
                    return;
                } else {
                    {
                        WBlockPos blockPos3 = null;

                        this.blockPos = blockPos3;
                        return;
                    }
                }
            }
        } else {
            {
                WBlockPos blockPos3 = null;

                this.blockPos = blockPos3;
                return;
            }
        }
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");

        WBlockPos blockPos = this.blockPos;
        if (blockPos == null) {
            return;
        }
        RenderUtilities.the(blockPos, Color.RED, true);
    }

    public CivBreak() {
        this.rangeValue = new FloatValue("Range", 5.0F, 1.0f, 6.0F);
        this.rotationsValue = new BoolValue("Rotations", true);
        this.visualSwingValue = new BoolValue("VisualSwing", true);
        this.airResetValue = new BoolValue("Air-Reset", true);
        this.rangeResetValue = new BoolValue("Range-Reset", true);
    }
}
