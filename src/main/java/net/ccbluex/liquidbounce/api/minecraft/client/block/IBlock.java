package net.ccbluex.liquidbounce.api.minecraft.client.block;

import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IBlock {
    @NotNull
    public String getRegistryName();

    public float getSlipperiness();

    public void setSlipperiness(float floatValue);

    @Nullable
    public IIBlockState getDefaultState();

    @NotNull
    public String getLocalizedName();

    @NotNull
    public IAxisAlignedBB getSelectedBoundingBox(
            @NotNull IWorld world,
            @NotNull IIBlockState iiBlockState,
            @NotNull WBlockPos wBlockPos);

    @Nullable
    public IAxisAlignedBB getCollisionBoundingBox(
            @NotNull IWorld world,
            @NotNull WBlockPos wBlockPos,
            @NotNull IIBlockState iiBlockState);

    public boolean canCollideCheck(@Nullable IIBlockState iiBlockState, boolean flag);

    public void setBlockBoundsBasedOnState(@NotNull IWorld world, @NotNull WBlockPos wBlockPos);

    public float getPlayerRelativeBlockHardness(
            @NotNull IEntityPlayerSP entityPlayerSP,
            @NotNull IWorld world,
            @NotNull WBlockPos wBlockPos);

    public int getIdFromBlock(@NotNull IBlock block);

    public boolean isTranslucent(@NotNull IIBlockState iiBlockState);

    public int getMapColor(
            @NotNull IIBlockState iiBlockState,
            @NotNull IWorldClient worldClient,
            @NotNull WBlockPos wBlockPos);

    @Nullable
    public IMaterial getMaterial(@NotNull IIBlockState iiBlockState);

    public boolean isFullCube(@NotNull IIBlockState iiBlockState);
}
