package net.ccbluex.liquidbounce.utils.block;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockUtils extends MinecraftInstance {
    public static final BlockUtils the;

    @JvmStatic
    @Nullable
    public static final IBlock getBlock(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) return null;
        IIBlockState iIBlockState = iWorldClient.getBlockState(wBlockPos);
        if (iIBlockState == null) return null;
        return iIBlockState.getBlock();
    }

    @JvmStatic
    @Nullable
    public static final IMaterial getMaterial(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        IIBlockState iIBlockState = BlockUtils.getState(wBlockPos);
        if (iIBlockState == null) return null;
        IBlock block = iIBlockState.getBlock();
        if (block == null) return null;
        return block.getMaterial(iIBlockState);
    }

    @JvmStatic
    public static final boolean and(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        IMaterial iMaterial = BlockUtils.getMaterial(wBlockPos);
        if (iMaterial == null) return false;

        return iMaterial.isReplaceable();
    }

    @JvmStatic
    @Nullable
    public static final IIBlockState getState(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) return null;

        return iWorldClient.getBlockState(wBlockPos);
    }

    @JvmStatic
    public static final boolean a(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        IBlock block = BlockUtils.getBlock(wBlockPos);
        if (block == null) return false;

        if (!block.canCollideCheck(BlockUtils.getState(wBlockPos), false)) return false;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        return iWorldClient.getWorldBorder().contains(wBlockPos);
    }

    @JvmStatic
    @NotNull
    public static final String getBlockName(int intValue) {
        IBlock block = BlockUtils.the().getBlockById(intValue);
        if (block != null) return block.getLocalizedName();
        Intrinsics.throwNpe();
        return block.getLocalizedName();
    }

    @JvmStatic
    public static final boolean in(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        IBlock block = BlockUtils.getBlock(wBlockPos);
        if (block == null) return false;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IIBlockState iIBlockState = BlockUtils.getState(wBlockPos);
        if (iIBlockState == null) return false;
        IAxisAlignedBB iAxisAlignedBB = block.getCollisionBoundingBox(iWorldClient, wBlockPos, iIBlockState);
        if (iAxisAlignedBB == null) return false;
        if (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX() != 1.0) return false;
        if (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY() != 1.0) return false;
        return iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ() == 1.0;
    }

    @JvmStatic
    public static final double getCenterDistance(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        return player.getDistance((double)((WVec3i) wBlockPos).getX() + 0.5D, (double)((WVec3i) wBlockPos).getY() + 0.5D, (double)((WVec3i) wBlockPos).getZ() + 0.5D);
    }

    @JvmStatic
    @NotNull
    public static final Map searchBlocks(int radius) {
        Map<WBlockPos, IBlock> blocks = new LinkedHashMap<WBlockPos, IBlock>();
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return blocks;
        int minimumOffset = -radius + 1;
        for (long offsetX = radius; offsetX >= minimumOffset; offsetX--) {
            for (long offsetY = radius; offsetY >= minimumOffset; offsetY--) {
                for (long offsetZ = radius; offsetZ >= minimumOffset; offsetZ--) {
                    WBlockPos blockPos = new WBlockPos((int) player.getPosX() + (int) offsetX, (int) player.getPosY() + (int) offsetY, (int) player.getPosZ() + (int) offsetZ);
                    IBlock block = getBlock(blockPos);
                    if (block != null) blocks.put(blockPos, block);
                }
            }
        }
        return blocks;
    }

    @JvmStatic
    public static final boolean the(
            @NotNull IAxisAlignedBB iAxisAlignedBB, @NotNull Function1 function1) {
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");
        Intrinsics.checkParameterIsNotNull(function1, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        double d = player.getEntityBoundingBox().getMinX();

        long l = (int) Math.floor(d);
        d = player.getEntityBoundingBox().getMaxX();

        long longValue = (long) ((int) Math.floor(d)) + 1L;
        for (; (l < longValue); ++l) {
            double doubleValue = player.getEntityBoundingBox().getMinZ();

            int intValue = (int) Math.floor(doubleValue);
            doubleValue = player.getEntityBoundingBox().getMaxZ();

            int intValue2 = (int) Math.floor(doubleValue) + 1;
            for (; (intValue < intValue2); intValue++) {
                if (!((Boolean) function1.invoke(BlockUtils.getBlock(new WBlockPos(l, iAxisAlignedBB.getMinY(), (double) intValue)))).booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean be(
            @NotNull IAxisAlignedBB axisAlignedBB, @NotNull Function1 function1) {
        Intrinsics.checkParameterIsNotNull(axisAlignedBB, "");
        Intrinsics.checkParameterIsNotNull(function1, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        IWorldClient world = MinecraftInstance.mc.getTheWorld();
        if (world == null) {
            Intrinsics.throwNpe();
        }

        double doubleValue = player.getEntityBoundingBox().getMinX();

        int intValue = (int) Math.floor(doubleValue);
        doubleValue = player.getEntityBoundingBox().getMaxX();

        int intValue2 = (int) Math.floor(doubleValue) + 1;

        for (; (intValue < intValue2); intValue++) {
            int intValue3 = (int) Math.floor(player.getEntityBoundingBox().getMinZ());
            double maxZ = player.getEntityBoundingBox().getMaxZ();

            for (int intValue4 = (int) Math.floor(maxZ) + 1; intValue3 < intValue4; intValue3++) {
                WBlockPos blockPos = new WBlockPos((double) intValue, axisAlignedBB.getMinY(), (double) intValue3);
                IBlock block = getBlock(blockPos);

                if ((Boolean) function1.invoke(block)) {
                    IIBlockState state = getState(blockPos);
                    if (state != null) {
                        IAxisAlignedBB axisAlignedBB2 = block != null ? block.getCollisionBoundingBox(world, blockPos, state) : null;
                        if (axisAlignedBB2 != null
                                && player.getEntityBoundingBox().intersectsWith(axisAlignedBB2)) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }

    private BlockUtils() {}

    static {
        BlockUtils blockUtils;
        the = blockUtils = new BlockUtils();
    }

    public static final IExtractedFunctions the() {
        return MinecraftInstance.functions;
    }
}
