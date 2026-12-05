package net.ccbluex.liquidbounce.api.minecraft.network.play.server;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ISPacketEntity extends IPacket {
    public boolean getOnGround();

    @Nullable
    public IEntity getEntity(@NotNull IWorld world);
}
