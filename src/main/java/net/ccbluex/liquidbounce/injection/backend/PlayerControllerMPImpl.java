package net.ccbluex.liquidbounce.injection.backend;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorldSettings;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameType;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlayerControllerMPImpl implements IPlayerControllerMP {
    @NotNull private final PlayerControllerMP wrapped;

    @Override
    public boolean isNotCreative() {
        return this.wrapped.func_78762_g();
    }

    @Override
    public float getBlockReachDistance() {
        return this.wrapped.func_78757_d();
    }

    @Override
    @NotNull
    public IWorldSettings.WGameType getCurrentGameType() {
        IWorldSettings.WGameType wGameType;
        GameType gameType = this.wrapped.func_178889_l();
        Intrinsics.checkExpressionValueIsNotNull((Object) gameType, "");

        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$6[gameType.ordinal()]) {
            case 1:
                {
                    wGameType = IWorldSettings.WGameType.NOT_SET;
                    break;
                }
            case 2:
                {
                    wGameType = IWorldSettings.WGameType.SURVIVAL;
                    break;
                }
            case 3:
                {
                    wGameType = IWorldSettings.WGameType.CREATIVE;
                    break;
                }
            case 4:
                {
                    wGameType = IWorldSettings.WGameType.ADVENTUR;
                    break;
                }
            case 5:
                {
                    wGameType = IWorldSettings.WGameType.SPECTATOR;
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
        return wGameType;
    }

    @Override
    public boolean isInCreativeMode() {
        return this.wrapped.func_78758_h();
    }

    @Override
    public float getCurBlockDamageMP() {
        return this.wrapped.field_78770_f;
    }

    @Override
    public void setCurBlockDamageMP(float value2) {
        this.wrapped.field_78770_f = value2;
    }

    @Override
    public int getBlockHitDelay() {
        return this.wrapped.field_78781_i;
    }

    @Override
    public void setBlockHitDelay(int value2) {
        this.wrapped.field_78781_i = value2;
    }

    @Override
    public void windowClick(
            int windowId, int slot, int mouseButton, int mode, @NotNull IEntityPlayerSP player) {
        Intrinsics.checkParameterIsNotNull(player, "");
        PlayerControllerMP wrapped = this.wrapped;

        ClickType clickType;
        switch (mode) {
            case 0:
                clickType = ClickType.PICKUP;
                break;
            case 1:
                clickType = ClickType.QUICK_MOVE;
                break;
            case 2:
                clickType = ClickType.SWAP;
                break;
            case 3:
                clickType = ClickType.CLONE;
                break;
            case 4:
                clickType = ClickType.THROW;
                break;
            case 5:
                clickType = ClickType.QUICK_CRAFT;
                break;
            case 6:
                clickType = ClickType.PICKUP_ALL;
                break;
            default:
                throw new IllegalArgumentException("Invalid mode " + mode);
        }

        wrapped.func_187098_a(windowId, slot, mouseButton, clickType, (EntityPlayerSP)((EntityPlayerSPImpl) player).getWrapped());
    }

    @Override
    public void updateController() {
        this.wrapped.func_78765_e();
    }

    @Override
    public boolean sendUseItem(
            @NotNull IEntityPlayer wPlayer,
            @NotNull IWorld wWorld,
            @NotNull IItemStack wItemStack) {
        ActionResult<ItemStack> result2;
        Intrinsics.checkParameterIsNotNull(wPlayer, "");
        Intrinsics.checkParameterIsNotNull(wWorld, "");
        Intrinsics.checkParameterIsNotNull(wItemStack, "");

        EntityPlayer player2 = (EntityPlayer) ((EntityPlayerImpl) wPlayer).getWrapped();

        Object world = ((WorldImpl) wWorld).getWrapped();

        ItemStack itemStack = ((ItemStackImpl) wItemStack).getWrapped();
        if (this.wrapped.func_178889_l() == GameType.SPECTATOR) {
            return false;
        }
        this.wrapped.func_78750_j();
        Minecraft minecraft = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
        NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
        if (netHandlerPlayClient == null) {
            Intrinsics.throwNpe();
        }
        netHandlerPlayClient.func_147297_a(new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
        if (player2.func_184811_cZ().func_185141_a(itemStack.func_77973_b())) {
            return false;
        }
        EnumActionResult cancelResult = ForgeHooks.onItemRightClick(player2, EnumHand.MAIN_HAND);
        if (cancelResult != null) {
            return cancelResult == EnumActionResult.SUCCESS;
        }
        int i = itemStack.func_190916_E();
        ActionResult<ItemStack> actionResult = result2 = itemStack.func_77957_a((World) world, player2, EnumHand.MAIN_HAND);
        Intrinsics.checkExpressionValueIsNotNull(actionResult, "");
        ItemStack resultStack = actionResult.func_188398_b();
        if (Intrinsics.areEqual(resultStack, itemStack) ^ true
                || resultStack.func_190916_E() != i) {
            player2.func_184611_a(EnumHand.MAIN_HAND, resultStack);

            Intrinsics.checkExpressionValueIsNotNull(resultStack, "");
            if (resultStack.func_190926_b()) {
                ForgeEventFactory.onPlayerDestroyItem(player2, itemStack, EnumHand.MAIN_HAND);
            }
        }
        return result2.func_188397_a() == EnumActionResult.SUCCESS;
    }

    @Override
    public boolean onPlayerRightClick(
            @NotNull IEntityPlayerSP playerSP,
            @NotNull IWorldClient wWorld,
            @Nullable IItemStack wItemStack,
            @NotNull WBlockPos wPosition,
            @NotNull IEnumFacing wSideOpposite,
            @NotNull WVec3 wHitVec) {
        Intrinsics.checkParameterIsNotNull(playerSP, "");
        Intrinsics.checkParameterIsNotNull(wWorld, "");
        Intrinsics.checkParameterIsNotNull(wPosition, "");
        Intrinsics.checkParameterIsNotNull(wSideOpposite, "");
        Intrinsics.checkParameterIsNotNull(wHitVec, "");

        PlayerControllerMP playerControllerMP = this.wrapped;

        EntityPlayerSP entityPlayerSP = (EntityPlayerSP)((EntityPlayerSPImpl) playerSP).getWrapped();
        Object $this$unwrap$iv = wWorld;

        WorldClient worldClient = (WorldClient) ((WorldClientImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = wPosition;

        BlockPos blockPos = new BlockPos(((WVec3i) $this$unwrap$iv).getX(), ((WVec3i) $this$unwrap$iv).getY(), ((WVec3i) $this$unwrap$iv).getZ());
        $this$unwrap$iv = wSideOpposite;

        EnumFacing enumFacing = ((EnumFacingImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = wHitVec;

        return playerControllerMP.func_187099_a(
                        entityPlayerSP,
                        worldClient,
                        blockPos,
                        enumFacing,
                        new Vec3d(((WVec3) $this$unwrap$iv).getXCoord(), ((WVec3) $this$unwrap$iv).getYCoord(), ((WVec3) $this$unwrap$iv).getZCoord()),
                        EnumHand.MAIN_HAND)
                == EnumActionResult.SUCCESS;
    }

    @Override
    public void onStoppedUsingItem(@NotNull IEntityPlayerSP thePlayer) {
        Intrinsics.checkParameterIsNotNull(thePlayer, "");

        this.wrapped.func_78766_c((EntityPlayerSP) ((EntityPlayerSPImpl) thePlayer).getWrapped());
    }

    @Override
    public boolean clickBlock(@NotNull WBlockPos blockPos, @NotNull IEnumFacing enumFacing) {
        Intrinsics.checkParameterIsNotNull(blockPos, "");
        Intrinsics.checkParameterIsNotNull(enumFacing, "");

        return this.wrapped.func_180511_b(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()), ((EnumFacingImpl) enumFacing).getWrapped());
    }

    @Override
    public boolean onPlayerDestroyBlock(
            @NotNull WBlockPos blockPos, @NotNull IEnumFacing enumFacing) {
        Intrinsics.checkParameterIsNotNull(blockPos, "");
        Intrinsics.checkParameterIsNotNull(enumFacing, "");

        return this.wrapped.func_187103_a(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
    }

    @Override
    public boolean extendedReach() {
        return this.wrapped.func_78749_i();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof PlayerControllerMPImpl && Intrinsics.areEqual(((PlayerControllerMPImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final PlayerControllerMP getWrapped() {
        return this.wrapped;
    }

    public PlayerControllerMPImpl(@NotNull PlayerControllerMP wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
