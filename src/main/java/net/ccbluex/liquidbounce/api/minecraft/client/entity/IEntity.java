package net.ccbluex.liquidbounce.api.minecraft.client.entity;

import java.util.UUID;
import kotlin.jvm.JvmName;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IEntity {
    public float getDistanceWalkedOnStepModified();

    public void setDistanceWalkedOnStepModified(float floatValue);

    public float getDistanceWalkedModified();

    public void setDistanceWalkedModified(float floatValue);

    @JvmName(name = "isSneaking")
    public boolean isSneaking();

    public float getStepHeight();

    public void setStepHeight(float floatValue);

    @NotNull
    public IEnumFacing getHorizontalFacing();

    @Nullable
    public WVec3 getLookVec();

    public boolean isDead();

    public void setDead(boolean flag);

    public boolean isCollidedVertically();

    public boolean isCollidedHorizontally();

    public boolean isAirBorne();

    public void setAirBorne(boolean flag);

    public int getHurtResistantTime();

    public boolean getNoClip();

    public void setNoClip(boolean flag);

    public boolean getSprinting();

    public void setSprinting(boolean flag);

    @NotNull
    public WVec3 getPositionVector();

    @JvmName(name = "isRiding")
    public boolean isRiding();

    @NotNull
    public WBlockPos getPosition();

    @JvmName(name = "isBurning")
    public boolean isBurning();

    public float getFallDistance();

    public void setFallDistance(float floatValue);

    public boolean isInWater();

    public boolean isInWeb();

    public void setInWeb(boolean flag);

    public boolean isInLava();

    public float getWidth();

    public float getHeight();

    public boolean getOnGround();

    public void setOnGround(boolean flag);

    @Nullable
    public IEntity getRidingEntity();

    public float getCollisionBorderSize();

    public double getMotionX();

    public void setMotionX(double doubleValue);

    public double getMotionY();

    public void setMotionY(double doubleValue);

    public double getMotionZ();

    public void setMotionZ(double doubleValue);

    public float getEyeHeight();

    @NotNull
    public IAxisAlignedBB getEntityBoundingBox();

    public void setEntityBoundingBox(@NotNull IAxisAlignedBB axisAlignedBB);

    public double getPosX();

    public double getPosY();

    public void setPosY(double doubleValue);

    public double getPosZ();

    public double getLastTickPosX();

    public double getLastTickPosY();

    public double getLastTickPosZ();

    public double getPrevPosX();

    public double getPrevPosY();

    public double getPrevPosZ();

    public float getRotationYaw();

    public void setRotationYaw(float floatValue);

    public float getRotationPitch();

    public void setRotationPitch(float floatValue);

    public int getEntityId();

    @Nullable
    public IIChatComponent getDisplayName();

    @NotNull
    public UUID getUniqueID();

    @Nullable
    public String getName();

    public int getTicksExisted();

    @JvmName(name = "isEntityAlive")
    public boolean isEntityAlive();

    @JvmName(name = "isInvisible")
    public boolean isInvisible();

    @NotNull
    public WVec3 getPositionEyes(float floatValue);

    public boolean canBeCollidedWith();

    public boolean canRiderInteract();

    public void moveEntity(double doubleValue, double doubleValue2, double doubleValue3);

    public float getDistanceToEntity(@NotNull IEntity entity);

    public double getDistanceSqToEntity(@NotNull IEntity entity);

    @NotNull
    public IEntityPlayer asEntityPlayer();

    @NotNull
    public IEntityLivingBase asEntityLivingBase();

    @NotNull
    public IEntityTNTPrimed asEntityTNTPrimed();

    public double getDistance(double doubleValue, double doubleValue2, double doubleValue3);

    public void setPosition(double doubleValue, double doubleValue2, double doubleValue3);

    public double getDistanceSq(@NotNull WBlockPos wBlockPos);

    public void setPositionAndUpdate(double doubleValue, double doubleValue2, double doubleValue3);

    @Nullable
    public IMovingObjectPosition rayTrace(double doubleValue, float floatValue);

    @NotNull
    public WVec3 getLook(float floatValue);

    public boolean isInsideOfMaterial(@NotNull IMaterial material);

    public void copyLocationAndAnglesFrom(@NotNull IEntityPlayerSP entityPlayerSP);

    public void setPositionAndRotation(
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            float floatValue,
            float floatValue2);
}
