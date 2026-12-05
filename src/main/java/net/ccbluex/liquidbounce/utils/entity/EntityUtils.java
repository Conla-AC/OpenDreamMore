package net.ccbluex.liquidbounce.utils.entity;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EntityUtils extends Throwable {
    public static final boolean the(@NotNull IEntity iEntity) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        if (!(MinecraftInstance.classProvider.isEntityAnimal(iEntity)
                || MinecraftInstance.classProvider.isEntitySquid(iEntity)
                || MinecraftInstance.classProvider.isEntityGolem(iEntity))) {
            return MinecraftInstance.classProvider.isEntityBat(iEntity);
        }
        return true;
    }

    public static final boolean be(@NotNull IEntity iEntity) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        if (!(MinecraftInstance.classProvider.isEntityMob(iEntity)
                || MinecraftInstance.classProvider.isEntityVillager(iEntity)
                || MinecraftInstance.classProvider.isEntitySlime(iEntity))) {
            if (MinecraftInstance.classProvider.isEntityGhast(iEntity)) {
                return true;
            }
            if (!MinecraftInstance.classProvider.isEntityDragon(iEntity)) {
                return MinecraftInstance.classProvider.isEntityShulker(iEntity);
            }
        }
        return true;
    }

    public static final boolean the(@NotNull IEntityPlayer iEntityPlayer) {
        Intrinsics.checkParameterIsNotNull(iEntityPlayer, "");
        String name = iEntityPlayer.getName();
        if (name != null) {
            FileManager must2 = LiquidBounce.INSTANCE.to();
            String text = ColorUtils.the(name);

            return must2.it.containsFriendName(text);
        }
        return false;
    }

    @Nullable
    public static final IMovingObjectPosition the(
            @NotNull IEntity iEntity, double d, @NotNull Rotation rotation) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        Intrinsics.checkParameterIsNotNull(rotation, "");

        return EntityUtils.the(iEntity, d, rotation.the(), rotation.be());
    }

    @Nullable
    public static final IMovingObjectPosition the(
            @NotNull IEntity iEntity, double d, float f, float floatValue) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        WVec3 wVec3 = iEntity.getPositionEyes(1.0f);
        WVec3 wVec32 = ClientUtils.the(floatValue, f);

        double doubleValue = wVec32.getXCoord() * d;

        double doubleValue2 = wVec32.getYCoord() * d;

        double doubleValue3 = wVec32.getZCoord() * d;

        WVec3 wVec310 = new WVec3(wVec3.getXCoord() + doubleValue, wVec3.getYCoord() + doubleValue2, wVec3.getZCoord() + doubleValue3);
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        return iWorldClient.rayTraceBlocks(wVec3, wVec310, false, false, true);
    }

    @Nullable
    public static final IMovingObjectPosition the(@NotNull IEntity iEntity, double d) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        Rotation rotation = RotationUtils.be;
        Intrinsics.checkExpressionValueIsNotNull(rotation, "");
        return EntityUtils.the(iEntity, d, rotation);
    }

    public static final double the(@NotNull IEntity iEntity, @NotNull IEntity iEntity2) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        Intrinsics.checkParameterIsNotNull(iEntity2, "");
        WVec3 wVec3 = iEntity.getPositionEyes(1.0f);
        WVec3 wVec32 = EntityUtils.the(wVec3, iEntity2.getEntityBoundingBox());

        double d = wVec32.getXCoord() - wVec3.getXCoord();

        double doubleValue = Math.abs(d);

        double doubleValue2 = wVec32.getYCoord() - wVec3.getYCoord();

        d = Math.abs(doubleValue2);

        double doubleValue3 = wVec32.getZCoord() - wVec3.getZCoord();
        int intValue;
        doubleValue2 = Math.abs(doubleValue3);
        doubleValue3 = doubleValue;
        intValue = 2;

        double doubleValue4 = Math.pow(doubleValue3, intValue);
        doubleValue3 = d;
        intValue = 2;
        double doubleValue5 = doubleValue4;

        double doubleValue6 = Math.pow(doubleValue3, intValue);
        doubleValue3 = doubleValue2;
        intValue = 2;
        doubleValue5 += doubleValue6;

        doubleValue6 = Math.pow(doubleValue3, intValue);
        doubleValue3 = doubleValue5 + doubleValue6;
        return Math.sqrt(doubleValue3);
    }

    public static final float the(@NotNull IEntityLivingBase iEntityLivingBase) {
        float f;
        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "");
        float hurtTime = iEntityLivingBase.getHurtTime();
        if (iEntityLivingBase.getHurtTime() == 0) {
            f = 0.0f;
            return hurtTime - f;
        }
        f = Minecraft.func_71410_x().field_71428_T.field_194147_b;
        return hurtTime - f;
    }

    public static final float be(@NotNull IEntityLivingBase iEntityLivingBase) {
        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "");
        return EntityUtils.the(iEntityLivingBase) / 10.0F;
    }

    @NotNull
    public static final WVec3 the(@NotNull WVec3 wVec3, @NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(wVec3, "");
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");

        double[] dArray2 = new double[] {wVec3.getXCoord(), wVec3.getYCoord(), wVec3.getZCoord()};

        double[] dArray4 = new double[] { iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ() };

        double[] dArray6 = new double[] { iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ() };
        int index = 0;

        while (true) {
            if (index > 2) {
                return new WVec3(dArray2[0], dArray2[1], dArray2[2]);
            }

            if (dArray2[index] > dArray6[index]) {
                dArray2[index] = dArray6[index];
            } else {
                if (dArray2[index] < dArray4[index]) {
                    dArray2[index] = dArray4[index];
                }
            }
            ++index;
        }
    }
}
