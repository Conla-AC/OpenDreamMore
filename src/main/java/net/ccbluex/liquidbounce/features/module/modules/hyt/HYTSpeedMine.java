package net.ccbluex.liquidbounce.features.module.modules.hyt;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging.WAction;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "SpeedMine", description = "114514", category = ModuleCategory.WORLD)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HYTSpeedMine extends Module {
    private final ListValue modeValue;
    private final FloatValue breakSpeedValue;
    private final FloatValue tenacitySpeedValue;
    private boolean of;
    private float a;
    @Nullable private WBlockPos in;
    private IEnumFacing facing;
    private WBlockPos have;
    private boolean it;
    private float I;

    @Nullable
    public final WBlockPos getBlockPos() {
        return this.in;
    }

    public final void setBlockPos(@Nullable WBlockPos wBlockPos) {
        this.in = wBlockPos;
    }

    @Override
    public void onDisable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        player.removePotionEffectClient(MinecraftInstance.classProvider.getPotionEnum(PotionType.DIG_SLOWDOWN).getId());
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        IBlock block2;
        float f;
        HYTSpeedMine hYTSpeedMine;

        Intrinsics.checkParameterIsNotNull(motionEvent, "");

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "Tenacity", true)) {
            return;
        }

        if (motionEvent.be() != EventState.PRE) return;
        MinecraftInstance.mc.getPlayerController().setBlockHitDelay(0);

        if (this.have == null) return;

        if (!this.it) {
            return;
        }
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }

        WBlockPos blockPos = this.have;
        if (blockPos == null) {
            Intrinsics.throwNpe();
        }
        IIBlockState iIBlockState = iWorldClient.getBlockState(blockPos);
        if (iIBlockState == null) return;

        try {
            HYTSpeedMine hYTSpeedMine7;
            hYTSpeedMine = hYTSpeedMine7 = this;
            f = hYTSpeedMine7.I;
            block2 = iIBlockState.getBlock();
        } catch (Exception exception) {
            ((Throwable) exception).printStackTrace();
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient2 == null) {
            Intrinsics.throwNpe();
        }
        IWorld iWorld = iWorldClient2;

        WBlockPos blockPos2 = this.have;
        if (blockPos2 == null) {
            Intrinsics.throwNpe();
        }

        Number number = (Number) ((Value) this.tenacitySpeedValue).get();
        float floatValue = f + block2.getPlayerRelativeBlockHardness(player, iWorld, blockPos2) * number.floatValue();
        HYTSpeedMine hYTSpeedMine10 = hYTSpeedMine;
        hYTSpeedMine10.I = floatValue;

        if (!(this.I >= 1.0f)) {
            return;
        }
        try {
            IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient3 == null) {
                Intrinsics.throwNpe();
            }

            WBlockPos blockPos3 = this.have;
            Block block = Blocks.field_150350_a;
            Intrinsics.checkExpressionValueIsNotNull(block, "");
            iWorldClient3.setBlockState(blockPos3, block.func_176223_P(), 11);
        } catch (Exception exception) {
            ((Throwable) exception).printStackTrace();
            return;
        }
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();

        WBlockPos blockPos4 = this.have;
        if (blockPos4 == null) {
            Intrinsics.throwNpe();
        }

        IEnumFacing iEnumFacing = this.facing;
        if (iEnumFacing == null) {
            Intrinsics.throwNpe();
        }
        iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, blockPos4, iEnumFacing));

        this.I = 0.0f;

        this.it = false;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        ICPacketPlayerDigging iCPacketPlayerDigging;

        PacketEvent packetEvent2;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        if (!(!Intrinsics.areEqual((String) ((Value) this.modeValue).get(), "Hypixel")
                || !MinecraftInstance.classProvider.isCPacketPlayerDigging((packetEvent2 = packetEvent).getPacket())
                || MinecraftInstance.mc.getPlayerController().extendedReach()
                || MinecraftInstance.mc.getPlayerController() == null)) {
            iCPacketPlayerDigging = packetEvent.getPacket().asCPacketPlayerDigging();
            if (iCPacketPlayerDigging.getAction()
                    == ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK) {
                this.of = true;

                this.in = iCPacketPlayerDigging.getPosition();

                this.facing = iCPacketPlayerDigging.getFacing();

                this.a = 0.0f;
            } else {
                if (!(iCPacketPlayerDigging.getAction()
                                != ICPacketPlayerDigging.WAction.ABORT_DESTROY_BLOCK
                        && iCPacketPlayerDigging.getAction()
                                != ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK)) {
                    this.of = false;
                    WBlockPos blockPos = null;
                    this.in = blockPos;
                    IEnumFacing iEnumFacing = null;
                    this.facing = iEnumFacing;
                }
            }
        }

        if (!StringsKt__StringsJVMKt.equals((String)((Value) this.modeValue).get(), "Tenacity", true)) {
            return;
        }

        if (!MinecraftInstance.classProvider.isCPacketPlayerDigging(packetEvent.getPacket())) {
            return;
        }

        iCPacketPlayerDigging = packetEvent.getPacket().asCPacketPlayerDigging();

        if (iCPacketPlayerDigging.getAction()
                == ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK) {
            this.it = true;

            this.have = iCPacketPlayerDigging.getPosition();

            this.facing = iCPacketPlayerDigging.getFacing();

            this.I = 0.0f;
            return;
        }

        if (iCPacketPlayerDigging.getAction() != ICPacketPlayerDigging.WAction.ABORT_DESTROY_BLOCK
                && iCPacketPlayerDigging.getAction()
                        != ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK) return;

        this.it = false;
        WBlockPos blockPos2 = null;

        this.have = blockPos2;
        IEnumFacing iEnumFacing = null;

        this.facing = iEnumFacing;
    }

    @EventTarget
    private final void onUpdate(UpdateEvent updateEvent) {
        String mode = (String) this.modeValue.get();
        mode.hashCode();

        switch (mode) {
            case "NewPacket2":
                {
                    if (MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() == 0.2F) {
                        IPlayerControllerMP playerController = MinecraftInstance.mc.getPlayerController();

                        playerController.setCurBlockDamageMP(playerController.getCurBlockDamageMP() + 0.1F);
                    }

                    if (MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() == 0.4F) {
                        IPlayerControllerMP playerController2 = MinecraftInstance.mc.getPlayerController();

                        playerController2.setCurBlockDamageMP(playerController2.getCurBlockDamageMP() + 0.1F);
                    }

                    if (MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() == 0.6F) {
                        IPlayerControllerMP playerController3 = MinecraftInstance.mc.getPlayerController();

                        playerController3.setCurBlockDamageMP(playerController3.getCurBlockDamageMP() + 0.1F);
                    }

                    if (MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() == 0.8F) {
                        IPlayerControllerMP playerController4 = MinecraftInstance.mc.getPlayerController();

                        playerController4.setCurBlockDamageMP(playerController4.getCurBlockDamageMP() + 0.2F);
                    }
                }
                break;
            case "NewPacket":
                {
                    if (MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() == 0.1F) {
                        IPlayerControllerMP playerController5 = MinecraftInstance.mc.getPlayerController();

                        playerController5.setCurBlockDamageMP(playerController5.getCurBlockDamageMP() + 0.1F);
                    }

                    if (MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() - 0.4F
                            == 0) {
                        IPlayerControllerMP playerController6 = MinecraftInstance.mc.getPlayerController();

                        playerController6.setCurBlockDamageMP(playerController6.getCurBlockDamageMP() + 0.1F);
                    }

                    if (MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP() == 0.7F) {
                        IPlayerControllerMP playerController7 = MinecraftInstance.mc.getPlayerController();
                        playerController7.setCurBlockDamageMP(playerController7.getCurBlockDamageMP() + 0.1F);
                    }
                }
                break;
            case "Hypixel":
                {
                    if (MinecraftInstance.mc.getPlayerController().extendedReach()) {
                        MinecraftInstance.mc.getPlayerController().setBlockHitDelay(0);
                    } else if (this.of) {
                        IWorldClient world = MinecraftInstance.mc.getTheWorld();
                        if (world == null) {
                            Intrinsics.throwNpe();
                        }

                        if (this.in == null) {
                            Intrinsics.throwNpe();
                        }

                        IBlock block = world.getBlockState(this.in).getBlock();
                        float floatValue = this.a;
                        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                        if (player == null) {
                            Intrinsics.throwNpe();
                        }

                        IWorldClient world2 = MinecraftInstance.mc.getTheWorld();
                        if (world2 == null) {
                            Intrinsics.throwNpe();
                        }

                        IWorld world22 = world2;
                        if (this.in == null) {
                            Intrinsics.throwNpe();
                        }

                        double playerRelativeBlockHardness = block.getPlayerRelativeBlockHardness(player, world22, this.in);

                        this.a = floatValue + (float)(playerRelativeBlockHardness * ((Number) this.breakSpeedValue.get()).doubleValue());
                        if (this.a >= 1.0F) {
                            IWorldClient world3 = MinecraftInstance.mc.getTheWorld();
                            if (world3 == null) {
                                Intrinsics.throwNpe();
                            }

                            WBlockPos blockPos = this.in;
                            Block field_150350_a = Blocks.field_150350_a;
                            Intrinsics.checkExpressionValueIsNotNull(Blocks.field_150350_a, "");

                            world3.setBlockState(blockPos, field_150350_a.func_176223_P(), 11);
                            INetworkManager networkManager = MinecraftInstance.mc.getNetHandler().getNetworkManager();
                            if (this.in == null) {
                                Intrinsics.throwNpe();
                            }

                            if (this.facing == null) {
                                Intrinsics.throwNpe();
                            }

                            networkManager.sendPacket(MinecraftInstance.classProvider.createCPacketPlayerDigging(WAction.STOP_DESTROY_BLOCK, this.in, this.facing));

                            this.a = 0.0F;

                            this.of = false;
                        }
                    }
                }
                break;
            case "Packet":
                {
                    float curBlockDamageMP = MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP();

                    if (!(curBlockDamageMP - 0.1F < 0) && curBlockDamageMP - 0.19F <= 0) {
                        IPlayerControllerMP playerController8 = MinecraftInstance.mc.getPlayerController();

                        playerController8.setCurBlockDamageMP(playerController8.getCurBlockDamageMP() + 0.1F);
                    }

                    curBlockDamageMP = MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP();

                    if (!(curBlockDamageMP - 0.4F < 0) && curBlockDamageMP - 0.49F <= 0) {
                        IPlayerControllerMP playerController9 = MinecraftInstance.mc.getPlayerController();

                        playerController9.setCurBlockDamageMP(playerController9.getCurBlockDamageMP() + 0.1F);
                    }

                    curBlockDamageMP = MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP();

                    if (curBlockDamageMP >= 0.8F && curBlockDamageMP <= 0.89F) {
                        IPlayerControllerMP playerController10 = MinecraftInstance.mc.getPlayerController();

                        playerController10.setCurBlockDamageMP(playerController10.getCurBlockDamageMP() + 0.9F);
                    }
                }
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public HYTSpeedMine() {
        String[] stringArray = new String[] {"Hypixel", "Packet", "NewPacket", "NewPacket2", "Tenacity"};

        this.modeValue = new ListValue("Mode", stringArray, "NewPacket");
        this.breakSpeedValue = new FloatValue("BreakSpeed", 1.2F, 1.0f, 1.5F);
        this.tenacitySpeedValue = new FloatValue("Tenacity-Speed", 1.5F, 1.0f, 3.0F);
    }
}
