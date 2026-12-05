package net.ccbluex.liquidbounce.api.minecraft.world;

import java.util.List;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IChunk {
    public int getX();

    public int getZ();

    public void getEntitiesWithinAABBForEntity(
            @NotNull IEntityPlayerSP entityPlayerSP,
            @NotNull IAxisAlignedBB axisAlignedBB,
            @NotNull List<IEntity> entityList,
            @Nullable Void value);

    public int getHeightValue(int intValue, int intValue2);

    @NotNull
    public IIBlockState getBlockState(@NotNull WBlockPos wBlockPos);
}
