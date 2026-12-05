package net.ccbluex.liquidbounce.utils.entity;

import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EntityRaycastUtils extends MinecraftInstance {
    public static final EntityRaycastUtils the;

    @JvmStatic
    @Nullable
    public static final IEntity the(double d, @NotNull RaycastEntityFilter drive$the) {
        Intrinsics.checkParameterIsNotNull(drive$the, "");
        Rotation rotation = RotationUtils.be;
        Rotation rotation2 = RotationUtils.be;
        return the.the(d, rotation.the(), rotation2.be(), drive$the);
    }

    private final IEntity the(double d, float f, float floatValue, RaycastEntityFilter drive$the) {
        IEntity iEntity = MinecraftInstance.mc.getRenderViewEntity();
        if (iEntity == null) return null;
        if (MinecraftInstance.mc.getTheWorld() == null) return null;
        double doubleValue = d;
        WVec3 wVec3 = iEntity.getPositionEyes(1.0f);
        float floatValue2 = -f * 0.017453292F - 3.1415927F;

        float floatValue3 = (float) Math.cos(floatValue2);
        float floatValue4 = -f * 0.017453292F - 3.1415927F;

        floatValue2 = (float) Math.sin(floatValue4);

        floatValue4 = (float) (-Math.cos((double) (-floatValue) * 0.01745329238474369D));

        float floatValue5 = (float) Math.sin((double) (-floatValue) * 0.01745329238474369D);
        WVec3 wVec32 = new WVec3(floatValue2 * floatValue4, floatValue5, floatValue3 * floatValue4);
        Object value = wVec3;

        double doubleValue2 = wVec32.getXCoord() * doubleValue;

        double doubleValue3 = wVec32.getYCoord() * doubleValue;

        double doubleValue4 = wVec32.getZCoord() * doubleValue;

        WVec3 wVec36 = (WVec3) value;
        WVec3 wVec37 = (WVec3) value;
        WVec3 wVec38 = (WVec3) value;
        WVec3 wVec39 = new WVec3(wVec36.getXCoord() + doubleValue2, wVec37.getYCoord() + doubleValue3, wVec38.getZCoord() + doubleValue4);
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }

        value =
                iWorldClient.getEntitiesInAABBexcluding(
                        iEntity,
                        iEntity.getEntityBoundingBox().addCoord(wVec32.getXCoord() * doubleValue, wVec32.getYCoord() * doubleValue, wVec32.getZCoord() * doubleValue).expand(1.0, 1.0, 1.0),
                        CollidableNonSpectatorEntityPredicate.the);
        IEntity iEntity2 = null;
        Iterator iterator2 = ((Iterable) value).iterator();
        while (iterator2.hasNext()) {
            IEntity iEntity3 = (IEntity) iterator2.next();
            if (!drive$the.canRaycast(iEntity3)) continue;
            double collisionBorderSize = iEntity3.getCollisionBorderSize();
            IAxisAlignedBB iAxisAlignedBB = iEntity3.getEntityBoundingBox().expand(collisionBorderSize, collisionBorderSize, collisionBorderSize);
            IMovingObjectPosition iMovingObjectPosition = iAxisAlignedBB.calculateIntercept(wVec3, wVec39);
            if (!iAxisAlignedBB.isVecInside(wVec3)) {
                if (iMovingObjectPosition == null) continue;
            } else {
                if (!(doubleValue >= 0.0)) continue;
                iEntity2 = iEntity3;
                doubleValue = 0.0;
                continue;
            }

            double doubleValue5 = wVec3.distanceTo(iMovingObjectPosition.getHitVec());
            if (!(doubleValue5 < doubleValue) && doubleValue != 0.0) continue;
            if (Intrinsics.areEqual(iEntity3, iEntity.getRidingEntity())
                    && !iEntity.canRiderInteract()) {
                if (doubleValue != 0.0) continue;
                iEntity2 = iEntity3;
                continue;
            }
            iEntity2 = iEntity3;
            doubleValue = doubleValue5;
        }
        return iEntity2;
    }

    private EntityRaycastUtils() {}

    static {
        EntityRaycastUtils drive2;
        the = drive2 = new EntityRaycastUtils();
    }
}
