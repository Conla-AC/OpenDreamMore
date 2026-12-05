package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntity;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.server.SPacketEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SPacketEntityImpl<T extends SPacketEntity> extends PacketImpl<T>
        implements ISPacketEntity {
    @Override
    public boolean getOnGround() {
        return ((SPacketEntity) this.getWrapped()).func_179742_g();
    }

    @Nullable
    @Override
    public IEntity getEntity(@NotNull IWorld world) {
        Intrinsics.checkParameterIsNotNull(world, "");
        SPacketEntity wrapped = this.getWrapped();

        Entity entity2 = wrapped.func_149065_a(((WorldImpl) world).getWrapped());
        IEntity entity;
        if (entity2 != null) {
            entity = new EntityImpl<>(entity2);
        } else {
            entity = null;
        }

        return entity;
    }

    public SPacketEntityImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
