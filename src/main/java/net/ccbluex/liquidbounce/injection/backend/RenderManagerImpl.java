package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RenderManagerImpl implements IRenderManager {
    @NotNull private final RenderManager wrapped;

    @Override
    public boolean isRenderShadow() {
        return this.wrapped.func_178627_a();
    }

    @Override
    public void setRenderShadow(boolean value2) {
        this.wrapped.func_178633_a(value2);
    }

    @Override
    public double getViewerPosX() {
        return this.wrapped.field_78730_l;
    }

    @Override
    public double getViewerPosY() {
        return this.wrapped.field_78731_m;
    }

    @Override
    public double getViewerPosZ() {
        return this.wrapped.field_78728_n;
    }

    @Override
    public float getPlayerViewX() {
        return this.wrapped.field_78732_j;
    }

    @Override
    public float getPlayerViewY() {
        return this.wrapped.field_78735_i;
    }

    @Override
    public void setPlayerViewY(float value2) {
        this.wrapped.func_178631_a(value2);
    }

    @Override
    public double getRenderPosX() {
        return this.wrapped.field_78725_b;
    }

    @Override
    public double getRenderPosY() {
        return this.wrapped.field_78726_c;
    }

    @Override
    public double getRenderPosZ() {
        return this.wrapped.field_78723_d;
    }

    @Override
    public boolean renderEntityStatic(
            @NotNull IEntity entity, float renderPartialTicks, boolean hideDebugBox) {
        Intrinsics.checkParameterIsNotNull(entity, "");

        this.wrapped.func_188388_a(((EntityImpl) entity).getWrapped(), renderPartialTicks, hideDebugBox);
        return true;
    }

    @Override
    public void renderEntityAt(
            @NotNull ITileEntity entity, double x, double y, double z, float partialTicks) {
        Intrinsics.checkParameterIsNotNull(entity, "");

        TileEntityRendererDispatcher.field_147556_a.func_147549_a(((TileEntityImpl) entity).getWrapped(), x, y, z, partialTicks);
    }

    @Override
    public boolean renderEntityWithPosYaw(
            @NotNull IEntityLivingBase entityLivingBase,
            double d,
            double doubleValue,
            double doubleValue2,
            float fl,
            float fl1) {
        Intrinsics.checkParameterIsNotNull(entityLivingBase, "");

        this.wrapped.func_188391_a((EntityLivingBase)((EntityLivingBaseImpl) entityLivingBase).getWrapped(), d, doubleValue, doubleValue2, fl, fl1, true);
        return true;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof RenderManagerImpl && Intrinsics.areEqual(((RenderManagerImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final RenderManager getWrapped() {
        return this.wrapped;
    }

    public RenderManagerImpl(@NotNull RenderManager wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
