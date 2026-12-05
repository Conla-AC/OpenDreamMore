package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.RaycastEntityFilter;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.Nullable;

public final class KillAura2RaycastFilter implements RaycastEntityFilter {
    final KillAura2 the;

    @Override
    public boolean canRaycast(@Nullable IEntity iEntity) {
        if (((Boolean) ((Value) KillAura2.the(this.the)).get()).booleanValue()
                && (!MinecraftInstance.classProvider.isEntityLivingBase(iEntity)
                        || MinecraftInstance.classProvider.isEntityArmorStand(iEntity)))
            return false;

        if (KillAura2.the(this.the, iEntity)) return true;

        if (((Boolean) ((Value) KillAura2.be(this.the)).get()).booleanValue()) return true;

        if (!((Boolean) ((Value) KillAura2.and(this.the)).get()).booleanValue()) return false;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }

        if (iEntity == null) {
            Intrinsics.throwNpe();
        }

        return !iWorldClient.getEntitiesWithinAABBExcludingEntity(iEntity, iEntity.getEntityBoundingBox()).isEmpty();
    }

    public KillAura2RaycastFilter(KillAura2 killAura2) {
        this.the = killAura2;
    }
}
