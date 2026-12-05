package net.ccbluex.liquidbounce.api.minecraft.client.multiplayer;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorldSettings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IPlayerControllerMP {
    public boolean isNotCreative();

    public float getBlockReachDistance();

    @NotNull
    public IWorldSettings.WGameType getCurrentGameType();

    public boolean isInCreativeMode();

    public float getCurBlockDamageMP();

    public void setCurBlockDamageMP(float floatValue);

    public int getBlockHitDelay();

    public void setBlockHitDelay(int intValue);

    public void windowClick(
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            @NotNull IEntityPlayerSP entityPlayerSP);

    public void updateController();

    public boolean sendUseItem(
            @NotNull IEntityPlayer entityPlayer,
            @NotNull IWorld world,
            @NotNull IItemStack itemStack);

    public boolean onPlayerRightClick(
            @NotNull IEntityPlayerSP entityPlayerSP,
            @NotNull IWorldClient worldClient,
            @Nullable IItemStack itemStack,
            @NotNull WBlockPos wBlockPos,
            @NotNull IEnumFacing enumFacing,
            @NotNull WVec3 wVec3);

    public void onStoppedUsingItem(@NotNull IEntityPlayerSP entityPlayerSP);

    public boolean clickBlock(@NotNull WBlockPos wBlockPos, @NotNull IEnumFacing enumFacing);

    public boolean onPlayerDestroyBlock(
            @NotNull WBlockPos wBlockPos, @NotNull IEnumFacing enumFacing);

    public boolean extendedReach();
}
