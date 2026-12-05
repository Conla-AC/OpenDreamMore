package net.ccbluex.liquidbounce.api.minecraft.client.multiplayer;

import java.util.Collection;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.minecraft.block.state.IBlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IWorldClient extends IWorld {
    @NotNull
    public Collection<IEntityPlayer> getPlayerEntities();

    @NotNull
    public Collection<IEntity> getLoadedEntityList();

    @NotNull
    public Collection<ITileEntity> getLoadedTileEntityList();

    public void sendQuittingDisconnectingPacket();

    public void sendBlockBreakProgress(int intValue, @NotNull WBlockPos wBlockPos, int intValue2);

    public void addEntityToWorld(int intValue, @NotNull IEntity entity);

    public void removeEntityFromWorld(int intValue);

    public boolean setBlockState(
            @Nullable WBlockPos wBlockPos, @Nullable IBlockState blockState, int intValue);
}
