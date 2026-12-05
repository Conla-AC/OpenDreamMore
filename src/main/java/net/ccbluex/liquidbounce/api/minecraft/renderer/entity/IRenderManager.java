package net.ccbluex.liquidbounce.api.minecraft.renderer.entity;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import org.jetbrains.annotations.NotNull;

public interface IRenderManager {
    public boolean isRenderShadow();

    public void setRenderShadow(boolean flag);

    public double getViewerPosX();

    public double getViewerPosY();

    public double getViewerPosZ();

    public float getPlayerViewX();

    public float getPlayerViewY();

    public void setPlayerViewY(float floatValue);

    public double getRenderPosX();

    public double getRenderPosY();

    public double getRenderPosZ();

    public boolean renderEntityStatic(@NotNull IEntity entity, float floatValue, boolean flag);

    public void renderEntityAt(
            @NotNull ITileEntity tileEntity,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            float floatValue);

    public boolean renderEntityWithPosYaw(
            @NotNull IEntityLivingBase entityLivingBase,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            float floatValue,
            float floatValue2);
}
