package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WorldClientImpl extends WorldImpl<WorldClient> implements IWorldClient {
    @Override
    @NotNull
    public Collection<IEntityPlayer> getPlayerEntities() {
        return new WrappedCollection(((WorldClient) this.getWrapped()).field_73010_i, WorldClientImpl$playerEntities$1.INSTANCE, WorldClientImpl$playerEntities$2.INSTANCE);
    }

    @Override
    @NotNull
    public Collection<IEntity> getLoadedEntityList() {
        return new WrappedCollection(((WorldClient) this.getWrapped()).field_72996_f, WorldClientImpl$loadedEntityList$1.INSTANCE, WorldClientImpl$loadedEntityList$2.INSTANCE);
    }

    @Override
    @NotNull
    public Collection<ITileEntity> getLoadedTileEntityList() {
        return new WrappedCollection(
                ((WorldClient) this.getWrapped()).field_147482_g,
                WorldClientImpl$loadedTileEntityList$1.INSTANCE,
                WorldClientImpl$loadedTileEntityList$2.INSTANCE);
    }

    @Override
    public void sendQuittingDisconnectingPacket() {
        ((WorldClient) this.getWrapped()).func_72882_A();
    }

    @Override
    public void sendBlockBreakProgress(int entityId, @NotNull WBlockPos blockPos, int damage) {
        Intrinsics.checkParameterIsNotNull(blockPos, "");

        this.getWrapped().func_175715_c(entityId, new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()), damage);
    }

    @Override
    public void addEntityToWorld(int entityId, @NotNull IEntity fakePlayer) {
        Intrinsics.checkParameterIsNotNull(fakePlayer, "");

        this.getWrapped().func_73027_a(entityId, ((EntityImpl) fakePlayer).getWrapped());
    }

    @Override
    public void removeEntityFromWorld(int entityId) {
        ((WorldClient) this.getWrapped()).func_73028_b(entityId);
    }

    @Override
    public boolean setBlockState(
            @Nullable WBlockPos blockPos, @Nullable IBlockState blockstate, int size) {
        WorldClient worldClient = (WorldClient) this.getWrapped();

        if (blockPos == null) {
            Intrinsics.throwNpe();
        }
        return worldClient.func_180501_a(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()), blockstate, size);
    }

    public WorldClientImpl(@NotNull WorldClient wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
