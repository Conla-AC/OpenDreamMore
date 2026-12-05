package net.ccbluex.liquidbounce.injection.backend;

import kotlin.NotImplementedError;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockImpl implements IBlock {
    @NotNull private final Block wrapped;

    @Override
    @NotNull
    public String getRegistryName() {
        String text = this.wrapped.func_149739_a();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public float getSlipperiness() {
        return this.wrapped.field_149765_K;
    }

    @Override
    public void setSlipperiness(float value2) {
        this.wrapped.field_149765_K = value2;
    }

    @Override
    @Nullable
    public IIBlockState getDefaultState() {
        IBlockState iBlockState = this.wrapped.func_176223_P();
        Intrinsics.checkExpressionValueIsNotNull(iBlockState, "");
        return new IBlockStateImpl(iBlockState);
    }

    @Override
    @NotNull
    public String getLocalizedName() {
        String text = this.wrapped.func_149732_F();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    @NotNull
    public IAxisAlignedBB getSelectedBoundingBox(
            @NotNull IWorld world, @NotNull IIBlockState blockState, @NotNull WBlockPos blockPos) {
        Intrinsics.checkParameterIsNotNull(world, "");
        Intrinsics.checkParameterIsNotNull(blockState, "");
        Intrinsics.checkParameterIsNotNull(blockPos, "");

        Object value = this.wrapped;

        Object value2 = ((IBlockStateImpl) blockState).getWrapped();
        Object $this$unwrap$iv = world;

        Object wrapped = ((WorldImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = blockPos;
        wrapped = (IBlockAccess) wrapped;

        BlockPos blockPos2 = new BlockPos(((WVec3i) $this$unwrap$iv).getX(), ((WVec3i) $this$unwrap$iv).getY(), ((WVec3i) $this$unwrap$iv).getZ());
        $this$unwrap$iv = blockPos;
        value = ((Block) value).func_185496_a((IBlockState) value2, (IBlockAccess) wrapped, blockPos2);

        value2 = new BlockPos(((WVec3i) $this$unwrap$iv).getX(), ((WVec3i) $this$unwrap$iv).getY(), ((WVec3i) $this$unwrap$iv).getZ());
        AxisAlignedBB axisAlignedBB = ((AxisAlignedBB) value).func_186670_a((BlockPos) value2);
        Intrinsics.checkExpressionValueIsNotNull(axisAlignedBB, "");

        return new AxisAlignedBBImpl(axisAlignedBB);
    }

    @Override
    @Nullable
    public IAxisAlignedBB getCollisionBoundingBox(
            @NotNull IWorld world, @NotNull WBlockPos pos, @NotNull IIBlockState state) {
        IAxisAlignedBB iAxisAlignedBB;
        Intrinsics.checkParameterIsNotNull(world, "");
        Intrinsics.checkParameterIsNotNull(pos, "");
        Intrinsics.checkParameterIsNotNull(state, "");

        Block block = this.wrapped;

        IBlockState iBlockState = ((IBlockStateImpl) state).getWrapped();
        Object $this$unwrap$iv = world;

        Object wrapped = ((WorldImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = pos;
        wrapped = (IBlockAccess) wrapped;

        BlockPos blockPos = new BlockPos(((WVec3i) $this$unwrap$iv).getX(), ((WVec3i) $this$unwrap$iv).getY(), ((WVec3i) $this$unwrap$iv).getZ());
        AxisAlignedBB axisAlignedBB = block.func_180646_a(iBlockState, (IBlockAccess) wrapped, blockPos);
        if (axisAlignedBB != null) {
            iAxisAlignedBB = new AxisAlignedBBImpl(axisAlignedBB);
        } else {
            iAxisAlignedBB = null;
        }
        return iAxisAlignedBB;
    }

    @Override
    public boolean canCollideCheck(@Nullable IIBlockState state, boolean hitIfLiquid) {
        Block wrapped = this.wrapped;
        IBlockState blockState;
        if (state != null) {
            Block wrapped2 = this.wrapped;

            if (state == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.IBlockStateImpl");
            }

            IBlockState wrapped3 = ((IBlockStateImpl) state).getWrapped();
            wrapped = wrapped2;
            blockState = wrapped3;
        } else {
            blockState = null;
        }

        return wrapped.func_176209_a(blockState, hitIfLiquid);
    }

    @NotNull
    public Void setBlockBoundsBasedOnStateReturningVoid(
            @NotNull IWorld world, @NotNull WBlockPos blockPos) {
        Intrinsics.checkParameterIsNotNull(world, "");
        Intrinsics.checkParameterIsNotNull(blockPos, "");
        Backend this_$iv = Backend.INSTANCE;

        throw new NotImplementedError("1.12.2 doesn't support this feature'");
    }

    @Override
    public void setBlockBoundsBasedOnState(IWorld iWorld, WBlockPos wBlockPos) {
        this.setBlockBoundsBasedOnStateReturningVoid(iWorld, wBlockPos);
    }

    @Override
    public float getPlayerRelativeBlockHardness(
            @NotNull IEntityPlayerSP thePlayer,
            @NotNull IWorld theWorld,
            @NotNull WBlockPos blockPos) {
        Intrinsics.checkParameterIsNotNull(thePlayer, "");
        Intrinsics.checkParameterIsNotNull(theWorld, "");
        Intrinsics.checkParameterIsNotNull(blockPos, "");
        Block wrapped = this.wrapped;
        IIBlockState $this$unwrap$iv = theWorld.getBlockState(blockPos);

        if ($this$unwrap$iv == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.IBlockStateImpl");
        }

        IBlockState wrapped2 = ((IBlockStateImpl) $this$unwrap$iv).getWrapped();

        EntityPlayer player = (EntityPlayerSP) ((EntityPlayerSPImpl) thePlayer).getWrapped();

        return wrapped.func_180647_a(wrapped2, player, ((WorldImpl) theWorld).getWrapped(), new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
    }

    @Override
    public int getIdFromBlock(@NotNull IBlock block) {
        Intrinsics.checkParameterIsNotNull(block, "");

        return Block.func_149682_b(((BlockImpl) block).getWrapped());
    }

    @Override
    public boolean isTranslucent(@NotNull IIBlockState blockState) {
        Intrinsics.checkParameterIsNotNull(blockState, "");

        return this.wrapped.func_149751_l(((IBlockStateImpl) blockState).getWrapped());
    }

    @Override
    public int getMapColor(
            @NotNull IIBlockState blockState,
            @NotNull IWorldClient theWorld,
            @NotNull WBlockPos bp) {
        Intrinsics.checkParameterIsNotNull(blockState, "");
        Intrinsics.checkParameterIsNotNull(theWorld, "");
        Intrinsics.checkParameterIsNotNull(bp, "");

        Block block = this.wrapped;

        IBlockState iBlockState = ((IBlockStateImpl) blockState).getWrapped();
        Object $this$unwrap$iv = theWorld;

        IBlockAccess iBlockAccess = (WorldClient) ((WorldClientImpl) $this$unwrap$iv).getWrapped();
        $this$unwrap$iv = bp;
        iBlockAccess = iBlockAccess;

        BlockPos blockPos = new BlockPos(((WVec3i) $this$unwrap$iv).getX(), ((WVec3i) $this$unwrap$iv).getY(), ((WVec3i) $this$unwrap$iv).getZ());
        return block.func_180659_g((IBlockState) iBlockState, (IBlockAccess) iBlockAccess, (BlockPos) blockPos).field_76291_p;
    }

    @Nullable
    @Override
    public IMaterial getMaterial(@NotNull IIBlockState state) {
        Intrinsics.checkParameterIsNotNull(state, "");

        Material material = this.wrapped.func_149688_o(((IBlockStateImpl) state).getWrapped());
        Intrinsics.checkExpressionValueIsNotNull(material, "");

        return new MaterialImpl(material);
    }

    @Override
    public boolean isFullCube(@NotNull IIBlockState state) {
        Intrinsics.checkParameterIsNotNull(state, "");

        return this.wrapped.func_149686_d(((IBlockStateImpl) state).getWrapped());
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof BlockImpl && Intrinsics.areEqual(((BlockImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Block getWrapped() {
        return this.wrapped;
    }

    public BlockImpl(@NotNull Block wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
