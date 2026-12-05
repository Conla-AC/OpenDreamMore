package net.ccbluex.liquidbounce.injection.backend;

import java.util.UUID;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityTNTPrimed;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EntityImpl<T extends Entity> implements IEntity {
    @NotNull private final T wrapped;

    @Override
    public float getDistanceWalkedOnStepModified() {
        return ((Entity) this.wrapped).field_82151_R;
    }

    @Override
    public void setDistanceWalkedOnStepModified(float value2) {
        ((Entity) this.wrapped).field_82151_R = value2;
    }

    @Override
    public float getDistanceWalkedModified() {
        return ((Entity) this.wrapped).field_70140_Q;
    }

    @Override
    public void setDistanceWalkedModified(float value2) {
        ((Entity) this.wrapped).field_70140_Q = value2;
    }

    public boolean getSneaking() {
        return ((Entity) this.wrapped).func_70093_af();
    }

    @Override
    public boolean isSneaking() {
        return this.getSneaking();
    }

    @Override
    public float getStepHeight() {
        return ((Entity) this.wrapped).field_70138_W;
    }

    @Override
    public void setStepHeight(float value2) {
        ((Entity) this.wrapped).field_70138_W = value2;
    }

    @Override
    @NotNull
    public IEnumFacing getHorizontalFacing() {
        EnumFacing enumFacing = ((Entity) this.wrapped).func_174811_aO();
        Intrinsics.checkExpressionValueIsNotNull(enumFacing, "");

        return new EnumFacingImpl(enumFacing);
    }

    @Override
    @Nullable
    public WVec3 getLookVec() {
        Vec3d vec3d = ((Entity) this.wrapped).func_70040_Z();
        Intrinsics.checkExpressionValueIsNotNull(vec3d, "");

        return new WVec3(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    @Override
    public boolean isDead() {
        return ((Entity) this.wrapped).field_70128_L;
    }

    @Override
    public void setDead(boolean value2) {
        ((Entity) this.wrapped).field_70128_L = value2;
    }

    @Override
    public boolean isCollidedVertically() {
        return ((Entity) this.wrapped).field_70124_G;
    }

    @Override
    public boolean isCollidedHorizontally() {
        return ((Entity) this.wrapped).field_70123_F;
    }

    @Override
    public boolean isAirBorne() {
        return ((Entity) this.wrapped).field_70160_al;
    }

    @Override
    public void setAirBorne(boolean value2) {
        ((Entity) this.wrapped).field_70160_al = value2;
    }

    @Override
    public int getHurtResistantTime() {
        return ((Entity) this.wrapped).field_70172_ad;
    }

    @Override
    public boolean getNoClip() {
        return ((Entity) this.wrapped).field_70145_X;
    }

    @Override
    public void setNoClip(boolean value2) {
        ((Entity) this.wrapped).field_70145_X = value2;
    }

    @Override
    public boolean getSprinting() {
        return ((Entity) this.wrapped).func_70051_ag();
    }

    @Override
    public void setSprinting(boolean value2) {
        ((Entity) this.wrapped).func_70031_b(value2);
    }

    @Override
    @NotNull
    public WVec3 getPositionVector() {
        Vec3d vec3d = ((Entity) this.wrapped).func_174791_d();
        Intrinsics.checkExpressionValueIsNotNull(vec3d, "");

        return new WVec3(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    @Override
    public boolean isRiding() {
        return ((Entity) this.wrapped).func_184218_aH();
    }

    @Override
    @NotNull
    public WBlockPos getPosition() {
        BlockPos blockPos = ((Entity) this.wrapped).func_180425_c();
        Intrinsics.checkExpressionValueIsNotNull(blockPos, "");

        return new WBlockPos(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
    }

    public boolean getBurning() {
        return ((Entity) this.wrapped).func_70027_ad();
    }

    @Override
    public boolean isBurning() {
        return this.getBurning();
    }

    @Override
    public float getFallDistance() {
        return ((Entity) this.wrapped).field_70143_R;
    }

    @Override
    public void setFallDistance(float value2) {
        ((Entity) this.wrapped).field_70143_R = value2;
    }

    @Override
    public boolean isInWater() {
        return ((Entity) this.wrapped).func_70090_H();
    }

    @Override
    public boolean isInWeb() {
        return ((Entity) this.wrapped).field_70134_J;
    }

    @Override
    public void setInWeb(boolean value2) {
        ((Entity) this.wrapped).field_70134_J = value2;
    }

    @Override
    public boolean isInLava() {
        return ((Entity) this.wrapped).func_180799_ab();
    }

    @Override
    public float getWidth() {
        return ((Entity) this.wrapped).field_70130_N;
    }

    @Override
    public float getHeight() {
        return ((Entity) this.wrapped).field_70131_O;
    }

    @Override
    public boolean getOnGround() {
        return ((Entity) this.wrapped).field_70122_E;
    }

    @Override
    public void setOnGround(boolean value2) {
        ((Entity) this.wrapped).field_70122_E = value2;
    }

    @Override
    @Nullable
    public IEntity getRidingEntity() {
        IEntity iEntity;
        Entity entity = ((Entity) this.wrapped).field_184239_as;
        if (entity != null) {
            iEntity = new EntityImpl<Entity>(entity);
        } else {
            iEntity = null;
        }
        return iEntity;
    }

    @Override
    public float getCollisionBorderSize() {
        return ((Entity) this.wrapped).func_70111_Y();
    }

    @Override
    public double getMotionX() {
        return ((Entity) this.wrapped).field_70159_w;
    }

    @Override
    public void setMotionX(double value2) {
        ((Entity) this.wrapped).field_70159_w = value2;
    }

    @Override
    public double getMotionY() {
        return ((Entity) this.wrapped).field_70181_x;
    }

    @Override
    public void setMotionY(double value2) {
        ((Entity) this.wrapped).field_70181_x = value2;
    }

    @Override
    public double getMotionZ() {
        return ((Entity) this.wrapped).field_70179_y;
    }

    @Override
    public void setMotionZ(double value2) {
        ((Entity) this.wrapped).field_70179_y = value2;
    }

    @Override
    public float getEyeHeight() {
        return ((Entity) this.wrapped).func_70047_e();
    }

    @Override
    @NotNull
    public IAxisAlignedBB getEntityBoundingBox() {
        AxisAlignedBB axisAlignedBB = ((Entity) this.wrapped).func_174813_aQ();
        Intrinsics.checkExpressionValueIsNotNull(axisAlignedBB, "");

        return new AxisAlignedBBImpl(axisAlignedBB);
    }

    @Override
    public void setEntityBoundingBox(@NotNull IAxisAlignedBB value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        Entity wrapped = this.wrapped;

        wrapped.func_174826_a(((AxisAlignedBBImpl) value).getWrapped());
    }

    @Override
    public double getPosX() {
        return ((Entity) this.wrapped).field_70165_t;
    }

    @Override
    public double getPosY() {
        return ((Entity) this.wrapped).field_70163_u;
    }

    @Override
    public void setPosY(double value2) {
        ((Entity) this.wrapped).field_70163_u = value2;
    }

    @Override
    public double getPosZ() {
        return ((Entity) this.wrapped).field_70161_v;
    }

    @Override
    public double getLastTickPosX() {
        return ((Entity) this.wrapped).field_70142_S;
    }

    @Override
    public double getLastTickPosY() {
        return ((Entity) this.wrapped).field_70137_T;
    }

    @Override
    public double getLastTickPosZ() {
        return ((Entity) this.wrapped).field_70136_U;
    }

    @Override
    public double getPrevPosX() {
        return ((Entity) this.wrapped).field_70169_q;
    }

    @Override
    public double getPrevPosY() {
        return ((Entity) this.wrapped).field_70167_r;
    }

    @Override
    public double getPrevPosZ() {
        return ((Entity) this.wrapped).field_70166_s;
    }

    @Override
    public float getRotationYaw() {
        return ((Entity) this.wrapped).field_70177_z;
    }

    @Override
    public void setRotationYaw(float value2) {
        ((Entity) this.wrapped).field_70177_z = value2;
    }

    @Override
    public float getRotationPitch() {
        return ((Entity) this.wrapped).field_70127_C;
    }

    @Override
    public void setRotationPitch(float value2) {
        ((Entity) this.wrapped).field_70125_A = value2;
    }

    @Override
    public int getEntityId() {
        return ((Entity) this.wrapped).func_145782_y();
    }

    @Override
    @Nullable
    public IIChatComponent getDisplayName() {
        ITextComponent iTextComponent = ((Entity) this.wrapped).func_145748_c_();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");

        return new IChatComponentImpl(iTextComponent);
    }

    @Override
    @NotNull
    public UUID getUniqueID() {
        UUID uUID = ((Entity) this.wrapped).func_110124_au();
        Intrinsics.checkExpressionValueIsNotNull(uUID, "");
        return uUID;
    }

    @Override
    @Nullable
    public String getName() {
        return ((Entity) this.wrapped).func_70005_c_();
    }

    @Override
    public int getTicksExisted() {
        return ((Entity) this.wrapped).field_70173_aa;
    }

    public boolean getEntityAlive() {
        return ((Entity) this.wrapped).func_70089_S();
    }

    @Override
    public boolean isEntityAlive() {
        return this.getEntityAlive();
    }

    public boolean getInvisible() {
        return ((Entity) this.wrapped).func_82150_aj();
    }

    @Override
    public boolean isInvisible() {
        return this.getInvisible();
    }

    @Override
    @NotNull
    public WVec3 getPositionEyes(float partialTicks) {
        Vec3d vec3d = ((Entity) this.wrapped).func_174824_e(partialTicks);
        Intrinsics.checkExpressionValueIsNotNull(vec3d, "");

        return new WVec3(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    @Override
    public boolean canBeCollidedWith() {
        return ((Entity) this.wrapped).func_70067_L();
    }

    @Override
    public boolean canRiderInteract() {
        return ((Entity) this.wrapped).canRiderInteract();
    }

    @Override
    public void moveEntity(double x, double y, double z) {
        ((Entity) this.wrapped).func_70091_d(MoverType.PLAYER, x, y, z);
    }

    @Override
    public float getDistanceToEntity(@NotNull IEntity it) {
        Intrinsics.checkParameterIsNotNull(it, "");
        Entity wrapped = this.wrapped;

        return wrapped.func_70032_d(((EntityImpl) it).getWrapped());
    }

    @Override
    public double getDistanceSqToEntity(@NotNull IEntity it) {
        Intrinsics.checkParameterIsNotNull(it, "");
        Entity wrapped = this.wrapped;

        return wrapped.func_70068_e(((EntityImpl) it).getWrapped());
    }

    @Override
    @NotNull
    public IEntityPlayer asEntityPlayer() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.entity.player.EntityPlayer");
        }
        return new EntityPlayerImpl<EntityPlayer>((EntityPlayer) t);
    }

    @Override
    @NotNull
    public IEntityLivingBase asEntityLivingBase() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.entity.EntityLivingBase");
        }
        return new EntityLivingBaseImpl<EntityLivingBase>((EntityLivingBase) t);
    }

    @Override
    @NotNull
    public IEntityTNTPrimed asEntityTNTPrimed() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.entity.item.EntityTNTPrimed");
        }
        return new EntityTNTPrimedImpl((EntityTNTPrimed) t);
    }

    @Override
    public double getDistance(double x, double y, double z) {
        return ((Entity) this.wrapped).func_70011_f(x, y, z);
    }

    @Override
    public void setPosition(double x, double y, double z) {
        ((Entity) this.wrapped).func_70107_b(x, y, z);
    }

    @Override
    public double getDistanceSq(@NotNull WBlockPos blockPos) {
        Intrinsics.checkParameterIsNotNull(blockPos, "");
        Entity wrapped = this.wrapped;

        return wrapped.func_174818_b(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
    }

    @Override
    public void setPositionAndUpdate(double posX, double posY, double posZ) {
        ((Entity) this.wrapped).func_70634_a(posX, posY, posZ);
    }

    @Override
    @Nullable
    public IMovingObjectPosition rayTrace(double range, float partialTicks) {
        IMovingObjectPosition iMovingObjectPosition;
        RayTraceResult rayTraceResult = ((Entity) this.wrapped).func_174822_a(range, partialTicks);
        if (rayTraceResult != null) {
            iMovingObjectPosition = new MovingObjectPositionImpl(rayTraceResult);
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    @NotNull
    public WVec3 getLook(float partialTicks) {
        Vec3d vec3d = ((Entity) this.wrapped).func_70676_i(partialTicks);
        Intrinsics.checkExpressionValueIsNotNull(vec3d, "");

        return new WVec3(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    @Override
    public boolean isInsideOfMaterial(@NotNull IMaterial material) {
        Intrinsics.checkParameterIsNotNull(material, "");
        Entity wrapped = this.wrapped;

        return wrapped.func_70055_a(((MaterialImpl) material).getWrapped());
    }

    @Override
    public void copyLocationAndAnglesFrom(@NotNull IEntityPlayerSP player) {
        Intrinsics.checkParameterIsNotNull(player, "");
        Entity wrapped = this.wrapped;

        wrapped.func_82149_j((EntityPlayerSP) ((EntityPlayerSPImpl) player).getWrapped());
    }

    @Override
    public void setPositionAndRotation(
            double oldX, double oldY, double oldZ, float rotationYaw, float rotationPitch) {
        ((Entity) this.wrapped).func_70080_a(oldX, oldY, oldZ, rotationYaw, rotationPitch);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof EntityImpl && Intrinsics.areEqual(((EntityImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final T getWrapped() {
        return this.wrapped;
    }

    public EntityImpl(@NotNull T wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
